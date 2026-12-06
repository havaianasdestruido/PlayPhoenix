package com.google.android.gms.search.queries;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* loaded from: classes.dex */
public class AnnotateCall {

    /* loaded from: classes.dex */
    public static class Response extends com.google.android.gms.common.internal.safeparcel.zza implements Result {
        public static final Parcelable.Creator<Response> CREATOR = new com.google.android.gms.search.queries.zzb();
        public final List<Annotation> annotations;
        public final Status status;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Response(Status status, List<Annotation> list) {
            this.status = status;
            this.annotations = list;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.status;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            com.google.android.gms.search.queries.zzb.zza(this, parcel, i);
        }
    }

    /* loaded from: classes.dex */
    public static class zzb extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<zzb> CREATOR = new zza();
        public final String language;
        public final String zzbfG;
        public final int[] zzcqe;

        public zzb(String str, String str2, int[] iArr) {
            this.zzbfG = str;
            this.language = str2;
            this.zzcqe = iArr;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zza.zza(this, parcel, i);
        }
    }
}
