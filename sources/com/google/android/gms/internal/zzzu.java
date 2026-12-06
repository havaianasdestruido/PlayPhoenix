package com.google.android.gms.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.util.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class zzzu extends Fragment implements zzzt {
    private static WeakHashMap<Activity, WeakReference<zzzu>> zzaOv = new WeakHashMap<>();
    private Bundle zzauM;
    private Map<String, zzzs> zzaOw = new ArrayMap();
    private int zzJD = 0;

    private void zzb(final String str, final zzzs zzzsVar) {
        if (this.zzJD > 0) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.google.android.gms.internal.zzzu.1
                @Override // java.lang.Runnable
                public void run() {
                    if (zzzu.this.zzJD >= 1) {
                        zzzsVar.onCreate(zzzu.this.zzauM != null ? zzzu.this.zzauM.getBundle(str) : null);
                    }
                    if (zzzu.this.zzJD >= 2) {
                        zzzsVar.onStart();
                    }
                    if (zzzu.this.zzJD >= 3) {
                        zzzsVar.onStop();
                    }
                    if (zzzu.this.zzJD >= 4) {
                        zzzsVar.onDestroy();
                    }
                }
            });
        }
    }

    public static zzzu zzu(Activity activity) {
        zzzu zzzuVar;
        WeakReference<zzzu> weakReference = zzaOv.get(activity);
        if (weakReference == null || (zzzuVar = weakReference.get()) == null) {
            try {
                zzzu zzzuVar2 = (zzzu) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (zzzuVar2 == null || zzzuVar2.isRemoving()) {
                    zzzuVar2 = new zzzu();
                    activity.getFragmentManager().beginTransaction().add(zzzuVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                zzaOv.put(activity, new WeakReference<>(zzzuVar2));
                return zzzuVar2;
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
            }
        }
        return zzzuVar;
    }

    @Override // android.app.Fragment
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (zzzs zzzsVar : this.zzaOw.values()) {
            zzzsVar.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (zzzs zzzsVar : this.zzaOw.values()) {
            zzzsVar.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzJD = 1;
        this.zzauM = bundle;
        for (Map.Entry<String, zzzs> entry : this.zzaOw.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.zzJD = 4;
        for (zzzs zzzsVar : this.zzaOw.values()) {
            zzzsVar.onDestroy();
        }
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, zzzs> entry : this.zzaOw.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().onSaveInstanceState(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.zzJD = 2;
        for (zzzs zzzsVar : this.zzaOw.values()) {
            zzzsVar.onStart();
        }
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.zzJD = 3;
        for (zzzs zzzsVar : this.zzaOw.values()) {
            zzzsVar.onStop();
        }
    }

    @Override // com.google.android.gms.internal.zzzt
    public <T extends zzzs> T zza(String str, Class<T> cls) {
        return cls.cast(this.zzaOw.get(str));
    }

    @Override // com.google.android.gms.internal.zzzt
    public void zza(String str, zzzs zzzsVar) {
        if (!this.zzaOw.containsKey(str)) {
            this.zzaOw.put(str, zzzsVar);
            zzb(str, zzzsVar);
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
        sb.append("LifecycleCallback with tag ");
        sb.append(str);
        sb.append(" already added to this fragment.");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.gms.internal.zzzt
    public Activity zzyI() {
        return getActivity();
    }
}
