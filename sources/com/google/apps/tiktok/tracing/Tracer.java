package com.google.apps.tiktok.tracing;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.libraries.stitch.flags.DefaultFalseFlag;
import com.google.android.libraries.stitch.flags.Flags;
import com.google.android.libraries.stitch.util.ThreadUtil;
import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class Tracer {
    private static int asyncTraceSetCount;
    static final DefaultFalseFlag ENABLE_SYSTRACE = new DefaultFalseFlag("tiktok_systrace");
    private static final WeakHashMap<Thread, ThreadState> allThreadStates = new WeakHashMap<>();
    private static boolean runningWithoutTrace = false;
    private static final ThreadLocal<ThreadState> CURRENT = new ThreadLocal<ThreadState>() { // from class: com.google.apps.tiktok.tracing.Tracer.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public ThreadState initialValue() {
            ThreadState threadState = new ThreadState(ThreadUtil.isMainThread());
            Thread currentThread = Thread.currentThread();
            synchronized (Tracer.allThreadStates) {
                Tracer.allThreadStates.put(currentThread, threadState);
            }
            return threadState;
        }
    };
    private static final Deque<Object> traceQueue = new ArrayDeque();
    private static final Deque<Trace> asyncCurrent = new ArrayDeque();
    private static final Object UNSET_ASYNC_TRACE = new Object();
    private static final Runnable TRACER_SET_ASYNC_RUNNABLE = Tracer$$Lambda$5.$instance;
    private static int asyncTraceSetAt = 0;
    private static final Runnable CLEAR_RUNNABLE = Tracer$$Lambda$6.$instance;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class ApiHelperForSdk29 {
        public static boolean isTraceEnabled() {
            return android.os.Trace.isEnabled();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface CoroutineCallback {
        void setTrace(Trace trace);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class ThreadState {
        CoroutineCallback coroutineCallback;
        final boolean supportsAsyncTrace;
        boolean enableSystrace = false;
        Trace trace = null;
        int startCpuTimeMs = 0;

        ThreadState(boolean z) {
            this.supportsAsyncTrace = z;
        }
    }

    public static SpanEndSignal beginSpan(String str, TracingRestricted tracingRestricted) {
        return beginSpan(str, tracingRestricted, SpanExtras.empty());
    }

    public static SpanEndSignal beginSpan(String str, TracingRestricted tracingRestricted, SpanExtras spanExtras) {
        return beginSpan(str, tracingRestricted, spanExtras, true);
    }

    public static SpanEndSignal beginSpan(String str, TracingRestricted tracingRestricted, SpanExtras spanExtras, boolean z) {
        Trace createChildTrace;
        Preconditions.checkNotNull(tracingRestricted);
        Trace trace = get();
        if (trace == null) {
            if (z) {
                checkTrace(true);
            }
            createChildTrace = new MissingTraceSpan(str, spanExtras);
        } else {
            createChildTrace = trace.createChildTrace(str, spanExtras);
        }
        set(createChildTrace);
        return new SpanEndSignal(createChildTrace);
    }

    private static void beginSystraceSection(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        android.os.Trace.beginSection(str);
    }

    private static IllegalStateException checkTrace(Trace trace) {
        if (trace == null) {
            return new IllegalStateException("Was supposed to have a trace - did you forget to propagate or create one? See http://go/tiktok-tracing for more details.");
        }
        if (trace instanceof ErrorTrace) {
            return new IllegalStateException("Was supposed to have a trace - did you forget to propagate or create one? See this exception's cause for the last place a trace was missing. See http://go/tiktok-tracing for more details.", ((ErrorTrace) trace).getException());
        }
        return null;
    }

    public static void checkTrace() {
        checkTrace(false, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkTrace(boolean z) {
        checkTrace(z, null);
    }

    static void checkTrace(boolean z, String str) {
        IllegalStateException checkTrace;
        if (!TraceCheckingFlag.isEnabled() || (checkTrace = checkTrace(get())) == null) {
            return;
        }
        if (!z && !TraceCheckingFlag.logOnFailure()) {
            throw checkTrace;
        }
        if (str == null) {
            str = "Tracer";
        }
        Log.e(str, "Missing trace", checkTrace);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void endSpan(Trace trace) {
        Preconditions.checkNotNull(trace);
        ThreadState threadState = CURRENT.get();
        Trace trace2 = threadState.trace;
        Preconditions.checkState(trace == trace2, "Wrong trace, expected %s but got %s", trace2.getName(), trace.getName());
        set(threadState, trace2.getParent());
    }

    private static void enterWithParents(Trace trace) {
        if (trace.getParent() != null) {
            enterWithParents(trace.getParent());
        }
        beginSystraceSection(trace.getName());
    }

    private static void exitWithParents(Trace trace) {
        android.os.Trace.endSection();
        if (trace.getParent() != null) {
            exitWithParents(trace.getParent());
        }
    }

    static Trace get() {
        return CURRENT.get().trace;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Trace getOrCreateDebug() {
        Trace trace = get();
        return trace == null ? new MissingRootTrace() : trace;
    }

    private static boolean isSystraceEnabled() {
        if (Build.VERSION.SDK_INT >= 29) {
            return ApiHelperForSdk29.isTraceEnabled();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            return Flags.get(ENABLE_SYSTRACE);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$static$0$Tracer() {
        Object remove = traceQueue.remove();
        if (remove == UNSET_ASYNC_TRACE) {
            asyncCurrent.pop();
        } else {
            asyncCurrent.push((Trace) remove);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$static$1$Tracer() {
        set(null);
        traceQueue.clear();
        ThreadUtil.removeCallbacksOnUiThread(TRACER_SET_ASYNC_RUNNABLE);
        asyncTraceSetCount = 0;
        asyncTraceSetAt = 0;
        asyncCurrent.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Trace set(Trace trace) {
        return set(CURRENT.get(), trace);
    }

    private static Trace set(ThreadState threadState, Trace trace) {
        Trace trace2 = threadState.trace;
        if (trace2 == trace) {
            return trace;
        }
        if (trace2 == null) {
            threadState.enableSystrace = isSystraceEnabled();
        }
        if (threadState.enableSystrace) {
            systrace(trace2, trace);
        }
        if ((trace != null && trace.supportsCpuTime()) || (trace2 != null && trace2.supportsCpuTime())) {
            int currentThreadTimeMillis = (int) SystemClock.currentThreadTimeMillis();
            int i = currentThreadTimeMillis - threadState.startCpuTimeMs;
            if (i > 0 && trace2 != null && trace2.supportsCpuTime()) {
                trace2.addCpuTimeMs(i);
            }
            threadState.startCpuTimeMs = currentThreadTimeMillis;
        }
        threadState.trace = trace;
        CoroutineCallback coroutineCallback = threadState.coroutineCallback;
        if (coroutineCallback != null) {
            coroutineCallback.setTrace(trace);
        }
        return trace2;
    }

    private static void systrace(Trace trace, Trace trace2) {
        if (trace != null) {
            if (trace2 != null) {
                if (trace.getParent() == trace2) {
                    android.os.Trace.endSection();
                    return;
                } else if (trace == trace2.getParent()) {
                    beginSystraceSection(trace2.getName());
                    return;
                }
            }
            exitWithParents(trace);
        }
        if (trace2 != null) {
            enterWithParents(trace2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String traceName(Trace trace) {
        if (trace.getParent() == null) {
            return trace.getName();
        }
        String traceName = traceName(trace.getParent());
        String name = trace.getName();
        return new StringBuilder(String.valueOf(traceName).length() + 4 + String.valueOf(name).length()).append(traceName).append(" -> ").append(name).toString();
    }
}
