package com.google.common.flogger;

import com.google.common.flogger.util.Checks;

/* loaded from: classes.dex */
final class SpecializedLogSiteKey implements LogSiteKey {
    private final LogSiteKey delegate;
    private final Object qualifier;

    private SpecializedLogSiteKey(LogSiteKey logSiteKey, Object obj) {
        this.delegate = (LogSiteKey) Checks.checkNotNull(logSiteKey, "log site key");
        this.qualifier = Checks.checkNotNull(obj, "log site qualifier");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static LogSiteKey of(LogSiteKey logSiteKey, Object obj) {
        return new SpecializedLogSiteKey(logSiteKey, obj);
    }

    public boolean equals(Object obj) {
        if (obj instanceof SpecializedLogSiteKey) {
            SpecializedLogSiteKey specializedLogSiteKey = (SpecializedLogSiteKey) obj;
            return this.delegate.equals(specializedLogSiteKey.delegate) && this.qualifier.equals(specializedLogSiteKey.qualifier);
        }
        return false;
    }

    public int hashCode() {
        return this.delegate.hashCode() ^ this.qualifier.hashCode();
    }

    public String toString() {
        String valueOf = String.valueOf(this.delegate);
        String valueOf2 = String.valueOf(this.qualifier);
        return new StringBuilder(String.valueOf(valueOf).length() + 50 + String.valueOf(valueOf2).length()).append("SpecializedLogSiteKey{ delegate='").append(valueOf).append("', qualifier='").append(valueOf2).append("' }").toString();
    }
}
