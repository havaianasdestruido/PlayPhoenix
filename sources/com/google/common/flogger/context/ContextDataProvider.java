package com.google.common.flogger.context;

import com.google.common.flogger.backend.Metadata;
import java.util.logging.Level;

/* loaded from: classes.dex */
public abstract class ContextDataProvider {
    public Metadata getMetadata() {
        return Metadata.empty();
    }

    public Tags getTags() {
        return Tags.empty();
    }

    public boolean shouldForceLogging(String str, Level level, boolean z) {
        return false;
    }
}
