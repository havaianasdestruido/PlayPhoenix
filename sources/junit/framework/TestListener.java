package junit.framework;

/* loaded from: classes2.dex */
public interface TestListener {
    void addError(Test test, Throwable e);

    void addFailure(Test test, AssertionFailedError e);

    void endTest(Test test);

    void startTest(Test test);
}
