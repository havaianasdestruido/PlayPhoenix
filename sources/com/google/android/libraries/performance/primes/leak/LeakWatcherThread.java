package com.google.android.libraries.performance.primes.leak;

import android.os.Debug;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.hprof.HprofAnalyzer;
import com.google.android.libraries.stitch.util.Preconditions;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* loaded from: classes.dex */
class LeakWatcherThread extends Thread {
    final Deque<Object> dummyQueue;
    private final Deque<GarbageReference> garbageListQueue;
    private File hprofFile;
    private final GarbageReference incomingList;
    private final LeakListener leakListener;
    private final boolean quantifyLeakSizeEnabled;
    final GarbageReference queueForDump;
    private final GarbageReferenceFactory referenceFactory;
    private final ReferenceQueue<Object> referenceQueue;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface GarbageReferenceFactory {
        GarbageReference newReference(Object o, String name, ReferenceQueue<Object> refQueue);
    }

    private LeakWatcherThread(ReferenceQueue<Object> referenceQueue, GarbageReferenceFactory referenceFactory, LeakListener leakListener, boolean quantifyLeakSizeEnabled) {
        this.dummyQueue = new ArrayDeque(20);
        this.garbageListQueue = new ArrayDeque(3);
        setName("Primes-Watcher");
        this.referenceQueue = referenceQueue;
        this.leakListener = leakListener;
        this.referenceFactory = referenceFactory;
        this.quantifyLeakSizeEnabled = quantifyLeakSizeEnabled;
        this.incomingList = new GarbageReference("Sentinel", "Sentinel", referenceQueue);
        this.queueForDump = new GarbageReference("Sentinel", "Sentinel", referenceQueue);
        for (int i = 0; i < 20; i++) {
            this.dummyQueue.add(new Object());
        }
        for (int i2 = 0; i2 < 3; i2++) {
            this.garbageListQueue.add(new GarbageReference("Sentinel", "Sentinel", referenceQueue));
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (!isInterrupted()) {
            try {
                Thread.sleep(5000L);
                processOneRound();
            } catch (InterruptedException e) {
                interrupt();
                if (this.hprofFile != null) {
                    interrupted();
                    dumpAndAnalyzeHeap();
                }
            }
        }
        synchronized (this.incomingList) {
            this.incomingList.next = null;
        }
        this.dummyQueue.clear();
        this.garbageListQueue.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void watch(Object object, String name) {
        Preconditions.checkNotNull(name);
        Preconditions.checkNotNull(object);
        PrimesLog.d("LeakWatcherThread", "Watching %s", name);
        GarbageReference newReference = this.referenceFactory.newReference(object, name, this.referenceQueue);
        synchronized (this.incomingList) {
            newReference.insertAfter(this.incomingList);
        }
    }

    void processOneRound() throws InterruptedException {
        readAndProcessQueueTillDummyCollected();
        advanceListQueue();
    }

    private void readAndProcessQueueTillDummyCollected() throws InterruptedException {
        Object poll = this.dummyQueue.poll();
        this.dummyQueue.offer(new Object());
        GarbageReference newReference = this.referenceFactory.newReference(poll, "", this.referenceQueue);
        boolean z = false;
        while (!z) {
            Reference<? extends Object> reference = null;
            while (reference == null) {
                try {
                    reference = this.referenceQueue.remove();
                } catch (InterruptedException e) {
                    if (this.hprofFile != null) {
                        dumpAndAnalyzeHeap();
                    } else {
                        throw e;
                    }
                }
            }
            while (reference != null) {
                if (reference == newReference) {
                    Preconditions.checkState(!z, "Only one dummy released at a time.");
                    z = true;
                } else {
                    this.leakListener.onReleased(removeRef((GarbageReference) reference));
                }
                reference = this.referenceQueue.poll();
            }
            if (!z) {
                this.leakListener.onBatchComplete(false);
            }
        }
    }

    private void advanceListQueue() {
        GarbageReference poll = this.garbageListQueue.poll();
        int i = 0;
        boolean z = poll.next != null;
        if (PrimesLog.dLoggable("LeakWatcherThread")) {
            String[] strArr = new String[1];
            strArr[0] = z ? "" : "no";
            PrimesLog.d("LeakWatcherThread", "Check for leak: %s leak found", strArr);
        }
        GarbageReference garbageReference = this.queueForDump;
        while (true) {
            garbageReference = garbageReference.next;
            if (garbageReference == null) {
                break;
            }
            i++;
        }
        while (poll.next != null) {
            GarbageReference removeSelf = poll.next.removeSelf();
            this.leakListener.onLeaked(removeSelf.name);
            if (i < 500) {
                removeSelf.insertAfter(this.queueForDump);
                i++;
            }
        }
        this.garbageListQueue.offer(poll);
        synchronized (this.incomingList) {
            if (this.incomingList.next != null) {
                poll.next = this.incomingList.next;
                poll.next.prev = poll;
                this.incomingList.next = null;
            }
        }
        this.leakListener.onBatchComplete(z);
    }

    private String removeRef(GarbageReference ref) {
        GarbageReference garbageReference = ref.prev;
        GarbageReference garbageReference2 = this.incomingList;
        if (garbageReference == garbageReference2) {
            synchronized (garbageReference2) {
                ref.removeSelf();
            }
        } else {
            ref.removeSelf();
        }
        return ref.name;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean scheduleHeapDumpAndAnalysis(File hprofFile) {
        if (this.queueForDump.next != null) {
            this.hprofFile = (File) Preconditions.checkNotNull(hprofFile);
            interrupt();
            PrimesLog.d("LeakWatcherThread", "Schedule for heap dump", new Object[0]);
            return true;
        }
        PrimesLog.d("LeakWatcherThread", "Skip heap dump. No leak suspects found.", new Object[0]);
        return false;
    }

    private void dumpAndAnalyzeHeap() {
        Preconditions.checkState(this.hprofFile != null);
        if (this.hprofFile.exists()) {
            PrimesLog.d("LeakWatcherThread", "Abort dumping heap because heapdump file %s exists", this.hprofFile.getName());
            this.hprofFile = null;
            return;
        }
        GarbageReference garbageReference = new GarbageReference("Sentinel", "Sentinel", this.referenceQueue);
        synchronized (this.incomingList) {
            garbageReference.insertAfter(this.incomingList);
            this.incomingList.next = null;
            garbageReference.prev = null;
        }
        try {
            long nanoTime = System.nanoTime();
            Debug.dumpHprofData(this.hprofFile.getAbsolutePath());
            if (PrimesLog.dLoggable("LeakWatcherThread")) {
                PrimesLog.d("LeakWatcherThread", "Hprof dumped. File size: %d  MB. Took %d ms.", Long.valueOf(this.hprofFile.length() / 1048576), Long.valueOf((System.nanoTime() - nanoTime) / 1000000));
            }
            long nanoTime2 = System.nanoTime();
            List<LeakInfo> checkTrackedObjectsForLeak = new HprofAnalyzer(this.hprofFile, this.quantifyLeakSizeEnabled).checkTrackedObjectsForLeak(GarbageReference.class.getName());
            if (!checkTrackedObjectsForLeak.isEmpty()) {
                this.leakListener.onHeapDumpResult(checkTrackedObjectsForLeak);
            }
            for (GarbageReference garbageReference2 : this.garbageListQueue) {
                garbageReference2.removeSelf();
            }
            this.queueForDump.removeSelf();
            if (PrimesLog.dLoggable("LeakWatcherThread")) {
                int size = checkTrackedObjectsForLeak.size();
                StringBuilder sb = new StringBuilder(69);
                sb.append("Found ");
                sb.append(size);
                sb.append(" leak(s). The analysis took ");
                sb.append((System.nanoTime() - nanoTime2) / 1000000);
                sb.append(" ms.");
                PrimesLog.d("LeakWatcherThread", sb.toString(), new Object[0]);
            }
        } catch (Throwable th) {
            try {
                PrimesLog.d("LeakWatcherThread", "Failed to analyze dump", th, new Object[0]);
                synchronized (this.incomingList) {
                    while (garbageReference.next != null) {
                        garbageReference.next.removeSelf().insertAfter(this.incomingList);
                    }
                }
            } finally {
                File file = this.hprofFile;
                this.hprofFile = null;
                file.delete();
            }
        }
    }

    /* loaded from: classes.dex */
    static class LeakWatcherThreadFactory {
        private final boolean quantifyLeakSizeEnabled;

        public LeakWatcherThreadFactory(boolean quantifyLeakSizeEnabled) {
            this.quantifyLeakSizeEnabled = quantifyLeakSizeEnabled;
        }

        public LeakWatcherThread newInstance(LeakListener leakListener) {
            return new LeakWatcherThread(new ReferenceQueue(), new GarbageReferenceFactoryImpl(), leakListener, this.quantifyLeakSizeEnabled);
        }
    }

    /* loaded from: classes.dex */
    private static final class GarbageReferenceFactoryImpl implements GarbageReferenceFactory {
        private GarbageReferenceFactoryImpl() {
        }

        @Override // com.google.android.libraries.performance.primes.leak.LeakWatcherThread.GarbageReferenceFactory
        public GarbageReference newReference(Object o, String name, ReferenceQueue<Object> refQueue) {
            return new GarbageReference(o, name, refQueue);
        }
    }
}
