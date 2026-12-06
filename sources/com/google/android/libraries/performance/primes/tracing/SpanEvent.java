package com.google.android.libraries.performance.primes.tracing;

import com.google.android.libraries.performance.primes.PrimesToken;
import com.google.android.libraries.performance.primes.metriccapture.TimeCapture;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class SpanEvent {
    static final SpanEvent EMPTY_SPAN = newSpan("");
    private volatile List<SpanEvent> children;
    long endMs;
    final EventNameType eventNameType;
    String spanName;
    SpanType spanType;
    long startMs;
    final long threadId;

    /* loaded from: classes.dex */
    public enum EventNameType {
        CONSTANT,
        CUSTOM
    }

    /* loaded from: classes.dex */
    public enum SpanType {
        THREAD_ROOT_SPAN,
        ROOT_SPAN,
        CHILD_SPAN,
        TIMER_SPAN
    }

    static SpanEvent newSpan(String spanName) {
        return new SpanEvent(spanName, EventNameType.CONSTANT, TimeCapture.getTime(), -1L, Thread.currentThread().getId(), SpanType.CHILD_SPAN);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SpanEvent newSpan(String spanName, EventNameType eventNameType, long threadId, SpanType spanType) {
        return new SpanEvent(spanName, eventNameType, TimeCapture.getTime(), -1L, threadId, spanType);
    }

    public static SpanEvent newSpan(PrimesToken token, String spanName, EventNameType eventNameType, long startMs, long endMs, long threadId, SpanType spanType) {
        Preconditions.checkNotNull(token);
        return new SpanEvent(spanName, eventNameType, startMs, endMs, threadId, spanType);
    }

    private SpanEvent(String spanName, EventNameType eventNameType, long startMs, long endMs, long threadId, SpanType spanType) {
        this.endMs = -1L;
        this.spanName = spanName;
        this.eventNameType = eventNameType;
        this.startMs = startMs;
        this.endMs = endMs;
        this.threadId = threadId;
        this.spanType = spanType;
        if (spanType == SpanType.THREAD_ROOT_SPAN) {
            this.children = Collections.synchronizedList(new ArrayList());
        } else {
            this.children = Collections.emptyList();
        }
    }

    public void addChildSpans(PrimesToken token, List<SpanEvent> spans) {
        Preconditions.checkNotNull(token);
        addChildSpans(spans);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addChildSpans(List<SpanEvent> spans) {
        if (this.children == Collections.EMPTY_LIST) {
            this.children = new ArrayList();
        }
        this.children.addAll(spans);
    }

    public void addChildSpan(PrimesToken token, SpanEvent span) {
        Preconditions.checkNotNull(token);
        addChildSpan(span);
    }

    void addChildSpan(SpanEvent span) {
        if (this.children == Collections.EMPTY_LIST) {
            this.children = new ArrayList();
        }
        this.children.add(span);
    }

    public void setSpanType(PrimesToken token, SpanType spanType) {
        Preconditions.checkNotNull(token);
        this.spanType = spanType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<SpanEvent> getAndResetChildren() {
        List<SpanEvent> list = this.children;
        this.children = NoopList.getInstance();
        return list;
    }

    public boolean hasValidChildren(PrimesToken token) {
        Preconditions.checkNotNull(token);
        boolean z = false;
        for (SpanEvent spanEvent : this.children) {
            z |= (spanEvent.isThreadRootSpan() && spanEvent.children.isEmpty()) ? false : true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isThreadRootSpan() {
        return this.spanType == SpanType.THREAD_ROOT_SPAN;
    }

    public long getDurationMs() {
        long j = this.endMs;
        if (j == -1) {
            return -1L;
        }
        return j - this.startMs;
    }

    public long getStartMs() {
        return this.startMs;
    }
}
