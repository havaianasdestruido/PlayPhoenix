package com.google.android.libraries.bind.data;

import com.google.android.libraries.bind.util.Util;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DataChange {
    public final boolean affectsPrimaryKey;
    final List<Diff> diffs;
    public final boolean hasRefreshException;
    public final boolean isInvalidation;
    public final DataException refreshException;
    public static final DataChange INVALIDATION = new DataChange(true, true);
    public static final DataChange AFFECTS_PRIMARY_KEY = new DataChange(false, true);
    public static final DataChange DOESNT_AFFECT_PRIMARY_KEY = new DataChange(false, false);

    public DataChange(DataException refreshException) {
        this.isInvalidation = true;
        this.affectsPrimaryKey = true;
        this.hasRefreshException = true;
        this.diffs = null;
        this.refreshException = refreshException;
    }

    private DataChange(boolean isInvalidation, boolean affectsPrimaryKey) {
        this.isInvalidation = isInvalidation;
        this.affectsPrimaryKey = affectsPrimaryKey;
        this.hasRefreshException = false;
        this.refreshException = null;
        this.diffs = null;
    }

    private DataChange(List<Diff> diffs) {
        if (diffs == null || diffs.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.diffs = new ArrayList(diffs);
        boolean z = false;
        for (Diff diff : diffs) {
            int i = diff.type;
            if (i == 0 || i == 1 || i == 2) {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        this.isInvalidation = false;
        this.affectsPrimaryKey = z;
        this.hasRefreshException = false;
        this.refreshException = null;
    }

    public static DataChange computeDataChange(DataList dataList, Snapshot previousSnapshot, Snapshot newSnapshot, int[] optGlobalEqualityFields) {
        if (previousSnapshot.isInvalid()) {
            return AFFECTS_PRIMARY_KEY;
        }
        if (previousSnapshot.primaryKey != newSnapshot.primaryKey) {
            throw new IllegalStateException("DataList cannot change its primary key.");
        }
        int minimumDetailLevel = dataList.getMinimumDetailLevel();
        if (minimumDetailLevel != 0) {
            if (minimumDetailLevel == 1) {
                return computeDetailedDataChange(previousSnapshot, newSnapshot, optGlobalEqualityFields);
            }
            throw new IllegalArgumentException("Invalid detail level.");
        }
        return computeDefaultDataChange(dataList, previousSnapshot, newSnapshot);
    }

    private static DataChange computeDefaultDataChange(DataList dataList, Snapshot previousSnapshot, Snapshot newSnapshot) {
        if (previousSnapshot.isInvalid()) {
            return AFFECTS_PRIMARY_KEY;
        }
        List<Data> list = previousSnapshot.list;
        List<Data> list2 = newSnapshot.list;
        if (list2.size() != list.size()) {
            return AFFECTS_PRIMARY_KEY;
        }
        int i = previousSnapshot.primaryKey;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!Util.objectsEqual(list.get(i2).get(i), list2.get(i2).get(i))) {
                return AFFECTS_PRIMARY_KEY;
            }
        }
        int[] equalityFields = dataList.equalityFields();
        for (int i3 = 0; i3 < size; i3++) {
            if (!Data.isDataEqual(list.get(i3), list2.get(i3), equalityFields)) {
                return DOESNT_AFFECT_PRIMARY_KEY;
            }
        }
        return null;
    }

    private static DataChange computeDetailedDataChange(Snapshot old, Snapshot fresh, int[] optGlobalEqualityFields) {
        List<Diff> diffLists = DiffUtil.diffLists(old, fresh, optGlobalEqualityFields);
        if (diffLists.isEmpty()) {
            return null;
        }
        return new DataChange(diffLists);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Diff> list = this.diffs;
        if (list != null) {
            for (Diff diff : list) {
                sb.append(diff);
                sb.append(", ");
            }
        } else {
            sb.append("null");
        }
        return String.format("isInvalidation: %b, affectsPrimaryKey: %b, exception: %s, diffs: %s", Boolean.valueOf(this.isInvalidation), Boolean.valueOf(this.affectsPrimaryKey), this.refreshException, sb.toString());
    }
}
