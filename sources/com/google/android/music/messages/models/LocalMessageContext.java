package com.google.android.music.messages.models;

import android.content.Context;
import com.google.android.music.messages.models.AutoValue_LocalMessageContext;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.preferences.MusicPreferences;

/* loaded from: classes2.dex */
public abstract class LocalMessageContext {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract LocalMessageContext build();

        public abstract Builder setContext(Context context);

        public abstract Builder setIsDownloadedOnlyMode(boolean isDownloadedOnlyMode);

        public abstract Builder setIsFreeNautilusTrialAvailable(boolean isFreeNautilusTrialAvailable);

        public abstract Builder setIsNautilusEnabled(boolean isNautilusEnabled);

        public abstract Builder setIsOnline(boolean isOnline);

        public abstract Builder setIsWoodstockUser(boolean isWoodstockUser);

        public abstract Builder setMessageSlot(MessageSlot messageSlot);
    }

    public abstract Context getContext();

    public abstract boolean getIsDownloadedOnlyMode();

    public abstract boolean getIsFreeNautilusTrialAvailable();

    public abstract boolean getIsNautilusEnabled();

    public abstract boolean getIsOnline();

    public abstract boolean getIsWoodstockUser();

    public abstract MessageSlot getMessageSlot();

    public static Builder newBuilder() {
        return new AutoValue_LocalMessageContext.Builder().setIsOnline(false).setIsDownloadedOnlyMode(false).setIsWoodstockUser(false).setIsNautilusEnabled(false).setIsFreeNautilusTrialAvailable(false);
    }

    public static LocalMessageContext create(Context context, MessageSlot messageSlot, MusicPreferences musicPreferences, NetworkConnectivityMonitor networkConnectivityMonitor) {
        return newBuilder().setContext(context).setIsOnline(networkConnectivityMonitor.isConnected()).setIsDownloadedOnlyMode(musicPreferences.isDownloadedOnlyMode()).setMessageSlot(messageSlot).setIsWoodstockUser(musicPreferences.isWoodstockEnabled()).setIsNautilusEnabled(musicPreferences.isNautilusEnabled()).setIsFreeNautilusTrialAvailable(musicPreferences.getNautilusStatus().isFreeTrialAvailable()).build();
    }
}
