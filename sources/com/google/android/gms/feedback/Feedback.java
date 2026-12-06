package com.google.android.gms.feedback;

import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzaoh;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public final class Feedback {
    private static final Api.zzf<zzaoh> zzaiF = new Api.zzf<>();
    private static final Api.zza<zzaoh, Api.ApiOptions.NoOptions> zzaiG = new Api.zza<zzaoh, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.feedback.Feedback.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* renamed from: zzq */
        public zzaoh zza(Context context, Looper looper, zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzaoh(context, looper, connectionCallbacks, onConnectionFailedListener, zzgVar);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("Feedback.API", zzaiG, zzaiF);

    /* loaded from: classes.dex */
    static abstract class zza extends zzyr.zza<Status, zzaoh> {
        public zza(GoogleApiClient googleApiClient) {
            super(Feedback.API, googleApiClient);
        }

        @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
        public /* synthetic */ void setResult(Object obj) {
            super.zzb((zza) ((Status) obj));
        }

        @Override // com.google.android.gms.internal.zzyt
        /* renamed from: zzd */
        public Status zzb(Status status) {
            return status;
        }
    }

    public static PendingResult<Status> silentSendFeedback(GoogleApiClient googleApiClient, final FeedbackOptions feedbackOptions) {
        return googleApiClient.zza((GoogleApiClient) new zza(googleApiClient) { // from class: com.google.android.gms.feedback.Feedback.8
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzaoh zzaohVar) throws RemoteException {
                zzaohVar.zzb(feedbackOptions);
                zzb((AnonymousClass8) Status.zzaLc);
            }
        });
    }

    public static PendingResult<Status> startFeedback(GoogleApiClient googleApiClient, final FeedbackOptions feedbackOptions) {
        return googleApiClient.zza((GoogleApiClient) new zza(googleApiClient) { // from class: com.google.android.gms.feedback.Feedback.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzaoh zzaohVar) throws RemoteException {
                zzaohVar.zza(feedbackOptions);
                zzb((AnonymousClass6) Status.zzaLc);
            }
        });
    }
}
