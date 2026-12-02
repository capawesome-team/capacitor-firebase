package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;

public class ConfirmVerificationCodeOptions {

    @NonNull
    private final String verificationCode;

    @NonNull
    private final String verificationId;

    public ConfirmVerificationCodeOptions(@NonNull PluginCall call) throws Exception {
        this.verificationId = ConfirmVerificationCodeOptions.getVerificationIdFromCall(call);
        this.verificationCode = ConfirmVerificationCodeOptions.getVerificationCodeFromCall(call);
    }

    @NonNull
    public String getVerificationCode() {
        return verificationCode;
    }

    @NonNull
    public String getVerificationId() {
        return verificationId;
    }

    @NonNull
    private static String getVerificationCodeFromCall(@NonNull PluginCall call) throws Exception {
        String verificationCode = call.getString("verificationCode");
        if (verificationCode == null) {
            throw CustomExceptions.VERIFICATION_CODE_MISSING;
        }
        return verificationCode;
    }

    @NonNull
    private static String getVerificationIdFromCall(@NonNull PluginCall call) throws Exception {
        String verificationId = call.getString("verificationId");
        if (verificationId == null) {
            throw CustomExceptions.VERIFICATION_ID_MISSING;
        }
        return verificationId;
    }
}
