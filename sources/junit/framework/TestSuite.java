package junit.framework;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.junit.internal.MethodSorter;

/* loaded from: classes2.dex */
public class TestSuite implements Test {
    private String fName;
    private Vector<Test> fTests;

    public static Test createTest(Class<?> theClass, String name) {
        Object newInstance;
        try {
            Constructor<?> testConstructor = getTestConstructor(theClass);
            try {
                if (testConstructor.getParameterTypes().length == 0) {
                    newInstance = testConstructor.newInstance(new Object[0]);
                    if (newInstance instanceof TestCase) {
                        ((TestCase) newInstance).setName(name);
                    }
                } else {
                    newInstance = testConstructor.newInstance(name);
                }
                return (Test) newInstance;
            } catch (IllegalAccessException e) {
                String exceptionToString = exceptionToString(e);
                StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 28 + String.valueOf(exceptionToString).length());
                sb.append("Cannot access test case: ");
                sb.append(name);
                sb.append(" (");
                sb.append(exceptionToString);
                sb.append(")");
                return warning(sb.toString());
            } catch (InstantiationException e2) {
                String exceptionToString2 = exceptionToString(e2);
                StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 33 + String.valueOf(exceptionToString2).length());
                sb2.append("Cannot instantiate test case: ");
                sb2.append(name);
                sb2.append(" (");
                sb2.append(exceptionToString2);
                sb2.append(")");
                return warning(sb2.toString());
            } catch (InvocationTargetException e3) {
                String exceptionToString3 = exceptionToString(e3.getTargetException());
                StringBuilder sb3 = new StringBuilder(String.valueOf(name).length() + 29 + String.valueOf(exceptionToString3).length());
                sb3.append("Exception in constructor: ");
                sb3.append(name);
                sb3.append(" (");
                sb3.append(exceptionToString3);
                sb3.append(")");
                return warning(sb3.toString());
            }
        } catch (NoSuchMethodException e4) {
            String name2 = theClass.getName();
            StringBuilder sb4 = new StringBuilder(String.valueOf(name2).length() + 68);
            sb4.append("Class ");
            sb4.append(name2);
            sb4.append(" has no public constructor TestCase(String name) or TestCase()");
            return warning(sb4.toString());
        }
    }

    public static Constructor<?> getTestConstructor(Class<?> theClass) throws NoSuchMethodException {
        try {
            return theClass.getConstructor(String.class);
        } catch (NoSuchMethodException e) {
            return theClass.getConstructor(new Class[0]);
        }
    }

    public static Test warning(final String message) {
        return new TestCase("warning") { // from class: junit.framework.TestSuite.1
            @Override // junit.framework.TestCase
            protected void runTest() {
                fail(message);
            }
        };
    }

    private static String exceptionToString(Throwable e) {
        StringWriter stringWriter = new StringWriter();
        ThrowableExtension.printStackTrace(e, new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public TestSuite() {
        this.fTests = new Vector<>(10);
    }

    public TestSuite(final Class<?> theClass) {
        this.fTests = new Vector<>(10);
        addTestsFromTestCase(theClass);
    }

    private void addTestsFromTestCase(final Class<?> theClass) {
        this.fName = theClass.getName();
        try {
            getTestConstructor(theClass);
            if (!Modifier.isPublic(theClass.getModifiers())) {
                String name = theClass.getName();
                StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 20);
                sb.append("Class ");
                sb.append(name);
                sb.append(" is not public");
                addTest(warning(sb.toString()));
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Class<?> cls = theClass; Test.class.isAssignableFrom(cls); cls = cls.getSuperclass()) {
                for (Method method : MethodSorter.getDeclaredMethods(cls)) {
                    addTestMethod(method, arrayList, theClass);
                }
            }
            if (this.fTests.size() == 0) {
                String valueOf = String.valueOf(theClass.getName());
                addTest(warning(valueOf.length() != 0 ? "No tests found in ".concat(valueOf) : new String("No tests found in ")));
            }
        } catch (NoSuchMethodException e) {
            String name2 = theClass.getName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name2).length() + 68);
            sb2.append("Class ");
            sb2.append(name2);
            sb2.append(" has no public constructor TestCase(String name) or TestCase()");
            addTest(warning(sb2.toString()));
        }
    }

    public TestSuite(Class<? extends TestCase> theClass, String name) {
        this(theClass);
        setName(name);
    }

    public TestSuite(String name) {
        this.fTests = new Vector<>(10);
        setName(name);
    }

    public TestSuite(Class<?>... classes) {
        this.fTests = new Vector<>(10);
        for (Class<?> cls : classes) {
            addTest(testCaseForClass(cls));
        }
    }

    private Test testCaseForClass(Class<?> each) {
        if (TestCase.class.isAssignableFrom(each)) {
            return new TestSuite(each.asSubclass(TestCase.class));
        }
        return warning(String.valueOf(each.getCanonicalName()).concat(" does not extend TestCase"));
    }

    public TestSuite(Class<? extends TestCase>[] classes, String name) {
        this(classes);
        setName(name);
    }

    public void addTest(Test test) {
        this.fTests.add(test);
    }

    public void addTestSuite(Class<? extends TestCase> testClass) {
        addTest(new TestSuite(testClass));
    }

    @Override // junit.framework.Test
    public int countTestCases() {
        Iterator<Test> it = this.fTests.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += it.next().countTestCases();
        }
        return i;
    }

    public String getName() {
        return this.fName;
    }

    @Override // junit.framework.Test
    public void run(TestResult result) {
        Iterator<Test> it = this.fTests.iterator();
        while (it.hasNext()) {
            Test next = it.next();
            if (!result.shouldStop()) {
                runTest(next, result);
            } else {
                return;
            }
        }
    }

    public void runTest(Test test, TestResult result) {
        test.run(result);
    }

    public void setName(String name) {
        this.fName = name;
    }

    public Test testAt(int index) {
        return this.fTests.get(index);
    }

    public int testCount() {
        return this.fTests.size();
    }

    public Enumeration<Test> tests() {
        return this.fTests.elements();
    }

    public String toString() {
        if (getName() != null) {
            return getName();
        }
        return super.toString();
    }

    private void addTestMethod(Method m, List<String> names, Class<?> theClass) {
        String name = m.getName();
        if (names.contains(name)) {
            return;
        }
        if (!isPublicTestMethod(m)) {
            if (isTestMethod(m)) {
                String name2 = m.getName();
                String canonicalName = theClass.getCanonicalName();
                StringBuilder sb = new StringBuilder(String.valueOf(name2).length() + 28 + String.valueOf(canonicalName).length());
                sb.append("Test method isn't public: ");
                sb.append(name2);
                sb.append("(");
                sb.append(canonicalName);
                sb.append(")");
                addTest(warning(sb.toString()));
                return;
            }
            return;
        }
        names.add(name);
        addTest(createTest(theClass, name));
    }

    private boolean isPublicTestMethod(Method m) {
        return isTestMethod(m) && Modifier.isPublic(m.getModifiers());
    }

    private boolean isTestMethod(Method m) {
        return m.getParameterTypes().length == 0 && m.getName().startsWith("test") && m.getReturnType().equals(Void.TYPE);
    }
}
