package android.arch.lifecycle;

import android.arch.lifecycle.viewmodel.R$id;
import android.view.View;

/* loaded from: classes.dex */
public class ViewTreeViewModelStoreOwner {
    public static void set(View view, ViewModelStoreOwner viewModelStoreOwner) {
        view.setTag(R$id.view_tree_view_model_store_owner, viewModelStoreOwner);
    }
}
