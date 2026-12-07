package com.google.android.gms.search.queries;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appdatasearch.PhraseAffinityCorpusSpec;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.queries.GetPhraseAffinityCall;

/* loaded from: classes.dex */
public class zzf implements Parcelable.Creator<GetPhraseAffinityCall.zzb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GetPhraseAffinityCall.zzb zzbVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzbVar.zzcqj, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable[]) zzbVar.zzcqk, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzqp */
    public GetPhraseAffinityCall.zzb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String[] strArr = null;
        PhraseAffinityCorpusSpec[] phraseAffinityCorpusSpecArr = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                strArr = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
            } else if (zzgg != 2) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                phraseAffinityCorpusSpecArr = (PhraseAffinityCorpusSpec[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, PhraseAffinityCorpusSpec.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GetPhraseAffinityCall.zzb(strArr, phraseAffinityCorpusSpecArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvw */
    public GetPhraseAffinityCall.zzb[] newArray(int i) {
        return new GetPhraseAffinityCall.zzb[i];
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class InterfaceC0020zzf extends ExtendableMessageNano<InterfaceC0020zzf> {
        public InterfaceC0020zzf clear() {
            return this;
        }

        @Override
        public InterfaceC0020zzf mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
