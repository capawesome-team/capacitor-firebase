package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import androidx.annotation.NonNull;
import com.google.android.gms.games.GamesSignInClient;
import com.google.android.gms.games.PlayGames;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.PlayGamesAuthProvider;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthentication;
import io.capawesome.capacitorjs.plugins.firebase.authentication.R;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;

public class PlayGamesAuthProviderHandler {

    private final FirebaseAuthentication pluginImplementation;

    public PlayGamesAuthProviderHandler(FirebaseAuthentication pluginImplementation) {
        this.pluginImplementation = pluginImplementation;
    }

    public void signIn(@NonNull NonEmptyResultCallback<SignInResult> callback) {
        GamesSignInClient client = PlayGames.getGamesSignInClient(pluginImplementation.getPlugin().getActivity());
        client
            .isAuthenticated()
            .onSuccessTask(currentResult -> currentResult.isAuthenticated() ? Tasks.forResult(currentResult) : client.signIn())
            .addOnSuccessListener(authenticationResult -> {
                if (!authenticationResult.isAuthenticated()) {
                    // The SDK gives no reason, so a failed sign-in is reported like a closed sign-in sheet.
                    callback.error(CustomExceptions.SIGN_IN_CANCELED);
                    return;
                }
                requestServerAuthCode(client, callback);
            })
            .addOnFailureListener(callback::error);
    }

    @NonNull
    private static SignInResult createSignInResult(@NonNull String serverAuthCode) {
        AuthCredential credential = PlayGamesAuthProvider.getCredential(serverAuthCode);
        SignInResult result = new SignInResult(credential);
        result.setServerAuthCode(serverAuthCode);
        return result;
    }

    private void requestServerAuthCode(@NonNull GamesSignInClient client, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        String serverClientId = pluginImplementation.getPlugin().getContext().getString(R.string.default_web_client_id);
        client
            .requestServerSideAccess(serverClientId, false)
            .addOnSuccessListener(serverAuthCode -> callback.success(createSignInResult(serverAuthCode)))
            .addOnFailureListener(callback::error);
    }
}
