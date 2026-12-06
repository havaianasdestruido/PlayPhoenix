package org.junit.runner;

import org.junit.internal.requests.ClassRequest;

/* loaded from: classes2.dex */
public abstract class Request {
    public abstract Runner getRunner();

    public static Request classWithoutSuiteMethod(Class<?> clazz) {
        return new ClassRequest(clazz, false);
    }
}
