package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.UnsupportedApiCallException;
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
            .addOnFailureListener(exception -> callback.error(convertGamesException(exception)));
    }

    @NonNull
    private static Exception convertGamesException(@NonNull Exception exception) {
        if (exception instanceof UnsupportedApiCallException || isGooglePlayServicesUnavailableException(exception)) {
            return CustomExceptions.UNAVAILABLE;
        }
        return exception;
    }

    @NonNull
    private static SignInResult createSignInResult(@NonNull String serverAuthCode) {
        AuthCredential credential = PlayGamesAuthProvider.getCredential(serverAuthCode);
        SignInResult result = new SignInResult(credential);
        result.setServerAuthCode(serverAuthCode);
        return result;
    }

    private static boolean isGooglePlayServicesUnavailableException(@NonNull Exception exception) {
        if (!(exception instanceof ApiException)) {
            return false;
        }
        ConnectionResult connectionResult = ((ApiException) exception).getStatus().getConnectionResult();
        if (connectionResult == null) {
            return false;
        }
        switch (connectionResult.getErrorCode()) {
            case ConnectionResult.SERVICE_MISSING:
            case ConnectionResult.SERVICE_VERSION_UPDATE_REQUIRED:
            case ConnectionResult.SERVICE_DISABLED:
            case ConnectionResult.SERVICE_INVALID:
                return true;
            default:
                return false;
        }
    }

    private void requestServerAuthCode(@NonNull GamesSignInClient client, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        String serverClientId = pluginImplementation.getPlugin().getContext().getString(R.string.default_web_client_id);
        client
            .requestServerSideAccess(serverClientId, false)
            .addOnSuccessListener(serverAuthCode -> callback.success(createSignInResult(serverAuthCode)))
            .addOnFailureListener(callback::error);
    }
}
