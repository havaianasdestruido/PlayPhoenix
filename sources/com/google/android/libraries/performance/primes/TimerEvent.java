package com.google.android.libraries.performance.primes;

import com.google.android.libraries.performance.primes.metriccapture.TimeCapture;
import com.google.android.libraries.stitch.util.Preconditions;
import logs.proto.wireless.performance.mobile.PrimesTraceOuterClass;

/* loaded from: classes.dex */
public final class TimerEvent {
    static final TimerEvent EMPTY_TIMER = new TimerEvent();
    private long endMs;
    boolean hasTrace;
    private final long startMs;
    private TimerStatus timerStatus;

    /* renamed from: com.google.android.libraries.performance.primes.TimerEvent$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$libraries$performance$primes$TimerEvent$TimerStatus;

        static {
            int[] iArr = new int[TimerStatus.values().length];
            $SwitchMap$com$google$android$libraries$performance$primes$TimerEvent$TimerStatus = iArr;
            try {
                iArr[TimerStatus.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$libraries$performance$primes$TimerEvent$TimerStatus[TimerStatus.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$libraries$performance$primes$TimerEvent$TimerStatus[TimerStatus.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$libraries$performance$primes$TimerEvent$TimerStatus[TimerStatus.CANCEL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum TimerStatus {
        UNKNOWN,
        SUCCESS,
        ERROR,
        CANCEL;

        /* JADX INFO: Access modifiers changed from: package-private */
        public PrimesTraceOuterClass.EndStatus toProto() {
            int i = AnonymousClass1.$SwitchMap$com$google$android$libraries$performance$primes$TimerEvent$TimerStatus[ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return PrimesTraceOuterClass.EndStatus.CANCEL;
                        }
                        return PrimesTraceOuterClass.EndStatus.UNKNOWN_STATUS;
                    }
                    return PrimesTraceOuterClass.EndStatus.ERROR;
                }
                return PrimesTraceOuterClass.EndStatus.SUCCESS;
            }
            return PrimesTraceOuterClass.EndStatus.UNKNOWN_STATUS;
        }
    }

    TimerEvent() {
        this(TimeCapture.getTime());
    }

    private TimerEvent(long startMs) {
        this.endMs = -1L;
        this.timerStatus = TimerStatus.UNKNOWN;
        this.hasTrace = false;
        this.startMs = startMs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TimerEvent(long startMs, long endMs) {
        this.endMs = -1L;
        this.timerStatus = TimerStatus.UNKNOWN;
        this.hasTrace = false;
        Preconditions.checkArgument(endMs >= startMs, "End time %s is before start time %s.", Long.valueOf(endMs), Long.valueOf(startMs));
        this.startMs = startMs;
        this.endMs = endMs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getDuration() {
        return this.endMs - this.startMs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TimerStatus getTimerStatus() {
        return this.timerStatus;
    }
}
