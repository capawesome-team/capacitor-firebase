package io.capawesome.capacitorjs.plugins.firebase.performance.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.firebase.performance.classes.CustomExceptions;

public class IncrementMetricOptions {

    private final long incrementBy;

    @NonNull
    private final String metricName;

    @NonNull
    private final String traceName;

    public IncrementMetricOptions(@NonNull PluginCall call) throws Exception {
        // ALWAYS read the traceName before the metricName, so a missing traceName is reported first.
        this.traceName = IncrementMetricOptions.getTraceNameFromCall(call);
        this.metricName = IncrementMetricOptions.getMetricNameFromCall(call);
        this.incrementBy = IncrementMetricOptions.getIncrementByFromCall(call);
    }

    public long getIncrementBy() {
        return incrementBy;
    }

    @NonNull
    public String getMetricName() {
        return metricName;
    }

    @NonNull
    public String getTraceName() {
        return traceName;
    }

    private static long getIncrementByFromCall(@NonNull PluginCall call) {
        Object incrementBy = call.getData().opt("incrementBy");
        // ALWAYS accept only Integer and Long. A whole number outside the int range is a Long, and a fraction must add 1 as on iOS.
        if (incrementBy instanceof Integer || incrementBy instanceof Long) {
            return ((Number) incrementBy).longValue();
        }
        return 1;
    }

    @NonNull
    private static String getMetricNameFromCall(@NonNull PluginCall call) throws Exception {
        String metricName = call.getString("metricName");
        if (metricName == null) {
            throw CustomExceptions.METRIC_NAME_MISSING;
        }
        return metricName;
    }

    @NonNull
    private static String getTraceNameFromCall(@NonNull PluginCall call) throws Exception {
        String traceName = call.getString("traceName");
        if (traceName == null) {
            throw CustomExceptions.TRACE_NAME_MISSING;
        }
        return traceName;
    }
}
