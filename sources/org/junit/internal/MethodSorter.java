package org.junit.internal;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import org.junit.FixMethodOrder;

/* loaded from: classes2.dex */
public class MethodSorter {
    public static final Comparator<Method> DEFAULT = new Comparator<Method>() { // from class: org.junit.internal.MethodSorter.1
        @Override // java.util.Comparator
        public int compare(Method m1, Method m2) {
            int hashCode = m1.getName().hashCode();
            int hashCode2 = m2.getName().hashCode();
            if (hashCode != hashCode2) {
                return hashCode < hashCode2 ? -1 : 1;
            }
            return MethodSorter.NAME_ASCENDING.compare(m1, m2);
        }
    };
    public static final Comparator<Method> NAME_ASCENDING = new Comparator<Method>() { // from class: org.junit.internal.MethodSorter.2
        @Override // java.util.Comparator
        public int compare(Method m1, Method m2) {
            int compareTo = m1.getName().compareTo(m2.getName());
            if (compareTo != 0) {
                return compareTo;
            }
            return m1.toString().compareTo(m2.toString());
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ConfigHolder {
        static final boolean USE_JDK_ORDERING = Boolean.getBoolean("org.junit.use_jdk_ordering");
    }

    public static Method[] getDeclaredMethods(Class<?> clazz) {
        Comparator<Method> sorter = getSorter((FixMethodOrder) clazz.getAnnotation(FixMethodOrder.class));
        Method[] declaredMethods = clazz.getDeclaredMethods();
        if (sorter != null) {
            Arrays.sort(declaredMethods, sorter);
        }
        return declaredMethods;
    }

    private static Comparator<Method> getSorter(FixMethodOrder fixMethodOrder) {
        if (fixMethodOrder == null) {
            if (ConfigHolder.USE_JDK_ORDERING) {
                return null;
            }
            return DEFAULT;
        }
        return fixMethodOrder.value().getComparator();
    }
}
