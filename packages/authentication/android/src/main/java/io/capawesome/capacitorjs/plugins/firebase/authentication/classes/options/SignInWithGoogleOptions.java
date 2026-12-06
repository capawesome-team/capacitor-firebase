package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationConfig;

public class SignInWithGoogleOptions extends SignInWithOAuthOptions {

    private final boolean useCredentialManager;

    public SignInWithGoogleOptions(@NonNull PluginCall call, @NonNull FirebaseAuthenticationConfig config) throws Exception {
        super(call, config);
        this.useCredentialManager = SignInWithGoogleOptions.getUseCredentialManagerFromCall(call);
    }

    public boolean getUseCredentialManager() {
        return useCredentialManager;
    }

    private static boolean getUseCredentialManagerFromCall(@NonNull PluginCall call) {
        return call.getBoolean("useCredentialManager", true);
    }
}
