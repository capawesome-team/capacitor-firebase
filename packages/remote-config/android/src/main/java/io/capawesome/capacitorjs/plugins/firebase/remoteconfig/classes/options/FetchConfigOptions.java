package io.capawesome.capacitorjs.plugins.firebase.remoteconfig.classes.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.PluginCall;

public class FetchConfigOptions {

    @Nullable
    private final Integer minimumFetchIntervalInSeconds;

    public FetchConfigOptions(@NonNull PluginCall call) {
        this.minimumFetchIntervalInSeconds = FetchConfigOptions.getMinimumFetchIntervalInSecondsFromCall(call);
    }

    @Nullable
    public Integer getMinimumFetchIntervalInSeconds() {
        return minimumFetchIntervalInSeconds;
    }

    @Nullable
    private static Integer getMinimumFetchIntervalInSecondsFromCall(@NonNull PluginCall call) {
        return call.getInt("minimumFetchIntervalInSeconds");
    }
}
