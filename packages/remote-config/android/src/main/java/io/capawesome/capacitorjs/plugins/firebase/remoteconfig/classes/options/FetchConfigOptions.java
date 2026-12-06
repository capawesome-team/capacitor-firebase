package io.capawesome.capacitorjs.plugins.firebase.remoteconfig.classes.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.PluginCall;

public class FetchConfigOptions {

    @Nullable
    private final Long minimumFetchIntervalInSeconds;

    public FetchConfigOptions(@NonNull PluginCall call) {
        this.minimumFetchIntervalInSeconds = FetchConfigOptions.getMinimumFetchIntervalInSecondsFromCall(call);
    }

    @Nullable
    public Long getMinimumFetchIntervalInSeconds() {
        return minimumFetchIntervalInSeconds;
    }

    @Nullable
    private static Long getMinimumFetchIntervalInSecondsFromCall(@NonNull PluginCall call) {
        Integer minimumFetchIntervalInSeconds = call.getInt("minimumFetchIntervalInSeconds");
        if (minimumFetchIntervalInSeconds == null) {
            return null;
        }
        return minimumFetchIntervalInSeconds.longValue();
    }
}
