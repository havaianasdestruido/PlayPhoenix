package com.google.common.flogger.backend;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes2.dex */
public final class Tags {
    private final SortedMap<String, SortedSet<Object>> map;
    private static final Comparator<Object> VALUE_COMPARATOR = new Comparator<Object>() { // from class: com.google.common.flogger.backend.Tags.1
        @Override // java.util.Comparator
        public int compare(Object lhs, Object rhs) {
            Type of = Type.of(lhs);
            Type of2 = Type.of(rhs);
            return of == of2 ? of.compare(lhs, rhs) : of.compareTo(of2);
        }
    };
    private static final SortedSet<Object> EMPTY_SET = Collections.unmodifiableSortedSet(new TreeSet());
    private static final Tags EMPTY_TAGS = new Tags(Collections.unmodifiableSortedMap(new TreeMap()));
    private Integer hashCode = null;
    private String toString = null;

    /* loaded from: classes2.dex */
    private enum Type {
        BOOLEAN { // from class: com.google.common.flogger.backend.Tags.Type.1
            @Override // com.google.common.flogger.backend.Tags.Type
            int compare(Object lhs, Object rhs) {
                return ((Boolean) lhs).compareTo((Boolean) rhs);
            }
        },
        STRING { // from class: com.google.common.flogger.backend.Tags.Type.2
            @Override // com.google.common.flogger.backend.Tags.Type
            int compare(Object lhs, Object rhs) {
                return ((String) lhs).compareTo((String) rhs);
            }
        },
        LONG { // from class: com.google.common.flogger.backend.Tags.Type.3
            @Override // com.google.common.flogger.backend.Tags.Type
            int compare(Object lhs, Object rhs) {
                return ((Long) lhs).compareTo((Long) rhs);
            }
        },
        DOUBLE { // from class: com.google.common.flogger.backend.Tags.Type.4
            @Override // com.google.common.flogger.backend.Tags.Type
            int compare(Object lhs, Object rhs) {
                return ((Double) lhs).compareTo((Double) rhs);
            }
        };

        abstract int compare(Object lhs, Object rhs);

        /* JADX INFO: Access modifiers changed from: private */
        public static Type of(Object tag) {
            if (tag instanceof String) {
                return STRING;
            }
            if (tag instanceof Boolean) {
                return BOOLEAN;
            }
            if (tag instanceof Long) {
                return LONG;
            }
            if (tag instanceof Double) {
                return DOUBLE;
            }
            String valueOf = String.valueOf(tag.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
            sb.append("invalid tag type: ");
            sb.append(valueOf);
            throw new AssertionError(sb.toString());
        }
    }

    public static Tags empty() {
        return EMPTY_TAGS;
    }

    private Tags(SortedMap<String, SortedSet<Object>> map) {
        this.map = map;
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    public void emitAll(KeyValueHandler out) {
        for (Map.Entry<String, SortedSet<Object>> entry : this.map.entrySet()) {
            String key = entry.getKey();
            SortedSet<Object> value = entry.getValue();
            if (!value.isEmpty()) {
                for (Object obj : value) {
                    out.handle(key, obj);
                }
            } else {
                out.handle(key, null);
            }
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof Tags) && ((Tags) obj).map.equals(this.map);
    }

    public int hashCode() {
        if (this.hashCode == null) {
            this.hashCode = Integer.valueOf(this.map.hashCode());
        }
        return this.hashCode.intValue();
    }

    public String toString() {
        if (this.toString == null) {
            StringBuilder sb = new StringBuilder();
            KeyValueFormatter keyValueFormatter = new KeyValueFormatter("[ ", " ]", sb);
            emitAll(keyValueFormatter);
            keyValueFormatter.done();
            this.toString = sb.toString();
        }
        return this.toString;
    }
}
