package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.PlayGamesAuthProvider;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthentication;
import io.capawesome.capacitorjs.plugins.firebase.authentication.R;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithOAuthOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;
import java.util.List;

public class PlayGamesAuthProviderHandler {

    private FirebaseAuthentication pluginImplementation;
    private GoogleSignInClient mGoogleSignInClient;

    @Nullable
    private NonEmptyResultCallback<SignInResult> pendingCallback;

    public PlayGamesAuthProviderHandler(FirebaseAuthentication pluginImplementation) {
        this.pluginImplementation = pluginImplementation;
        this.mGoogleSignInClient = buildGoogleSignInClient();
    }

    public void handleSignInActivityResult(@NonNull ActivityResult result) {
        NonEmptyResultCallback<SignInResult> callback = pendingCallback;
        pendingCallback = null;
        if (callback == null) {
            return;
        }
        try {
            Intent data = result.getData();
            Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
            GoogleSignInAccount account = task.getResult(ApiException.class);
            String serverAuthCode = account.getServerAuthCode();
            AuthCredential credential = PlayGamesAuthProvider.getCredential(serverAuthCode);
            String idToken = account.getIdToken();
            SignInResult signInResult = new SignInResult(credential);
            signInResult.setIdToken(idToken);
            signInResult.setServerAuthCode(serverAuthCode);
            callback.success(signInResult);
        } catch (ApiException exception) {
            Exception convertedException =
                exception.getStatusCode() == GoogleSignInStatusCodes.SIGN_IN_CANCELLED ? CustomExceptions.SIGN_IN_CANCELED : exception;
            callback.error(convertedException);
        } catch (Exception exception) {
            callback.error(exception);
        }
    }

    public void signIn(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        this.mGoogleSignInClient = buildGoogleSignInClient(options.getScopes());
        Intent signInIntent = mGoogleSignInClient.getSignInIntent();
        if (pendingCallback != null) {
            pendingCallback.error(CustomExceptions.SIGN_IN_REPLACED);
        }
        pendingCallback = callback;
        pluginImplementation.playGamesSignInResultLauncher.launch(signInIntent);
    }

    public void signOut() {
        mGoogleSignInClient.signOut();
    }

    private GoogleSignInClient buildGoogleSignInClient() {
        return buildGoogleSignInClient(null);
    }

    private GoogleSignInClient buildGoogleSignInClient(@Nullable List<String> scopes) {
        GoogleSignInOptions.Builder googleSignInOptionsBuilder = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_GAMES_SIGN_IN)
            .requestIdToken(pluginImplementation.getPlugin().getContext().getString(R.string.default_web_client_id))
            .requestServerAuthCode(pluginImplementation.getPlugin().getContext().getString(R.string.default_web_client_id))
            .requestEmail();

        if (scopes != null) {
            for (String scope : scopes) {
                googleSignInOptionsBuilder = googleSignInOptionsBuilder.requestScopes(new Scope(scope));
            }
        }

        return GoogleSignIn.getClient(pluginImplementation.getPlugin().getActivity(), googleSignInOptionsBuilder.build());
    }
}
