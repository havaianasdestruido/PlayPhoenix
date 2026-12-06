package org.junit.internal.runners.statements;

import org.junit.internal.AssumptionViolatedException;
import org.junit.runners.model.Statement;

/* loaded from: classes2.dex */
public class ExpectException extends Statement {
    private final Class<? extends Throwable> expected;
    private final Statement next;

    public ExpectException(Statement next, Class<? extends Throwable> expected) {
        this.next = next;
        this.expected = expected;
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() throws Exception {
        boolean z;
        try {
            this.next.evaluate();
            z = true;
        } catch (AssumptionViolatedException e) {
            throw e;
        } catch (Throwable th) {
            if (!this.expected.isAssignableFrom(th.getClass())) {
                String name = this.expected.getName();
                String name2 = th.getClass().getName();
                StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 42 + String.valueOf(name2).length());
                sb.append("Unexpected exception, expected<");
                sb.append(name);
                sb.append("> but was<");
                sb.append(name2);
                sb.append(">");
                throw new Exception(sb.toString(), th);
            }
            z = false;
        }
        if (z) {
            String valueOf = String.valueOf(this.expected.getName());
            throw new AssertionError(valueOf.length() != 0 ? "Expected exception: ".concat(valueOf) : new String("Expected exception: "));
        }
    }
}
