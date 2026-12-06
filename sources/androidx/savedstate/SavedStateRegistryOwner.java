package androidx.savedstate;

import android.arch.lifecycle.LifecycleOwner;

/* loaded from: classes.dex */
public interface SavedStateRegistryOwner extends LifecycleOwner {
    SavedStateRegistry getSavedStateRegistry();
}
