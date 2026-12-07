package com.google.android.gms.internal;

import android.os.Handler;
import android.os.RemoteException;
import com.google.android.gms.internal.zzer;
import com.google.android.gms.internal.zzes;
import com.google.android.gms.internal.zzey;
import com.google.android.gms.internal.zzgk;
import com.google.android.gms.internal.zzkz;
import com.google.android.gms.internal.zznr;
import java.util.LinkedList;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
class zzis {
    private final List<zza> zztA = new LinkedList();

    /* loaded from: classes.dex */
    public abstract static class zza {
        public zza(zzis zzisVar) {
        }

        public abstract void zzb(zzit zzitVar) throws RemoteException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(final zzit zzitVar) {
        Handler handler = zzpj.zzXk;
        for (final zza zzaVar : this.zztA) {
            handler.post(new Runnable() { // from class: com.google.android.gms.internal.zzis.7
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzaVar.zzb(zzitVar);
                    } catch (RemoteException e) {
                        zzpf.w("Could not propagate interstitial ad event.", e);
                    }
                }
            });
        }
        this.zztA.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzc(com.google.android.gms.ads.internal.zzm zzmVar) {
        zzmVar.zza(new zzes.zza() { // from class: com.google.android.gms.internal.zzis.1
            @Override // com.google.android.gms.internal.zzes
            public void onAdClosed() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.1.1
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zztD != null) {
                            zzitVar.zztD.onAdClosed();
                        }
                    }
                });
            }

            @Override // com.google.android.gms.internal.zzes
            public void onAdFailedToLoad(final int i) throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.1.2
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zztD != null) {
                            zzitVar.zztD.onAdFailedToLoad(i);
                        }
                    }
                });
                zzpf.v("Pooled interstitial failed to load.");
            }

            @Override // com.google.android.gms.internal.zzes
            public void onAdLeftApplication() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.1.3
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zztD != null) {
                            zzitVar.zztD.onAdLeftApplication();
                        }
                    }
                });
            }

            @Override // com.google.android.gms.internal.zzes
            public void onAdLoaded() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.1.4
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zztD != null) {
                            zzitVar.zztD.onAdLoaded();
                        }
                    }
                });
                zzpf.v("Pooled interstitial loaded.");
            }

            @Override // com.google.android.gms.internal.zzes
            public void onAdOpened() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.1.5
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zztD != null) {
                            zzitVar.zztD.onAdOpened();
                        }
                    }
                });
            }
        });
        zzmVar.zza(new zzey.zza() { // from class: com.google.android.gms.internal.zzis.2
            @Override // com.google.android.gms.internal.zzey
            public void onAppEvent(final String str, final String str2) throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.2.1
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIK != null) {
                            zzitVar.zzIK.onAppEvent(str, str2);
                        }
                    }
                });
            }
        });
        zzmVar.zza(new zzkz.zza() { // from class: com.google.android.gms.internal.zzis.3
            @Override // com.google.android.gms.internal.zzkz
            public void zza(final zzky zzkyVar) throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.3.1
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIL != null) {
                            zzitVar.zzIL.zza(zzkyVar);
                        }
                    }
                });
            }
        });
        zzmVar.zza(new zzgk.zza() { // from class: com.google.android.gms.internal.zzis.4
            @Override // com.google.android.gms.internal.zzgk
            public void zza(final zzgj zzgjVar) throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.4.1
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIM != null) {
                            zzitVar.zzIM.zza(zzgjVar);
                        }
                    }
                });
            }
        });
        zzmVar.zza(new zzer.zza() { // from class: com.google.android.gms.internal.zzis.5
            @Override // com.google.android.gms.internal.zzer
            public void onAdClicked() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.5.1
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIN != null) {
                            zzitVar.zzIN.onAdClicked();
                        }
                    }
                });
            }
        });
        zzmVar.zza(new zznr.zza() { // from class: com.google.android.gms.internal.zzis.6
            @Override // com.google.android.gms.internal.zznr
            public void onRewardedVideoAdClosed() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.6.4
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIO != null) {
                            zzitVar.zzIO.onRewardedVideoAdClosed();
                        }
                    }
                });
            }

            @Override // com.google.android.gms.internal.zznr
            public void onRewardedVideoAdFailedToLoad(final int i) throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.6.7
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIO != null) {
                            zzitVar.zzIO.onRewardedVideoAdFailedToLoad(i);
                        }
                    }
                });
            }

            @Override // com.google.android.gms.internal.zznr
            public void onRewardedVideoAdLeftApplication() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.6.6
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIO != null) {
                            zzitVar.zzIO.onRewardedVideoAdLeftApplication();
                        }
                    }
                });
            }

            @Override // com.google.android.gms.internal.zznr
            public void onRewardedVideoAdLoaded() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.6.1
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIO != null) {
                            zzitVar.zzIO.onRewardedVideoAdLoaded();
                        }
                    }
                });
            }

            @Override // com.google.android.gms.internal.zznr
            public void onRewardedVideoAdOpened() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.6.2
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIO != null) {
                            zzitVar.zzIO.onRewardedVideoAdOpened();
                        }
                    }
                });
            }

            @Override // com.google.android.gms.internal.zznr
            public void onRewardedVideoStarted() throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.6.3
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIO != null) {
                            zzitVar.zzIO.onRewardedVideoStarted();
                        }
                    }
                });
            }

            @Override // com.google.android.gms.internal.zznr
            public void zza(final zzno zznoVar) throws RemoteException {
                zzis.this.zztA.add(new zzis.zza(zzis.this) { // from class: com.google.android.gms.internal.zzis.6.5
                    public void onAdFailedToLoad(int i) {  }
                    public void onAdClosed() {  }
                    public void onAdOpened() {  }
                    public void onAdLoaded() {  }
                    public void onAdLeftApplication() {  }
                    @Override // com.google.android.gms.internal.zzis.zza
                    public void zzb(zzit zzitVar) throws RemoteException {
                        if (zzitVar.zzIO != null) {
                            zzitVar.zzIO.zza(zznoVar);
                        }
                    }
                });
            }
        });
    }
}
