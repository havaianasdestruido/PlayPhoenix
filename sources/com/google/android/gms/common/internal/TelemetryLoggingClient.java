package com.google.android.gms.common.internal;

import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public interface TelemetryLoggingClient {
    Task<Void> log(TelemetryData telemetryData);
}
