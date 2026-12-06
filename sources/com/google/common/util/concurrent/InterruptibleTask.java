package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
abstract class InterruptibleTask<T> extends AtomicReference<Runnable> implements Runnable {
    private static final Runnable DONE = new DoNothingRunnable();
    private static final Runnable INTERRUPTING = new DoNothingRunnable();
    private static final Runnable PARKED = new DoNothingRunnable();

    abstract void afterRanInterruptibly(T result, Throwable error);

    abstract boolean isDone();

    abstract T runInterruptibly() throws Exception;

    abstract String toPendingString();

    /* loaded from: classes2.dex */
    private static final class DoNothingRunnable implements Runnable {
        private DoNothingRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        T runInterruptibly;
        Thread currentThread = Thread.currentThread();
        if (!compareAndSet(null, currentThread)) {
            return;
        }
        boolean z = !isDone();
        if (!z) {
            runInterruptibly = null;
        } else {
            try {
                runInterruptibly = runInterruptibly();
            } catch (Throwable th) {
                if (!compareAndSet(currentThread, DONE)) {
                    Runnable runnable = get();
                    boolean z2 = false;
                    int i = 0;
                    while (true) {
                        if (runnable != INTERRUPTING && runnable != PARKED) {
                            break;
                        }
                        i++;
                        if (i > 1000) {
                            Runnable runnable2 = PARKED;
                            if (runnable == runnable2 || compareAndSet(INTERRUPTING, runnable2)) {
                                boolean z3 = Thread.interrupted() || z2;
                                LockSupport.park(this);
                                z2 = z3;
                            }
                        } else {
                            Thread.yield();
                        }
                        runnable = get();
                    }
                    if (z2) {
                        currentThread.interrupt();
                    }
                }
                if (z) {
                    afterRanInterruptibly(null, th);
                    return;
                }
                return;
            }
        }
        if (!compareAndSet(currentThread, DONE)) {
            Runnable runnable3 = get();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (runnable3 != INTERRUPTING && runnable3 != PARKED) {
                    break;
                }
                i2++;
                if (i2 > 1000) {
                    Runnable runnable4 = PARKED;
                    if (runnable3 == runnable4 || compareAndSet(INTERRUPTING, runnable4)) {
                        boolean z5 = Thread.interrupted() || z4;
                        LockSupport.park(this);
                        z4 = z5;
                    }
                } else {
                    Thread.yield();
                }
                runnable3 = get();
            }
            if (z4) {
                currentThread.interrupt();
            }
        }
        if (z) {
            afterRanInterruptibly(runInterruptibly, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void interruptTask() {
        Runnable runnable = get();
        if ((runnable instanceof Thread) && compareAndSet(runnable, INTERRUPTING)) {
            try {
                ((Thread) runnable).interrupt();
            } finally {
                if (getAndSet(DONE) == PARKED) {
                    LockSupport.unpark((Thread) runnable);
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = get();
        if (runnable == DONE) {
            str = "running=[DONE]";
        } else if (runnable == INTERRUPTING) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 21);
            sb.append("running=[RUNNING ON ");
            sb.append(name);
            sb.append("]");
            str = sb.toString();
        } else {
            str = "running=[NOT STARTED YET]";
        }
        String pendingString = toPendingString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(pendingString).length());
        sb2.append(str);
        sb2.append(", ");
        sb2.append(pendingString);
        return sb2.toString();
    }
}
