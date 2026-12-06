package org.junit.runners.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;
import org.junit.internal.runners.model.ReflectiveCallable;

/* loaded from: classes2.dex */
public class FrameworkMethod extends FrameworkMember<FrameworkMethod> {
    private final Method method;

    public FrameworkMethod(Method method) {
        this.method = method;
    }

    public Method getMethod() {
        return this.method;
    }

    public Object invokeExplosively(final Object target, final Object... params) throws Throwable {
        return new ReflectiveCallable() { // from class: org.junit.runners.model.FrameworkMethod.1
            @Override // org.junit.internal.runners.model.ReflectiveCallable
            protected Object runReflectiveCall() throws Throwable {
                return FrameworkMethod.this.method.invoke(target, params);
            }
        }.run();
    }

    @Override // org.junit.runners.model.FrameworkMember
    public String getName() {
        return this.method.getName();
    }

    public void validatePublicVoidNoArg(boolean isStatic, List<Throwable> errors) {
        validatePublicVoid(isStatic, errors);
        if (this.method.getParameterTypes().length != 0) {
            String name = this.method.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 33);
            sb.append("Method ");
            sb.append(name);
            sb.append(" should have no parameters");
            errors.add(new Exception(sb.toString()));
        }
    }

    public void validatePublicVoid(boolean isStatic, List<Throwable> errors) {
        if (isStatic() != isStatic) {
            String str = isStatic ? "should" : "should not";
            String name = this.method.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 20 + String.valueOf(str).length());
            sb.append("Method ");
            sb.append(name);
            sb.append("() ");
            sb.append(str);
            sb.append(" be static");
            errors.add(new Exception(sb.toString()));
        }
        if (!isPublic()) {
            String name2 = this.method.getName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name2).length() + 26);
            sb2.append("Method ");
            sb2.append(name2);
            sb2.append("() should be public");
            errors.add(new Exception(sb2.toString()));
        }
        if (this.method.getReturnType() != Void.TYPE) {
            String name3 = this.method.getName();
            StringBuilder sb3 = new StringBuilder(String.valueOf(name3).length() + 24);
            sb3.append("Method ");
            sb3.append(name3);
            sb3.append("() should be void");
            errors.add(new Exception(sb3.toString()));
        }
    }

    @Override // org.junit.runners.model.FrameworkMember
    protected int getModifiers() {
        return this.method.getModifiers();
    }

    public Class<?> getReturnType() {
        return this.method.getReturnType();
    }

    @Override // org.junit.runners.model.FrameworkMember
    public Class<?> getType() {
        return getReturnType();
    }

    @Override // org.junit.runners.model.FrameworkMember
    public Class<?> getDeclaringClass() {
        return this.method.getDeclaringClass();
    }

    @Override // org.junit.runners.model.FrameworkMember
    public boolean isShadowedBy(FrameworkMethod other) {
        if (other.getName().equals(getName()) && other.getParameterTypes().length == getParameterTypes().length) {
            for (int i = 0; i < other.getParameterTypes().length; i++) {
                if (!other.getParameterTypes()[i].equals(getParameterTypes()[i])) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!FrameworkMethod.class.isInstance(obj)) {
            return false;
        }
        return ((FrameworkMethod) obj).method.equals(this.method);
    }

    public int hashCode() {
        return this.method.hashCode();
    }

    private Class<?>[] getParameterTypes() {
        return this.method.getParameterTypes();
    }

    @Override // org.junit.runners.model.Annotatable
    public Annotation[] getAnnotations() {
        return this.method.getAnnotations();
    }

    @Override // org.junit.runners.model.Annotatable
    public <T extends Annotation> T getAnnotation(Class<T> annotationType) {
        return (T) this.method.getAnnotation(annotationType);
    }

    public String toString() {
        return this.method.toString();
    }
}
