package com.google.android.wearable.datatransfer.internal;

/* loaded from: classes2.dex */
public interface BatteryPolicy {
    Decision apply();

    /* loaded from: classes2.dex */
    public static final class Decision {
        final Long pollDelayMillis;
        final boolean shouldSync;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Decision(boolean shouldSync, Long pollDelayMillis) {
            this.shouldSync = shouldSync;
            this.pollDelayMillis = pollDelayMillis;
        }
    }
}
