package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzbph;
import com.google.android.gms.tagmanager.zzbx;
import com.google.android.gms.tagmanager.zzr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Container {
    private final Context mContext;
    private final String zzcaG;
    private final DataLayer zzctb;
    private zzcl zzctd;
    private volatile long zzctg;
    private Map<String, FunctionCallMacroCallback> zzcte = new HashMap();
    private Map<String, FunctionCallTagCallback> zzctf = new HashMap();
    private volatile String zzcth = "";

    /* loaded from: classes.dex */
    public interface FunctionCallMacroCallback {
        Object getValue(String str, Map<String, Object> map);
    }

    /* loaded from: classes.dex */
    public interface FunctionCallTagCallback {
        void execute(String str, Map<String, Object> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class zza implements zzr.zza {
        private zza() {
        }

        @Override // com.google.android.gms.tagmanager.zzr.zza
        public Object zze(String str, Map<String, Object> map) {
            FunctionCallMacroCallback zzjz = Container.this.zzjz(str);
            if (zzjz == null) {
                return null;
            }
            return zzjz.getValue(str, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class zzb implements zzr.zza {
        private zzb() {
        }

        @Override // com.google.android.gms.tagmanager.zzr.zza
        public Object zze(String str, Map<String, Object> map) {
            FunctionCallTagCallback zzjA = Container.this.zzjA(str);
            if (zzjA != null) {
                zzjA.execute(str, map);
            }
            return zzcw.zzYL();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Container(Context context, DataLayer dataLayer, String str, long j, zzaj.zzj zzjVar) {
        this.mContext = context;
        this.zzctb = dataLayer;
        this.zzcaG = str;
        this.zzctg = j;
        zza(zzjVar.zzlq);
        if (zzjVar.zzlp != null) {
            zza(zzjVar.zzlp);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Container(Context context, DataLayer dataLayer, String str, long j, zzbph.zzc zzcVar) {
        this.mContext = context;
        this.zzctb = dataLayer;
        this.zzcaG = str;
        this.zzctg = j;
        zza(zzcVar);
    }

    private synchronized zzcl zzXk() {
        return this.zzctd;
    }

    private void zza(zzaj.zzf zzfVar) {
        if (zzfVar == null) {
            throw null;
        }
        try {
            zza(zzbph.zzb(zzfVar));
        } catch (zzbph.zzg e) {
            String valueOf = String.valueOf(zzfVar);
            String valueOf2 = String.valueOf(e.toString());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46 + String.valueOf(valueOf2).length());
            sb.append("Not loading resource: ");
            sb.append(valueOf);
            sb.append(" because it is invalid: ");
            sb.append(valueOf2);
            Log.e(sb.toString());
        }
    }

    private void zza(zzbph.zzc zzcVar) {
        this.zzcth = zzcVar.getVersion();
        zza(new zzcl(this.mContext, zzcVar, this.zzctb, new zza(), new zzb(), zzjC(this.zzcth)));
        if (getBoolean("_gtm.loadEventEnabled")) {
            this.zzctb.pushEvent("gtm.load", DataLayer.mapOf("gtm.id", this.zzcaG));
        }
    }

    private synchronized void zza(zzcl zzclVar) {
        this.zzctd = zzclVar;
    }

    private void zza(zzaj.zzi[] zziVarArr) {
        ArrayList arrayList = new ArrayList();
        for (zzaj.zzi zziVar : zziVarArr) {
            arrayList.add(zziVar);
        }
        zzXk().zzai(arrayList);
    }

    public boolean getBoolean(String str) {
        String sb;
        zzcl zzXk = zzXk();
        if (zzXk == null) {
            sb = "getBoolean called for closed container.";
        } else {
            try {
                return zzcw.zzi(zzXk.zzjV(str).getObject()).booleanValue();
            } catch (Exception e) {
                String valueOf = String.valueOf(e.getMessage());
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 66);
                sb2.append("Calling getBoolean() threw an exception: ");
                sb2.append(valueOf);
                sb2.append(" Returning default value.");
                sb = sb2.toString();
            }
        }
        Log.e(sb);
        return zzcw.zzYJ().booleanValue();
    }

    public String getContainerId() {
        return this.zzcaG;
    }

    public long getLastRefreshTime() {
        return this.zzctg;
    }

    public boolean isDefault() {
        return getLastRefreshTime() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void release() {
        this.zzctd = null;
    }

    public String zzXj() {
        return this.zzcth;
    }

    public FunctionCallTagCallback zzjA(String str) {
        FunctionCallTagCallback functionCallTagCallback;
        synchronized (this.zzctf) {
            functionCallTagCallback = this.zzctf.get(str);
        }
        return functionCallTagCallback;
    }

    public void zzjB(String str) {
        zzXk().zzjB(str);
    }

    zzae zzjC(String str) {
        zzbx.zzXZ().zzYa().equals(zzbx.zza.CONTAINER_DEBUG);
        return new zzbl();
    }

    FunctionCallMacroCallback zzjz(String str) {
        FunctionCallMacroCallback functionCallMacroCallback;
        synchronized (this.zzcte) {
            functionCallMacroCallback = this.zzcte.get(str);
        }
        return functionCallMacroCallback;
    }
}
