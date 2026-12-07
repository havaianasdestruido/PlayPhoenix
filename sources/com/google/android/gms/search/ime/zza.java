package com.google.android.gms.search.ime;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.ime.GetCorpusHandlesRegisteredForIMECall;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<GetCorpusHandlesRegisteredForIMECall.Request> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GetCorpusHandlesRegisteredForIMECall.Request request, Parcel parcel, int i) {
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel));
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzqe */
    public GetCorpusHandlesRegisteredForIMECall.Request createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        while (parcel.dataPosition() < zzdA) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel));
        }
        if (parcel.dataPosition() == zzdA) {
            return new GetCorpusHandlesRegisteredForIMECall.Request();
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvl */
    public GetCorpusHandlesRegisteredForIMECall.Request[] newArray(int i) {
        return new GetCorpusHandlesRegisteredForIMECall.Request[i];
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
