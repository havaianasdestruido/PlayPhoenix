package com.google.android.gms.appdatasearch;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* loaded from: classes.dex */
public class GetRecentContextCall {

    /* loaded from: classes.dex */
    public static class Request extends com.google.android.gms.common.internal.safeparcel.zza {
        public static final Parcelable.Creator<Request> CREATOR = new zzi();
        public final Account filterAccount;
        public final String filterPackageName;
        public final boolean includeDeviceOnlyData;
        public final boolean includeThirdPartyContext;
        public final boolean includeUsageEnded;

        public Request() {
            this(null, false, false, false, null);
        }

        public Request(Account account, boolean z, boolean z2, boolean z3, String str) {
            this.filterAccount = account;
            this.includeDeviceOnlyData = z;
            this.includeThirdPartyContext = z2;
            this.includeUsageEnded = z3;
            this.filterPackageName = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzi.zza(this, parcel, i);
        }
    }

    /* loaded from: classes.dex */
    public static class Response extends com.google.android.gms.common.internal.safeparcel.zza implements Result {
        public static final Parcelable.Creator<Response> CREATOR = new zzj();
        public List<UsageInfo> context;
        public Status status;
        @Deprecated
        public String[] topRunningPackages;

        public Response() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Response(Status status, List<UsageInfo> list, String[] strArr) {
            this.status = status;
            this.context = list;
            this.topRunningPackages = strArr;
        }

        @Override // com.google.android.gms.common.api.Result
        public Status getStatus() {
            return this.status;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            zzj.zza(this, parcel, i);
        }
    }
}
