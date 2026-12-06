package com.google.android.gms.search.ime;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appdatasearch.PIMEUpdateResponse;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class GetIMEUpdatesCall {

    /* loaded from: classes.dex */
    public static class Request extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<Request> CREATOR = new zzc();
        public byte[] iterToken;
        public int maxNumUpdates;

        public Request() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Request(int i, byte[] bArr) {
            this.maxNumUpdates = i;
            this.iterToken = bArr;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzc.zza(this, parcel, i);
        }
    }

    /* loaded from: classes.dex */
    public static class Response extends com.google.android.gms.common.internal.safeparcel.zza implements Result {
        public static final Parcelable.Creator<Response> CREATOR = new zzd();
        public PIMEUpdateResponse pimeUpdateResponse;
        public Status status;

        public Response() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Response(Status status, PIMEUpdateResponse pIMEUpdateResponse) {
            this.status = status;
            this.pimeUpdateResponse = pIMEUpdateResponse;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.status;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzd.zza(this, parcel, i);
        }
    }
}
