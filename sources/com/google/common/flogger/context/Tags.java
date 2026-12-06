package com.google.common.flogger.context;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes.dex */
public final class Tags {
    private final LightweightTagMap map;
    private static final Comparator<Object> VALUE_COMPARATOR = new Comparator<Object>() { // from class: com.google.common.flogger.context.Tags.1
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Type of = Type.of(obj);
            Type of2 = Type.of(obj2);
            return of == of2 ? of.compare(obj, obj2) : of.compareTo(of2);
        }
    };
    private static final Comparator<KeyValuePair> KEY_VALUE_COMPARATOR = new Comparator<KeyValuePair>() { // from class: com.google.common.flogger.context.Tags.2
        @Override // java.util.Comparator
        public int compare(KeyValuePair keyValuePair, KeyValuePair keyValuePair2) {
            int compareTo = keyValuePair.key.compareTo(keyValuePair2.key);
            if (compareTo == 0) {
                if (keyValuePair.value == null) {
                    return keyValuePair2.value != null ? -1 : 0;
                } else if (keyValuePair2.value != null) {
                    return Tags.VALUE_COMPARATOR.compare(keyValuePair.value, keyValuePair2.value);
                } else {
                    return 1;
                }
            }
            return compareTo;
        }
    };
    private static final Tags EMPTY_TAGS = new Tags(new LightweightTagMap(Collections.emptyList()));

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class KeyValuePair {
        private final String key;
        private final Object value;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LightweightTagMap extends AbstractMap<String, Set<Object>> {
        private static final Comparator<Object> ENTRY_COMPARATOR = new Comparator<Object>() { // from class: com.google.common.flogger.context.Tags.LightweightTagMap.1
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
            }
        };
        private static final int[] singletonOffsets = {1, 2};
        private final Object[] array;
        private final int[] offsets;
        private final Set<Map.Entry<String, Set<Object>>> entrySet = new SortedArraySet(-1);
        private Integer hashCode = null;
        private String toString = null;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class SortedArraySet<T> extends AbstractSet<T> {
            final int index;

            SortedArraySet(int i) {
                this.index = i;
            }

            private Comparator<Object> getComparator() {
                return this.index == -1 ? LightweightTagMap.ENTRY_COMPARATOR : Tags.VALUE_COMPARATOR;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return Arrays.binarySearch(LightweightTagMap.this.array, getStart(), getEnd(), obj, getComparator()) >= 0;
            }

            int getEnd() {
                return LightweightTagMap.this.offsets[this.index + 1];
            }

            int getStart() {
                if (this.index == -1) {
                    return 0;
                }
                return LightweightTagMap.this.offsets[this.index];
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<T> iterator() {
                return new Iterator<T>() { // from class: com.google.common.flogger.context.Tags.LightweightTagMap.SortedArraySet.1
                    private int n = 0;

                    @Override // java.util.Iterator
                    public boolean hasNext() {
                        return this.n < SortedArraySet.this.size();
                    }

                    @Override // java.util.Iterator
                    public T next() {
                        int i = this.n;
                        if (i < SortedArraySet.this.size()) {
                            T t = (T) LightweightTagMap.this.array[SortedArraySet.this.getStart() + i];
                            this.n = i + 1;
                            return t;
                        }
                        throw new NoSuchElementException();
                    }
                };
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return getEnd() - getStart();
            }
        }

        LightweightTagMap(List<KeyValuePair> list) {
            int countMapEntries = countMapEntries(list);
            Object[] objArr = new Object[list.size() + countMapEntries];
            int[] iArr = new int[countMapEntries + 1];
            this.array = maybeResizeElementArray(objArr, makeTagMap(list, countMapEntries, objArr, iArr));
            this.offsets = iArr;
        }

        private static int countMapEntries(List<KeyValuePair> list) {
            String str = null;
            int i = 0;
            for (KeyValuePair keyValuePair : list) {
                if (!keyValuePair.key.equals(str)) {
                    str = keyValuePair.key;
                    i++;
                }
            }
            return i;
        }

        private int makeTagMap(List<KeyValuePair> list, int i, Object[] objArr, int[] iArr) {
            int i2 = 0;
            int i3 = i;
            String str = null;
            Object obj = null;
            for (KeyValuePair keyValuePair : list) {
                if (!keyValuePair.key.equals(str)) {
                    str = keyValuePair.key;
                    objArr[i2] = newEntry(str, i2);
                    iArr[i2] = i3;
                    i2++;
                    obj = null;
                }
                if (keyValuePair.value != null && !keyValuePair.value.equals(obj)) {
                    obj = keyValuePair.value;
                    objArr[i3] = obj;
                    i3++;
                }
            }
            if (i2 == i) {
                iArr[i] = i3;
                return i3;
            }
            throw new ConcurrentModificationException("corrupted tag map");
        }

        private static Object[] maybeResizeElementArray(Object[] objArr, int i) {
            return mustResize(objArr.length, i) ? Arrays.copyOf(objArr, i) : objArr;
        }

        private static boolean mustResize(int i, int i2) {
            return i > 16 && i * 9 > i2 * 10;
        }

        private Map.Entry<String, SortedArraySet<Object>> newEntry(String str, int i) {
            return new AbstractMap.SimpleImmutableEntry(str, new SortedArraySet(i));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<String, Set<Object>>> entrySet() {
            return this.entrySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            if (this.hashCode == null) {
                this.hashCode = Integer.valueOf(super.hashCode());
            }
            return this.hashCode.intValue();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            if (this.toString == null) {
                this.toString = super.toString();
            }
            return this.toString;
        }
    }

    /* loaded from: classes.dex */
    enum Type {
        BOOLEAN { // from class: com.google.common.flogger.context.Tags.Type.1
            @Override // com.google.common.flogger.context.Tags.Type
            int compare(Object obj, Object obj2) {
                return ((Boolean) obj).compareTo((Boolean) obj2);
            }
        },
        STRING { // from class: com.google.common.flogger.context.Tags.Type.2
            @Override // com.google.common.flogger.context.Tags.Type
            int compare(Object obj, Object obj2) {
                return ((String) obj).compareTo((String) obj2);
            }
        },
        LONG { // from class: com.google.common.flogger.context.Tags.Type.3
            @Override // com.google.common.flogger.context.Tags.Type
            int compare(Object obj, Object obj2) {
                return ((Long) obj).compareTo((Long) obj2);
            }
        },
        DOUBLE { // from class: com.google.common.flogger.context.Tags.Type.4
            @Override // com.google.common.flogger.context.Tags.Type
            int compare(Object obj, Object obj2) {
                return ((Double) obj).compareTo((Double) obj2);
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        public static Type of(Object obj) {
            if (obj instanceof String) {
                return STRING;
            }
            if (obj instanceof Boolean) {
                return BOOLEAN;
            }
            if (obj instanceof Long) {
                return LONG;
            }
            if (obj instanceof Double) {
                return DOUBLE;
            }
            String valueOf = String.valueOf(obj.getClass());
            throw new AssertionError(new StringBuilder(String.valueOf(valueOf).length() + 18).append("invalid tag type: ").append(valueOf).toString());
        }

        abstract int compare(Object obj, Object obj2);
    }

    private Tags(LightweightTagMap lightweightTagMap) {
        this.map = lightweightTagMap;
    }

    public static Tags empty() {
        return EMPTY_TAGS;
    }

    public Map<String, Set<Object>> asMap() {
        return this.map;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Tags) && ((Tags) obj).map.equals(this.map);
    }

    public int hashCode() {
        return this.map.hashCode() ^ (-1);
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    public String toString() {
        return this.map.toString();
    }
}
