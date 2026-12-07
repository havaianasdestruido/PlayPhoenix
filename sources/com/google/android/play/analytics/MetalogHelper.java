package com.google.android.play.analytics;

import android.os.Handler;
import com.google.android.play.utils.PlayCommonLog;
import com.google.protobuf.nano.MessageNano;
import com.google.wireless.android.play.logging.proto.ConnectionTypeProto;
import com.google.wireless.android.play.logging.proto.Metalog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class MetalogHelper {
    private final File mDirectory;
    private final Handler mHandler;
    private final File mMetalogFile;
    private final File mNextUploadAttemptFile;
    final Runnable mSaveRunnable;
    private final com.google.android.play.analytics.nano.Metalog.PlayMetalog mMetalog = new com.google.android.play.analytics.nano.Metalog.PlayMetalog();
    private com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt mUploadAttempt = null;
    private com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt mNextUploadAttempt = new com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt();

    public MetalogHelper(File directory, Handler handler) {
        this.mDirectory = directory;
        if (!directory.exists()) {
            directory.mkdirs();
        }
        this.mMetalogFile = new File(directory, "play_metalog.log");
        this.mNextUploadAttemptFile = new File(directory, "logs_upload_attempt.log");
        try {
            MessageNano.mergeFrom(this.mMetalog, read(this.mMetalogFile));
        } catch (IOException e) {
            PlayCommonLog.e("Failed to restore PlayMetalog", new Object[0]);
            this.mMetalog.clear();
        }
        try {
            MessageNano.mergeFrom(this.mNextUploadAttempt, read(this.mNextUploadAttemptFile));
        } catch (IOException e2) {
            PlayCommonLog.e("Failed to restore LogsUploadAttempt", new Object[0]);
            this.mNextUploadAttempt.clear();
        }
        this.mSaveRunnable = new Runnable() { // from class: com.google.android.play.analytics.MetalogHelper.1
            @Override // java.lang.Runnable
            public void run() {
                MetalogHelper.this.save();
            }
        };
        this.mHandler = handler;
    }

    public void clear() {
        this.mMetalog.clear();
        this.mUploadAttempt = null;
        saveDelayed();
    }

    public com.google.android.play.analytics.nano.Metalog.PlayMetalog getPlayMetalog() {
        return this.mMetalog;
    }

    public void addException(Metalog.PlayMetalog.Exception exception) {
        if (this.mMetalog.exceptions.length >= 1000) {
            return;
        }
        com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog = this.mMetalog;
        playMetalog.exceptions = (Metalog.PlayMetalog.Exception[]) safeAddElementToArray(playMetalog.exceptions, exception);
        saveDelayed();
    }

    public void incrementLogDirectoryDeletedCountByOne() {
        com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog = this.mMetalog;
        playMetalog.setLogDirectoryDeletedCount(playMetalog.getLogDirectoryDeletedCount() + 1);
        saveDelayed();
    }

    public void incrementLogDeletedSize(int size) {
        com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog = this.mMetalog;
        playMetalog.setLogDeletedSize(playMetalog.getLogDeletedSize() + size);
        saveDelayed();
    }

    public void incrementLogDeletedFileCount(int count) {
        com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog = this.mMetalog;
        playMetalog.setLogDeletedFileCount(playMetalog.getLogDeletedFileCount() + count);
        saveDelayed();
    }

    public void updateCurrentTempBufferMaxSize(int size) {
        if (size > this.mMetalog.getMaxBufferSize()) {
            this.mMetalog.setMaxBufferSize(size);
            saveDelayed();
        }
    }

    public void setLastSuccessfulUploadTimeMs(long serverTimeMs) {
        this.mMetalog.setLastSuccessfulUploadServerTimestampMs(serverTimeMs);
        saveDelayed();
    }

    public void incrementUploadSkippedCount(boolean hasLogsInTempBuffer) {
        if (hasLogsInTempBuffer) {
            com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog = this.mMetalog;
            playMetalog.setUploadSkippedNoLogsButPartialBufferCount(playMetalog.getUploadSkippedNoLogsButPartialBufferCount() + 1);
        } else {
            com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog2 = this.mMetalog;
            playMetalog2.setUploadSkippedNoLogsEmptyBufferCount(playMetalog2.getUploadSkippedNoLogsEmptyBufferCount() + 1);
        }
        saveDelayed();
    }

    public void incrementLogEventsAddedCountByOne() {
        com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog = this.mMetalog;
        playMetalog.setLogEventsAddedCount(playMetalog.getLogEventsAddedCount() + 1);
        saveDelayed();
    }

    public void setLogUploadSizeByte(int size) {
        this.mMetalog.setLogUploadSizeByte(size);
        saveDelayed();
    }

    public void setSuccessfulLogUploadRequestCountToOne() {
        this.mMetalog.setSuccessfulLogUploadRequestCount(1);
        saveDelayed();
    }

    public void newUploadAttmpt(long clientTimeMs, int logSize, int logFileCount, int tempBufferSize, ConnectionTypeProto.ConnectionType.Id connType) {
        this.mUploadAttempt = this.mNextUploadAttempt;
        this.mNextUploadAttempt = new com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt();
        this.mUploadAttempt.setUploadAttemptClientTimestampMs(clientTimeMs);
        this.mUploadAttempt.setLogSize(logSize);
        this.mUploadAttempt.setLogFileCount(logFileCount);
        this.mUploadAttempt.setTempBufferSize(tempBufferSize);
        this.mUploadAttempt.setConnectionType(connType);
        if (this.mMetalog.uploadAttempts.length < 200) {
            com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog = this.mMetalog;
            playMetalog.uploadAttempts = (com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt[]) safeAddElementToArray(playMetalog.uploadAttempts, this.mUploadAttempt);
        } else {
            com.google.android.play.analytics.nano.Metalog.PlayMetalog playMetalog2 = this.mMetalog;
            playMetalog2.setUnrecordedUploadAttemptsPostLimitCount(playMetalog2.getUnrecordedUploadAttemptsPostLimitCount() + 1);
        }
        saveDelayed();
    }

    public void addFlushReason(Metalog.LogsUploadAttempt.FlushReason flushReason) {
        com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt logsUploadAttempt = this.mNextUploadAttempt;
        logsUploadAttempt.flushReasons = (Metalog.LogsUploadAttempt.FlushReason[]) safeAddElementToArray(logsUploadAttempt.flushReasons, flushReason);
        saveDelayed();
    }

    public void addFlushException(Metalog.LogsUploadAttempt.Exception exception) {
        com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt logsUploadAttempt = this.mNextUploadAttempt;
        logsUploadAttempt.exceptions = (Metalog.LogsUploadAttempt.Exception[]) safeAddElementToArray(logsUploadAttempt.exceptions, exception);
        saveDelayed();
    }

    public void setResponseCode(int httpResponseCode) {
        this.mUploadAttempt.setResponseCode(httpResponseCode);
        saveDelayed();
    }

    public void addUploadException(Metalog.LogsUploadAttempt.Exception exception) {
        com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt logsUploadAttempt = this.mUploadAttempt;
        logsUploadAttempt.exceptions = (Metalog.LogsUploadAttempt.Exception[]) safeAddElementToArray(logsUploadAttempt.exceptions, exception);
        saveDelayed();
    }

    private void saveDelayed() {
        this.mHandler.removeCallbacks(this.mSaveRunnable);
        this.mHandler.postDelayed(this.mSaveRunnable, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save() {
        if (!this.mDirectory.exists()) {
            PlayCommonLog.e("Metalog directories were deleted unexpectedly, recreating...", new Object[0]);
            this.mDirectory.mkdirs();
        }
        try {
            write(this.mMetalogFile, MessageNano.toByteArray(this.mMetalog));
        } catch (IOException e) {
            PlayCommonLog.e("Failed to save PlayMetalog", new Object[0]);
        }
        try {
            write(this.mNextUploadAttemptFile, MessageNano.toByteArray(this.mNextUploadAttempt));
        } catch (IOException e2) {
            PlayCommonLog.e("Failed to save LogsUploadAttempt", new Object[0]);
        }
    }

    private static <T> T[] safeAddElementToArray(T[] array, T newElement) {
        if (newElement == null) {
            PlayCommonLog.wtf("Adding null to element array.", new Object[0]);
            return array;
        }
        T[] tArr = (T[]) ((Object[]) Array.newInstance(newElement.getClass(), array.length + 1));
        System.arraycopy(array, 0, tArr, 0, array.length);
        tArr[tArr.length - 1] = newElement;
        return tArr;
    }

    private byte[] read(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            int i = 0;
            while (i < length) {
                int read = fileInputStream.read(bArr, i, length - i);
                if (read == -1) {
                    break;
                }
                i += read;
            }
            return bArr;
        } finally {
            fileInputStream.close();
        }
    }

    private void write(File file, byte[] content) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(content);
        } finally {
            fileOutputStream.close();
        }
    }
}
