package repackaged.com.google.api.client.util;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import repackaged.com.google.api.client.util.ReflectionMap;

/* loaded from: classes2.dex */
public class GenericData extends AbstractMap<String, Object> implements Cloneable {
    private EntrySet entrySet;
    public ArrayMap<String, Object> unknownFields = ArrayMap.create();
    private final ClassInfo classInfo = ClassInfo.of(getClass());

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.classInfo.getKeyCount() + this.unknownFields.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(final Object name) {
        if (!(name instanceof String)) {
            return null;
        }
        String str = (String) name;
        FieldInfo fieldInfo = this.classInfo.getFieldInfo(str);
        if (fieldInfo != null) {
            return fieldInfo.getValue(this);
        }
        return this.unknownFields.get(str);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(final String name, final Object value) {
        FieldInfo fieldInfo = this.classInfo.getFieldInfo(name);
        if (fieldInfo != null) {
            Object value2 = fieldInfo.getValue(this);
            fieldInfo.setValue(this, value);
            return value2;
        }
        return this.unknownFields.put(name, value);
    }

    public final void set(final String name, final Object value) {
        FieldInfo fieldInfo = this.classInfo.getFieldInfo(name);
        if (fieldInfo != null) {
            fieldInfo.setValue(this, value);
        } else {
            this.unknownFields.put(name, value);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(final Map<? extends String, ?> map) {
        for (Map.Entry<? extends String, ?> entry : map.entrySet()) {
            set(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(final Object name) {
        if (!(name instanceof String)) {
            return null;
        }
        if (this.classInfo.getFieldInfo((String) name) != null) {
            throw new UnsupportedOperationException();
        }
        return this.unknownFields.remove(name);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        EntrySet entrySet = this.entrySet;
        if (entrySet == null) {
            EntrySet entrySet2 = new EntrySet();
            this.entrySet = entrySet2;
            return entrySet2;
        }
        return entrySet;
    }

    @Override // java.util.AbstractMap
    public GenericData clone() {
        try {
            GenericData genericData = (GenericData) super.clone();
            genericData.entrySet = null;
            DataUtil.cloneInternal(this, genericData);
            genericData.unknownFields = (ArrayMap) DataUtil.clone(this.unknownFields);
            return genericData;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class EntrySet extends AbstractSet<Map.Entry<String, Object>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<String, Object>> iterator() {
            return new EntryIterator(GenericData.this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return GenericData.this.size();
        }
    }

    /* loaded from: classes2.dex */
    final class EntryIterator implements Iterator<Map.Entry<String, Object>> {
        private final ReflectionMap.EntryIterator fieldIterator;
        private boolean startedUnknown;
        private final Iterator<Map.Entry<String, Object>> unknownIterator;

        EntryIterator(final GenericData this$0) {
            this.fieldIterator = new ReflectionMap.EntryIterator(this$0.classInfo, this$0);
            this.unknownIterator = this$0.unknownFields.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return (!this.startedUnknown && this.fieldIterator.hasNext()) || this.unknownIterator.hasNext();
        }

        @Override // java.util.Iterator
        public Map.Entry<String, Object> next() {
            if (!this.startedUnknown) {
                ReflectionMap.EntryIterator entryIterator = this.fieldIterator;
                if (entryIterator.hasNext()) {
                    return entryIterator.next();
                }
                this.startedUnknown = true;
            }
            return this.unknownIterator.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.startedUnknown) {
                this.unknownIterator.remove();
            }
            throw new UnsupportedOperationException();
        }
    }
}
