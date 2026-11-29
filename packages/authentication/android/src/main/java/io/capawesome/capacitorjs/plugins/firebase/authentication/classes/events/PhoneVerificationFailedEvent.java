package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events;

import androidx.annotation.NonNull;
import com.getcapacitor.JSObject;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationHelper;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.Result;

public class PhoneVerificationFailedEvent implements Result {

    @NonNull
    private final Exception exception;

    public PhoneVerificationFailedEvent(@NonNull Exception exception) {
        this.exception = exception;
    }

    @Override
    @NonNull
    public JSObject toJSObject() {
        JSObject result = new JSObject();
        result.put("message", exception.getMessage());
        result.put("code", FirebaseAuthenticationHelper.createErrorCode(exception));
        return result;
    }
}
