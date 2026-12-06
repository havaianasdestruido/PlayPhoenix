package com.google.android.music.messages.models;

import com.google.android.music.messages.models.AutoValue_LocalMessage;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public abstract class LocalMessage {

    /* loaded from: classes2.dex */
    public interface Action {
        void performAction();
    }

    public abstract Action action();

    public abstract Integer actionButtonLoggingId();

    public abstract String actionString();

    public abstract String contentString();

    public abstract Action dismissAction();

    public abstract String dismissString();

    public abstract String id();

    public abstract String loggingId();

    public abstract boolean shouldOverrideFrequencyCap();

    public abstract String titleString();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract Builder action(Action action);

        public abstract Builder actionButtonLoggingId(Integer actionButtonLoggingId);

        public abstract Builder actionString(String confirmButtonString);

        abstract LocalMessage autoBuild();

        public abstract Builder contentString(String contentString);

        public abstract Builder dismissAction(Action dismissAction);

        public abstract Builder dismissString(String ignoreButtonString);

        public abstract Builder id(String id);

        public abstract Builder loggingId(String loggingId);

        public abstract Builder titleString(String titleString);

        public LocalMessage build() {
            LocalMessage autoBuild = autoBuild();
            if (autoBuild.actionString() != null) {
                Preconditions.checkNotNull(autoBuild.action());
            }
            if (autoBuild.action() != null) {
                Preconditions.checkNotNull(autoBuild.actionString());
            }
            return autoBuild;
        }
    }

    public static Builder newBuilder() {
        return new AutoValue_LocalMessage.Builder().shouldOverrideFrequencyCap(false).dismissAction(null);
    }

    public int getEffectiveDismissLoggingId() {
        return 0;
    }

    public int getEffectiveActionLoggingId() {
        if (actionButtonLoggingId() != null) {
            return actionButtonLoggingId().intValue();
        }
        return 1;
    }
}
