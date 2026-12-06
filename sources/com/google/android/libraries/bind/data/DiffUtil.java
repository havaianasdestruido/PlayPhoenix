package com.google.android.libraries.bind.data;

import com.google.android.libraries.bind.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class DiffUtil {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Evaluator<T> {
        boolean areEqual(T oldItem, T newItem);

        Object getId(T item);
    }

    public static List<Diff> diffLists(Snapshot oldSnapshot, final Snapshot freshSnapshot, final int[] optGlobalEqualityFields) {
        return diffLists(oldSnapshot, freshSnapshot, defaultEvaluator(freshSnapshot.primaryKey, optGlobalEqualityFields));
    }

    static Evaluator<Data> defaultEvaluator(final int primaryKey, final int[] optEqualityFields) {
        return new Evaluator<Data>() { // from class: com.google.android.libraries.bind.data.DiffUtil.1
            @Override // com.google.android.libraries.bind.data.DiffUtil.Evaluator
            public Object getId(Data item) {
                return item.get(primaryKey);
            }

            @Override // com.google.android.libraries.bind.data.DiffUtil.Evaluator
            public boolean areEqual(Data oldItem, Data newItem) {
                return Data.isDataEqual(oldItem, newItem, (int[]) newItem.get(BindAdapter.DK_VIEW_EQUALITY_FIELDS), optEqualityFields);
            }
        };
    }

    private static List<Diff> diffLists(Snapshot oldSnapshot, Snapshot freshSnapshot, Evaluator<Data> evaluator) {
        List<Diff> findDataChanges;
        if (oldSnapshot == null || freshSnapshot == null || oldSnapshot.list == null || freshSnapshot.list == null) {
            throw new NullPointerException("Unable to diff null snapshots.");
        }
        List<Data> list = oldSnapshot.list;
        List<Data> list2 = freshSnapshot.list;
        if (list.isEmpty() && list2.isEmpty()) {
            return Collections.emptyList();
        }
        if (list.isEmpty()) {
            return Collections.singletonList(Diff.insertion(0, list2.size()));
        }
        if (list2.isEmpty()) {
            return Collections.singletonList(Diff.removal(0, list.size()));
        }
        if (hasStructureChanged(list, list2, evaluator)) {
            findDataChanges = findStructuralAndDataChanges(oldSnapshot, freshSnapshot, evaluator);
        } else {
            findDataChanges = findDataChanges(oldSnapshot, freshSnapshot, evaluator);
        }
        return mergeContiguousDiffs(findDataChanges);
    }

    private static boolean hasStructureChanged(List<Data> old, List<Data> fresh, Evaluator<Data> evaluator) {
        if (old.size() != fresh.size()) {
            return true;
        }
        for (int i = 0; i < old.size(); i++) {
            if (!Util.objectsEqual(evaluator.getId(old.get(i)), evaluator.getId(fresh.get(i)))) {
                return true;
            }
        }
        return false;
    }

    private static List<Diff> findStructuralAndDataChanges(Snapshot oldSnapshot, Snapshot freshSnapshot, Evaluator<Data> evaluator) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(oldSnapshot.list);
        ArrayList arrayList3 = new ArrayList(freshSnapshot.list);
        Map<Object, Integer> primaryKeyIndex = oldSnapshot.getPrimaryKeyIndex();
        Map<Object, Integer> primaryKeyIndex2 = freshSnapshot.getPrimaryKeyIndex();
        int i = 0;
        int i2 = 0;
        while (i2 < arrayList2.size()) {
            if (!primaryKeyIndex2.containsKey(evaluator.getId((Data) arrayList2.get(i2)))) {
                arrayList2.remove(i2);
                arrayList.add(Diff.removal(i2, 1));
                i2--;
            }
            i2++;
        }
        ArrayList arrayList4 = new ArrayList();
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            if (!primaryKeyIndex.containsKey(evaluator.getId((Data) arrayList3.get(i3)))) {
                arrayList4.add(Diff.insertion(primaryKeyIndex2.get(evaluator.getId((Data) arrayList3.remove(i3))).intValue(), 1));
                i3--;
            }
            i3++;
        }
        Map<Object, Integer> indexByPrimaryKey = Snapshot.indexByPrimaryKey(arrayList3, freshSnapshot.primaryKey);
        while (i < arrayList2.size()) {
            Data data = (Data) arrayList2.get(i);
            Object id = evaluator.getId(data);
            Data data2 = (Data) arrayList3.get(i);
            Object id2 = evaluator.getId(data2);
            if (Util.objectsEqual(id, id2)) {
                if (!evaluator.areEqual(data, data2)) {
                    arrayList.add(Diff.change(i));
                }
            } else {
                Map<Object, Integer> indexByPrimaryKey2 = Snapshot.indexByPrimaryKey(arrayList2, freshSnapshot.primaryKey);
                int intValue = indexByPrimaryKey.get(id).intValue();
                int intValue2 = indexByPrimaryKey2.get(id2).intValue();
                if (intValue <= intValue2) {
                    Data data3 = (Data) arrayList2.remove(intValue2);
                    arrayList2.add(i, data3);
                    arrayList.add(Diff.move(intValue2, i));
                    if (!evaluator.areEqual(data3, data2)) {
                        arrayList.add(Diff.change(i));
                    }
                } else {
                    Data data4 = (Data) arrayList2.remove(i);
                    arrayList2.add(intValue, data4);
                    arrayList.add(Diff.move(i, intValue));
                    if (!evaluator.areEqual(data4, (Data) arrayList3.get(intValue))) {
                        arrayList.add(Diff.change(intValue));
                    }
                    i--;
                }
            }
            i++;
        }
        arrayList.addAll(arrayList4);
        return arrayList;
    }

    private static List<Diff> findDataChanges(Snapshot old, Snapshot fresh, Evaluator<Data> evaluator) {
        Data data;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fresh.list.size(); i++) {
            Data data2 = fresh.getData(i);
            Integer num = old.getPrimaryKeyIndex().get(evaluator.getId(data2));
            if (num != null && (data = old.getData(num.intValue())) != null && !evaluator.areEqual(data, data2)) {
                arrayList.add(Diff.change(i));
            }
        }
        return arrayList;
    }

    static List<Diff> mergeContiguousDiffs(List<Diff> diffs) {
        if (diffs.size() <= 1) {
            return diffs;
        }
        ArrayList arrayList = new ArrayList(diffs.size());
        Diff diff = diffs.get(0);
        for (int i = 1; i < diffs.size(); i++) {
            Diff diff2 = diffs.get(i);
            if (diff2.type != 2 && diff2.type == diff.type && diff2.overlaps(diff)) {
                diff = Diff.merge(diff, diff2);
            } else {
                arrayList.add(diff);
                diff = diff2;
            }
        }
        if (diff != null) {
            arrayList.add(diff);
        }
        return arrayList;
    }
}
