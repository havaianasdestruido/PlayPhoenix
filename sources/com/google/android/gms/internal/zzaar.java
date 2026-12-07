package com.google.android.gms.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultStore;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzyr;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class zzaar {
    public static final Status zzaPd = new Status(8, "The connection to Google Play services was lost");
    private static final zzyt<?>[] zzaPe = new zzyt[0];
    private final Map<Api.zzc<?>, Api.zze> zzaNt;
    final Set<zzyt<?>> zzaPf = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private final zzb zzaPg = new zzb() { // from class: com.google.android.gms.internal.zzaar.1
        @Override // com.google.android.gms.internal.zzaar.zzb
        public void zzc(zzyt<?> zzytVar) {
            zzaar.this.zzaPf.remove(zzytVar);
            if (zzytVar.zzxe() == null || zzaar.this.zzaPh == null) {
                return;
            }
            zzaar.this.zzaPh.remove(zzytVar.zzxe().intValue());
        }
    };
    private ResultStore zzaPh;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zza implements IBinder.DeathRecipient, zzb {
        private final WeakReference<zzyt<?>> zzaPj;
        private final WeakReference<ResultStore> zzaPk;
        private final WeakReference<IBinder> zzaPl;

        private zza(zzyt<?> zzytVar, ResultStore resultStore, IBinder iBinder) {
            this.zzaPk = new WeakReference<>(resultStore);
            this.zzaPj = new WeakReference<>(zzytVar);
            this.zzaPl = new WeakReference<>(iBinder);
        }

        private void zzyT() {
            zzyt<?> zzytVar = this.zzaPj.get();
            ResultStore resultStore = this.zzaPk.get();
            if (resultStore != null && zzytVar != null) {
                resultStore.remove(zzytVar.zzxe().intValue());
            }
            IBinder iBinder = this.zzaPl.get();
            if (iBinder != null) {
                iBinder.unlinkToDeath(this, 0);
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            zzyT();
        }

        @Override // com.google.android.gms.internal.zzaar.zzb
        public void zzc(zzyt<?> zzytVar) {
            zzyT();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface zzb {
        void zzc(zzyt<?> zzytVar);
    }

    public zzaar(Map<Api.zzc<?>, Api.zze> map) {
        this.zzaNt = map;
    }

    private static void zza(zzyt<?> zzytVar, ResultStore resultStore, IBinder iBinder) {
        if (zzytVar.isReady()) {
            zzytVar.zza(new zza(zzytVar, resultStore, iBinder));
            return;
        }
        if (iBinder == null || !iBinder.isBinderAlive()) {
            zzytVar.zza((zzb) null);
        } else {
            zza zzaVar = new zza(zzytVar, resultStore, iBinder);
            zzytVar.zza(zzaVar);
            try {
                iBinder.linkToDeath(zzaVar, 0);
                return;
            } catch (RemoteException e) {
            }
        }
        zzytVar.cancel();
        resultStore.remove(zzytVar.zzxe().intValue());
    }

    public void dump(PrintWriter printWriter) {
        printWriter.append(" mUnconsumedApiCalls.size()=").println(this.zzaPf.size());
    }

    public void release() {
        int i = 0;
        zzyt[] zzytVarArr = (zzyt[]) this.zzaPf.toArray(zzaPe);
        int length = zzytVarArr.length;
        while (i < length) {
            zzyt zzytVar = zzytVarArr[i];
            zzytVar.zza((zzb) null);
            if (zzytVar.zzxe() == null) {
                i = zzytVar.zzxr() ? 0 : i + 1;
            } else {
                zzytVar.zzxt();
                zza(zzytVar, this.zzaPh, this.zzaNt.get(((zzyr.zza) zzytVar).zzwS()).zzwU());
            }
            this.zzaPf.remove(zzytVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzb(zzyt<? extends Result> zzytVar) {
        this.zzaPf.add(zzytVar);
        zzytVar.zza(this.zzaPg);
    }

    public void zzyS() {
        for (zzyt zzytVar : (zzyt[]) this.zzaPf.toArray(zzaPe)) {
            zzytVar.zzQ(zzaPd);
        }
    }
}
