package io.capawesome.capacitorjs.plugins.firebase.authentication.classes.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.firebase.authentication.FirebaseAuthenticationConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class SignInWithOAuthOptions extends SignInOptions {

    @NonNull
    private final Map<String, String> customParameters;

    @Nullable
    private final List<String> scopes;

    public SignInWithOAuthOptions(@NonNull PluginCall call, @NonNull FirebaseAuthenticationConfig config) throws Exception {
        super(call, config);
        this.customParameters = SignInWithOAuthOptions.getCustomParametersFromCall(call);
        this.scopes = SignInWithOAuthOptions.getScopesFromCall(call);
    }

    @NonNull
    public Map<String, String> getCustomParameters() {
        return customParameters;
    }

    @Nullable
    public List<String> getScopes() {
        return scopes;
    }

    @NonNull
    private static Map<String, String> getCustomParametersFromCall(@NonNull PluginCall call) throws Exception {
        Map<String, String> customParameters = new LinkedHashMap<>();
        JSArray items = call.getArray("customParameters");
        if (items == null) {
            return customParameters;
        }
        for (Object item : items.toList()) {
            if (!(item instanceof JSONObject)) {
                continue;
            }
            JSObject customParameter = JSObject.fromJSONObject((JSONObject) item);
            String key = customParameter.getString("key");
            String value = customParameter.getString("value");
            if (key == null || value == null) {
                continue;
            }
            customParameters.put(key, value);
        }
        return customParameters;
    }

    @Nullable
    private static List<String> getScopesFromCall(@NonNull PluginCall call) throws Exception {
        JSArray scopes = call.getArray("scopes");
        if (scopes == null) {
            return null;
        }
        return scopes.toList();
    }
}
