package com.google.android.gms.googlehelp.internal.common;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.feedback.BaseFeedbackProductSpecificData;
import com.google.android.gms.feedback.FeedbackOptions;
import com.google.android.gms.googlehelp.BaseHelpProductSpecificData;
import com.google.android.gms.googlehelp.GoogleHelp;
import com.google.android.gms.googlehelp.GoogleHelpTogglingRegister;
import com.google.android.gms.internal.zzyr;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class zza implements com.google.android.gms.googlehelp.zzd {
    private static final Status zzbzc = new Status(13);

    /* Phase01: result-failure hook referenced by catch blocks */
    private void zzQ(com.google.android.gms.common.api.Status status) {
    }

    /* Phase01: async-psd retry entry called from callback anon */
    public PendingResult<Status> zza(GoogleApiClient googleApiClient, GoogleHelp googleHelp, BaseHelpProductSpecificData baseHelpProductSpecificData, BaseFeedbackProductSpecificData baseFeedbackProductSpecificData, File file, long j) {
        return null;
    }

    /* renamed from: com.google.android.gms.googlehelp.internal.common.zza$zza  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static abstract class AbstractC0033zza<R extends Result> extends zzyr.zza<R, com.google.android.gms.googlehelp.internal.common.zzb> {
        public AbstractC0033zza(GoogleApiClient googleApiClient) {
            super(com.google.android.gms.googlehelp.zzf.API, googleApiClient);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
        public void setResult(R obj) {
            super.zzb((AbstractC0033zza<R>) ((Result) obj));
        }

        protected abstract void zza(Context context, zzd zzdVar) throws RemoteException;

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzyr.zza
        public final void zza(com.google.android.gms.googlehelp.internal.common.zzb zzbVar) throws RemoteException {
            zza(zzbVar.getContext(), (zzd) zzbVar.zzzw());
        }
    }

    /* loaded from: classes.dex */
    static abstract class zzb extends AbstractC0033zza<Status> {
        public zzb(GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        /* Phase01: decompiled anon passed (outer, client) */
        public zzb(zza outer, GoogleApiClient googleApiClient) {
            super(googleApiClient);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzyt
        /* renamed from: zzd */
        public Status zzbS(Status status) {
            return status;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(GoogleApiClient googleApiClient, GoogleHelp googleHelp, BaseHelpProductSpecificData baseHelpProductSpecificData, BaseFeedbackProductSpecificData baseFeedbackProductSpecificData, File file, long j) {
        if (baseHelpProductSpecificData != null) {
            zzo(new com.google.android.gms.googlehelp.zzc(googleApiClient, googleHelp, baseHelpProductSpecificData, j));
        }
        if (baseFeedbackProductSpecificData != null) {
            zzo(new com.google.android.gms.googlehelp.zza(googleApiClient, googleHelp, baseFeedbackProductSpecificData, file, j));
            zzo(new com.google.android.gms.googlehelp.zzb(googleApiClient, googleHelp, baseFeedbackProductSpecificData, j));
        }
    }

    private void zzo(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(4);
        thread.start();
    }

    @Override // com.google.android.gms.googlehelp.zzd
    public PendingResult<Status> zza(GoogleApiClient googleApiClient, final Activity activity, final Intent intent, final List<Pair<String, String>> list, final BaseHelpProductSpecificData baseHelpProductSpecificData, final BaseFeedbackProductSpecificData baseFeedbackProductSpecificData, final File file) {
        final Bitmap zzw = GoogleHelpTogglingRegister.isTogglingEnabled() ? zzc.zzw(activity) : null;
        final WeakReference weakReference = new WeakReference(googleApiClient);
        return googleApiClient.zza(new zzb(googleApiClient) { // from class: com.google.android.gms.googlehelp.internal.common.zza.1
            private SimpleGoogleHelpCallbacks zzJy() {
                return new SimpleGoogleHelpCallbacks() { // from class: com.google.android.gms.googlehelp.internal.common.zza.1.1
                    @Override // com.google.android.gms.googlehelp.internal.common.SimpleGoogleHelpCallbacks, com.google.android.gms.googlehelp.internal.common.IGoogleHelpCallbacks
                    public void onGoogleHelpProcessed(GoogleHelp googleHelp) {
                        long nanoTime = System.nanoTime();
                        if (baseHelpProductSpecificData != null || baseFeedbackProductSpecificData != null) {
                            zza(googleHelp, nanoTime);
                        }
                        if (googleHelp.zzJu() != null) {
                            googleHelp.zzJu().zzeC(zzc.zzy(activity));
                        }
                        intent.putExtra("EXTRA_GOOGLE_HELP", googleHelp).putExtra("EXTRA_START_TICK", nanoTime);
                        activity.startActivityForResult(intent, 123);
                        zzb((AnonymousClass1) Status.zzaLc);
                    }
                };
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void zza(GoogleHelp googleHelp, long j) {
                List<Pair<String, String>> list2 = list;
                GoogleApiClient googleApiClient2 = (GoogleApiClient) weakReference.get();
                if (googleApiClient2 != null) {
                    com.google.android.gms.googlehelp.internal.common.zza.this.zza(googleApiClient2, googleHelp, baseHelpProductSpecificData, baseFeedbackProductSpecificData, file, j);
                } else {
                    Pair<String, String> create = Pair.create("gms:googlehelp:async_help_psd_failure", "null_api_client");
                    Pair<String, String> create2 = Pair.create("gms:feedback:async_feedback_psd_failure", "null_api_client");
                    Pair<String, String> create3 = Pair.create("gms:feedback:async_feedback_psbd_failure", "null_api_client");
                    if (list2 == null) {
                        list2 = new ArrayList<>(3);
                    }
                    list2.add(create);
                    list2.add(create2);
                    list2.add(create3);
                }
                googleHelp.zzM(list2);
                if (baseHelpProductSpecificData != null) {
                    googleHelp.zzaM(true);
                }
                if (baseFeedbackProductSpecificData != null) {
                    googleHelp.zzaN(true);
                }
            }

            @Override // com.google.android.gms.googlehelp.internal.common.zza.AbstractC0033zza
            protected void zza(Context context, zzd zzdVar) throws RemoteException {
                try {
                    zzdVar.zza((GoogleHelp) intent.getParcelableExtra("EXTRA_GOOGLE_HELP"), zzw, zzJy());
                } catch (Exception e) {
                    Log.e("gH_GoogleHelpApiImpl", "Starting help failed!", e);
                    zzQ(com.google.android.gms.googlehelp.internal.common.zza.zzbzc);
                }
            }
        });
    }

    @Override // com.google.android.gms.googlehelp.zzd
    public PendingResult<Status> zza(GoogleApiClient googleApiClient, final GoogleHelp googleHelp, final Bundle bundle, final long j) {
        return googleApiClient.zza(new com.google.android.gms.googlehelp.internal.common.zza.zzb(this, googleApiClient) { // from class: com.google.android.gms.googlehelp.internal.common.zza.6
            @Override // com.google.android.gms.googlehelp.internal.common.zza.AbstractC0033zza
            protected void zza(Context context, zzd zzdVar) throws RemoteException {
                try {
                    zzdVar.zza(bundle, j, googleHelp, new SimpleGoogleHelpCallbacks() { // from class: com.google.android.gms.googlehelp.internal.common.zza.6.1
                        @Override // com.google.android.gms.googlehelp.internal.common.SimpleGoogleHelpCallbacks, com.google.android.gms.googlehelp.internal.common.IGoogleHelpCallbacks
                        public void onAsyncPsdSaved() {
                            zzb((AnonymousClass6) Status.zzaLc);
                        }
                    });
                } catch (Exception e) {
                    Log.e("gH_GoogleHelpApiImpl", "Requesting to save the async help psd failed!", e);
                    zzQ(com.google.android.gms.googlehelp.internal.common.zza.zzbzc);
                }
            }
        });
    }

    @Override // com.google.android.gms.googlehelp.zzd
    public PendingResult<Status> zza(GoogleApiClient googleApiClient, final GoogleHelp googleHelp, final FeedbackOptions feedbackOptions, final Bundle bundle, final long j) {
        return googleApiClient.zza(new com.google.android.gms.googlehelp.internal.common.zza.zzb(this, googleApiClient) { // from class: com.google.android.gms.googlehelp.internal.common.zza.8
            @Override // com.google.android.gms.googlehelp.internal.common.zza.AbstractC0033zza
            protected void zza(Context context, zzd zzdVar) throws RemoteException {
                try {
                    zzdVar.zza(feedbackOptions, bundle, j, googleHelp, new SimpleGoogleHelpCallbacks() { // from class: com.google.android.gms.googlehelp.internal.common.zza.8.1
                        @Override // com.google.android.gms.googlehelp.internal.common.SimpleGoogleHelpCallbacks, com.google.android.gms.googlehelp.internal.common.IGoogleHelpCallbacks
                        public void onAsyncPsbdSaved() {
                            zzb((AnonymousClass8) Status.zzaLc);
                        }
                    });
                } catch (Exception e) {
                    Log.e("gH_GoogleHelpApiImpl", "Requesting to save the async feedback psbd failed!", e);
                    zzQ(com.google.android.gms.googlehelp.internal.common.zza.zzbzc);
                }
            }
        });
    }

    @Override // com.google.android.gms.googlehelp.zzd
    public PendingResult<Status> zzb(GoogleApiClient googleApiClient, final GoogleHelp googleHelp, final Bundle bundle, final long j) {
        return googleApiClient.zza(new com.google.android.gms.googlehelp.internal.common.zza.zzb(this, googleApiClient) { // from class: com.google.android.gms.googlehelp.internal.common.zza.7
            @Override // com.google.android.gms.googlehelp.internal.common.zza.AbstractC0033zza
            protected void zza(Context context, zzd zzdVar) throws RemoteException {
                try {
                    zzdVar.zzb(bundle, j, googleHelp, new SimpleGoogleHelpCallbacks() { // from class: com.google.android.gms.googlehelp.internal.common.zza.7.1
                        @Override // com.google.android.gms.googlehelp.internal.common.SimpleGoogleHelpCallbacks, com.google.android.gms.googlehelp.internal.common.IGoogleHelpCallbacks
                        public void onAsyncPsdSaved() {
                            zzb((AnonymousClass7) Status.zzaLc);
                        }
                    });
                } catch (Exception e) {
                    Log.e("gH_GoogleHelpApiImpl", "Requesting to save the async feedback psd failed!", e);
                    zzQ(com.google.android.gms.googlehelp.internal.common.zza.zzbzc);
                }
            }
        });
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
