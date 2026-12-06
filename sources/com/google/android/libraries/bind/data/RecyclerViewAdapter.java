package com.google.android.libraries.bind.data;

import android.support.v7.widget.BindViewHolder;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.libraries.bind.async.JankLock;
import com.google.android.libraries.bind.card.EditableCardGroup;
import com.google.android.libraries.bind.logging.Logd;
import com.google.android.libraries.bind.util.Util;
import java.util.Locale;

/* loaded from: classes.dex */
public class RecyclerViewAdapter extends RecyclerView.Adapter<BindViewHolder> {
    private static final Logd LOGD = Logd.get(RecyclerViewAdapter.class);
    private boolean allowDiffDataChanges;
    private DataList dataList;
    private boolean dataListRegistered;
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

    /* loaded from: classes.dex */
    public interface InflationProvider {
        View createView(ViewGroup viewGroup, int i);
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
        };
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

    protected void bindView(BindViewHolder bindViewHolder, Data data, int i) {
        Util.checkPrecondition(bindViewHolder != null, "view can't be null");
        View view = bindViewHolder.itemView;
        ViewBindingManager<?> viewBinder = data.viewBinder();
        if (viewBinder != null) {
            viewBinder.bind(bindViewHolder, data);
        } else if (!(view instanceof DataView)) {
            throw new IllegalStateException(String.format(Locale.US, "Unable to bind View that does not extend DataView. View class: %s, Data: %s", view.getClass(), data.toString()));
        } else {
            ((DataView) view).onDataUpdated(data);
            LOGD.d("Binding at pos: %s with data: %s", Integer.valueOf(i), data);
            if ((view instanceof BindingViewGroup) && data.containsKey(EditableCardGroup.DK_EDITABLE_CARD_GROUP)) {
                ((BindingViewGroup) view).setCardGroup((EditableCardGroup) data.get(EditableCardGroup.DK_EDITABLE_CARD_GROUP));
            }
        }
    }

    public int findPositionForId(Object obj) {
        Snapshot snapshot = this.snapshot;
        if (snapshot == null) {
            return -1;
        }
        return snapshot.findPositionForPrimaryValue(obj);
    }

    public Object getDataId(int i) {
        Snapshot snapshot = this.snapshot;
        if (snapshot == null) {
            return null;
        }
        return snapshot.getItemId(i);
    }

    public final Data getItem(int i) {
        if (showOutOfBandView()) {
            return null;
        }
        return this.snapshot.getData(i);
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
    public long getItemId(int i) {
        if (showLoadingView()) {
            return Long.MAX_VALUE;
        }
        if (showEmptyView()) {
            return 9223372036854775806L;
        }
        if (showErrorView()) {
            return 9223372036854775805L;
        }
        return AdapterHelper.objectToLong(this.snapshot.getItemId(i));
    }

    public int getItemLayoutResId(int i) {
        if (showOutOfBandView()) {
            return outOfBandViewProvider().getViewResourceId();
        }
        Data item = getItem(i);
        if (item != null) {
            Integer valueOf = item.viewBinder() != null ? Integer.valueOf(item.viewBinder().viewModel.layoutResId()) : item.getAsInteger(BindAdapter.DK_VIEW_RES_ID);
            if (valueOf == null) {
                String valueOf2 = String.valueOf(item.toString());
                throw new IllegalArgumentException(valueOf2.length() != 0 ? "All Data must contain key BindAdapter.DK_VIEW_RES_ID. Data: ".concat(valueOf2) : new String("All Data must contain key BindAdapter.DK_VIEW_RES_ID. Data: "));
            }
            return valueOf.intValue();
        }
        throw new IllegalStateException(new StringBuilder(40).append("Null Data found at position: ").append(i).toString());
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return getItemLayoutResId(i);
    }

    public final boolean hasRefreshedOnce() {
        Snapshot snapshot;
        DataList dataList = this.dataList;
        return (dataList == null || (snapshot = this.snapshot) == null || !dataList.isSnapshotValid(snapshot)) ? false : true;
    }

    protected boolean isLoading() {
        return (this.dataList == null || !hasRefreshedOnce()) && !showErrorView();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final void onBindViewHolder(BindViewHolder bindViewHolder, int i) {
        View view = bindViewHolder.itemView;
        Data item = getItem(i);
        if (view == null) {
            throw new NullPointerException("Adapter received a null View during binding.");
        }
        if (showOutOfBandView()) {
            outOfBandViewProvider().onBindView(view, i);
        } else if (item == null) {
            throw new NullPointerException("Adapter received a null Data during binding.");
        } else {
            Util.checkPrecondition(!item.isPlaceholder(), "Placeholder data cannot be rendered.");
            bindView(bindViewHolder, item, i);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final BindViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        JankLock.global.pauseTemporarily(75L);
        try {
            InflationProvider inflationProvider = this.inflationProvider;
            View createView = inflationProvider != null ? inflationProvider.createView(viewGroup, i) : null;
            if (createView == null) {
                createView = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
            }
            return new BindViewHolder(createView);
        } catch (Exception e) {
            LOGD.e("Unable to inflate view %s", Util.getResourceName(i));
            throw e;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(BindViewHolder bindViewHolder) {
        View view = bindViewHolder.itemView;
        bindViewHolder.onRecycled();
        if (view instanceof DataView) {
            ((DataView) view).onDataUpdated(null);
            if (view instanceof BindingViewGroup) {
                ((BindingViewGroup) view).setCardGroup(null);
            }
        }
        super.onViewRecycled((RecyclerViewAdapter) bindViewHolder);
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

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void registerAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
        updateDataListRegistration();
    }

    protected boolean showEmptyView() {
        Snapshot snapshot;
        return this.supportsEmptyView && !(((snapshot = this.snapshot) != null && !snapshot.isEmpty()) || showLoadingView() || showErrorView());
    }

    protected boolean showErrorView() {
        Snapshot snapshot;
        return this.supportsErrorView && (snapshot = this.snapshot) != null && snapshot.hasException();
    }

    protected boolean showLoadingView() {
        return this.supportsLoadingView && isLoading();
    }

    protected final boolean showOutOfBandView() {
        return showLoadingView() || showEmptyView() || showErrorView();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.unregisterAdapterDataObserver(adapterDataObserver);
        updateDataListRegistration();
    }
}
