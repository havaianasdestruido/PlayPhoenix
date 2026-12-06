package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class LatencyTracker extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<LatencyTracker> CREATOR = new zzh();
    final String mName;
    final int mVersion;
    public final LatencyTracker parent;
    final long zzapi;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LatencyTracker(int i, String str, long j, LatencyTracker latencyTracker) {
        this.mVersion = i;
        this.mName = str;
        this.zzapi = j;
        this.parent = latencyTracker;
        log(str, "constructed");
    }

    public void log(String str, String str2) {
        if (Log.isLoggable("GLSLogging", 2)) {
            String zzF = zzF(SystemClock.elapsedRealtime());
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4 + String.valueOf(zzF).length() + String.valueOf(str2).length());
            sb.append(str);
            sb.append(" ");
            sb.append(zzF);
            sb.append(" > ");
            sb.append(str2);
            Log.println(2, "GLSLogging", sb.toString());
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        log(this.mName, "writing to parcel");
        zzh.zza(this, parcel, i);
    }

    String zzF(long j) {
        LinkedList linkedList = new LinkedList();
        for (LatencyTracker latencyTracker = this; latencyTracker != null; latencyTracker = latencyTracker.parent) {
            long j2 = j - latencyTracker.zzapi;
            long seconds = TimeUnit.MILLISECONDS.toSeconds(j2);
            linkedList.addFirst(String.format(Locale.getDefault(), "[%s, %,d.%03ds]", latencyTracker.mName, Long.valueOf(seconds), Long.valueOf(j2 - TimeUnit.SECONDS.toMillis(seconds))));
        }
        return TextUtils.join(" > ", linkedList);
    }
}
