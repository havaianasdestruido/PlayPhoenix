package com.google.android.libraries.bind.data;

import com.google.android.libraries.bind.async.Queue;
import com.google.android.libraries.bind.async.Queues;
import com.google.android.libraries.bind.logging.Logd;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class FilteredDataList extends DataList {
    private static final Logd LOGD = Logd.get(FilteredDataList.class);
    private int currentSourceDataVersion;
    private int[] equalityFields = null;
    protected Filter filter = null;
    private DataObserver refreshObserver = null;
    protected DataList sourceList = null;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.libraries.bind.data.DataList
    public int[] equalityFields() {
        return this.equalityFields;
    }

    @Override // com.google.android.libraries.bind.data.DataList
    public void refresh(int refreshPriority) {
        Filter filter;
        if (this.sourceList.hasRefreshedOnce() || this.sourceList.didLastRefreshFail() || ((filter = this.filter) != null && filter.allowInvalidSourceList())) {
            super.refresh(refreshPriority);
        } else {
            update(null, DataChange.INVALIDATION);
        }
    }

    @Override // com.google.android.libraries.bind.data.DataList
    public boolean isDirty() {
        return super.isDirty() || this.sourceList.dataVersion() != this.currentSourceDataVersion;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.libraries.bind.data.DataList
    public void onRegisterForInvalidation(boolean disallowRefreshOnRegister) {
        super.onRegisterForInvalidation(disallowRefreshOnRegister);
        DataList dataList = this.sourceList;
        DataObserver dataObserver = this.refreshObserver;
        Filter filter = this.filter;
        dataList.registerDataObserver(dataObserver, filter == null ? 0 : filter.filterPriority(), disallowRefreshOnRegister);
    }

    @Override // com.google.android.libraries.bind.data.DataList
    protected void onUnregisterForInvalidation() {
        this.sourceList.unregisterDataObserver(this.refreshObserver);
    }

    @Override // com.google.android.libraries.bind.data.DataList
    public String toString() {
        return super.toString() + "\n\nParent:" + this.sourceList.toString();
    }

    @Override // com.google.android.libraries.bind.data.DataList
    protected RefreshTask makeRefreshTask(int refreshPriority) {
        return new FilterRefreshTask(this, this.sourceList.didLastRefreshFail() ? Queues.BIND_IMMEDIATE : Queues.BIND_CPU, this.filter, this.sourceList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.libraries.bind.data.DataList
    public int getMinimumDetailLevel() {
        return Math.max(super.getMinimumDetailLevel(), this.sourceList.getMinimumDetailLevel());
    }

    @Override // com.google.android.libraries.bind.data.DataList
    public String toReadableString() {
        Filter filter = this.filter;
        if (filter != null) {
            return toReadableString(filter);
        }
        return super.toReadableString();
    }

    static String toReadableString(Filter filter) {
        if (filter != null) {
            Class<?> cls = filter.getClass();
            return cls.getEnclosingClass() != null ? cls.getName() : cls.getSimpleName();
        }
        return null;
    }

    /* loaded from: classes.dex */
    static class FilterRefreshTask extends RefreshTask {
        protected final Filter filter;
        final int newSourceDataVersion;
        final DataException sourceException;
        final Snapshot sourceSnapshot;

        FilterRefreshTask(DataList dataList, Queue fallbackQueue, Filter filter, DataList sourceList) {
            super(dataList, filter != null ? filter.executor() : fallbackQueue);
            this.sourceSnapshot = sourceList.getSnapshot();
            this.newSourceDataVersion = sourceList.dataVersion();
            this.sourceException = sourceList.lastRefreshException();
            this.filter = filter;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.libraries.bind.data.RefreshTask
        public void onPreExecute() {
            super.onPreExecute();
            Filter filter = this.filter;
            if (filter != null) {
                filter.onPreFilter(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.libraries.bind.data.RefreshTask
        public void onPostExecute() {
            super.onPostExecute();
            Filter filter = this.filter;
            if (filter != null) {
                filter.onPostFilter(this);
            }
        }

        protected List<Data> getSourceData() {
            Filter filter = this.filter;
            if (filter != null && filter.getReadWriteBehaviorType() == 1) {
                FilteredDataList.LOGD.ii("Cloning list %s with filter %s", getClass().getSimpleName(), this.filter.getClass().getName());
                return this.sourceSnapshot.cloneList();
            }
            return this.sourceSnapshot.list;
        }

        @Override // com.google.android.libraries.bind.data.RefreshTask
        protected List<Data> getFreshData() throws DataException {
            DataException dataException = this.sourceException;
            if (dataException == null) {
                List<Data> sourceData = getSourceData();
                if (isCancelled()) {
                    return null;
                }
                if (this.filter == null) {
                    return sourceData;
                }
                ArrayList arrayList = new ArrayList(sourceData.size());
                for (Data data : sourceData) {
                    if (this.filter.load(data, this)) {
                        if (this.filter.getReadWriteBehaviorType() == 2 && this.filter.makeWritable(data, this)) {
                            data = this.filter.transform(data.copy(), this);
                        }
                        arrayList.add(data);
                    }
                }
                if (isCancelled()) {
                    return null;
                }
                return this.filter.transform(arrayList, this);
            }
            throw dataException;
        }

        @Override // com.google.android.libraries.bind.data.RefreshTask
        protected void postRefresh(Snapshot snapshot, DataChange change) {
            this.dataList.postRefresh(this, snapshot, change, Integer.valueOf(this.newSourceDataVersion), getOnPostRefreshRunnable());
        }
    }
}
