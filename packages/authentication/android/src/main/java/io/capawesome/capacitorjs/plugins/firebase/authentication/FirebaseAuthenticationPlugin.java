package io.capawesome.capacitorjs.plugins.firebase.authentication;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Logger;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.AuthStateChangeEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.IdTokenChangeEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.PhoneCodeSentEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.PhoneVerificationCompletedEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.PhoneVerificationFailedEvent;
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
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithCustomTokenOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithEmailAndPasswordOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithEmailLinkOptions;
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
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.EmptyResultCallback;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.Result;

@CapacitorPlugin(name = "FirebaseAuthentication")
public class FirebaseAuthenticationPlugin extends Plugin {

    public static final String ERROR_CODE_PREFIX = "auth";
    public static final String EVENT_AUTH_STATE_CHANGE = "authStateChange";
    public static final String EVENT_ID_TOKEN_CHANGE = "idTokenChange";
    public static final String EVENT_PHONE_CODE_SENT = "phoneCodeSent";
    public static final String EVENT_PHONE_VERIFICATION_COMPLETED = "phoneVerificationCompleted";
    public static final String EVENT_PHONE_VERIFICATION_FAILED = "phoneVerificationFailed";
    public static final String TAG = "FirebaseAuthentication";

    private FirebaseAuthenticationConfig config;
    private FirebaseAuthentication implementation;

    @PluginMethod
    public void applyActionCode(PluginCall call) {
        try {
            ApplyActionCodeOptions options = new ApplyActionCodeOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.applyActionCode(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void checkAppTrackingTransparencyPermission(PluginCall call) {
        rejectCallAsUnimplemented(call);
    }

    @PluginMethod
    public void confirmPasswordReset(PluginCall call) {
        try {
            ConfirmPasswordResetOptions options = new ConfirmPasswordResetOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.confirmPasswordReset(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void confirmVerificationCode(PluginCall call) {
        try {
            ConfirmVerificationCodeOptions options = new ConfirmVerificationCodeOptions(call);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.confirmVerificationCode(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void createUserWithEmailAndPassword(PluginCall call) {
        try {
            CreateUserWithEmailAndPasswordOptions options = new CreateUserWithEmailAndPasswordOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.createUserWithEmailAndPassword(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void deleteUser(PluginCall call) {
        try {
            DeleteUserOptions options = new DeleteUserOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.deleteUser(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void fetchSignInMethodsForEmail(PluginCall call) {
        try {
            FetchSignInMethodsForEmailOptions options = new FetchSignInMethodsForEmailOptions(call);
            NonEmptyResultCallback<FetchSignInMethodsForEmailResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull FetchSignInMethodsForEmailResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.fetchSignInMethodsForEmail(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getCurrentUser(PluginCall call) {
        try {
            GetCurrentUserOptions options = new GetCurrentUserOptions(call);
            NonEmptyResultCallback<GetCurrentUserResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull GetCurrentUserResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getCurrentUser(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getIdToken(PluginCall call) {
        try {
            GetIdTokenOptions options = new GetIdTokenOptions(call);
            NonEmptyResultCallback<GetIdTokenResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull GetIdTokenResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getIdToken(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getIdTokenResult(PluginCall call) {
        try {
            GetIdTokenResultOptions options = new GetIdTokenResultOptions(call);
            NonEmptyResultCallback<GetIdTokenResultResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull GetIdTokenResultResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getIdTokenResult(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getPendingAuthResult(PluginCall call) {
        try {
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getPendingAuthResult(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getRedirectResult(PluginCall call) {
        rejectCallAsUnimplemented(call);
    }

    @PluginMethod
    public void getTenantId(PluginCall call) {
        try {
            GetTenantIdOptions options = new GetTenantIdOptions(call);
            NonEmptyResultCallback<GetTenantIdResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull GetTenantIdResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getTenantId(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void isSignInWithEmailLink(PluginCall call) {
        try {
            IsSignInWithEmailLinkOptions options = new IsSignInWithEmailLinkOptions(call);
            NonEmptyResultCallback<IsSignInWithEmailLinkResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull IsSignInWithEmailLinkResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.isSignInWithEmailLink(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithApple(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithApple(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithEmailAndPassword(PluginCall call) {
        try {
            LinkWithEmailAndPasswordOptions options = new LinkWithEmailAndPasswordOptions(call);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithEmailAndPassword(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithEmailLink(PluginCall call) {
        try {
            LinkWithEmailLinkOptions options = new LinkWithEmailLinkOptions(call);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithEmailLink(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithFacebook(PluginCall call) {
        try {
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithFacebook(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithGithub(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithGithub(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithGoogle(PluginCall call) {
        try {
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithGoogle(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithMicrosoft(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithMicrosoft(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithOpenIdConnect(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOpenIdConnectOptions options = new SignInWithOpenIdConnectOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithOpenIdConnect(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithPhoneNumber(PluginCall call) {
        try {
            LinkWithPhoneNumberOptions options = new LinkWithPhoneNumberOptions(call, config);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithPhoneNumber(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithPlayGames(PluginCall call) {
        try {
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithPlayGames(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithTwitter(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithTwitter(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void linkWithYahoo(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.linkWithYahoo(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    public void load() {
        config = getFirebaseAuthenticationConfig();
        implementation = new FirebaseAuthentication(this, config);
    }

    public void notifyAuthStateChangeListeners(@NonNull AuthStateChangeEvent event) {
        notifyListeners(EVENT_AUTH_STATE_CHANGE, event.toJSObject(), true);
    }

    public void notifyIdTokenChangeListeners(@NonNull IdTokenChangeEvent event) {
        notifyListeners(EVENT_ID_TOKEN_CHANGE, event.toJSObject(), true);
    }

    public void notifyPhoneCodeSentListeners(@NonNull PhoneCodeSentEvent event) {
        notifyListeners(EVENT_PHONE_CODE_SENT, event.toJSObject(), true);
    }

    public void notifyPhoneVerificationCompletedListeners(@NonNull PhoneVerificationCompletedEvent event) {
        notifyListeners(EVENT_PHONE_VERIFICATION_COMPLETED, event.toJSObject(), true);
    }

    public void notifyPhoneVerificationFailedListeners(@NonNull PhoneVerificationFailedEvent event) {
        notifyListeners(EVENT_PHONE_VERIFICATION_FAILED, event.toJSObject(), true);
    }

    @PluginMethod
    public void reload(PluginCall call) {
        try {
            ReloadOptions options = new ReloadOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.reload(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void requestAppTrackingTransparencyPermission(PluginCall call) {
        rejectCallAsUnimplemented(call);
    }

    @PluginMethod
    public void revokeAccessToken(PluginCall call) {
        try {
            RevokeAccessTokenOptions options = new RevokeAccessTokenOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.revokeAccessToken(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void sendEmailVerification(PluginCall call) {
        try {
            SendEmailVerificationOptions options = new SendEmailVerificationOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.sendEmailVerification(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void sendPasswordResetEmail(PluginCall call) {
        try {
            SendPasswordResetEmailOptions options = new SendPasswordResetEmailOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.sendPasswordResetEmail(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void sendSignInLinkToEmail(PluginCall call) {
        try {
            SendSignInLinkToEmailOptions options = new SendSignInLinkToEmailOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.sendSignInLinkToEmail(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void setLanguageCode(PluginCall call) {
        try {
            SetLanguageCodeOptions options = new SetLanguageCodeOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.setLanguageCode(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void setPersistence(PluginCall call) {
        rejectCallAsUnimplemented(call);
    }

    @PluginMethod
    public void setTenantId(PluginCall call) {
        try {
            SetTenantIdOptions options = new SetTenantIdOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.setTenantId(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInAnonymously(PluginCall call) {
        try {
            SignInAnonymouslyOptions options = new SignInAnonymouslyOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInAnonymously(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithApple(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithApple(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithCustomToken(PluginCall call) {
        try {
            SignInWithCustomTokenOptions options = new SignInWithCustomTokenOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithCustomToken(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithEmailAndPassword(PluginCall call) {
        try {
            SignInWithEmailAndPasswordOptions options = new SignInWithEmailAndPasswordOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithEmailAndPassword(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithEmailLink(PluginCall call) {
        try {
            SignInWithEmailLinkOptions options = new SignInWithEmailLinkOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithEmailLink(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithFacebook(PluginCall call) {
        try {
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithFacebook(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithGameCenter(PluginCall call) {
        rejectCallAsUnimplemented(call);
    }

    @PluginMethod
    public void signInWithGithub(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithGithub(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithGoogle(PluginCall call) {
        try {
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithGoogle(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithMicrosoft(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithMicrosoft(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithOpenIdConnect(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOpenIdConnectOptions options = new SignInWithOpenIdConnectOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithOpenIdConnect(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithPhoneNumber(PluginCall call) {
        try {
            SignInWithPhoneNumberOptions options = new SignInWithPhoneNumberOptions(call, config);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithPhoneNumber(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithPlayGames(PluginCall call) {
        try {
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithPlayGames(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithTwitter(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithTwitter(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signInWithYahoo(PluginCall call) {
        try {
            if (!implementation.isBrowserAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }
            SignInWithOAuthOptions options = new SignInWithOAuthOptions(call, config);
            NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull SignInResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signInWithYahoo(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void signOut(PluginCall call) {
        try {
            SignOutOptions options = new SignOutOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.signOut(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void unlink(PluginCall call) {
        try {
            UnlinkOptions options = new UnlinkOptions(call);
            NonEmptyResultCallback<UnlinkResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull UnlinkResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.unlink(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void updateEmail(PluginCall call) {
        try {
            UpdateEmailOptions options = new UpdateEmailOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.updateEmail(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void updatePassword(PluginCall call) {
        try {
            UpdatePasswordOptions options = new UpdatePasswordOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.updatePassword(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void updateProfile(PluginCall call) {
        try {
            UpdateProfileOptions options = new UpdateProfileOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.updateProfile(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void useAppLanguage(PluginCall call) {
        try {
            UseAppLanguageOptions options = new UseAppLanguageOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.useAppLanguage(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void useEmulator(PluginCall call) {
        try {
            UseEmulatorOptions options = new UseEmulatorOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.useEmulator(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void verifyBeforeUpdateEmail(PluginCall call) {
        try {
            VerifyBeforeUpdateEmailOptions options = new VerifyBeforeUpdateEmailOptions(call);
            EmptyResultCallback callback = new EmptyResultCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.verifyBeforeUpdateEmail(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @Override
    protected void handleOnDestroy() {
        if (implementation != null) {
            implementation.destroy();
        }
        super.handleOnDestroy();
    }

    private FirebaseAuthenticationConfig getFirebaseAuthenticationConfig() {
        FirebaseAuthenticationConfig config = new FirebaseAuthenticationConfig();

        boolean skipNativeAuth = getConfig().getBoolean("skipNativeAuth", config.getSkipNativeAuth());
        config.setSkipNativeAuth(skipNativeAuth);
        String[] providers = getConfig().getArray("providers", config.getProviders());
        config.setProviders(providers);
        String authDomain = getConfig().getString("authDomain", config.getAuthDomain());
        config.setAuthDomain(authDomain);

        return config;
    }

    private void rejectCall(@NonNull PluginCall call, @NonNull Exception exception) {
        Exception convertedException = FirebaseAuthenticationHelper.convertCanceledException(exception);
        String message = convertedException.getMessage();
        Logger.error(TAG, message, convertedException);
        String code = FirebaseAuthenticationHelper.createErrorCode(convertedException);
        if (code == null) {
            call.reject(message);
        } else {
            call.reject(message, code);
        }
    }

    private void rejectCallAsUnavailable(@NonNull PluginCall call) {
        call.unavailable("This method is not available on this device.");
    }

    private void rejectCallAsUnimplemented(@NonNull PluginCall call) {
        call.unimplemented("This method is not implemented on this platform.");
    }

    private void resolveCall(@NonNull PluginCall call) {
        call.resolve();
    }

    private void resolveCall(@NonNull PluginCall call, @Nullable Result result) {
        if (result == null) {
            call.resolve();
        } else {
            call.resolve(result.toJSObject());
        }
    }
}
