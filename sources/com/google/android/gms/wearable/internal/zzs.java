package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.wearable.ChannelApi;

/* loaded from: classes.dex */
public final class zzs extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzs> CREATOR = new zzt();
    final int ds;
    final int dt;
    final zzu du;
    final int type;

    public zzs(zzu zzuVar, int i, int i2, int i3) {
        this.du = zzuVar;
        this.type = i;
        this.ds = i2;
        this.dt = i3;
    }

    private static String zzzI(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? Integer.toString(i) : "OUTPUT_CLOSED" : "INPUT_CLOSED" : "CHANNEL_CLOSED" : "CHANNEL_OPENED";
    }

    private static String zzzJ(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? Integer.toString(i) : "CLOSE_REASON_LOCAL_CLOSE" : "CLOSE_REASON_REMOTE_CLOSE" : "CLOSE_REASON_DISCONNECTED" : "CLOSE_REASON_NORMAL";
    }

    public String toString() {
        String valueOf = String.valueOf(this.du);
        String valueOf2 = String.valueOf(zzzI(this.type));
        String valueOf3 = String.valueOf(zzzJ(this.ds));
        int i = this.dt;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("ChannelEventParcelable[, channel=");
        sb.append(valueOf);
        sb.append(", type=");
        sb.append(valueOf2);
        sb.append(", closeReason=");
        sb.append(valueOf3);
        sb.append(", appErrorCode=");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzt.zza(this, parcel, i);
    }

    public void zza(ChannelApi.ChannelListener channelListener) {
        int i = this.type;
        if (i == 1) {
            channelListener.onChannelOpened(this.du);
        } else if (i == 2) {
            channelListener.onChannelClosed(this.du, this.ds, this.dt);
        } else if (i == 3) {
            channelListener.onInputClosed(this.du, this.ds, this.dt);
        } else if (i == 4) {
            channelListener.onOutputClosed(this.du, this.ds, this.dt);
        } else {
            StringBuilder sb = new StringBuilder(25);
            sb.append("Unknown type: ");
            sb.append(i);
            Log.w("ChannelEventParcelable", sb.toString());
        }
    }
}
