package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import androidx.annotation.NonNull;
import com.google.android.gms.games.GamesSignInClient;
import com.google.android.gms.games.PlayGames;
import com.google.android.gms.games.PlayGamesSdk;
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
        PlayGamesSdk.initialize(pluginImplementation.getPlugin().getContext());
    }

    public void signIn(@NonNull NonEmptyResultCallback<SignInResult> callback) {
        GamesSignInClient client = PlayGames.getGamesSignInClient(pluginImplementation.getPlugin().getActivity());
        client
            .isAuthenticated()
            .onSuccessTask(authenticationResult ->
                authenticationResult.isAuthenticated() ? Tasks.forResult(authenticationResult) : client.signIn()
            )
            .addOnSuccessListener(authenticationResult -> {
                if (!authenticationResult.isAuthenticated()) {
                    callback.error(CustomExceptions.SIGN_IN_CANCELED);
                    return;
                }
                requestServerAuthCode(client, callback);
            })
            .addOnFailureListener(callback::error);
    }

    private void requestServerAuthCode(@NonNull GamesSignInClient client, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        String serverClientId = pluginImplementation.getPlugin().getContext().getString(R.string.default_web_client_id);
        client
            .requestServerSideAccess(serverClientId, false)
            .addOnSuccessListener(serverAuthCode -> {
                AuthCredential credential = PlayGamesAuthProvider.getCredential(serverAuthCode);
                SignInResult result = new SignInResult(credential);
                result.setServerAuthCode(serverAuthCode);
                callback.success(result);
            })
            .addOnFailureListener(callback::error);
    }
}
