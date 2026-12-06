package com.google.android.libraries.bind.data;

import android.support.v7.widget.BindViewHolder;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.libraries.bind.async.AsyncUtil;
import com.google.android.libraries.bind.async.JankLock;
import com.google.android.libraries.bind.card.EditableCardGroup;
import com.google.android.libraries.bind.logging.Logd;
import com.google.android.libraries.bind.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class RecyclerViewAdapter extends RecyclerView.Adapter<BindViewHolder> {
    private static final Logd LOGD = Logd.get(RecyclerViewAdapter.class);
    private boolean allowDiffDataChanges;
    private DataList dataList;
    private boolean dataListRegistered;
    private ArrayList<Diff> diffsWhilePaused;
    private ViewProvider emptyViewProvider;
    private ViewProvider errorViewProvider;
    private final InflationProvider inflationProvider;
    private boolean isPaused;
    private ViewProvider loadingViewProvider;
    private final PriorityDataObservable observable;
    private final DataObserver observer;
    private Snapshot snapshot;
    private boolean supportsEmptyView;
    private boolean supportsErrorView;
    private boolean supportsLoadingView;
    private boolean wasInvalidatedWhilePaused;

    /* loaded from: classes.dex */
    public interface InflationProvider {
        View createView(ViewGroup parent, int layoutResId);
    }

    public RecyclerViewAdapter() {
        this(null);
    }

    public RecyclerViewAdapter(InflationProvider inflationProvider) {
        this.loadingViewProvider = ViewProvider.DEFAULT_LOADING_VIEW_PROVIDER;
        this.emptyViewProvider = ViewProvider.DEFAULT_EMPTY_VIEW_PROVIDER;
        this.errorViewProvider = ViewProvider.DEFAULT_ERROR_VIEW_PROVIDER;
        this.supportsLoadingView = true;
        this.supportsEmptyView = true;
        this.supportsErrorView = true;
        this.observable = new PriorityDataObservable();
        this.allowDiffDataChanges = true;
        super.setHasStableIds(true);
        this.inflationProvider = inflationProvider;
        this.observer = new DataObserver(1) { // from class: com.google.android.libraries.bind.data.RecyclerViewAdapter.1
            @Override // com.google.android.libraries.bind.data.DataObserver
            public void onDataChanged(DataChange change) {
                RecyclerViewAdapter.this.onDataSetChanged(change);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataSetChanged(DataChange dataChange) {
        AsyncUtil.checkMainThread();
        if (this.isPaused) {
            if (dataChange.diffs != null && !this.wasInvalidatedWhilePaused) {
                this.diffsWhilePaused.addAll(dataChange.diffs);
            } else {
                this.wasInvalidatedWhilePaused = true;
            }
        } else {
            boolean showOutOfBandView = showOutOfBandView();
            this.snapshot = this.dataList.getSnapshot();
            if (dataChange.diffs != null && allowDiffDataChanges() && !showOutOfBandView && !showOutOfBandView()) {
                onDataSetChanged(dataChange.diffs);
            } else {
                LOGD.ii("Adapter falls back to generic notifyDataSetChanged() with %s", dataChange);
                notifyDataSetChanged();
            }
        }
        notifyExternalObservers(dataChange);
    }

    protected boolean allowDiffDataChanges() {
        return this.allowDiffDataChanges;
    }

    private void notifyExternalObservers(DataChange dataChange) {
        if (this.observable.size() != 0) {
            this.observable.notifyDataChanged(dataChange);
        }
    }

    private void onDataSetChanged(List<Diff> diffs) {
        AsyncUtil.checkMainThread();
        for (Diff diff : diffs) {
            int i = diff.type;
            if (i == 0) {
                notifyItemRangeRemoved(diff.startPosition, diff.getNumItems());
            } else if (i == 1) {
                notifyItemRangeInserted(diff.startPosition, diff.getNumItems());
            } else if (i == 2) {
                notifyItemMoved(diff.startPosition, diff.endPosition);
            } else if (i == 3) {
                notifyItemRangeChanged(diff.startPosition, diff.getNumItems());
            } else {
                throw new IllegalArgumentException("Unknown Diff type.");
            }
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final BindViewHolder onCreateViewHolder(ViewGroup parent, int layoutResId) {
        JankLock.global.pauseTemporarily(75L);
        View view = null;
        try {
            if (this.inflationProvider != null) {
                view = this.inflationProvider.createView(parent, layoutResId);
            }
            if (view == null) {
                view = LayoutInflater.from(parent.getContext()).inflate(layoutResId, parent, false);
            }
            return new BindViewHolder(view);
        } catch (Exception e) {
            LOGD.e("Unable to inflate view %s", Util.getResourceName(layoutResId));
            throw e;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final void onBindViewHolder(BindViewHolder bindViewHolder, int position) {
        View view = bindViewHolder.itemView;
        Data item = getItem(position);
        if (view == null) {
            throw new NullPointerException("Adapter received a null View during binding.");
        }
        if (showOutOfBandView()) {
            outOfBandViewProvider().onBindView(view, position);
        } else if (item == null) {
            throw new NullPointerException("Adapter received a null Data during binding.");
        } else {
            Util.checkPrecondition(!item.isPlaceholder(), "Placeholder data cannot be rendered.");
            bindView(bindViewHolder, item, position);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void bindView(BindViewHolder viewHolder, Data data, int position) {
        Util.checkPrecondition(viewHolder != null, "view can't be null");
        View view = viewHolder.itemView;
        ViewBindingManager<?> viewBinder = data.viewBinder();
        if (viewBinder != null) {
            viewBinder.bind(viewHolder, data);
        } else if (view instanceof DataView) {
            ((DataView) view).onDataUpdated(data);
            LOGD.d("Binding at pos: %s with data: %s", Integer.valueOf(position), data);
            if ((view instanceof BindingViewGroup) && data.containsKey(EditableCardGroup.DK_EDITABLE_CARD_GROUP)) {
                ((BindingViewGroup) view).setCardGroup((EditableCardGroup) data.get(EditableCardGroup.DK_EDITABLE_CARD_GROUP));
            }
        } else {
            throw new IllegalStateException(String.format(Locale.US, "Unable to bind View that does not extend DataView. View class: %s, Data: %s", view.getClass(), data.toString()));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(BindViewHolder holder) {
        View view = holder.itemView;
        holder.onRecycled();
        if (view instanceof DataView) {
            ((DataView) view).onDataUpdated(null);
            if (view instanceof BindingViewGroup) {
                ((BindingViewGroup) view).setCardGroup(null);
            }
        }
        super.onViewRecycled((RecyclerViewAdapter) holder);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (showOutOfBandView()) {
            return 1;
        }
        Snapshot snapshot = this.snapshot;
        if (snapshot == null) {
            return 0;
        }
        return snapshot.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final int getItemViewType(int position) {
        return getItemLayoutResId(position);
    }

    public int getItemLayoutResId(int position) {
        Integer asInteger;
        if (showOutOfBandView()) {
            return outOfBandViewProvider().getViewResourceId();
        }
        Data item = getItem(position);
        if (item == null) {
            StringBuilder sb = new StringBuilder(40);
            sb.append("Null Data found at position: ");
            sb.append(position);
            throw new IllegalStateException(sb.toString());
        }
        if (item.viewBinder() != null) {
            asInteger = Integer.valueOf(item.viewBinder().viewModel.layoutResId());
        } else {
            asInteger = item.getAsInteger(BindAdapter.DK_VIEW_RES_ID);
        }
        if (asInteger == null) {
            String valueOf = String.valueOf(item.toString());
            throw new IllegalArgumentException(valueOf.length() != 0 ? "All Data must contain key BindAdapter.DK_VIEW_RES_ID. Data: ".concat(valueOf) : new String("All Data must contain key BindAdapter.DK_VIEW_RES_ID. Data: "));
        }
        return asInteger.intValue();
    }

    public final Data getItem(int position) {
        if (showOutOfBandView()) {
            return null;
        }
        return this.snapshot.getData(position);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        if (showLoadingView()) {
            return Long.MAX_VALUE;
        }
        if (showEmptyView()) {
            return 9223372036854775806L;
        }
        if (showErrorView()) {
            return 9223372036854775805L;
        }
        return AdapterHelper.objectToLong(this.snapshot.getItemId(position));
    }

    public Object getDataId(int position) {
        Snapshot snapshot = this.snapshot;
        if (snapshot == null) {
            return null;
        }
        return snapshot.getItemId(position);
    }

    public int findPositionForId(Object cardId) {
        Snapshot snapshot = this.snapshot;
        if (snapshot == null) {
            return -1;
        }
        return snapshot.findPositionForPrimaryValue(cardId);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void registerAdapterDataObserver(RecyclerView.AdapterDataObserver observer) {
        super.registerAdapterDataObserver(observer);
        updateDataListRegistration();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver observer) {
        super.unregisterAdapterDataObserver(observer);
        updateDataListRegistration();
    }

    private boolean updateDataListRegistration() {
        if (this.dataList == null) {
            return false;
        }
        if (hasObservers() && !this.dataListRegistered && !this.isPaused) {
            this.dataList.registerDataObserver(this.observer);
            this.snapshot = this.dataList.getSnapshot();
            this.dataListRegistered = true;
        } else if ((!hasObservers() || this.isPaused) && this.dataListRegistered) {
            this.dataList.unregisterDataObserver(this.observer);
            this.dataListRegistered = false;
        }
        return true;
    }

    protected final boolean showOutOfBandView() {
        return showLoadingView() || showEmptyView() || showErrorView();
    }

    protected final ViewProvider outOfBandViewProvider() {
        if (showLoadingView()) {
            return this.loadingViewProvider;
        }
        if (showEmptyView()) {
            return this.emptyViewProvider;
        }
        if (showErrorView()) {
            return this.errorViewProvider;
        }
        return null;
    }

    protected boolean isLoading() {
        return (this.dataList == null || !hasRefreshedOnce()) && !showErrorView();
    }

    protected boolean showLoadingView() {
        return this.supportsLoadingView && isLoading();
    }

    protected boolean showEmptyView() {
        Snapshot snapshot;
        return this.supportsEmptyView && !(((snapshot = this.snapshot) != null && !snapshot.isEmpty()) || showLoadingView() || showErrorView());
    }

    protected boolean showErrorView() {
        Snapshot snapshot;
        return this.supportsErrorView && (snapshot = this.snapshot) != null && snapshot.hasException();
    }

    public final boolean hasRefreshedOnce() {
        Snapshot snapshot;
        DataList dataList = this.dataList;
        return (dataList == null || (snapshot = this.snapshot) == null || !dataList.isSnapshotValid(snapshot)) ? false : true;
    }
}
