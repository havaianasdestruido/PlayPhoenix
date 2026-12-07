package com.google.android.libraries.bind.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class PriorityDataObservable {
    private final List<ObserverEntry> observerEntries = new ArrayList();
    private int minimumDetailLevel = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ObserverEntry implements Comparable<ObserverEntry> {
        public final DataObserver observer;
        public final int priority;

        public ObserverEntry(DataObserver observer, int priority) {
            this.observer = observer;
            this.priority = priority;
        }

        @Override // java.lang.Comparable
        public int compareTo(ObserverEntry other) {
            int i = this.priority;
            int i2 = other.priority;
            if (i > i2) {
                return 1;
            }
            return i < i2 ? -1 : 0;
        }
    }

    public boolean add(DataObserver observer, int priority) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer is null");
        }
        boolean isEmpty = this.observerEntries.isEmpty();
        this.observerEntries.add(new ObserverEntry(observer, priority));
        Collections.sort(this.observerEntries);
        if (observer.detailLevel > this.minimumDetailLevel) {
            this.minimumDetailLevel = observer.detailLevel;
        }
        return isEmpty;
    }

    public boolean remove(DataObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("Observer is null");
        }
        if (this.observerEntries.isEmpty()) {
            return false;
        }
        this.minimumDetailLevel = 0;
        for (int i = 0; i < this.observerEntries.size(); i++) {
            DataObserver dataObserver = this.observerEntries.get(i).observer;
            if (dataObserver == observer) {
                this.observerEntries.remove(i);
            } else if (dataObserver.detailLevel > this.minimumDetailLevel) {
                this.minimumDetailLevel = dataObserver.detailLevel;
            }
        }
        return this.observerEntries.isEmpty();
    }

    public void notifyDataChanged(DataChange change) {
        for (ObserverEntry observerEntry : (Iterable<ObserverEntry>) (Iterable) (new ArrayList(this.observerEntries))) {
            observerEntry.observer.onDataChanged(change);
        }
    }

    public int size() {
        return this.observerEntries.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMinimumDetailLevel() {
        return this.minimumDetailLevel;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "  observers count: %d\n", Integer.valueOf(size())));
        for (ObserverEntry observerEntry : this.observerEntries) {
            sb.append("    ");
            sb.append(observerEntry.observer.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
