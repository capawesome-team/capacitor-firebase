package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.OAuthProvider;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthentication;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithOAuthOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;
import java.util.List;

public class OAuthProviderHandler {

    @NonNull
    private final FirebaseAuthentication pluginImplementation;

    public OAuthProviderHandler(@NonNull FirebaseAuthentication pluginImplementation) {
        this.pluginImplementation = pluginImplementation;
    }

    public void getPendingAuthResult(@NonNull NonEmptyResultCallback<SignInResult> callback) {
        Task<AuthResult> pendingResultTask = pluginImplementation.getFirebaseAuthInstance().getPendingAuthResult();
        if (pendingResultTask == null) {
            callback.success(new SignInResult(null, null, null));
            return;
        }
        finishActivity(pendingResultTask, callback);
    }

    public void link(
        @NonNull String providerId,
        @NonNull SignInWithOAuthOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        OAuthProvider.Builder provider = OAuthProvider.newBuilder(providerId);
        applySignInOptions(provider, options);
        Task<AuthResult> pendingResultTask = pluginImplementation.getFirebaseAuthInstance().getPendingAuthResult();
        if (pendingResultTask == null) {
            startActivityForLink(provider, callback);
        } else {
            finishActivity(pendingResultTask, callback);
        }
    }

    public void signIn(
        @NonNull String providerId,
        @NonNull SignInWithOAuthOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        OAuthProvider.Builder provider = OAuthProvider.newBuilder(providerId);
        applySignInOptions(provider, options);
        Task<AuthResult> pendingResultTask = pluginImplementation.getFirebaseAuthInstance().getPendingAuthResult();
        if (pendingResultTask == null) {
            startActivityForSignIn(provider, callback);
        } else {
            finishActivity(pendingResultTask, callback);
        }
    }

    private void applySignInOptions(@NonNull OAuthProvider.Builder provider, @NonNull SignInWithOAuthOptions options) {
        provider.addCustomParameters(options.getCustomParameters());
        List<String> scopes = options.getScopes();
        if (scopes != null) {
            provider.setScopes(scopes);
        }
    }

    private void finishActivity(@NonNull Task<AuthResult> pendingResultTask, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        pendingResultTask
            // NEVER bind these listeners to the activity. The Custom Tab stops it, and an activity scoped listener is then removed.
            .addOnSuccessListener(authResult -> callback.success(new SignInResult(authResult)))
            .addOnFailureListener(exception -> callback.error(exception));
    }

    private void startActivityForLink(@NonNull OAuthProvider.Builder provider, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (!pluginImplementation.isBrowserAvailable()) {
            callback.error(CustomExceptions.NO_BROWSER_AVAILABLE);
            return;
        }
        FirebaseUser user = pluginImplementation.getFirebaseAuthInstance().getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        user.startActivityForLinkWithProvider(pluginImplementation.getPlugin().getActivity(), provider.build())
            // NEVER bind these listeners to the activity. The Custom Tab stops it, and an activity scoped listener is then removed.
            .addOnSuccessListener(authResult -> callback.success(new SignInResult(authResult)))
            .addOnFailureListener(exception -> callback.error(exception));
    }

    private void startActivityForSignIn(@NonNull OAuthProvider.Builder provider, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (!pluginImplementation.isBrowserAvailable()) {
            callback.error(CustomExceptions.NO_BROWSER_AVAILABLE);
            return;
        }
        pluginImplementation
            .getFirebaseAuthInstance()
            .startActivityForSignInWithProvider(pluginImplementation.getPlugin().getActivity(), provider.build())
            // NEVER bind these listeners to the activity. The Custom Tab stops it, and an activity scoped listener is then removed.
            .addOnSuccessListener(authResult -> callback.success(new SignInResult(authResult)))
            .addOnFailureListener(exception -> callback.error(exception));
    }
}
