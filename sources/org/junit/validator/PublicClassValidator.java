package org.junit.validator;

import java.util.Collections;
import java.util.List;
import org.junit.runners.model.TestClass;

/* loaded from: classes2.dex */
public class PublicClassValidator implements TestClassValidator {
    private static final List<Exception> NO_VALIDATION_ERRORS = Collections.emptyList();

    @Override // org.junit.validator.TestClassValidator
    public List<Exception> validateTestClass(TestClass testClass) {
        if (testClass.isPublic()) {
            return NO_VALIDATION_ERRORS;
        }
        String name = testClass.getName();
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 25);
        sb.append("The class ");
        sb.append(name);
        sb.append(" is not public.");
        return Collections.singletonList(new Exception(sb.toString()));
    }
}
