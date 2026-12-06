package org.junit.rules;

import org.junit.runners.model.FrameworkMethod;
import org.junit.runners.model.Statement;

/* loaded from: classes2.dex */
public interface MethodRule {
    Statement apply(Statement base, FrameworkMethod method, Object target);
}
