package com.google.android.libraries.bind.data;

import android.support.v7.widget.BindViewHolder;
import com.google.android.libraries.bind.data.ViewModel;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.List;

/* loaded from: classes.dex */
public final class ViewBindingManager<T extends ViewModel> {
    private List<ViewBinder<T>> viewBinders = null;
    T viewModel = null;

    public void bind(BindViewHolder viewHolder, @Deprecated Data data) {
        Preconditions.checkArgument(viewHolder.itemView instanceof BindingViewGroup);
        ((BindingViewGroup) viewHolder.itemView).setData(data);
        for (ViewBinder<T> viewBinder : this.viewBinders) {
            viewBinder.bind(viewHolder, this.viewModel, data);
        }
    }

    public int hashCode() {
        return Objects.hashCode(this.viewModel);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof ViewBindingManager) && Objects.equal(this.viewModel, ((ViewBindingManager) obj).viewModel));
    }
}
