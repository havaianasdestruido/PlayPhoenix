package com.google.android.libraries.performance.primes.tracing;

import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.PrimesToken;
import com.google.android.libraries.performance.primes.tracing.SpanEvent;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.ArrayList;
import java.util.List;
import logs.proto.wireless.performance.mobile.PrimesTraceOuterClass;

/* loaded from: classes.dex */
public final class SpanProtoGenerator {
    private final SpanEvent rootSpan;
    private final List<PrimesTraceOuterClass.Span> result = new ArrayList();
    private long nextId = 1;

    public static SpanProtoGenerator create(PrimesToken token, SpanEvent rootSpan) {
        Preconditions.checkNotNull(token);
        return new SpanProtoGenerator(rootSpan);
    }

    private SpanProtoGenerator(SpanEvent rootSpan) {
        this.rootSpan = rootSpan;
    }

    private static PrimesTraceOuterClass.Span createSpanProto(SpanEvent spanEvent, long id, long parentId) {
        PrimesTraceOuterClass.Span.Builder newBuilder = PrimesTraceOuterClass.Span.newBuilder();
        if (spanEvent.eventNameType == SpanEvent.EventNameType.CONSTANT) {
            newBuilder.setConstantName(spanEvent.spanName);
        } else {
            newBuilder.setName(spanEvent.spanName);
        }
        newBuilder.setStartTimeMs(spanEvent.startMs).setDurationMs(spanEvent.getDurationMs()).setThreadId(spanEvent.threadId).setId(id).setParentId(parentId);
        int i = AnonymousClass1.$SwitchMap$com$google$android$libraries$performance$primes$tracing$SpanEvent$SpanType[spanEvent.spanType.ordinal()];
        if (i == 1) {
            newBuilder.setSpanType(PrimesTraceOuterClass.Span.SpanType.TRACE);
        } else if (i == 2) {
            newBuilder.setSpanType(PrimesTraceOuterClass.Span.SpanType.TIMER);
        } else {
            newBuilder.setSpanType(PrimesTraceOuterClass.Span.SpanType.NONE);
        }
        return newBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.libraries.performance.primes.tracing.SpanProtoGenerator$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$libraries$performance$primes$tracing$SpanEvent$SpanType;

        static {
            int[] iArr = new int[SpanEvent.SpanType.values().length];
            $SwitchMap$com$google$android$libraries$performance$primes$tracing$SpanEvent$SpanType = iArr;
            try {
                iArr[SpanEvent.SpanType.ROOT_SPAN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$libraries$performance$primes$tracing$SpanEvent$SpanType[SpanEvent.SpanType.TIMER_SPAN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private void traverse(SpanEvent span, long parentId) {
        List<SpanEvent> andResetChildren = span.getAndResetChildren();
        if (span.isThreadRootSpan() && andResetChildren.isEmpty()) {
            return;
        }
        long j = this.nextId;
        this.nextId = 1 + j;
        PrimesTraceOuterClass.Span.Builder builder = createSpanProto(span, j, parentId).toBuilder();
        if (span.isThreadRootSpan()) {
            builder.setDurationMs(andResetChildren.get(andResetChildren.size() - 1).endMs - span.startMs);
        }
        this.result.add(builder.build());
        for (SpanEvent spanEvent : andResetChildren) {
            traverse(spanEvent, builder.getId());
        }
    }

    PrimesTraceOuterClass.Span[] generate() {
        traverse(this.rootSpan, 0L);
        if (this.result.size() == 1) {
            PrimesLog.d("TraceDataToProto", "No other span except for root span. Dropping trace...", new Object[0]);
            return null;
        }
        List<PrimesTraceOuterClass.Span> list = this.result;
        return (PrimesTraceOuterClass.Span[]) list.toArray(new PrimesTraceOuterClass.Span[list.size()]);
    }

    public PrimesTraceOuterClass.Span[] generate(PrimesToken token) {
        Preconditions.checkNotNull(token);
        return generate();
    }
}
