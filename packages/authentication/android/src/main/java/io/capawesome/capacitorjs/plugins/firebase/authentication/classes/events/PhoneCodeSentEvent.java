package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.events;

import androidx.annotation.NonNull;
import com.getcapacitor.JSObject;
import io.capawesome.capacitorjs.plugins.firebase.authentication.interfaces.Result;

public class PhoneCodeSentEvent implements Result {

    @NonNull
    private final String verificationId;

    public PhoneCodeSentEvent(@NonNull String verificationId) {
        this.verificationId = verificationId;
    }

    @Override
    @NonNull
    public JSObject toJSObject() {
        JSObject result = new JSObject();
        result.put("verificationId", verificationId);
        return result;
    }
}
