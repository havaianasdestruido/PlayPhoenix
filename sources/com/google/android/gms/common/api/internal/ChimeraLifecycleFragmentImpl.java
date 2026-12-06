package com.google.android.gms.common.api.internal;

import android.content.Intent;
import android.os.Bundle;
import androidx.collection.ArrayMap;
import com.google.android.chimera.Activity;
import com.google.android.chimera.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ChimeraLifecycleFragmentImpl extends Fragment implements LifecycleFragment {
    private static WeakHashMap<Activity, WeakReference<ChimeraLifecycleFragmentImpl>> mFragmentByActivity = new WeakHashMap<>();
    private Bundle mSavedInstanceState;
    private Map<String, LifecycleCallback> mLifecycleCallbacksByTag = Collections.synchronizedMap(new ArrayMap());
    private int mStatus = 0;

    public static ChimeraLifecycleFragmentImpl getInstance(Activity activity) {
        ChimeraLifecycleFragmentImpl chimeraLifecycleFragmentImpl;
        WeakReference<ChimeraLifecycleFragmentImpl> weakReference = mFragmentByActivity.get(activity);
        if (weakReference == null || (chimeraLifecycleFragmentImpl = weakReference.get()) == null) {
            try {
                ChimeraLifecycleFragmentImpl chimeraLifecycleFragmentImpl2 = (ChimeraLifecycleFragmentImpl) activity.getSupportFragmentManager().findFragmentByTag("ChimeraLifecycleFragmentImpl");
                if (chimeraLifecycleFragmentImpl2 == null || chimeraLifecycleFragmentImpl2.isRemoving()) {
                    chimeraLifecycleFragmentImpl2 = new ChimeraLifecycleFragmentImpl();
                    activity.getSupportFragmentManager().beginTransaction().add(chimeraLifecycleFragmentImpl2, "ChimeraLifecycleFragmentImpl").commitAllowingStateLoss();
                }
                mFragmentByActivity.put(activity, new WeakReference<>(chimeraLifecycleFragmentImpl2));
                return chimeraLifecycleFragmentImpl2;
            } catch (ClassCastException e) {
                throw new IllegalStateException("Fragment with tag ChimeraLifecycleFragmentImpl is not a ChimeraLifecycleFragmentImpl", e);
            }
        }
        return chimeraLifecycleFragmentImpl;
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.mLifecycleCallbacksByTag.values()) {
            lifecycleCallback.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (LifecycleCallback lifecycleCallback : this.mLifecycleCallbacksByTag.values()) {
            lifecycleCallback.onActivityResult(i, i2, intent);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mStatus = 1;
        this.mSavedInstanceState = bundle;
        for (Map.Entry<String, LifecycleCallback> entry : this.mLifecycleCallbacksByTag.entrySet()) {
            entry.getValue().onCreate(bundle != null ? bundle.getBundle(entry.getKey()) : null);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.mStatus = 5;
        for (LifecycleCallback lifecycleCallback : this.mLifecycleCallbacksByTag.values()) {
            lifecycleCallback.onDestroy();
        }
    }

    public void onResume() {
        super.onResume();
        this.mStatus = 3;
        for (LifecycleCallback lifecycleCallback : this.mLifecycleCallbacksByTag.values()) {
            lifecycleCallback.onResume();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry<String, LifecycleCallback> entry : this.mLifecycleCallbacksByTag.entrySet()) {
            Bundle bundle2 = new Bundle();
            entry.getValue().onSaveInstanceState(bundle2);
            bundle.putBundle(entry.getKey(), bundle2);
        }
    }

    public void onStart() {
        super.onStart();
        this.mStatus = 2;
        for (LifecycleCallback lifecycleCallback : this.mLifecycleCallbacksByTag.values()) {
            lifecycleCallback.onStart();
        }
    }

    public void onStop() {
        super.onStop();
        this.mStatus = 4;
        for (LifecycleCallback lifecycleCallback : this.mLifecycleCallbacksByTag.values()) {
            lifecycleCallback.onStop();
        }
    }
}
