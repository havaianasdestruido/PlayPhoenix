package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class ConnectionConfiguration extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<ConnectionConfiguration> CREATOR = new zzb();
    private final boolean cq;
    private String cr;
    private boolean cs;
    private String ct;
    private final String mName;
    private final int zzaZc;
    private boolean zzafq;
    private final int zzahZ;
    private final String zzbjh;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnectionConfiguration(String str, String str2, int i, int i2, boolean z, boolean z2, String str3, boolean z3, String str4) {
        this.mName = str;
        this.zzbjh = str2;
        this.zzahZ = i;
        this.zzaZc = i2;
        this.cq = z;
        this.zzafq = z2;
        this.cr = str3;
        this.cs = z3;
        this.ct = str4;
    }

    public boolean equals(Object obj) {
        if (obj instanceof ConnectionConfiguration) {
            ConnectionConfiguration connectionConfiguration = (ConnectionConfiguration) obj;
            return zzaa.equal(this.mName, connectionConfiguration.mName) && zzaa.equal(this.zzbjh, connectionConfiguration.zzbjh) && zzaa.equal(Integer.valueOf(this.zzahZ), Integer.valueOf(connectionConfiguration.zzahZ)) && zzaa.equal(Integer.valueOf(this.zzaZc), Integer.valueOf(connectionConfiguration.zzaZc)) && zzaa.equal(Boolean.valueOf(this.cq), Boolean.valueOf(connectionConfiguration.cq)) && zzaa.equal(Boolean.valueOf(this.cs), Boolean.valueOf(connectionConfiguration.cs));
        }
        return false;
    }

    public String getAddress() {
        return this.zzbjh;
    }

    public boolean getBtlePriority() {
        return this.cs;
    }

    public String getName() {
        return this.mName;
    }

    public String getNodeId() {
        return this.ct;
    }

    public String getPeerNodeId() {
        return this.cr;
    }

    public int getRole() {
        return this.zzaZc;
    }

    public int getType() {
        return this.zzahZ;
    }

    public int hashCode() {
        return zzaa.hashCode(this.mName, this.zzbjh, Integer.valueOf(this.zzahZ), Integer.valueOf(this.zzaZc), Boolean.valueOf(this.cq), Boolean.valueOf(this.cs));
    }

    public boolean isConnected() {
        return this.zzafq;
    }

    public boolean isEnabled() {
        return this.cq;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ConnectionConfiguration[ ");
        String valueOf = String.valueOf(this.mName);
        sb.append(valueOf.length() != 0 ? "mName=".concat(valueOf) : new String("mName="));
        String valueOf2 = String.valueOf(this.zzbjh);
        sb.append(valueOf2.length() != 0 ? ", mAddress=".concat(valueOf2) : new String(", mAddress="));
        int i = this.zzahZ;
        StringBuilder sb2 = new StringBuilder(19);
        sb2.append(", mType=");
        sb2.append(i);
        sb.append(sb2.toString());
        int i2 = this.zzaZc;
        StringBuilder sb3 = new StringBuilder(19);
        sb3.append(", mRole=");
        sb3.append(i2);
        sb.append(sb3.toString());
        boolean z = this.cq;
        StringBuilder sb4 = new StringBuilder(16);
        sb4.append(", mEnabled=");
        sb4.append(z);
        sb.append(sb4.toString());
        boolean z2 = this.zzafq;
        StringBuilder sb5 = new StringBuilder(20);
        sb5.append(", mIsConnected=");
        sb5.append(z2);
        sb.append(sb5.toString());
        String valueOf3 = String.valueOf(this.cr);
        sb.append(valueOf3.length() != 0 ? ", mPeerNodeId=".concat(valueOf3) : new String(", mPeerNodeId="));
        boolean z3 = this.cs;
        StringBuilder sb6 = new StringBuilder(21);
        sb6.append(", mBtlePriority=");
        sb6.append(z3);
        sb.append(sb6.toString());
        String valueOf4 = String.valueOf(this.ct);
        sb.append(valueOf4.length() != 0 ? ", mNodeId=".concat(valueOf4) : new String(", mNodeId="));
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
