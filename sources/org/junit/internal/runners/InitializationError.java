package org.junit.internal.runners;

import java.util.List;

@Deprecated
/* loaded from: classes2.dex */
public class InitializationError extends Exception {
    private final List<Throwable> fErrors;

    public List<Throwable> getCauses() {
        this.fErrors = null;
        return this.fErrors;
    }
}
