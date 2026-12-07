package io.capawesome.capacitorjs.plugins.firebase.firestore.classes.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.PluginCall;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import io.capawesome.capacitorjs.plugins.firebase.firestore.classes.CustomExceptions;

public class EnablePersistenceOptions {

    private static final long MINIMUM_CACHE_SIZE_BYTES = 1048576;

    @Nullable
    private final String appName;

    @Nullable
    private final Long cacheSizeBytes;

    public EnablePersistenceOptions(@NonNull PluginCall call) throws Exception {
        this.cacheSizeBytes = EnablePersistenceOptions.getCacheSizeBytesFromCall(call);
        this.appName = EnablePersistenceOptions.getAppNameFromCall(call);
    }

    @Nullable
    public String getAppName() {
        return appName;
    }

    @Nullable
    public Long getCacheSizeBytes() {
        return cacheSizeBytes;
    }

    @Nullable
    private static String getAppNameFromCall(@NonNull PluginCall call) {
        return call.getString("appName");
    }

    @Nullable
    private static Long getCacheSizeBytesFromCall(@NonNull PluginCall call) throws Exception {
        // NEVER use call.getLong here. It drops a whole number in the int range, which arrives as an Integer.
        Object value = call.getData().opt("cacheSizeBytes");
        if (!(value instanceof Integer || value instanceof Long)) {
            return null;
        }
        long cacheSizeBytes = ((Number) value).longValue();
        if (cacheSizeBytes != FirebaseFirestoreSettings.CACHE_SIZE_UNLIMITED && cacheSizeBytes < MINIMUM_CACHE_SIZE_BYTES) {
            throw CustomExceptions.CACHE_SIZE_BYTES_INVALID;
        }
        return cacheSizeBytes;
    }
}
