package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class Callables {
    public static <T> Callable<T> returning(final T t) {
        return new Callable() { // from class: com.google.common.util.concurrent.Callables.1
            @Override // java.util.concurrent.Callable
            public Object call() {
                return t;
            }
        };
    }
}
