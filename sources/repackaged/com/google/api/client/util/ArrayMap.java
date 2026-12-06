package repackaged.com.google.api.client.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* loaded from: classes2.dex */
public class ArrayMap<K, V> extends AbstractMap<K, V> implements Cloneable {
    private Object[] data;
    private ArrayMap<K, V>.EntrySet entrySet;
    private int size;

    public static <K, V> ArrayMap<K, V> create() {
        return new ArrayMap<>();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.size;
    }

    public final K getKey(final int index) {
        if (index < 0 || index >= this.size) {
            return null;
        }
        return (K) this.data[index << 1];
    }

    public final V getValue(final int index) {
        if (index < 0 || index >= this.size) {
            return null;
        }
        return valueAtDataIndex((index << 1) + 1);
    }

    public final V set(final int index, final K key, final V value) {
        if (index < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i = index + 1;
        ensureCapacity(i);
        int i2 = index << 1;
        V valueAtDataIndex = valueAtDataIndex(i2 + 1);
        setData(i2, key, value);
        if (i > this.size) {
            this.size = i;
        }
        return valueAtDataIndex;
    }

    public final V set(final int index, final V value) {
        int i = this.size;
        if (index < 0 || index >= i) {
            throw new IndexOutOfBoundsException();
        }
        int i2 = (index << 1) + 1;
        V valueAtDataIndex = valueAtDataIndex(i2);
        this.data[i2] = value;
        return valueAtDataIndex;
    }

    public final V remove(final int index) {
        return removeFromDataIndexOfKey(index << 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(final Object key) {
        return -2 != getDataIndexOfKey(key);
    }

    public final int getIndexOfKey(final K key) {
        return getDataIndexOfKey(key) >> 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(final Object key) {
        return valueAtDataIndex(getDataIndexOfKey(key) + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V put(final K key, final V value) {
        int indexOfKey = getIndexOfKey(key);
        if (indexOfKey == -1) {
            indexOfKey = this.size;
        }
        return set(indexOfKey, key, value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(final Object key) {
        return removeFromDataIndexOfKey(getDataIndexOfKey(key));
    }

    public final void ensureCapacity(final int minCapacity) {
        Object[] objArr = this.data;
        int i = minCapacity << 1;
        int length = objArr == null ? 0 : objArr.length;
        if (i > length) {
            int i2 = ((length / 2) * 3) + 1;
            if (i2 % 2 == 1) {
                i2++;
            }
            if (i2 >= i) {
                i = i2;
            }
            setDataCapacity(i);
        }
    }

    private void setDataCapacity(final int newDataCapacity) {
        if (newDataCapacity == 0) {
            this.data = null;
            return;
        }
        int i = this.size;
        Object[] objArr = this.data;
        if (i == 0 || newDataCapacity != objArr.length) {
            Object[] objArr2 = new Object[newDataCapacity];
            this.data = objArr2;
            if (i != 0) {
                System.arraycopy(objArr, 0, objArr2, 0, i << 1);
            }
        }
    }

    private void setData(final int dataIndexOfKey, final K key, final V value) {
        Object[] objArr = this.data;
        objArr[dataIndexOfKey] = key;
        objArr[dataIndexOfKey + 1] = value;
    }

    private V valueAtDataIndex(final int dataIndex) {
        if (dataIndex < 0) {
            return null;
        }
        return (V) this.data[dataIndex];
    }

    private int getDataIndexOfKey(final Object key) {
        int i = this.size << 1;
        Object[] objArr = this.data;
        for (int i2 = 0; i2 < i; i2 += 2) {
            Object obj = objArr[i2];
            if (key == null) {
                if (obj == null) {
                    return i2;
                }
            } else if (key.equals(obj)) {
                return i2;
            }
        }
        return -2;
    }

    private V removeFromDataIndexOfKey(final int dataIndexOfKey) {
        int i = this.size << 1;
        if (dataIndexOfKey < 0 || dataIndexOfKey >= i) {
            return null;
        }
        V valueAtDataIndex = valueAtDataIndex(dataIndexOfKey + 1);
        Object[] objArr = this.data;
        int i2 = (i - dataIndexOfKey) - 2;
        if (i2 != 0) {
            System.arraycopy(objArr, dataIndexOfKey + 2, objArr, dataIndexOfKey, i2);
        }
        this.size--;
        setData(i - 2, null, null);
        return valueAtDataIndex;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.size = 0;
        this.data = null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(final Object value) {
        int i = this.size << 1;
        Object[] objArr = this.data;
        for (int i2 = 1; i2 < i; i2 += 2) {
            Object obj = objArr[i2];
            if (value == null) {
                if (obj == null) {
                    return true;
                }
            } else if (value.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        ArrayMap<K, V>.EntrySet entrySet = this.entrySet;
        if (entrySet == null) {
            ArrayMap<K, V>.EntrySet entrySet2 = new EntrySet();
            this.entrySet = entrySet2;
            return entrySet2;
        }
        return entrySet;
    }

    @Override // java.util.AbstractMap
    public ArrayMap<K, V> clone() {
        try {
            ArrayMap<K, V> arrayMap = (ArrayMap) super.clone();
            arrayMap.entrySet = null;
            Object[] objArr = this.data;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                arrayMap.data = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return arrayMap;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ArrayMap.this.size;
        }
    }

    /* loaded from: classes2.dex */
    final class EntryIterator implements Iterator<Map.Entry<K, V>> {
        private int nextIndex;
        private boolean removed;

        EntryIterator() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextIndex < ArrayMap.this.size;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            int i = this.nextIndex;
            if (i == ArrayMap.this.size) {
                throw new NoSuchElementException();
            }
            this.nextIndex++;
            return new Entry(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            int i = this.nextIndex - 1;
            if (this.removed || i < 0) {
                throw new IllegalArgumentException();
            }
            ArrayMap.this.remove(i);
            this.removed = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class Entry implements Map.Entry<K, V> {
        private int index;

        Entry(final int index) {
            this.index = index;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) ArrayMap.this.getKey(this.index);
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return (V) ArrayMap.this.getValue(this.index);
        }

        @Override // java.util.Map.Entry
        public V setValue(final V value) {
            return (V) ArrayMap.this.set(this.index, value);
        }
    }
}
