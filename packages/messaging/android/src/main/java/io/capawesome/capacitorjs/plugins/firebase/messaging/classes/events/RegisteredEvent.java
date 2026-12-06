package io.capawesome.capacitorjs.plugins.firebase.messaging.classes.events;

import androidx.annotation.NonNull;
import com.getcapacitor.JSObject;
import io.capawesome.capacitorjs.plugins.firebase.messaging.interfaces.Result;

public class RegisteredEvent implements Result {

    @NonNull
    private final String installationId;

    public RegisteredEvent(@NonNull String installationId) {
        this.installationId = installationId;
    }

    @Override
    @NonNull
    public JSObject toJSObject() {
        JSObject result = new JSObject();
        result.put("installationId", installationId);
        return result;
    }
}
