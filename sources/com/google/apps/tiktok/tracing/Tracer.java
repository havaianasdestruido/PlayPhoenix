package com.google.apps.tiktok.tracing;

import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.libraries.stitch.flags.DefaultFalseFlag;
import com.google.android.libraries.stitch.flags.Flags;
import com.google.android.libraries.stitch.util.ThreadUtil;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class Tracer {
    private static Trace asyncCurrent;
    private static int asyncTraceSetCount;
    private static Trace nonConfigurationTrace;
    static final DefaultFalseFlag ENABLE_SYSTRACE = new DefaultFalseFlag("tiktok_systrace");
    private static final ThreadLocal<ThreadState> CURRENT = new ThreadLocal<ThreadState>() { // from class: com.google.apps.tiktok.tracing.Tracer.1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public ThreadState initialValue() {
            return new ThreadState(ThreadUtil.isMainThread());
        }
    };
    private static final List<Trace> TRACE_QUEUE = new ArrayList();
    private static final Runnable TRACER_SET_ASYNC_RUNNABLE = Tracer$$Lambda$1.$instance;
    private static int asyncTraceSetAt = 0;
    private static final Runnable CLEAR_RUNNABLE = Tracer$$Lambda$2.$instance;

    private static boolean isSystraceEnabled() {
        if (Build.VERSION.SDK_INT >= 29) {
            return android.os.Trace.isEnabled();
        }
        if (Build.VERSION.SDK_INT >= 18) {
            return Flags.get(ENABLE_SYSTRACE);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void endSpan(Trace expected) {
        Preconditions.checkNotNull(expected);
        ThreadState threadState = CURRENT.get();
        Trace trace = threadState.trace;
        Preconditions.checkState(expected == trace, "Wrong trace, expected %s but got %s", trace.getName(), expected.getName());
        set(threadState, trace.getParent(), true);
    }

    public static void checkTrace() {
        checkTrace(false, null);
    }

    static void checkTrace(boolean logOnFailure, String tag) {
        IllegalStateException checkTrace;
        if (TraceCheckingFlag.isEnabled() && (checkTrace = checkTrace(get())) != null) {
            if (logOnFailure || TraceCheckingFlag.logOnFailure()) {
                if (tag == null) {
                    tag = "Tracer";
                }
                Log.e(tag, "Missing trace", checkTrace);
                return;
            }
            throw checkTrace;
        }
    }

    private static IllegalStateException checkTrace(Trace parent) {
        if (parent == null) {
            return new IllegalStateException("Was supposed to have a trace - did you forget to propagate or create one? See http://go/tiktok-tracing for more details.");
        }
        if (parent instanceof ErrorTrace) {
            return new IllegalStateException("Was supposed to have a trace - did you forget to propagate or create one? See this exception's cause for the last place a trace was missing. See http://go/tiktok-tracing for more details.", ((ErrorTrace) parent).getException());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ThreadState {
        boolean supportsAsyncTrace;
        boolean enableSystrace = false;
        Trace trace = null;
        int startCpuTimeMs = 0;

        ThreadState(boolean isMainThread) {
            this.supportsAsyncTrace = isMainThread;
        }
    }

    static Trace get() {
        return CURRENT.get().trace;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Trace getOrCreateDebug() {
        Trace trace = get();
        if (trace == null) {
            return new MissingRootTrace();
        }
        return trace;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$static$1$Tracer() {
        nonConfigurationTrace = null;
        set(null, false);
        TRACE_QUEUE.clear();
        ThreadUtil.removeCallbacksOnUiThread(TRACER_SET_ASYNC_RUNNABLE);
        asyncTraceSetCount = 0;
        asyncTraceSetAt = 0;
        asyncCurrent = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Trace set(Trace trace) {
        return set(trace, true);
    }

    private static Trace set(Trace trace, boolean handleAsyncTrace) {
        return set(CURRENT.get(), trace, handleAsyncTrace);
    }

    private static Trace set(ThreadState state, Trace trace, boolean handleAsyncTrace) {
        Trace trace2 = state.trace;
        if (trace2 == trace) {
            return trace;
        }
        if (trace2 == null) {
            state.enableSystrace = isSystraceEnabled();
        }
        if (state.enableSystrace) {
            systrace(trace2, trace);
        }
        if ((trace != null && trace.supportsCpuTime()) || (trace2 != null && trace2.supportsCpuTime())) {
            int currentThreadTimeMillis = (int) SystemClock.currentThreadTimeMillis();
            int i = currentThreadTimeMillis - state.startCpuTimeMs;
            if (i > 0 && trace2 != null && trace2.supportsCpuTime()) {
                trace2.addCpuTimeMs(i);
            }
            state.startCpuTimeMs = currentThreadTimeMillis;
        }
        state.trace = trace;
        if (state.supportsAsyncTrace && handleAsyncTrace) {
            TRACE_QUEUE.add(trace);
            ThreadUtil.postOnUiThread(TRACER_SET_ASYNC_RUNNABLE);
        }
        return trace2;
    }

    private static void systrace(Trace currentTrace, Trace newTrace) {
        if (currentTrace != null) {
            if (newTrace != null) {
                if (currentTrace.getParent() == newTrace) {
                    android.os.Trace.endSection();
                    return;
                } else if (currentTrace == newTrace.getParent()) {
                    beginSystraceSection(newTrace.getName());
                    return;
                }
            }
            exitWithParents(currentTrace);
        }
        if (newTrace != null) {
            enterWithParents(newTrace);
        }
    }

    private static void beginSystraceSection(String name) {
        if (name.length() > 127) {
            name = name.substring(0, 127);
        }
        android.os.Trace.beginSection(name);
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String traceName(Trace trace) {
        if (trace.getParent() == null) {
            return trace.getName();
        }
        String traceName = traceName(trace.getParent());
        String name = trace.getName();
        StringBuilder sb = new StringBuilder(String.valueOf(traceName).length() + 4 + String.valueOf(name).length());
        sb.append(traceName);
        sb.append(" -> ");
        sb.append(name);
        return sb.toString();
    }
}
