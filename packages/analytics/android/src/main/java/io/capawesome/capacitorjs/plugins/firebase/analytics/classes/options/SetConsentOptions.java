package io.capawesome.capacitorjs.plugins.firebase.analytics.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import com.google.firebase.analytics.FirebaseAnalytics.ConsentStatus;
import com.google.firebase.analytics.FirebaseAnalytics.ConsentType;
import io.capawesome.capacitorjs.plugins.firebase.analytics.FirebaseAnalyticsHelper;
import io.capawesome.capacitorjs.plugins.firebase.analytics.classes.CustomExceptions;
import java.util.HashMap;
import java.util.Map;

public class SetConsentOptions {

    @NonNull
    private final Map<ConsentType, ConsentStatus> consentSettings;

    public SetConsentOptions(@NonNull PluginCall call) throws Exception {
        this.consentSettings = SetConsentOptions.getConsentSettingsFromCall(call);
    }

    @NonNull
    public Map<ConsentType, ConsentStatus> getConsentSettings() {
        return consentSettings;
    }

    @NonNull
    private static Map<ConsentType, ConsentStatus> getConsentSettingsFromCall(@NonNull PluginCall call) throws Exception {
        Map<String, ConsentType> consentTypesByOptionName = new HashMap<>();
        consentTypesByOptionName.put("adPersonalization", ConsentType.AD_PERSONALIZATION);
        consentTypesByOptionName.put("adStorage", ConsentType.AD_STORAGE);
        consentTypesByOptionName.put("adUserData", ConsentType.AD_USER_DATA);
        consentTypesByOptionName.put("analyticsStorage", ConsentType.ANALYTICS_STORAGE);
        // The Android SDK has no such consent types. They are checked, but not passed on.
        consentTypesByOptionName.put("functionalityStorage", null);
        consentTypesByOptionName.put("personalizationStorage", null);
        consentTypesByOptionName.put("securityStorage", null);
        if (consentTypesByOptionName.keySet().stream().noneMatch(call.getData()::has)) {
            throw CustomExceptions.CONSENT_TYPE_MISSING;
        }
        Map<ConsentType, ConsentStatus> consentSettings = new HashMap<>();
        for (Map.Entry<String, ConsentType> entry : consentTypesByOptionName.entrySet()) {
            String key = entry.getKey();
            if (!call.getData().has(key)) {
                continue;
            }
            ConsentStatus consentStatus = FirebaseAnalyticsHelper.mapStringToConsentStatus(call.getString(key));
            if (consentStatus == null) {
                throw CustomExceptions.CONSENT_STATUS_INVALID;
            }
            ConsentType consentType = entry.getValue();
            if (consentType != null) {
                consentSettings.put(consentType, consentStatus);
            }
        }
        return consentSettings;
    }
}
