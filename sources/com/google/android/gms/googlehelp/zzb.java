package com.google.android.gms.googlehelp;

import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.feedback.BaseFeedbackProductSpecificData;
import com.google.android.gms.googlehelp.common.Stopwatch;
import com.google.android.gms.googlehelp.zzf;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class zzb implements Runnable {
    private final GoogleApiClient zzarM;
    private final GoogleHelp zzbxX;
    private final BaseFeedbackProductSpecificData zzbxY;
    private final long zzbya;

    public zzb(GoogleApiClient googleApiClient, GoogleHelp googleHelp, BaseFeedbackProductSpecificData baseFeedbackProductSpecificData, long j) {
        this.zzarM = googleApiClient;
        this.zzbxX = googleHelp;
        this.zzbxY = baseFeedbackProductSpecificData;
        this.zzbya = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<Pair<String, String>> zzD;
        try {
            Stopwatch zzJr = zzJr();
            zzJr.start();
            zzD = this.zzbxY.getAsyncFeedbackPsd();
            if (zzD == null) {
                zzD = new ArrayList<>(1);
            }
            zzD.add(Pair.create("gms:feedback:async_feedback_psd_collection_time_ms", String.valueOf(zzJr.elapsedMillis())));
        } catch (Exception e) {
            Log.w("gH_GetAsyncFeedbackPsd", "Failed to get async Feedback psd.");
            zzD = com.google.android.gms.common.util.zze.zzD(Pair.create("gms:feedback:async_feedback_psd_failure", "exception"));
        }
        zza(com.google.android.gms.googlehelp.internal.common.zzc.zzN(zzD), this.zzbya);
    }

    Stopwatch zzJr() {
        return new Stopwatch();
    }

    void zza(final Bundle bundle, final long j) {
        zzf.zza(this.zzarM, new zzf.zza() { // from class: com.google.android.gms.googlehelp.zzb.1
            @Override // com.google.android.gms.googlehelp.zzf.zza
            public void zzJs() {
                Log.w("gH_GetAsyncFeedbackPsd", "Failed to send async feedback psd to Help.");
            }

            @Override // com.google.android.gms.googlehelp.zzf.zza
            public PendingResult<Status> zzn(GoogleApiClient googleApiClient) {
                return zzf.zzbyU.zzb(zzb.this.zzarM, zzb.this.zzbxX, bundle, j);
            }
        });
    }
}
