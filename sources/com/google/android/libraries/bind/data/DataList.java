package com.google.android.libraries.bind.data;

import com.google.android.libraries.bind.async.AsyncUtil;
import com.google.android.libraries.bind.logging.Logd;
import com.google.android.libraries.bind.util.Util;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public class DataList {
    private static final Map<String, Integer> dataListCounter;
    private static DebugCallback debugCallback;
    private static boolean debugCounterEnabled = false;
    private static Timer logTimer;
    private RefreshTask currentRefreshTask;
    private boolean dataDirty;
    private CopyOnWriteArraySet<DataListListener> dataListListeners;
    private int dataVersion;
    private boolean hasPendingPropagatedRefresh;
    private final Snapshot invalidSnapshot;
    private boolean isAutoRefreshing;
    protected Logd logd;
    private final PriorityDataObservable observable;
    protected final int primaryKey;
    private boolean propagatingRefreshEnabled;
    private boolean registeredForInvalidation;
    private Snapshot snapshot;
    protected boolean stopAutoRefreshAfterRefresh;

    /* loaded from: classes.dex */
    public interface DataListListener {
        void onDataListRegisteredForInvalidation();

        void onDataListUnregisteredForInvalidation();
    }

    /* loaded from: classes.dex */
    public interface DebugCallback {
        void onDataListLeaked(DataList dataList, PriorityDataObservable observable);
    }

    static /* synthetic */ String access$000() {
        return dumpDataLists();
    }

    static {
        if (0 != 0) {
            if (logTimer == null) {
                logTimer = new Timer("DataList counter debug");
            }
            logTimer.scheduleAtFixedRate(new TimerTask() { // from class: com.google.android.libraries.bind.data.DataList.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Logd logd = Logd.get(DataList.class);
                    logd.ii("**************", new Object[0]);
                    logd.ii(DataList.access$000(), new Object[0]);
                }
            }, 5000L, 5000L);
        }
        dataListCounter = new HashMap();
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = getClass().getName();
        }
        Locale locale = Locale.US;
        Object[] objArr = new Object[4];
        objArr[0] = simpleName;
        objArr[1] = Data.keyName(this.primaryKey);
        objArr[2] = Integer.valueOf(this.snapshot.getCount());
        objArr[3] = didLastRefreshFail() ? this.snapshot.getException().getMessage() : "no";
        return String.format(locale, "%s - primaryKey: %s, size: %d, exception: %s", objArr);
    }

    public String toReadableString() {
        String simpleName = getClass().getSimpleName();
        if (simpleName.isEmpty()) {
            return getClass().getName();
        }
        return simpleName;
    }

    protected Logd logd() {
        if (this.logd == null) {
            this.logd = Logd.get(getClass());
        }
        return this.logd;
    }

    public void invalidateData() {
        invalidateData(false, 1);
    }

    public void invalidateData(boolean clearList, int refreshPriority) {
        checkMainThread();
        logd().ii("invalidateData(clearList=%b, priority=%d)", Boolean.valueOf(clearList), Integer.valueOf(refreshPriority));
        if (clearList) {
            update(null, DataChange.INVALIDATION);
        }
        setDirty(true);
        if (this.isAutoRefreshing && hasDataSetObservers()) {
            refresh(refreshPriority);
        }
    }

    public int getCount() {
        checkMainThread();
        return this.snapshot.getCount();
    }

    public Data getData(int position) {
        checkMainThread();
        return this.snapshot.getData(position);
    }

    public boolean isEmpty() {
        checkMainThread();
        return this.snapshot.isEmpty();
    }

    public Snapshot getSnapshot() {
        checkMainThread();
        return this.snapshot;
    }

    public void registerDataObserver(DataObserver observer) {
        registerDataObserver(observer, 0, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void registerDataObserver(DataObserver observer, int priority, boolean disallowRefreshOnRegister) {
        checkMainThread();
        if (this.observable.add(observer, priority)) {
            registerForInvalidation(disallowRefreshOnRegister);
        }
        logd().d("registerDataSetObserver - count: %d, registeredForInvalidation: %b", Integer.valueOf(this.observable.size()), Boolean.valueOf(this.registeredForInvalidation));
    }

    public void unregisterDataObserver(DataObserver observer) {
        checkMainThread();
        if (this.observable.remove(observer)) {
            unregisterForInvalidation();
            stopRefreshTask();
        }
        logd().d("unregisterDataSetObserver - count: %d, registeredForInvalidation: %b", Integer.valueOf(this.observable.size()), Boolean.valueOf(this.registeredForInvalidation));
    }

    public boolean hasDataSetObservers() {
        return this.observable.size() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMinimumDetailLevel() {
        return this.observable.getMinimumDetailLevel();
    }

    public boolean isDirty() {
        return this.dataDirty;
    }

    protected void setDirty(boolean dirty) {
        this.dataDirty = dirty;
    }

    private void registerForInvalidation(boolean disallowRefreshOnRegister) {
        logd().d("registerForInvalidation", new Object[0]);
        Util.checkPrecondition(!this.registeredForInvalidation);
        this.registeredForInvalidation = true;
        onRegisterForInvalidation(disallowRefreshOnRegister);
        if (isDirty() && !disallowRefreshOnRegister && (this.isAutoRefreshing || !hasRefreshedOnce())) {
            refresh(0);
        }
        Iterator<DataListListener> it = this.dataListListeners.iterator();
        while (it.hasNext()) {
            it.next().onDataListRegisteredForInvalidation();
        }
    }

    private void unregisterForInvalidation() {
        logd().d("unregisterForInvalidation", new Object[0]);
        Util.checkPrecondition(this.registeredForInvalidation);
        this.registeredForInvalidation = false;
        onUnregisterForInvalidation();
        Iterator<DataListListener> it = this.dataListListeners.iterator();
        while (it.hasNext()) {
            it.next().onDataListUnregisteredForInvalidation();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onRegisterForInvalidation(boolean disallowRefreshOnRegister) {
        onRegisterForInvalidation();
    }

    protected void onRegisterForInvalidation() {
    }

    protected void onUnregisterForInvalidation() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int[] equalityFields() {
        return null;
    }

    public void update(Snapshot newSnapshot, DataChange change) {
        update(newSnapshot, change, null);
    }

    protected void update(Snapshot newSnapshot, DataChange change, Integer optNewDataVersion) {
        update(newSnapshot, change, optNewDataVersion, null);
    }

    protected void update(Snapshot newSnapshot, DataChange change, Integer optNewDataVersion, Runnable optPreNotifyRunnable) {
        checkMainThread();
        if (newSnapshot == null) {
            newSnapshot = this.invalidSnapshot;
        }
        setDirty(newSnapshot.hasException());
        boolean z = newSnapshot == this.invalidSnapshot;
        boolean z2 = this.snapshot.hasException() || newSnapshot.hasException();
        if (z && this.snapshot == this.invalidSnapshot && !z2) {
            if (optPreNotifyRunnable != null) {
                optPreNotifyRunnable.run();
                return;
            }
            return;
        }
        this.snapshot = newSnapshot;
        this.dataVersion = optNewDataVersion == null ? this.dataVersion + 1 : optNewDataVersion.intValue();
        if (optPreNotifyRunnable != null) {
            optPreNotifyRunnable.run();
        }
        notifyDataChanged(change);
        if (this.propagatingRefreshEnabled && this.hasPendingPropagatedRefresh) {
            this.hasPendingPropagatedRefresh = false;
            invalidateData();
        }
        if (!z && this.stopAutoRefreshAfterRefresh) {
            stopAutoRefresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void postRefresh(final RefreshTask refreshTask, final Snapshot snapshot, final DataChange change, final Integer optDataVersion, final Runnable optPreNotifyRunnable) {
        Runnable runnable = new Runnable(this, refreshTask, snapshot, change, optDataVersion, optPreNotifyRunnable) { // from class: com.google.android.libraries.bind.data.DataList$$Lambda$0
            private final DataList arg$1;
            private final RefreshTask arg$2;
            private final Snapshot arg$3;
            private final DataChange arg$4;
            private final Integer arg$5;
            private final Runnable arg$6;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = refreshTask;
                this.arg$3 = snapshot;
                this.arg$4 = change;
                this.arg$5 = optDataVersion;
                this.arg$6 = optPreNotifyRunnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$postRefresh$0$DataList(this.arg$2, this.arg$3, this.arg$4, this.arg$5, this.arg$6);
            }
        };
        if (AsyncUtil.isMainThread()) {
            runnable.run();
        } else {
            AsyncUtil.mainThreadHandler().post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$postRefresh$0$DataList(RefreshTask refreshTask, Snapshot snapshot, DataChange dataChange, Integer num, Runnable runnable) {
        if (refreshTask == this.currentRefreshTask) {
            this.currentRefreshTask = null;
            update(snapshot, dataChange, num, runnable);
            return;
        }
        logd().ii("Ignoring stale refresh task. Old: %s New: %s", refreshTask, this.currentRefreshTask);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void postCancelledRefresh() {
        Runnable runnable = new Runnable(this) { // from class: com.google.android.libraries.bind.data.DataList$$Lambda$1
            private final DataList arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$postCancelledRefresh$1$DataList();
            }
        };
        if (AsyncUtil.isMainThread()) {
            runnable.run();
        } else {
            AsyncUtil.mainThreadHandler().post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$postCancelledRefresh$1$DataList() {
        if (this.propagatingRefreshEnabled) {
            this.currentRefreshTask = null;
            if (this.hasPendingPropagatedRefresh) {
                this.hasPendingPropagatedRefresh = false;
                invalidateData();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int dataVersion() {
        return this.dataVersion;
    }

    private void notifyDataChanged(DataChange change) {
        logd().d("notifyDataChanged", new Object[0]);
        this.observable.notifyDataChanged(change);
    }

    public boolean hasRefreshedOnce() {
        checkMainThread();
        return this.snapshot != this.invalidSnapshot;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isSnapshotValid(Snapshot snapshot) {
        return snapshot != this.invalidSnapshot;
    }

    public boolean didLastRefreshFail() {
        return this.snapshot.hasException();
    }

    public DataException lastRefreshException() {
        return this.snapshot.getException();
    }

    public DataList stopAutoRefresh() {
        checkMainThread();
        logd().d("stopAutoRefresh", new Object[0]);
        this.isAutoRefreshing = false;
        return this;
    }

    public void refresh(int refreshPriority) {
        checkMainThread();
        logd().d("refresh", new Object[0]);
        startRefreshTask(refreshPriority);
    }

    private void startRefreshTask(final int refreshPriority) {
        logd().d("startRefreshTask", new Object[0]);
        checkMainThread();
        RefreshTask refreshTask = this.currentRefreshTask;
        if (refreshTask != null && (refreshTask.swallowInvalidation(refreshPriority) || this.propagatingRefreshEnabled)) {
            if (this.propagatingRefreshEnabled) {
                this.hasPendingPropagatedRefresh = true;
                return;
            } else {
                logd().ii("Swallowing request to refresh with lower priority %s", Integer.valueOf(refreshPriority));
                return;
            }
        }
        stopRefreshTask();
        RefreshTask makeRefreshTask = makeRefreshTask(refreshPriority);
        this.currentRefreshTask = makeRefreshTask;
        if (makeRefreshTask == null) {
            logd().d("no refresh task", new Object[0]);
            setDirty(!hasRefreshedOnce());
            return;
        }
        makeRefreshTask.execute();
    }

    private void stopRefreshTask() {
        checkMainThread();
        logd().d("stopRefreshTask", new Object[0]);
        RefreshTask refreshTask = this.currentRefreshTask;
        if (refreshTask != null) {
            refreshTask.cancel();
            this.currentRefreshTask = null;
        }
    }

    protected RefreshTask makeRefreshTask(int refreshPriority) {
        return null;
    }

    void checkMainThread() {
        AsyncUtil.checkMainThread();
    }

    protected void finalize() throws Throwable {
        if (debugCounterEnabled) {
            String readableString = toReadableString();
            synchronized (dataListCounter) {
                Integer num = dataListCounter.get(readableString);
                if (num == null) {
                    logd().w("Unable to track datalist %s", readableString);
                } else if (num.intValue() == 1) {
                    dataListCounter.remove(readableString);
                } else {
                    dataListCounter.put(readableString, Integer.valueOf(num.intValue() - 1));
                }
            }
        }
        if (this.registeredForInvalidation || this.observable.size() > 0) {
            logd().e("Leaked datalist", new Object[0]);
            logd().e("  Observables: %s", this.observable);
            DebugCallback debugCallback2 = debugCallback;
            if (debugCallback2 != null) {
                debugCallback2.onDataListLeaked(this, this.observable);
            }
        }
        super.finalize();
    }

    private static String dumpDataLists() {
        return dumpDataLists(1);
    }

    public static String dumpDataLists(int minInstanceThreshold) {
        Util.checkPrecondition(debugCounterEnabled);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            System.gc();
        }
        synchronized (dataListCounter) {
            for (Map.Entry<String, Integer> entry : dataListCounter.entrySet()) {
                String key = entry.getKey();
                if (entry.getValue().intValue() > minInstanceThreshold) {
                    sb.append("  ");
                    sb.append(key);
                    sb.append(": ");
                    sb.append(entry.getValue());
                    sb.append("\n");
                }
                i += entry.getValue().intValue();
            }
        }
        sb.append("Total: ");
        sb.append(i);
        return sb.toString();
    }
}
