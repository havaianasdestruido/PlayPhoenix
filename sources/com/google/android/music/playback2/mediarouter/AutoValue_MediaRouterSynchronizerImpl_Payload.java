package com.google.android.music.playback2.mediarouter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.playback2.mediarouter.MediaRouterSynchronizerImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_MediaRouterSynchronizerImpl_Payload extends C$AutoValue_MediaRouterSynchronizerImpl_Payload {
    public static final Parcelable.Creator<AutoValue_MediaRouterSynchronizerImpl_Payload> CREATOR = new Parcelable.Creator<AutoValue_MediaRouterSynchronizerImpl_Payload>() { // from class: com.google.android.music.playback2.mediarouter.AutoValue_MediaRouterSynchronizerImpl_Payload.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_MediaRouterSynchronizerImpl_Payload createFromParcel(Parcel in) {
            return new AutoValue_MediaRouterSynchronizerImpl_Payload(in.readLong(), (MediaRouterSynchronizerImpl.IntentState) Enum.valueOf(MediaRouterSynchronizerImpl.IntentState.class, in.readString()), in.readInt() == 0 ? in.readString() : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoValue_MediaRouterSynchronizerImpl_Payload[] newArray(int size) {
            return new AutoValue_MediaRouterSynchronizerImpl_Payload[size];
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_MediaRouterSynchronizerImpl_Payload(long startedAtMillis, MediaRouterSynchronizerImpl.IntentState intentState, String routeId) {
        super(startedAtMillis, intentState, routeId);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(getStartedAtMillis());
        dest.writeString(getIntentState().name());
        if (getRouteId() == null) {
            dest.writeInt(1);
            return;
        }
        dest.writeInt(0);
        dest.writeString(getRouteId());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
