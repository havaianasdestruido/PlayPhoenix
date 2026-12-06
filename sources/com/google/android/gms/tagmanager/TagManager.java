package com.google.android.gms.tagmanager;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Looper;
import android.support.v4.app.NotificationCompat;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.tagmanager.DataLayer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class TagManager {
    private static TagManager zzcwH;
    private final Context mContext;
    private final DataLayer zzctb;
    private final CtfeHost zzcvG;
    private final zza zzcwD;
    private final zzcp zzcwE;
    private final ConcurrentMap<String, zzo> zzcwF;

    /* loaded from: classes.dex */
    public interface zza {
        ContainerHolderLoader zza(Context context, TagManager tagManager, Looper looper, String str, int i, CtfeHost ctfeHost);
    }

    TagManager(Context context, zza zzaVar, DataLayer dataLayer, zzcp zzcpVar) {
        if (context == null) {
            throw new NullPointerException("context cannot be null");
        }
        this.mContext = context.getApplicationContext();
        this.zzcwE = zzcpVar;
        this.zzcwD = zzaVar;
        this.zzcwF = new ConcurrentHashMap();
        this.zzctb = dataLayer;
        dataLayer.zza(new DataLayer.zzb() { // from class: com.google.android.gms.tagmanager.TagManager.1
            @Override // com.google.android.gms.tagmanager.DataLayer.zzb
            public void zzae(Map<String, Object> map) {
                Object obj = map.get(NotificationCompat.CATEGORY_EVENT);
                if (obj != null) {
                    TagManager.this.zzjX(obj.toString());
                }
            }
        });
        this.zzctb.zza(new zzd(this.mContext));
        this.zzcvG = new CtfeHost();
        zzYz();
        zzYA();
    }

    public static TagManager getInstance(Context context) {
        TagManager tagManager;
        synchronized (TagManager.class) {
            if (zzcwH == null) {
                if (context == null) {
                    Log.e("TagManager.getInstance requires non-null context.");
                    throw new NullPointerException();
                }
                zzcwH = new TagManager(context, new zza() { // from class: com.google.android.gms.tagmanager.TagManager.2
                    @Override // com.google.android.gms.tagmanager.TagManager.zza
                    public ContainerHolderLoader zza(Context context2, TagManager tagManager2, Looper looper, String str, int i, CtfeHost ctfeHost) {
                        return new ContainerHolderLoader(context2, tagManager2, looper, str, i, ctfeHost);
                    }
                }, new DataLayer(new zzu(context)), zzcq.zzYt());
            }
            tagManager = zzcwH;
        }
        return tagManager;
    }

    private void zzYA() {
        com.google.android.gms.tagmanager.zza.zzcb(this.mContext);
    }

    private void zzYz() {
        int i = Build.VERSION.SDK_INT;
        this.mContext.registerComponentCallbacks(new ComponentCallbacks2() { // from class: com.google.android.gms.tagmanager.TagManager.3
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int i2) {
                if (i2 == 20) {
                    TagManager.this.dispatch();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzjX(String str) {
        for (zzo zzoVar : this.zzcwF.values()) {
            zzoVar.zzjB(str);
        }
    }

    public void dispatch() {
        this.zzcwE.dispatch();
    }

    public DataLayer getDataLayer() {
        return this.zzctb;
    }

    public PendingResult<ContainerHolder> loadContainerPreferNonDefault(String str, int i) {
        ContainerHolderLoader zza2 = this.zzcwD.zza(this.mContext, this, null, str, i, this.zzcvG);
        zza2.loadPreferNonDefault();
        return zza2;
    }

    public void setVerboseLoggingEnabled(boolean z) {
        Log.setLogLevel(z ? 2 : 5);
    }

    public int zza(zzo zzoVar) {
        this.zzcwF.put(zzoVar.getContainerId(), zzoVar);
        return this.zzcwF.size();
    }

    public boolean zzb(zzo zzoVar) {
        return this.zzcwF.remove(zzoVar.getContainerId()) != null;
    }
}
