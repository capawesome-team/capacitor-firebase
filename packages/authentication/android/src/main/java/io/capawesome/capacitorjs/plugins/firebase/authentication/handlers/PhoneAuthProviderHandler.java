package io.capawesome.capacitorjs.plugins.firebase.authentication.handlers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Logger;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthentication;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationConfig;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationHelper;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationPlugin;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.PhoneCodeSentEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.PhoneVerificationCompletedEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events.PhoneVerificationFailedEvent;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.ConfirmVerificationCodeOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.LinkWithPhoneNumberOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options.SignInWithPhoneNumberOptions;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.NonEmptyResultCallback;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class PhoneAuthProviderHandler {

    @NonNull
    private final FirebaseAuthenticationConfig config;

    @Nullable
    private PhoneAuthProvider.ForceResendingToken forceResendingToken;

    /** The options of the call that started each verification. The SDK callback writes it on the main thread and a plugin call reads it on another thread. */
    @NonNull
    private final Map<String, SignInWithPhoneNumberOptions> phoneNumberOptionsByVerificationId = new ConcurrentHashMap<>();

    @NonNull
    private final FirebaseAuthentication pluginImplementation;

    public PhoneAuthProviderHandler(@NonNull FirebaseAuthentication pluginImplementation, @NonNull FirebaseAuthenticationConfig config) {
        this.pluginImplementation = pluginImplementation;
        this.config = config;
    }

    public void confirmVerificationCode(
        @NonNull ConfirmVerificationCodeOptions options,
        @NonNull NonEmptyResultCallback<SignInResult> callback
    ) {
        PhoneAuthCredential credential = PhoneAuthProvider.getCredential(options.getVerificationId(), options.getVerificationCode());
        SignInWithPhoneNumberOptions phoneNumberOptions = phoneNumberOptionsByVerificationId.get(options.getVerificationId());
        if (phoneNumberOptions instanceof LinkWithPhoneNumberOptions) {
            pluginImplementation.link(new SignInResult(credential), callback);
        } else {
            // An unknown verification, for example after an app restart, signs in with the `skipNativeAuth` configuration option.
            SignInOptions signInOptions = phoneNumberOptions == null ? new SignInOptions(config.getSkipNativeAuth()) : phoneNumberOptions;
            pluginImplementation.completeSignIn(signInOptions, new SignInResult(credential), callback);
        }
    }

    public void link(@NonNull LinkWithPhoneNumberOptions options) throws Exception {
        verifyPhoneNumber(options, true);
    }

    public void signIn(@NonNull SignInWithPhoneNumberOptions options) throws Exception {
        verifyPhoneNumber(options, false);
    }

    private PhoneAuthProvider.OnVerificationStateChangedCallbacks createCallbacks(
        @NonNull SignInWithPhoneNumberOptions options,
        boolean isLink
    ) {
        return new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
            @Override
            public void onVerificationCompleted(PhoneAuthCredential credential) {
                NonEmptyResultCallback<SignInResult> callback = new NonEmptyResultCallback<>() {
                    @Override
                    public void success(@NonNull SignInResult result) {
                        PhoneVerificationCompletedEvent event = new PhoneVerificationCompletedEvent(result, credential.getSmsCode());
                        pluginImplementation.getPlugin().notifyPhoneVerificationCompletedListeners(event);
                    }

                    @Override
                    public void error(@NonNull Exception exception) {
                        notifyPhoneVerificationFailedListeners(exception);
                    }
                };
                if (isLink) {
                    pluginImplementation.link(new SignInResult(credential), callback);
                } else {
                    pluginImplementation.completeSignIn(options, new SignInResult(credential), callback);
                }
            }

            @Override
            public void onVerificationFailed(FirebaseException exception) {
                notifyPhoneVerificationFailedListeners(exception);
            }

            @Override
            public void onCodeSent(@NonNull String verificationId, @NonNull PhoneAuthProvider.ForceResendingToken token) {
                forceResendingToken = token;
                phoneNumberOptionsByVerificationId.put(verificationId, options);
                PhoneCodeSentEvent event = new PhoneCodeSentEvent(verificationId);
                pluginImplementation.getPlugin().notifyPhoneCodeSentListeners(event);
            }
        };
    }

    private void notifyPhoneVerificationFailedListeners(@NonNull Exception exception) {
        Exception convertedException = FirebaseAuthenticationHelper.convertCanceledException(exception);
        Logger.error(FirebaseAuthenticationPlugin.TAG, convertedException.getMessage(), convertedException);
        PhoneVerificationFailedEvent event = new PhoneVerificationFailedEvent(convertedException);
        pluginImplementation.getPlugin().notifyPhoneVerificationFailedListeners(event);
    }

    private void verifyPhoneNumber(@NonNull SignInWithPhoneNumberOptions options, boolean isLink) throws Exception {
        PhoneAuthOptions.Builder builder = PhoneAuthOptions.newBuilder(pluginImplementation.getFirebaseAuthInstance())
            .setPhoneNumber(options.getPhoneNumber())
            .setTimeout(options.getTimeout(), TimeUnit.SECONDS)
            .setActivity(pluginImplementation.getPlugin().getActivity())
            .setCallbacks(createCallbacks(options, isLink));
        if (options.getResendCode()) {
            if (forceResendingToken == null) {
                throw CustomExceptions.PHONE_RESEND_TOKEN_MISSING;
            }
            builder.setForceResendingToken(forceResendingToken);
        }
        PhoneAuthOptions phoneAuthOptions = builder.build();
        PhoneAuthProvider.verifyPhoneNumber(phoneAuthOptions);
    }
}
