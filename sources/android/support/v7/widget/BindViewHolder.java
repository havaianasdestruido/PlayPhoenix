package android.support.v7.widget;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.google.android.libraries.bind.util.Util;
import java.util.List;

/* loaded from: classes.dex */
public class BindViewHolder extends RecyclerView.ViewHolder {
    private List<Runnable> runOnRecycleRunnables;

    public BindViewHolder(View view) {
        super(view);
    }

    public void onRecycled() {
        List<Runnable> list = this.runOnRecycleRunnables;
        if (list != null) {
            for (Runnable runnable : list) {
                runnable.run();
            }
            this.runOnRecycleRunnables.clear();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ViewHolder
    public String toString() {
        String viewHolder = super.toString();
        String resourceName = Util.getResourceName(this.mItemViewType);
        return new StringBuilder(String.valueOf(viewHolder).length() + 12 + String.valueOf(resourceName).length()).append(viewHolder).append(" ViewResId: ").append(resourceName).toString();
    }
}
