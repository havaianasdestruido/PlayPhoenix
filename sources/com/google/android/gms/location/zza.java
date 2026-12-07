package com.google.android.gms.location;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;

/* loaded from: classes.dex */
public class zza extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zza> CREATOR = new zzb();
    private String mTag;
    private String zzakE;
    private long zzbCN;
    private boolean zzbCO;
    private WorkSource zzbCP;
    private int[] zzbCQ;
    private boolean zzbCR;
    private final long zzbCS;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zza(long j, boolean z, WorkSource workSource, String str, int[] iArr, boolean z2, String str2, long j2) {
        this.zzbCN = j;
        this.zzbCO = z;
        this.zzbCP = workSource;
        this.mTag = str;
        this.zzbCQ = iArr;
        this.zzbCR = z2;
        this.zzakE = str2;
        this.zzbCS = j2;
    }

    public String getAccountName() {
        return this.zzakE;
    }

    public long getIntervalMillis() {
        return this.zzbCN;
    }

    public String getTag() {
        return this.mTag;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }

    public boolean zzKb() {
        return this.zzbCO;
    }

    public WorkSource zzKc() {
        return this.zzbCP;
    }

    public int[] zzKd() {
        return this.zzbCQ;
    }

    public boolean zzKe() {
        return this.zzbCR;
    }

    public long zzKf() {
        return this.zzbCS;
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzc extends ExtendableMessageNano<zzc> {
        public zzc clear() {
            return this;
        }

        @Override
        public zzc mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class C0019zza extends ExtendableMessageNano<C0019zza> {
        public C0019zza clear() {
            return this;
        }

        @Override
        public C0019zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
