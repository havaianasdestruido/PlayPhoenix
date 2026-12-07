package com.google.android.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer.ExoPlayer;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.PriorityHandlerThread;
import com.google.android.exoplayer.util.TraceUtil;
import com.google.android.exoplayer.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ExoPlayerImplInternal implements Handler.Callback {
    private long elapsedRealtimeUs;
    private final List<TrackRenderer> enabledRenderers;
    private final Handler eventHandler;
    private final Handler handler;
    private final HandlerThread internalPlaybackThread;
    private long lastSeekPositionMs;
    private final long minBufferUs;
    private final long minRebufferUs;
    private boolean playWhenReady;
    private volatile long positionUs;
    private boolean rebuffering;
    private boolean released;
    private MediaClock rendererMediaClock;
    private TrackRenderer rendererMediaClockSource;
    private TrackRenderer[] renderers;
    private final int[] selectedTrackIndices;
    private final MediaFormat[][] trackFormats;
    private int customMessagesSent = 0;
    private int customMessagesProcessed = 0;
    private int state = 1;
    private volatile long durationUs = -1;
    private volatile long bufferedPositionUs = -1;
    private final StandaloneMediaClock standaloneMediaClock = new StandaloneMediaClock();
    private final AtomicInteger pendingSeekCount = new AtomicInteger();

    public ExoPlayerImplInternal(Handler eventHandler, boolean playWhenReady, int[] selectedTrackIndices, int minBufferMs, int minRebufferMs) {
        this.eventHandler = eventHandler;
        this.playWhenReady = playWhenReady;
        this.minBufferUs = minBufferMs * 1000;
        this.minRebufferUs = minRebufferMs * 1000;
        this.selectedTrackIndices = Arrays.copyOf(selectedTrackIndices, selectedTrackIndices.length);
        this.enabledRenderers = new ArrayList(selectedTrackIndices.length);
        this.trackFormats = new MediaFormat[selectedTrackIndices.length];
        PriorityHandlerThread priorityHandlerThread = new PriorityHandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.internalPlaybackThread = priorityHandlerThread;
        priorityHandlerThread.start();
        this.handler = new Handler(this.internalPlaybackThread.getLooper(), this);
    }

    public long getCurrentPosition() {
        return this.pendingSeekCount.get() > 0 ? this.lastSeekPositionMs : this.positionUs / 1000;
    }

    public void prepare(TrackRenderer... renderers) {
        this.handler.obtainMessage(1, renderers).sendToTarget();
    }

    public void setPlayWhenReady(boolean playWhenReady) {
        this.handler.obtainMessage(3, playWhenReady ? 1 : 0, 0).sendToTarget();
    }

    public void seekTo(long positionMs) {
        this.lastSeekPositionMs = positionMs;
        this.pendingSeekCount.incrementAndGet();
        this.handler.obtainMessage(6, Util.getTopInt(positionMs), Util.getBottomInt(positionMs)).sendToTarget();
    }

    public void sendMessage(ExoPlayer.ExoPlayerComponent target, int messageType, Object message) {
        this.customMessagesSent++;
        this.handler.obtainMessage(9, messageType, 0, Pair.create(target, message)).sendToTarget();
    }

    public synchronized void release() {
        if (this.released) {
            return;
        }
        this.handler.sendEmptyMessage(5);
        while (!this.released) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        this.internalPlaybackThread.quit();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        OutOfMemoryError e = null;
        try {
            switch (msg.what) {
                case 1:
                    prepareInternal((TrackRenderer[]) msg.obj);
                    return true;
                case 2:
                    incrementalPrepareInternal();
                    return true;
                case 3:
                    setPlayWhenReadyInternal(msg.arg1 != 0);
                    return true;
                case 4:
                    stopInternal();
                    return true;
                case 5:
                    releaseInternal();
                    return true;
                case 6:
                    seekToInternal(Util.getLong(msg.arg1, msg.arg2));
                    return true;
                case 7:
                    doSomeWork();
                    return true;
                case 8:
                    setRendererSelectedTrackInternal(msg.arg1, msg.arg2);
                    return true;
                case 9:
                    sendMessageInternal(msg.arg1, msg.obj);
                    return true;
                default:
                    return false;
            }
        } catch (ExoPlaybackException e_caught) {
            Log.e("ExoPlayerImplInternal", "Internal track renderer error.", e_caught);
            this.eventHandler.obtainMessage(4, e_caught).sendToTarget();
            stopInternal();
            return true;
        } catch (OutOfMemoryError e2) {
            Log.e("ExoPlayerImplInternal", "Internal runtime error.", e2);
            this.eventHandler.obtainMessage(4, new ExoPlaybackException(e2, true)).sendToTarget();
            stopInternal();
            return true;
        } catch (RuntimeException e3) {
            Log.e("ExoPlayerImplInternal", "Internal runtime error.", e3);
            this.eventHandler.obtainMessage(4, new ExoPlaybackException(e3, true)).sendToTarget();
            stopInternal();
            return true;
        }
    }

    private void setState(int state) {
        if (this.state != state) {
            this.state = state;
            this.eventHandler.obtainMessage(2, state, 0).sendToTarget();
        }
    }

    private void prepareInternal(TrackRenderer[] renderers) throws ExoPlaybackException {
        resetInternal();
        this.renderers = renderers;
        Arrays.fill(this.trackFormats, (Object) null);
        setState(2);
        incrementalPrepareInternal();
    }

    private void incrementalPrepareInternal() throws ExoPlaybackException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        boolean z = true;
        while (true) {
            TrackRenderer[] trackRendererArr = this.renderers;
            if (i >= trackRendererArr.length) {
                break;
            }
            TrackRenderer trackRenderer = trackRendererArr[i];
            if (trackRenderer.getState() == 0 && trackRenderer.prepare(this.positionUs) == 0) {
                trackRenderer.maybeThrowError();
                z = false;
            }
            i++;
        }
        if (!z) {
            scheduleNextOperation(2, elapsedRealtime, 10L);
            return;
        }
        long j = 0;
        int i2 = 0;
        boolean z2 = true;
        boolean z3 = true;
        while (true) {
            TrackRenderer[] trackRendererArr2 = this.renderers;
            if (i2 >= trackRendererArr2.length) {
                break;
            }
            TrackRenderer trackRenderer2 = trackRendererArr2[i2];
            int trackCount = trackRenderer2.getTrackCount();
            MediaFormat[] mediaFormatArr = new MediaFormat[trackCount];
            for (int i3 = 0; i3 < trackCount; i3++) {
                mediaFormatArr[i3] = trackRenderer2.getFormat(i3);
            }
            this.trackFormats[i2] = mediaFormatArr;
            if (trackCount > 0) {
                if (j != -1) {
                    long durationUs = trackRenderer2.getDurationUs();
                    if (durationUs == -1) {
                        j = -1;
                    } else if (durationUs != -2) {
                        j = Math.max(j, durationUs);
                    }
                }
                int i4 = this.selectedTrackIndices[i2];
                if (i4 >= 0 && i4 < trackCount) {
                    enableRenderer(trackRenderer2, i4, false);
                    z2 = z2 && trackRenderer2.isEnded();
                    z3 = z3 && rendererReadyOrEnded(trackRenderer2);
                }
            }
            i2++;
        }
        this.durationUs = j;
        if (z2 && (j == -1 || j <= this.positionUs)) {
            this.state = 5;
        } else {
            this.state = z3 ? 4 : 3;
        }
        this.eventHandler.obtainMessage(1, this.state, 0, this.trackFormats).sendToTarget();
        if (this.playWhenReady && this.state == 4) {
            startRenderers();
        }
        this.handler.sendEmptyMessage(7);
    }

    private void enableRenderer(TrackRenderer renderer, int trackIndex, boolean joining) throws ExoPlaybackException {
        renderer.enable(trackIndex, this.positionUs, joining);
        this.enabledRenderers.add(renderer);
        MediaClock mediaClock = renderer.getMediaClock();
        if (mediaClock != null) {
            Assertions.checkState(this.rendererMediaClock == null);
            this.rendererMediaClock = mediaClock;
            this.rendererMediaClockSource = renderer;
        }
    }

    private boolean rendererReadyOrEnded(TrackRenderer renderer) {
        if (renderer.isEnded()) {
            return true;
        }
        if (renderer.isReady()) {
            if (this.state == 4) {
                return true;
            }
            long durationUs = renderer.getDurationUs();
            long bufferedPositionUs = renderer.getBufferedPositionUs();
            long j = this.rebuffering ? this.minRebufferUs : this.minBufferUs;
            if (j <= 0 || bufferedPositionUs == -1 || bufferedPositionUs == -3 || bufferedPositionUs >= this.positionUs + j) {
                return true;
            }
            return (durationUs == -1 || durationUs == -2 || bufferedPositionUs < durationUs) ? false : true;
        }
        return false;
    }

    private void setPlayWhenReadyInternal(boolean playWhenReady) throws ExoPlaybackException {
        try {
            this.rebuffering = false;
            this.playWhenReady = playWhenReady;
            if (!playWhenReady) {
                stopRenderers();
                updatePositionUs();
            } else if (this.state == 4) {
                startRenderers();
                this.handler.sendEmptyMessage(7);
            } else if (this.state == 3) {
                this.handler.sendEmptyMessage(7);
            }
        } finally {
            this.eventHandler.obtainMessage(3).sendToTarget();
        }
    }

    private void startRenderers() throws ExoPlaybackException {
        this.rebuffering = false;
        this.standaloneMediaClock.start();
        for (int i = 0; i < this.enabledRenderers.size(); i++) {
            this.enabledRenderers.get(i).start();
        }
    }

    private void stopRenderers() throws ExoPlaybackException {
        this.standaloneMediaClock.stop();
        for (int i = 0; i < this.enabledRenderers.size(); i++) {
            ensureStopped(this.enabledRenderers.get(i));
        }
    }

    private void updatePositionUs() {
        if (this.rendererMediaClock != null && this.enabledRenderers.contains(this.rendererMediaClockSource) && !this.rendererMediaClockSource.isEnded()) {
            this.positionUs = this.rendererMediaClock.getPositionUs();
            this.standaloneMediaClock.setPositionUs(this.positionUs);
        } else {
            this.positionUs = this.standaloneMediaClock.getPositionUs();
        }
        this.elapsedRealtimeUs = SystemClock.elapsedRealtime() * 1000;
    }

    private void doSomeWork() throws ExoPlaybackException {
        long j;
        TraceUtil.beginSection("doSomeWork");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.durationUs != -1) {
            j = this.durationUs;
        } else {
            j = Long.MAX_VALUE;
        }
        updatePositionUs();
        long j2 = j;
        boolean z = true;
        boolean z2 = true;
        for (int i = 0; i < this.enabledRenderers.size(); i++) {
            TrackRenderer trackRenderer = this.enabledRenderers.get(i);
            trackRenderer.doSomeWork(this.positionUs, this.elapsedRealtimeUs);
            z = z && trackRenderer.isEnded();
            boolean rendererReadyOrEnded = rendererReadyOrEnded(trackRenderer);
            if (!rendererReadyOrEnded) {
                trackRenderer.maybeThrowError();
            }
            z2 = z2 && rendererReadyOrEnded;
            if (j2 != -1) {
                long durationUs = trackRenderer.getDurationUs();
                long bufferedPositionUs = trackRenderer.getBufferedPositionUs();
                if (bufferedPositionUs == -1) {
                    j2 = -1;
                } else if (bufferedPositionUs != -3 && (durationUs == -1 || durationUs == -2 || bufferedPositionUs < durationUs)) {
                    j2 = Math.min(j2, bufferedPositionUs);
                }
            }
        }
        this.bufferedPositionUs = j2;
        if (z && (this.durationUs == -1 || this.durationUs <= this.positionUs)) {
            setState(5);
            stopRenderers();
        } else if (this.state != 3 || !z2) {
            if (this.state == 4 && !z2) {
                this.rebuffering = this.playWhenReady;
                setState(3);
                stopRenderers();
            }
        } else {
            setState(4);
            if (this.playWhenReady) {
                startRenderers();
            }
        }
        this.handler.removeMessages(7);
        if ((this.playWhenReady && this.state == 4) || this.state == 3) {
            scheduleNextOperation(7, elapsedRealtime, 10L);
        } else if (!this.enabledRenderers.isEmpty()) {
            scheduleNextOperation(7, elapsedRealtime, 1000L);
        }
        TraceUtil.endSection();
    }

    private void scheduleNextOperation(int operationType, long thisOperationStartTimeMs, long intervalMs) {
        long elapsedRealtime = (thisOperationStartTimeMs + intervalMs) - SystemClock.elapsedRealtime();
        if (elapsedRealtime <= 0) {
            this.handler.sendEmptyMessage(operationType);
        } else {
            this.handler.sendEmptyMessageDelayed(operationType, elapsedRealtime);
        }
    }

    private void seekToInternal(long positionMs) throws ExoPlaybackException {
        try {
            if (positionMs == this.positionUs / 1000) {
                return;
            }
            this.rebuffering = false;
            this.positionUs = positionMs * 1000;
            this.standaloneMediaClock.stop();
            this.standaloneMediaClock.setPositionUs(this.positionUs);
            if (this.state != 1 && this.state != 2) {
                for (int i = 0; i < this.enabledRenderers.size(); i++) {
                    TrackRenderer trackRenderer = this.enabledRenderers.get(i);
                    ensureStopped(trackRenderer);
                    trackRenderer.seekTo(this.positionUs);
                }
                setState(3);
                this.handler.sendEmptyMessage(7);
            }
        } finally {
            this.pendingSeekCount.decrementAndGet();
        }
    }

    private void stopInternal() {
        resetInternal();
        setState(1);
    }

    private void releaseInternal() {
        resetInternal();
        setState(1);
        synchronized (this) {
            this.released = true;
            notifyAll();
        }
    }

    private void resetInternal() {
        this.handler.removeMessages(7);
        this.handler.removeMessages(2);
        int i = 0;
        this.rebuffering = false;
        this.standaloneMediaClock.stop();
        if (this.renderers == null) {
            return;
        }
        while (true) {
            TrackRenderer[] trackRendererArr = this.renderers;
            if (i < trackRendererArr.length) {
                TrackRenderer trackRenderer = trackRendererArr[i];
                stopAndDisable(trackRenderer);
                release(trackRenderer);
                i++;
            } else {
                this.renderers = null;
                this.rendererMediaClock = null;
                this.rendererMediaClockSource = null;
                this.enabledRenderers.clear();
                return;
            }
        }
    }

    private void stopAndDisable(TrackRenderer renderer) {
        try {
            ensureDisabled(renderer);
        } catch (ExoPlaybackException e) {
            Log.e("ExoPlayerImplInternal", "Stop failed.", e);
        } catch (RuntimeException e2) {
            Log.e("ExoPlayerImplInternal", "Stop failed.", e2);
        }
    }

    private void release(TrackRenderer renderer) {
        try {
            renderer.release();
        } catch (ExoPlaybackException e) {
            Log.e("ExoPlayerImplInternal", "Release failed.", e);
        } catch (RuntimeException e2) {
            Log.e("ExoPlayerImplInternal", "Release failed.", e2);
        }
    }

    private <T> void sendMessageInternal(int what, Object obj) throws ExoPlaybackException {
        try {
            Pair pair = (Pair) obj;
            ((ExoPlayer.ExoPlayerComponent) pair.first).handleMessage(what, pair.second);
            if (this.state != 1 && this.state != 2) {
                this.handler.sendEmptyMessage(7);
            }
            synchronized (this) {
                this.customMessagesProcessed++;
                notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.customMessagesProcessed++;
                notifyAll();
                throw th;
            }
        }
    }

    private void setRendererSelectedTrackInternal(int rendererIndex, int trackIndex) throws ExoPlaybackException {
        TrackRenderer trackRenderer;
        int state;
        int[] iArr = this.selectedTrackIndices;
        if (iArr[rendererIndex] == trackIndex) {
            return;
        }
        iArr[rendererIndex] = trackIndex;
        int i = this.state;
        boolean z = true;
        if (i == 1 || i == 2 || (state = (trackRenderer = this.renderers[rendererIndex]).getState()) == 0 || state == -1 || trackRenderer.getTrackCount() == 0) {
            return;
        }
        boolean z2 = state == 2 || state == 3;
        boolean z3 = trackIndex >= 0 && trackIndex < this.trackFormats[rendererIndex].length;
        if (z2) {
            if (!z3 && trackRenderer == this.rendererMediaClockSource) {
                this.standaloneMediaClock.setPositionUs(this.rendererMediaClock.getPositionUs());
            }
            ensureDisabled(trackRenderer);
            this.enabledRenderers.remove(trackRenderer);
        }
        if (z3) {
            boolean z4 = this.playWhenReady && this.state == 4;
            enableRenderer(trackRenderer, trackIndex, (z2 || !z4) ? false : false);
            if (z4) {
                trackRenderer.start();
            }
            this.handler.sendEmptyMessage(7);
        }
    }

    private void ensureStopped(TrackRenderer renderer) throws ExoPlaybackException {
        if (renderer.getState() == 3) {
            renderer.stop();
        }
    }

    private void ensureDisabled(TrackRenderer renderer) throws ExoPlaybackException {
        ensureStopped(renderer);
        if (renderer.getState() == 2) {
            renderer.disable();
            if (renderer == this.rendererMediaClockSource) {
                this.rendererMediaClock = null;
                this.rendererMediaClockSource = null;
            }
        }
    }
}
