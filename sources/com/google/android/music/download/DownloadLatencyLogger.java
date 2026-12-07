package com.google.android.music.download;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes.dex */
public class DownloadLatencyLogger {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.LATENCY);
    private final Clock mClock;
    private final MusicEventLogger mEventLogger;
    private final boolean mIsStreamingDownload;
    private long mStreamAuthRequestStartTime = 0;
    private long mStreamAuthResponseReceived = 0;
    private long mDroidGuardBeginTime = 0;
    private long mDroidGuardEndTime = 0;
    private long mStreamRequestStartTime = 0;
    private long mFirstByteReceivedTime = 0;
    private boolean mShouldReportLatency = true;
    private final boolean mIsContentProtected = false;

    public DownloadLatencyLogger(Context context, boolean isStreamingDownload, MusicEventLogger musicEventLogger, Clock clock) {
        this.mEventLogger = musicEventLogger;
        this.mClock = clock;
        this.mIsStreamingDownload = isStreamingDownload;
    }

    public void registerStreamAuthRequestStart() {
        if (this.mStreamAuthRequestStartTime != 0) {
            Log.w("DownloadLatencyLogger", "StreamAuth request start time has already been registered!");
            this.mShouldReportLatency = false;
            return;
        }
        this.mStreamAuthRequestStartTime = this.mClock.elapsedRealtimeInMilliseconds();
    }

    public void registerStreamAuthResponseReceived() {
        if (this.mStreamAuthResponseReceived != 0) {
            Log.w("DownloadLatencyLogger", "StreamAuth response time has already been registered!");
            this.mShouldReportLatency = false;
        } else if (this.mStreamAuthRequestStartTime == 0) {
            Log.w("DownloadLatencyLogger", "StreamAuth request start time has not been registered!");
            this.mShouldReportLatency = false;
        } else {
            this.mStreamAuthResponseReceived = this.mClock.elapsedRealtimeInMilliseconds();
        }
    }

    public void registerDroidGuardBeginTime() {
        if (this.mDroidGuardBeginTime != 0) {
            Log.w("DownloadLatencyLogger", "DG start time has already been registered!");
            this.mShouldReportLatency = false;
            return;
        }
        this.mDroidGuardBeginTime = this.mClock.elapsedRealtimeInMilliseconds();
    }

    public void registerDroidGuardEndTime() {
        if (this.mDroidGuardEndTime != 0) {
            Log.w("DownloadLatencyLogger", "DG end time has already been registered!");
            this.mShouldReportLatency = false;
        } else if (this.mDroidGuardBeginTime == 0) {
            Log.w("DownloadLatencyLogger", "DG begin time has not been registered!");
            this.mShouldReportLatency = false;
        } else {
            this.mDroidGuardEndTime = this.mClock.elapsedRealtimeInMilliseconds();
        }
    }

    public void registerStreamOrRedirectRequestStart() {
        if (this.mStreamAuthResponseReceived == 0) {
            Log.w("DownloadLatencyLogger", "StreamAuth response time has not been registered!");
            this.mShouldReportLatency = false;
            return;
        }
        this.mStreamRequestStartTime = this.mClock.elapsedRealtimeInMilliseconds();
    }

    public void registerFirstStreamByteReceived() {
        if (this.mFirstByteReceivedTime != 0) {
            Log.w("DownloadLatencyLogger", "First byte received has already been registered!");
            this.mShouldReportLatency = false;
        } else if (this.mStreamRequestStartTime == 0) {
            Log.w("DownloadLatencyLogger", "Stream request start time has not been registered!");
            this.mShouldReportLatency = false;
        } else {
            this.mFirstByteReceivedTime = this.mClock.elapsedRealtimeInMilliseconds();
            if (!this.mIsStreamingDownload || !this.mShouldReportLatency) {
                return;
            }
            long j = this.mStreamAuthResponseReceived;
            int i = (int) (j - this.mStreamAuthRequestStartTime);
            if (i >= 0 && j > 0) {
                this.mEventLogger.logPlaybackLatencyEvent(PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.PlaybackLatencyEventType.DOWNLOAD_STREAM_AUTH_REQUEST, i, 0, this.mIsContentProtected);
            }
            long j2 = this.mDroidGuardEndTime;
            int i2 = (int) (j2 - this.mDroidGuardBeginTime);
            if (i2 >= 0 && j2 > 0) {
                this.mEventLogger.logPlaybackLatencyEvent(PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.PlaybackLatencyEventType.DROIDGUARD_EVALUATION, i2, 0, this.mIsContentProtected);
            }
            long j3 = this.mStreamRequestStartTime;
            int i3 = (int) (j3 - this.mStreamAuthResponseReceived);
            if (i3 >= 0 && j3 > 0) {
                this.mEventLogger.logPlaybackLatencyEvent(PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.PlaybackLatencyEventType.DOWNLOAD_REDIRECTS, i3, 0, this.mIsContentProtected);
            }
            long j4 = this.mFirstByteReceivedTime;
            int i4 = (int) (j4 - this.mStreamRequestStartTime);
            if (i4 >= 0 && j4 > 0) {
                this.mEventLogger.logPlaybackLatencyEvent(PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.PlaybackLatencyEventType.DOWNLOAD_STREAM_TIME_TO_FIRST_BYTE, i4, 0, this.mIsContentProtected);
            }
            this.mShouldReportLatency = false;
        }
    }
}
