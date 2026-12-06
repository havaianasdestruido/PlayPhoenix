package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zzd();
    private final long mTimeout;
    final int mVersionCode;
    private final float zzaUA;
    private long zzaUB;
    private final long zzaUp;
    private int zzaUq;
    private final String zzaUr;
    private final String zzaUs;
    private final String zzaUt;
    private final int zzaUu;
    private final List<String> zzaUv;
    private final String zzaUw;
    private final long zzaUx;
    private int zzaUy;
    private final String zzaUz;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WakeLockEvent(int i, long j, int i2, String str, int i3, List<String> list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5) {
        this.mVersionCode = i;
        this.zzaUp = j;
        this.zzaUq = i2;
        this.zzaUr = str;
        this.zzaUs = str3;
        this.zzaUt = str5;
        this.zzaUu = i3;
        this.zzaUB = -1L;
        this.zzaUv = list;
        this.zzaUw = str2;
        this.zzaUx = j2;
        this.zzaUy = i4;
        this.zzaUz = str4;
        this.zzaUA = f;
        this.mTimeout = j3;
    }

    public WakeLockEvent(long j, int i, String str, int i2, List<String> list, String str2, long j2, int i3, String str3, String str4, float f, long j3, String str5) {
        this(2, j, i, str, i2, list, str2, j2, i3, str3, str4, f, j3, str5);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long getDurationMillis() {
        return this.zzaUB;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public int getEventType() {
        return this.zzaUq;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long getTimeMillis() {
        return this.zzaUp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }

    public List<String> zzAA() {
        return this.zzaUv;
    }

    public String zzAB() {
        return this.zzaUw;
    }

    public long zzAC() {
        return this.zzaUx;
    }

    public int zzAD() {
        return this.zzaUy;
    }

    public String zzAE() {
        return this.zzaUz;
    }

    public float zzAF() {
        return this.zzaUA;
    }

    public long zzAG() {
        return this.mTimeout;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public String zzAv() {
        String valueOf = String.valueOf("\t");
        String valueOf2 = String.valueOf(zzAw());
        String valueOf3 = String.valueOf("\t");
        int zzAz = zzAz();
        String valueOf4 = String.valueOf("\t");
        String join = zzAA() == null ? "" : TextUtils.join(",", zzAA());
        String valueOf5 = String.valueOf("\t");
        int zzAD = zzAD();
        String valueOf6 = String.valueOf("\t");
        String zzAx = zzAx() == null ? "" : zzAx();
        String valueOf7 = String.valueOf("\t");
        String zzAE = zzAE() == null ? "" : zzAE();
        String valueOf8 = String.valueOf("\t");
        float zzAF = zzAF();
        String valueOf9 = String.valueOf("\t");
        String zzAy = zzAy() != null ? zzAy() : "";
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(join).length() + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length() + String.valueOf(zzAx).length() + String.valueOf(valueOf7).length() + String.valueOf(zzAE).length() + String.valueOf(valueOf8).length() + String.valueOf(valueOf9).length() + String.valueOf(zzAy).length());
        sb.append(valueOf);
        sb.append(valueOf2);
        sb.append(valueOf3);
        sb.append(zzAz);
        sb.append(valueOf4);
        sb.append(join);
        sb.append(valueOf5);
        sb.append(zzAD);
        sb.append(valueOf6);
        sb.append(zzAx);
        sb.append(valueOf7);
        sb.append(zzAE);
        sb.append(valueOf8);
        sb.append(zzAF);
        sb.append(valueOf9);
        sb.append(zzAy);
        return sb.toString();
    }

    public String zzAw() {
        return this.zzaUr;
    }

    public String zzAx() {
        return this.zzaUs;
    }

    public String zzAy() {
        return this.zzaUt;
    }

    public int zzAz() {
        return this.zzaUu;
    }
}
