package com.google.android.gms.wearable.internal;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import com.google.android.gms.wearable.DataItemAsset;

/* loaded from: classes.dex */
public class zzak implements DataItemAsset {
    private final String zzBp;
    private final String zzGK;

    public zzak(DataItemAsset dataItemAsset) {
        this.zzGK = dataItemAsset.getId();
        this.zzBp = dataItemAsset.getDataItemKey();
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    public String getDataItemKey() {
        return this.zzBp;
    }

    @Override // com.google.android.gms.wearable.DataItemAsset
    public String getId() {
        return this.zzGK;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("DataItemAssetEntity[");
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        if (this.zzGK == null) {
            str = ",noid";
        } else {
            sb.append(",");
            str = this.zzGK;
        }
        sb.append(str);
        sb.append(", key=");
        sb.append(this.zzBp);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.gms.common.data.Freezable
    /* renamed from: zzacl */
    public DataItemAsset freeze() {
        return this;
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zza extends ExtendableMessageNano<zza> {
        public zza clear() {
            return this;
        }

        @Override
        public zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
