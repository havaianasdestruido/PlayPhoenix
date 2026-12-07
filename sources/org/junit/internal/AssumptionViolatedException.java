package org.junit.internal;

import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.SelfDescribing;
import org.hamcrest.StringDescription;

/* loaded from: classes2.dex */
public class AssumptionViolatedException extends RuntimeException implements SelfDescribing {
    private final String fAssumption;
    private final Matcher<?> fMatcher;
    private final Object fValue;
    private boolean fValueMatcher;

    /* Phase01: ctors restored (decompiler dropped them) */
    public AssumptionViolatedException(String message) {
        this.fAssumption = message;
        this.fMatcher = null;
        this.fValue = null;
        this.fValueMatcher = false;
    }

    public AssumptionViolatedException(String message, Matcher<?> matcher) {
        this.fAssumption = message;
        this.fMatcher = matcher;
        this.fValue = null;
        this.fValueMatcher = matcher != null;
    }

    public AssumptionViolatedException(String message, Object value) {
        this.fAssumption = message;
        this.fMatcher = null;
        this.fValue = value;
        this.fValueMatcher = false;
    }

    public AssumptionViolatedException(String message, Object value, boolean valueMatcher) {
        this.fAssumption = message;
        this.fMatcher = null;
        this.fValue = value;
        this.fValueMatcher = valueMatcher;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        this.fValueMatcher = false;
        return StringDescription.asString(this);
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        String str = this.fAssumption;
        if (str != null) {
            description.appendText(str);
        }
        if (this.fValueMatcher) {
            if (this.fAssumption != null) {
                description.appendText(": ");
            }
            description.appendText("got: ");
            description.appendValue(this.fValue);
            if (this.fMatcher != null) {
                description.appendText(", expected: ");
                description.appendDescriptionOf(this.fMatcher);
            }
        }
    }
}
