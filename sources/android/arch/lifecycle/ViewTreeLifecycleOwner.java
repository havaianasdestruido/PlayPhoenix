package android.arch.lifecycle;

import android.arch.lifecycle.runtime.R$id;
import android.view.View;

/* loaded from: classes.dex */
public class ViewTreeLifecycleOwner {
    public static void set(View view, LifecycleOwner lifecycleOwner) {
        view.setTag(R$id.view_tree_lifecycle_owner, lifecycleOwner);
    }
}
