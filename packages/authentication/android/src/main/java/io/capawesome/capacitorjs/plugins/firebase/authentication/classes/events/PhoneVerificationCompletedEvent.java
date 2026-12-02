package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.JSObject;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.results.SignInResult;

public class PhoneVerificationCompletedEvent extends SignInResult {

    @Nullable
    private final String verificationCode;

    public PhoneVerificationCompletedEvent(@NonNull SignInResult result, @Nullable String verificationCode) {
        super(result.getUser(), result.getCredential(), result.getAdditionalUserInfo());
        this.verificationCode = verificationCode;
    }

    @Override
    @NonNull
    public JSObject toJSObject() {
        JSObject result = super.toJSObject();
        result.put("verificationCode", verificationCode);
        return result;
    }
}
