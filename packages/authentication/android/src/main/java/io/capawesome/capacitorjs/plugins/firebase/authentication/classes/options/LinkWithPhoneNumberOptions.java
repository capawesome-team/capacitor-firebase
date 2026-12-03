package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationConfig;

public class LinkWithPhoneNumberOptions extends SignInWithPhoneNumberOptions {

    public LinkWithPhoneNumberOptions(@NonNull PluginCall call, @NonNull FirebaseAuthenticationConfig config) throws Exception {
        super(call, config);
    }
}
