package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationConfig;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;

public class SignInWithPhoneNumberOptions extends SignInOptions {

    @NonNull
    private final String phoneNumber;

    private final boolean resendCode;

    private final long timeout;

    public SignInWithPhoneNumberOptions(@NonNull PluginCall call, @NonNull FirebaseAuthenticationConfig config) throws Exception {
        super(call, config);
        this.phoneNumber = SignInWithPhoneNumberOptions.getPhoneNumberFromCall(call);
        this.resendCode = SignInWithPhoneNumberOptions.getResendCodeFromCall(call);
        this.timeout = SignInWithPhoneNumberOptions.getTimeoutFromCall(call);
    }

    @NonNull
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public boolean getResendCode() {
        return resendCode;
    }

    public long getTimeout() {
        return timeout;
    }

    @NonNull
    private static String getPhoneNumberFromCall(@NonNull PluginCall call) throws Exception {
        String phoneNumber = call.getString("phoneNumber");
        if (phoneNumber == null) {
            throw CustomExceptions.PHONE_NUMBER_MISSING;
        }
        return phoneNumber;
    }

    private static boolean getResendCodeFromCall(@NonNull PluginCall call) {
        return call.getBoolean("resendCode", false);
    }

    private static long getTimeoutFromCall(@NonNull PluginCall call) {
        return call.getInt("timeout", 60).longValue();
    }
}
