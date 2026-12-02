package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationConfig;
import io.capawesome.capacitorjs.plugins.firebase.authentication.classes.CustomExceptions;

public class SignInWithOpenIdConnectOptions extends SignInWithOAuthOptions {

    @NonNull
    private final String providerId;

    public SignInWithOpenIdConnectOptions(@NonNull PluginCall call, @NonNull FirebaseAuthenticationConfig config) throws Exception {
        super(call, config);
        this.providerId = SignInWithOpenIdConnectOptions.getProviderIdFromCall(call);
    }

    @NonNull
    public String getProviderId() {
        return providerId;
    }

    @NonNull
    private static String getProviderIdFromCall(@NonNull PluginCall call) throws Exception {
        String providerId = call.getString("providerId");
        if (providerId == null) {
            throw CustomExceptions.PROVIDER_ID_MISSING;
        }
        return providerId;
    }
}
