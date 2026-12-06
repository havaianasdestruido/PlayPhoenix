package org.junit.internal.runners;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import junit.framework.Test;

/* loaded from: classes2.dex */
public class SuiteMethod extends JUnit38ClassRunner {
    public SuiteMethod(Class<?> klass) throws Throwable {
        super(testFromSuiteMethod(klass));
    }

    public static Test testFromSuiteMethod(Class<?> klass) throws Throwable {
        try {
            Method method = klass.getMethod("suite", new Class[0]);
            if (!Modifier.isStatic(method.getModifiers())) {
                throw new Exception(String.valueOf(klass.getName()).concat(".suite() must be static"));
            }
            return (Test) method.invoke(null, new Object[0]);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
