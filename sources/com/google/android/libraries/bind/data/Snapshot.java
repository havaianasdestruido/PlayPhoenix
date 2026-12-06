package com.google.android.libraries.bind.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public class Snapshot {
    private static final List<Data> INVALID_LIST = Collections.unmodifiableList(Collections.emptyList());
    private static final Map<Object, Integer> INVALID_MAP = Collections.emptyMap();
    private final DataException exception;
    public final List<Data> list;
    public final int primaryKey;
    private final Map<Object, Integer> primaryKeyIndex;

    public Snapshot(int primaryKey, List<Data> list) {
        this(primaryKey, list, indexByPrimaryKey(list, primaryKey));
    }

    public Snapshot(int primaryKey, List<Data> list, Map<Object, Integer> primaryKeyIndex) {
        list = list instanceof RandomAccess ? list : new ArrayList(list);
        this.primaryKey = primaryKey;
        this.list = Collections.unmodifiableList(list);
        this.primaryKeyIndex = primaryKeyIndex;
        this.exception = null;
        for (Data data : list) {
            data.freeze();
        }
    }

    public Snapshot(int primaryKey, DataException exception) {
        this.primaryKey = primaryKey;
        this.exception = exception;
        this.list = INVALID_LIST;
        this.primaryKeyIndex = INVALID_MAP;
    }

    public static Map<Object, Integer> indexByPrimaryKey(List<Data> list, int primaryKey) {
        return indexByKey(list, primaryKey);
    }

    public static Map<Object, Integer> indexByKey(List<Data> list, int primaryKey) {
        if (list == null) {
            return INVALID_MAP;
        }
        if (list.size() == 0) {
            return Collections.emptyMap();
        }
        if (!(list instanceof RandomAccess)) {
            list = new ArrayList(list);
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            Data data = list.get(i);
            if (data == null) {
                throw new IllegalStateException(String.format("Entry %d has no data", Integer.valueOf(i)));
            }
            Object obj = data.get(primaryKey);
            if (obj == null) {
                throw new IllegalStateException(String.format("Entry %d has an empty primary key %s - %s", Integer.valueOf(i), Data.keyName(primaryKey), list.get(i).toString()));
            }
            Object put = hashMap.put(obj, Integer.valueOf(i));
            if (put != null) {
                throw new DuplicatePrimaryKeyException(String.format("Duplicate entries for primary key %s, value %s (class %s), positions %s and %s", Data.keyName(primaryKey), obj, obj.getClass().getSimpleName(), put, Integer.valueOf(i)));
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<Object, Integer> getPrimaryKeyIndex() {
        return this.primaryKeyIndex;
    }

    public String toString() {
        Locale locale = Locale.US;
        Object[] objArr = new Object[4];
        objArr[0] = getClass().getSimpleName();
        objArr[1] = Data.keyName(this.primaryKey);
        objArr[2] = Integer.valueOf(getCount());
        objArr[3] = hasException() ? getException().getMessage() : "no";
        return String.format(locale, "%s - primaryKey: %s, size: %d, exception: %s", objArr);
    }

    public int getCount() {
        return this.list.size();
    }

    public boolean hasException() {
        return this.exception != null;
    }

    public DataException getException() {
        return this.exception;
    }

    public boolean isInvalidPosition(int position) {
        return position < 0 || position >= this.list.size();
    }

    public Data getData(int position) {
        if (isInvalidPosition(position)) {
            return null;
        }
        return this.list.get(position);
    }

    public Object getItemId(int position) {
        if (isInvalidPosition(position)) {
            return null;
        }
        return this.list.get(position).get(this.primaryKey);
    }

    public boolean isEmpty() {
        return this.list.isEmpty();
    }

    public int findPositionForPrimaryValue(Object id) {
        Integer num = this.primaryKeyIndex.get(id);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public boolean isInvalid() {
        return this.list == INVALID_LIST;
    }

    public List<Data> cloneList() {
        ArrayList arrayList = new ArrayList(this.list.size());
        for (Data data : this.list) {
            if (data.isPlaceholder()) {
                arrayList.add(data);
            } else {
                arrayList.add(data.copy());
            }
        }
        return arrayList;
    }
}
