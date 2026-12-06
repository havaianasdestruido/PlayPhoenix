package org.junit.rules;

import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* loaded from: classes2.dex */
public class RunRules extends Statement {
    private final Statement statement;

    public RunRules(Statement base, Iterable<TestRule> rules, Description description) {
        this.statement = applyAll(base, rules, description);
    }

    @Override // org.junit.runners.model.Statement
    public void evaluate() throws Throwable {
        this.statement.evaluate();
    }

    private static Statement applyAll(Statement result, Iterable<TestRule> rules, Description description) {
        for (TestRule testRule : rules) {
            result = testRule.apply(result, description);
        }
        return result;
    }
}
