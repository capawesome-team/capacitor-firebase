package io.capawesome.capacitorjs.plugins.firebase.authentication;

import static io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationPlugin.TAG;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Logger;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.auth.UserProfileChangeRequest;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationHelper.ProviderId;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.AuthStateChangeEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.IdTokenChangeEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.ApplyActionCodeOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.ConfirmPasswordResetOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.ConfirmVerificationCodeOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.CreateUserWithEmailAndPasswordOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.DeleteUserOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.FetchSignInMethodsForEmailOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.GetCurrentUserOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.GetIdTokenOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.GetIdTokenResultOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.GetTenantIdOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.IsSignInWithEmailLinkOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.LinkWithEmailAndPasswordOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.LinkWithEmailLinkOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.LinkWithPhoneNumberOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.ReloadOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.RevokeAccessTokenOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SendEmailVerificationOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SendPasswordResetEmailOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SendSignInLinkToEmailOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SetLanguageCodeOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SetTenantIdOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInAnonymouslyOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithCustomTokenOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithEmailAndPasswordOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithEmailLinkOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithGoogleOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithOAuthOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithOpenIdConnectOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithPhoneNumberOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignOutOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.UnlinkOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.UpdateEmailOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.UpdatePasswordOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.UpdateProfileOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.UseAppLanguageOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.UseEmulatorOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.VerifyBeforeUpdateEmailOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.FetchSignInMethodsForEmailResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.GetCurrentUserResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.GetIdTokenResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.GetIdTokenResultResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.GetTenantIdResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.IsSignInWithEmailLinkResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.UnlinkResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.handlers.AppleAuthProviderHandler;
import io.capawesome.capacitorjs.plugins.firebase.authentication.handlers.FacebookAuthProviderHandler;
import io.capawesome.capacitorjs.plugins.firebase.authentication.handlers.GoogleAuthProviderHandler;
import io.capawesome.capacitorjs.plugins.firebase.authentication.handlers.OAuthProviderHandler;
import io.capawesome.capacitorjs.plugins.firebase.authentication.handlers.PhoneAuthProviderHandler;
import io.capawesome.capacitorjs.plugins.firebase.authentication.handlers.PlayGamesAuthProviderHandler;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.EmptyResultCallback;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;
import java.util.Arrays;
import java.util.List;

public class FirebaseAuthentication {

    public ActivityResultLauncher<IntentSenderRequest> googleAuthorizationResultLauncher;
    public ActivityResultLauncher<Intent> googleSignInResultLauncher;
    public ActivityResultLauncher<Intent> playGamesSignInResultLauncher;

    @Nullable
    private AppleAuthProviderHandler appleAuthProviderHandler;

    @Nullable
    private FacebookAuthProviderHandler facebookAuthProviderHandler;

    private FirebaseAuth.AuthStateListener firebaseAuthStateListener;
    private FirebaseAuth.IdTokenListener firebaseIdTokenChangeListener;

    @Nullable
    private GoogleAuthProviderHandler googleAuthProviderHandler;

    private OAuthProviderHandler oAuthProviderHandler;

    @Nullable
    private PhoneAuthProviderHandler phoneAuthProviderHandler;

    @Nullable
    private PlayGamesAuthProviderHandler playGamesAuthProviderHandler;

    private FirebaseAuthenticationPlugin plugin;

    public FirebaseAuthentication(FirebaseAuthenticationPlugin plugin, FirebaseAuthenticationConfig config) {
        this.plugin = plugin;
        this.initAuthProviderHandlers(config);
        this.firebaseAuthStateListener = firebaseAuth -> {
            this.handleAuthStateChange();
        };
        getFirebaseAuthInstance().addAuthStateListener(this.firebaseAuthStateListener);
        this.firebaseIdTokenChangeListener = firebaseAuth -> {
            this.handleIdTokenChange();
        };
        getFirebaseAuthInstance().addIdTokenListener(this.firebaseIdTokenChangeListener);
        if (config.getAuthDomain() != null && !config.getAuthDomain().isEmpty()) {
            getFirebaseAuthInstance().setCustomAuthDomain(config.getAuthDomain());
        }
    }

    public void applyActionCode(@NonNull ApplyActionCodeOptions options, @NonNull EmptyResultCallback callback) {
        String oobCode = options.getOobCode();

        getFirebaseAuthInstance(options.getAppName())
            .applyActionCode(oobCode)
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void completeSignIn(
        @NonNull SignInOptions options,
        @NonNull SignInResult result,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        if (options.getSkipNativeAuth()) {
            callback.success(result);
            return;
        }
        signIn(result, callback);
    }

    public void confirmPasswordReset(@NonNull ConfirmPasswordResetOptions options, @NonNull EmptyResultCallback callback) {
        String oobCode = options.getOobCode();
        String newPassword = options.getNewPassword();

        getFirebaseAuthInstance(options.getAppName())
            .confirmPasswordReset(oobCode, newPassword)
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void confirmVerificationCode(
        @NonNull ConfirmVerificationCodeOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        if (phoneAuthProviderHandler == null) {
            callback.error(CustomExceptions.PHONE_PROVIDER_NOT_ENABLED);
            return;
        }
        phoneAuthProviderHandler.confirmVerificationCode(options, callback);
    }

    public void createUserWithEmailAndPassword(
        @NonNull CreateUserWithEmailAndPasswordOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        String email = options.getEmail();
        String password = options.getPassword();

        FirebaseAuth auth = getFirebaseAuthInstance(options.getAppName());
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(plugin.getActivity(), task -> {
            if (task.isSuccessful()) {
                FirebaseUser user = auth.getCurrentUser();
                SignInResult result = new SignInResult(user, null, null);
                callback.success(result);
            } else {
                Exception exception = task.getException();
                callback.error(exception);
            }
        });
    }

    public void deleteUser(@NonNull DeleteUserOptions options, @NonNull EmptyResultCallback callback) {
        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        user.delete()
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void destroy() {
        if (this.firebaseAuthStateListener != null) {
            getFirebaseAuthInstance().removeAuthStateListener(this.firebaseAuthStateListener);
            this.firebaseAuthStateListener = null;
        }
        if (this.firebaseIdTokenChangeListener != null) {
            getFirebaseAuthInstance().removeIdTokenListener(this.firebaseIdTokenChangeListener);
            this.firebaseIdTokenChangeListener = null;
        }
    }

    public void fetchSignInMethodsForEmail(
        @NonNull FetchSignInMethodsForEmailOptions options,
        @NonNull final NonEmptyResultCallback<FetchSignInMethodsForEmailResult> callback
    ) {
        String email = options.getEmail();

        getFirebaseAuthInstance(options.getAppName())
            .fetchSignInMethodsForEmail(email)
            .addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    List<String> signInMethods = task.getResult().getSignInMethods();
                    FetchSignInMethodsForEmailResult result = new FetchSignInMethodsForEmailResult(signInMethods);
                    callback.success(result);
                } else {
                    Exception exception = task.getException();
                    callback.error(exception);
                }
            });
    }

    public void getCurrentUser(@NonNull GetCurrentUserOptions options, @NonNull NonEmptyResultCallback<GetCurrentUserResult> callback) {
        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        GetCurrentUserResult result = new GetCurrentUserResult(user);
        callback.success(result);
    }

    public FirebaseAuth getFirebaseAuthInstance() {
        return FirebaseAuth.getInstance();
    }

    public void getIdToken(@NonNull GetIdTokenOptions options, @NonNull NonEmptyResultCallback<GetIdTokenResult> callback) {
        getIdToken(getFirebaseAuthInstance(options.getAppName()), options.getForceRefresh(), callback);
    }

    public void getIdTokenResult(
        @NonNull GetIdTokenResultOptions options,
        @NonNull final NonEmptyResultCallback<GetIdTokenResultResult> callback
    ) {
        boolean forceRefresh = options.getForceRefresh();

        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        Task<GetTokenResult> idTokenResultTask = user.getIdToken(forceRefresh);
        idTokenResultTask.addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                GetTokenResult tokenResult = task.getResult();
                GetIdTokenResultResult result = new GetIdTokenResultResult(tokenResult);
                callback.success(result);
            } else {
                Exception exception = task.getException();
                callback.error(exception);
            }
        });
    }

    public void getPendingAuthResult(@NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.getPendingAuthResult(callback);
    }

    public FirebaseAuthenticationPlugin getPlugin() {
        return plugin;
    }

    public void getTenantId(@NonNull GetTenantIdOptions options, @NonNull NonEmptyResultCallback<GetTenantIdResult> callback) {
        String tenantId = getFirebaseAuthInstance(options.getAppName()).getTenantId();
        GetTenantIdResult result = new GetTenantIdResult(tenantId);
        callback.success(result);
    }

    // Firebase's GenericIdpActivity crashes with an ActivityNotFoundException instead of failing the task when no browser is installed.
    public boolean isBrowserAvailable() {
        // A scheme-only URI is resolved by general-purpose browsers only, not by apps registered for specific hosts.
        Uri probeUri = Uri.fromParts("https", "", null);
        Intent intent = new Intent(Intent.ACTION_VIEW, probeUri).addCategory(Intent.CATEGORY_BROWSABLE);
        return intent.resolveActivity(plugin.getContext().getPackageManager()) != null;
    }

    public void isSignInWithEmailLink(
        @NonNull IsSignInWithEmailLinkOptions options,
        @NonNull NonEmptyResultCallback<IsSignInWithEmailLinkResult> callback
    ) {
        String emailLink = options.getEmailLink();

        boolean isSignInWithEmailLink = getFirebaseAuthInstance().isSignInWithEmailLink(emailLink);
        IsSignInWithEmailLinkResult result = new IsSignInWithEmailLinkResult(isSignInWithEmailLink);
        callback.success(result);
    }

    public void link(@NonNull SignInResult result, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        FirebaseUser user = getFirebaseAuthInstance().getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        user.linkWithCredential(result.getCredential()).addOnCompleteListener(plugin.getActivity(), task -> {
            if (task.isSuccessful()) {
                Logger.debug(TAG, "linkWithCredential succeeded.");
                final AuthResult authResult = task.getResult();
                if (authResult != null) {
                    result.setAuthResult(authResult);
                }
                callback.success(result);
            } else {
                callback.error(task.getException());
            }
        });
    }

    public void linkWithApple(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (appleAuthProviderHandler == null) {
            callback.error(CustomExceptions.APPLE_PROVIDER_NOT_ENABLED);
            return;
        }
        appleAuthProviderHandler.link(options, callback);
    }

    public void linkWithEmailAndPassword(
        @NonNull LinkWithEmailAndPasswordOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }

        String email = options.getEmail();
        String password = options.getPassword();

        AuthCredential credential = EmailAuthProvider.getCredential(email, password);

        user.linkWithCredential(credential).addOnCompleteListener(plugin.getActivity(), task -> {
            if (task.isSuccessful()) {
                SignInResult result = new SignInResult(user, null, null);
                callback.success(result);
            } else {
                Exception exception = task.getException();
                callback.error(exception);
            }
        });
    }

    public void linkWithEmailLink(@NonNull LinkWithEmailLinkOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }

        String email = options.getEmail();
        String emailLink = options.getEmailLink();

        AuthCredential credential = EmailAuthProvider.getCredentialWithLink(email, emailLink);

        user.linkWithCredential(credential).addOnCompleteListener(plugin.getActivity(), task -> {
            if (task.isSuccessful()) {
                SignInResult result = new SignInResult(user, null, null);
                callback.success(result);
            } else {
                Exception exception = task.getException();
                callback.error(exception);
            }
        });
    }

    public void linkWithFacebook(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (facebookAuthProviderHandler == null) {
            callback.error(CustomExceptions.FACEBOOK_PROVIDER_NOT_ENABLED);
            return;
        }
        if (getFirebaseAuthInstance().getCurrentUser() == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        facebookAuthProviderHandler.signIn(options, createLinkCallback(callback));
    }

    public void linkWithGithub(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.link(ProviderId.GITHUB, options, callback);
    }

    public void linkWithGoogle(@NonNull SignInWithGoogleOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (googleAuthProviderHandler == null) {
            callback.error(CustomExceptions.GOOGLE_PROVIDER_NOT_ENABLED);
            return;
        }
        if (getFirebaseAuthInstance().getCurrentUser() == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        googleAuthProviderHandler.signIn(options, createLinkCallback(callback));
    }

    public void linkWithMicrosoft(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.link(ProviderId.MICROSOFT, options, callback);
    }

    public void linkWithOpenIdConnect(
        @NonNull SignInWithOpenIdConnectOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        oAuthProviderHandler.link(options.getProviderId(), options, callback);
    }

    public void linkWithPhoneNumber(@NonNull LinkWithPhoneNumberOptions options, @NonNull EmptyResultCallback callback) throws Exception {
        if (phoneAuthProviderHandler == null) {
            callback.error(CustomExceptions.PHONE_PROVIDER_NOT_ENABLED);
            return;
        }
        if (getFirebaseAuthInstance().getCurrentUser() == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        phoneAuthProviderHandler.link(options);
        callback.success();
    }

    public void linkWithPlayGames(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (playGamesAuthProviderHandler == null) {
            callback.error(CustomExceptions.PLAY_GAMES_PROVIDER_NOT_ENABLED);
            return;
        }
        if (getFirebaseAuthInstance().getCurrentUser() == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        playGamesAuthProviderHandler.signIn(options, createLinkCallback(callback));
    }

    public void linkWithTwitter(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.link(ProviderId.TWITTER, options, callback);
    }

    public void linkWithYahoo(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.link(ProviderId.YAHOO, options, callback);
    }

    public void reload(@NonNull ReloadOptions options, @NonNull EmptyResultCallback callback) {
        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        user.reload()
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void revokeAccessToken(@NonNull RevokeAccessTokenOptions options, @NonNull EmptyResultCallback callback) {
        String token = options.getToken();

        getFirebaseAuthInstance(options.getAppName())
            .revokeAccessToken(token)
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void sendEmailVerification(@NonNull SendEmailVerificationOptions options, @NonNull EmptyResultCallback callback)
        throws Exception {
        ActionCodeSettings actionCodeSettings = FirebaseAuthenticationHelper.createActionCodeSettings(options.getActionCodeSettings());

        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }

        Task<Void> task = null;
        if (actionCodeSettings == null) {
            task = user.sendEmailVerification();
        } else {
            task = user.sendEmailVerification(actionCodeSettings);
        }
        task.addOnSuccessListener(unused -> callback.success()).addOnFailureListener(exception -> callback.error(exception));
    }

    public void sendPasswordResetEmail(@NonNull SendPasswordResetEmailOptions options, @NonNull EmptyResultCallback callback)
        throws Exception {
        String email = options.getEmail();
        ActionCodeSettings actionCodeSettings = FirebaseAuthenticationHelper.createActionCodeSettings(options.getActionCodeSettings());

        getFirebaseAuthInstance(options.getAppName())
            .sendPasswordResetEmail(email, actionCodeSettings)
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void sendSignInLinkToEmail(@NonNull SendSignInLinkToEmailOptions options, @NonNull EmptyResultCallback callback)
        throws Exception {
        String email = options.getEmail();
        ActionCodeSettings actionCodeSettings = FirebaseAuthenticationHelper.createActionCodeSettings(options.getActionCodeSettings());

        getFirebaseAuthInstance(options.getAppName())
            .sendSignInLinkToEmail(email, actionCodeSettings)
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void setLanguageCode(@NonNull SetLanguageCodeOptions options, @NonNull EmptyResultCallback callback) {
        String languageCode = options.getLanguageCode();

        getFirebaseAuthInstance(options.getAppName()).setLanguageCode(languageCode);
        callback.success();
    }

    public void setTenantId(@NonNull SetTenantIdOptions options, @NonNull EmptyResultCallback callback) {
        String tenantId = options.getTenantId();

        getFirebaseAuthInstance(options.getAppName()).setTenantId(tenantId);
        callback.success();
    }

    public void signIn(@NonNull SignInResult result, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        getFirebaseAuthInstance()
            .signInWithCredential(result.getCredential())
            .addOnCompleteListener(plugin.getActivity(), task -> {
                if (task.isSuccessful()) {
                    Logger.debug(TAG, "signInWithCredential succeeded.");
                    final AuthResult authResult = task.getResult();
                    if (authResult != null) {
                        result.setAuthResult(authResult);
                    }
                    callback.success(result);
                } else {
                    callback.error(task.getException());
                }
            });
    }

    public void signInAnonymously(@NonNull SignInAnonymouslyOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        boolean skipNativeAuth = options.getSkipNativeAuth();
        if (skipNativeAuth) {
            callback.error(CustomExceptions.SIGN_IN_ANONYMOUSLY_SKIP_NATIVE_AUTH);
            return;
        }
        getFirebaseAuthInstance(options.getAppName())
            .signInAnonymously()
            .addOnCompleteListener(plugin.getActivity(), task -> {
                if (task.isSuccessful()) {
                    AuthResult authResult = task.getResult();
                    SignInResult result = new SignInResult(authResult);
                    callback.success(result);
                } else {
                    Exception exception = task.getException();
                    callback.error(exception);
                }
            });
    }

    public void signInWithApple(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (appleAuthProviderHandler == null) {
            callback.error(CustomExceptions.APPLE_PROVIDER_NOT_ENABLED);
            return;
        }
        appleAuthProviderHandler.signIn(options, callback);
    }

    public void signInWithCustomToken(
        @NonNull SignInWithCustomTokenOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        boolean skipNativeAuth = options.getSkipNativeAuth();
        if (skipNativeAuth) {
            callback.error(CustomExceptions.CUSTOM_TOKEN_SKIP_NATIVE_AUTH);
            return;
        }

        String token = options.getToken();

        FirebaseAuth auth = getFirebaseAuthInstance(options.getAppName());
        auth.signInWithCustomToken(token).addOnCompleteListener(plugin.getActivity(), task -> {
            if (task.isSuccessful()) {
                FirebaseUser user = auth.getCurrentUser();
                SignInResult result = new SignInResult(user, null, null);
                callback.success(result);
            } else {
                Exception exception = task.getException();
                callback.error(exception);
            }
        });
    }

    public void signInWithEmailAndPassword(
        @NonNull SignInWithEmailAndPasswordOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        boolean skipNativeAuth = options.getSkipNativeAuth();
        if (skipNativeAuth) {
            callback.error(CustomExceptions.EMAIL_SIGN_IN_SKIP_NATIVE_AUTH);
            return;
        }

        String email = options.getEmail();
        String password = options.getPassword();

        FirebaseAuth auth = getFirebaseAuthInstance(options.getAppName());
        auth.signInWithEmailAndPassword(email, password).addOnCompleteListener(plugin.getActivity(), task -> {
            if (task.isSuccessful()) {
                FirebaseUser user = auth.getCurrentUser();
                SignInResult result = new SignInResult(user, null, null);
                callback.success(result);
            } else {
                Exception exception = task.getException();
                callback.error(exception);
            }
        });
    }

    public void signInWithEmailLink(@NonNull SignInWithEmailLinkOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        boolean skipNativeAuth = options.getSkipNativeAuth();
        if (skipNativeAuth) {
            callback.error(CustomExceptions.EMAIL_LINK_SIGN_IN_SKIP_NATIVE_AUTH);
            return;
        }

        String email = options.getEmail();
        String emailLink = options.getEmailLink();

        getFirebaseAuthInstance(options.getAppName())
            .signInWithEmailLink(email, emailLink)
            .addOnCompleteListener(plugin.getActivity(), task -> {
                if (task.isSuccessful()) {
                    AuthResult authResult = task.getResult();
                    SignInResult result = new SignInResult(authResult);
                    callback.success(result);
                } else {
                    Exception exception = task.getException();
                    callback.error(exception);
                }
            });
    }

    public void signInWithFacebook(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (facebookAuthProviderHandler == null) {
            callback.error(CustomExceptions.FACEBOOK_PROVIDER_NOT_ENABLED);
            return;
        }
        facebookAuthProviderHandler.signIn(options, createCompleteSignInCallback(options, callback));
    }

    public void signInWithGithub(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.signIn(ProviderId.GITHUB, options, callback);
    }

    public void signInWithGoogle(@NonNull SignInWithGoogleOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (googleAuthProviderHandler == null) {
            callback.error(CustomExceptions.GOOGLE_PROVIDER_NOT_ENABLED);
            return;
        }
        googleAuthProviderHandler.signIn(options, createCompleteSignInCallback(options, callback));
    }

    public void signInWithMicrosoft(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.signIn(ProviderId.MICROSOFT, options, callback);
    }

    public void signInWithOpenIdConnect(
        @NonNull SignInWithOpenIdConnectOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        oAuthProviderHandler.signIn(options.getProviderId(), options, callback);
    }

    public void signInWithPhoneNumber(@NonNull SignInWithPhoneNumberOptions options, @NonNull EmptyResultCallback callback)
        throws Exception {
        if (phoneAuthProviderHandler == null) {
            callback.error(CustomExceptions.PHONE_PROVIDER_NOT_ENABLED);
            return;
        }
        phoneAuthProviderHandler.signIn(options);
        callback.success();
    }

    public void signInWithPlayGames(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (playGamesAuthProviderHandler == null) {
            callback.error(CustomExceptions.PLAY_GAMES_PROVIDER_NOT_ENABLED);
            return;
        }
        playGamesAuthProviderHandler.signIn(options, createCompleteSignInCallback(options, callback));
    }

    public void signInWithTwitter(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.signIn(ProviderId.TWITTER, options, callback);
    }

    public void signInWithYahoo(@NonNull SignInWithOAuthOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        oAuthProviderHandler.signIn(ProviderId.YAHOO, options, callback);
    }

    public void signOut(@NonNull SignOutOptions options, @NonNull EmptyResultCallback callback) {
        getFirebaseAuthInstance(options.getAppName()).signOut();
        // The provider handlers only sign in to the default app.
        if (options.getAppName() == null) {
            if (googleAuthProviderHandler != null) {
                googleAuthProviderHandler.signOut();
            }
            if (facebookAuthProviderHandler != null) {
                facebookAuthProviderHandler.signOut();
            }
            if (playGamesAuthProviderHandler != null) {
                playGamesAuthProviderHandler.signOut();
            }
        }
        callback.success();
    }

    public void unlink(@NonNull UnlinkOptions options, @NonNull NonEmptyResultCallback<UnlinkResult> callback) {
        String providerId = options.getProviderId();

        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        user.unlink(providerId).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                AuthResult authResult = task.getResult();
                UnlinkResult result = new UnlinkResult(authResult.getUser());
                callback.success(result);
            } else {
                Exception exception = task.getException();
                callback.error(exception);
            }
        });
    }

    public void updateEmail(@NonNull UpdateEmailOptions options, @NonNull EmptyResultCallback callback) {
        String newEmail = options.getNewEmail();

        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        user.updateEmail(newEmail)
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void updatePassword(@NonNull UpdatePasswordOptions options, @NonNull EmptyResultCallback callback) {
        String newPassword = options.getNewPassword();

        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        user.updatePassword(newPassword)
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void updateProfile(@NonNull UpdateProfileOptions options, @NonNull EmptyResultCallback callback) {
        String displayName = options.getDisplayName();
        String photoUrl = options.getPhotoUrl();

        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        UserProfileChangeRequest.Builder profileUpdates = new UserProfileChangeRequest.Builder();

        if (displayName != null) {
            profileUpdates.setDisplayName(displayName);
        }
        if (photoUrl != null) {
            profileUpdates.setPhotoUri(Uri.parse(photoUrl));
        }

        user.updateProfile(profileUpdates.build())
            .addOnSuccessListener(unused -> callback.success())
            .addOnFailureListener(exception -> callback.error(exception));
    }

    public void useAppLanguage(@NonNull UseAppLanguageOptions options, @NonNull EmptyResultCallback callback) {
        getFirebaseAuthInstance(options.getAppName()).useAppLanguage();
        callback.success();
    }

    public void useEmulator(@NonNull UseEmulatorOptions options, @NonNull EmptyResultCallback callback) {
        String host = options.getHost();
        int port = options.getPort();

        getFirebaseAuthInstance(options.getAppName()).useEmulator(host, port);
        callback.success();
    }

    public void verifyBeforeUpdateEmail(@NonNull VerifyBeforeUpdateEmailOptions options, @NonNull EmptyResultCallback callback)
        throws Exception {
        String newEmail = options.getNewEmail();

        FirebaseUser user = getFirebaseAuthInstance(options.getAppName()).getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }

        ActionCodeSettings actionCodeSettings = FirebaseAuthenticationHelper.createActionCodeSettings(options.getActionCodeSettings());

        Task<Void> task;
        if (actionCodeSettings == null) {
            task = user.verifyBeforeUpdateEmail(newEmail);
        } else {
            task = user.verifyBeforeUpdateEmail(newEmail, actionCodeSettings);
        }
        task.addOnSuccessListener(unused -> callback.success()).addOnFailureListener(exception -> callback.error(exception));
    }

    @NonNull
    private NonEmptyResultCallback<SignInResult> createCompleteSignInCallback(
        @NonNull SignInOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        return new NonEmptyResultCallback<>() {
            @Override
            public void success(@NonNull SignInResult result) {
                completeSignIn(options, result, callback);
            }

            @Override
            public void error(@NonNull Exception exception) {
                callback.error(exception);
            }
        };
    }

    @NonNull
    private NonEmptyResultCallback<SignInResult> createLinkCallback(@NonNull NonEmptyResultCallback<SignInResult> callback) {
        return new NonEmptyResultCallback<>() {
            @Override
            public void success(@NonNull SignInResult result) {
                link(result, callback);
            }

            @Override
            public void error(@NonNull Exception exception) {
                callback.error(exception);
            }
        };
    }

    @NonNull
    private FirebaseAuth getFirebaseAuthInstance(@Nullable String appName) {
        if (appName != null) {
            return FirebaseAuth.getInstance(FirebaseApp.getInstance(appName));
        }
        return getFirebaseAuthInstance();
    }

    private void getIdToken(
        @NonNull FirebaseAuth auth,
        boolean forceRefresh,
        @NonNull final NonEmptyResultCallback<GetIdTokenResult> callback
    ) {
        FirebaseUser user = auth.getCurrentUser();
        if (user == null) {
            callback.error(CustomExceptions.NO_USER_SIGNED_IN);
            return;
        }
        Task<GetTokenResult> tokenResultTask = user.getIdToken(forceRefresh);
        tokenResultTask.addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                String token = task.getResult().getToken();
                GetIdTokenResult result = new GetIdTokenResult(token);
                callback.success(result);
            } else {
                Exception exception = task.getException();
                callback.error(exception);
            }
        });
    }

    private void handleAuthStateChange() {
        FirebaseUser user = getFirebaseAuthInstance().getCurrentUser();
        AuthStateChangeEvent event = new AuthStateChangeEvent(user);
        plugin.notifyAuthStateChangeListeners(event);
    }

    private void handleIdTokenChange() {
        NonEmptyResultCallback<GetIdTokenResult> callback = new NonEmptyResultCallback<>() {
            @Override
            public void success(@NonNull GetIdTokenResult result) {
                IdTokenChangeEvent event = new IdTokenChangeEvent(result.getToken());
                plugin.notifyIdTokenChangeListeners(event);
            }

            @Override
            public void error(@NonNull Exception exception) {
                Logger.error(TAG, exception.getMessage(), exception);
            }
        };
        getIdToken(getFirebaseAuthInstance(), false, callback);
    }

    private void initAuthProviderHandlers(FirebaseAuthenticationConfig config) {
        List<String> providerList = Arrays.asList(config.getProviders());
        if (providerList.contains(ProviderId.APPLE)) {
            appleAuthProviderHandler = new AppleAuthProviderHandler(this);
        }
        if (providerList.contains(ProviderId.FACEBOOK)) {
            facebookAuthProviderHandler = new FacebookAuthProviderHandler(this);
        }
        if (providerList.contains(ProviderId.GOOGLE)) {
            googleAuthProviderHandler = new GoogleAuthProviderHandler(this);
            // The bridge registers on the fragment when Capacitor runs in one.
            googleAuthorizationResultLauncher = getPlugin()
                .getBridge()
                .registerForActivityResult(new ActivityResultContracts.StartIntentSenderForResult(), result ->
                    googleAuthProviderHandler.handleAuthorizationActivityResult(result)
                );
            googleSignInResultLauncher = getPlugin()
                .getBridge()
                .registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result ->
                    googleAuthProviderHandler.handleSignInActivityResult(result)
                );
        }
        if (providerList.contains(ProviderId.PHONE)) {
            phoneAuthProviderHandler = new PhoneAuthProviderHandler(this, config);
        }
        if (providerList.contains(ProviderId.PLAY_GAMES)) {
            playGamesAuthProviderHandler = new PlayGamesAuthProviderHandler(this);
            playGamesSignInResultLauncher = getPlugin()
                .getBridge()
                .registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result ->
                    playGamesAuthProviderHandler.handleSignInActivityResult(result)
                );
        }
        oAuthProviderHandler = new OAuthProviderHandler(this);
    }
}
