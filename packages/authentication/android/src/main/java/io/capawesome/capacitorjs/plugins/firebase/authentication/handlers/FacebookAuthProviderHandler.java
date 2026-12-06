package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FacebookAuthProvider;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthentication;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithOAuthOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;
import java.util.ArrayList;
import java.util.List;

public class FacebookAuthProviderHandler {

    private final FirebaseAuthentication pluginImplementation;
    private final CallbackManager callbackManager = CallbackManager.Factory.create();

    @Nullable
    private LoginManager loginManager;

    @Nullable
    private NonEmptyResultCallback<SignInResult> pendingCallback;

    public FacebookAuthProviderHandler(FirebaseAuthentication pluginImplementation) {
        this.pluginImplementation = pluginImplementation;
    }

    public void signIn(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (pendingCallback != null) {
            pendingCallback.error(CustomExceptions.SIGN_IN_REPLACED);
        }
        pendingCallback = callback;
        getLoginManager().logIn(pluginImplementation.getPlugin().getActivity(), callbackManager, getPermissions(options), null);
    }

    public void signOut() {
        LoginManager.getInstance().logOut();
    }

    @NonNull
    private LoginManager getLoginManager() {
        if (loginManager == null) {
            loginManager = LoginManager.getInstance();
            loginManager.registerCallback(
                callbackManager,
                new FacebookCallback<LoginResult>() {
                    @Override
                    public void onSuccess(@NonNull LoginResult loginResult) {
                        handleSuccessCallback(loginResult);
                    }

                    @Override
                    public void onCancel() {
                        handleCancelCallback();
                    }

                    @Override
                    public void onError(@NonNull FacebookException exception) {
                        handleErrorCallback(exception);
                    }
                }
            );
        }
        return loginManager;
    }

    @NonNull
    private List<String> getPermissions(@NonNull SignInWithOAuthOptions options) {
        List<String> permissions = new ArrayList<>();
        permissions.add("email");
        permissions.add("public_profile");
        List<String> scopes = options.getScopes();
        if (scopes != null) {
            permissions.addAll(scopes);
        }
        return permissions;
    }

    private void handleCancelCallback() {
        NonEmptyResultCallback<SignInResult> callback = takePendingCallback();
        if (callback == null) {
            return;
        }
        callback.error(CustomExceptions.SIGN_IN_CANCELED);
    }

    private void handleErrorCallback(FacebookException exception) {
        NonEmptyResultCallback<SignInResult> callback = takePendingCallback();
        if (callback == null) {
            return;
        }
        callback.error(exception);
    }

    private void handleSuccessCallback(LoginResult loginResult) {
        NonEmptyResultCallback<SignInResult> callback = takePendingCallback();
        if (callback == null) {
            return;
        }
        String accessToken = loginResult.getAccessToken().getToken();
        AuthCredential credential = FacebookAuthProvider.getCredential(accessToken);
        SignInResult result = new SignInResult(credential);
        result.setAccessToken(accessToken);
        callback.success(result);
    }

    @Nullable
    private NonEmptyResultCallback<SignInResult> takePendingCallback() {
        NonEmptyResultCallback<SignInResult> callback = pendingCallback;
        pendingCallback = null;
        return callback;
    }
}
