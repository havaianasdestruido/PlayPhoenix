package com.google.android.music.utils;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.provider.MediaStore;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.utils.async.AsyncRunner;

/* loaded from: classes2.dex */
public class TrackQualityHelper {

    /* loaded from: classes2.dex */
    public interface TrackQualityTaskListener {
        void onUhqTaskCompleted(boolean isUhq);
    }

    public static void startUhqTask(final Context context, final long sourceId, final boolean isSideLoaded, final TrackQualityTaskListener listener) {
        if (!canShowUhqTag(context, isSideLoaded)) {
            listener.onUhqTaskCompleted(false);
        } else {
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.utils.TrackQualityHelper.1
                volatile long bitDepth;
                volatile long samplingRate;

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    ColumnIndexableCursor columnIndexableCursor = null;
                    try {
                        try {
                            long j = sourceId;
                            StringBuilder sb = new StringBuilder(20);
                            sb.append(j);
                            columnIndexableCursor = MusicUtils.query(context, MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"bit_depth", "sampling_rate"}, "_id=?", new String[]{sb.toString()}, null);
                            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst() && !columnIndexableCursor.isNull(0)) {
                                this.bitDepth = columnIndexableCursor.getLong(0);
                                this.samplingRate = columnIndexableCursor.getLong(1);
                            }
                        } catch (SQLiteException e) {
                            String message = e.getMessage();
                            if (message.contains("no such column: bit_depth")) {
                                TrackQualityHelper.logSilentFeedback(e, context, SilentFeedbackType.NO_BIT_DEPTH_COLUMN);
                            } else if (message.contains("no such column: sampling_rate")) {
                                TrackQualityHelper.logSilentFeedback(e, context, SilentFeedbackType.NO_SAMPLING_RATE_COLUMN);
                            } else {
                                throw e;
                            }
                            Log.e("TrackQualityHelper", "Exception while executing media store query for Uhq", e);
                        }
                    } finally {
                        IOUtils.safeClose(columnIndexableCursor);
                    }
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    listener.onUhqTaskCompleted(TrackQualityHelper.checkUhqBounds(this.bitDepth, this.samplingRate));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logSilentFeedback(SQLiteException e, final Context context, SilentFeedbackType silentFeedbackType) {
        Factory.getSilentFeedbackHandler(context).reportError(silentFeedbackType, e, FeedbackBucketType.OTHER_REPORT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean checkUhqBounds(final long bitDepth, final long samplingRate) {
        return bitDepth >= 24 && samplingRate >= 44000;
    }

    private static boolean canShowUhqTag(Context context, boolean isSideLoaded) {
        if (!isSideLoaded || !Feature.get().canShowUhqTag()) {
            return false;
        }
        if (!PermissionUtils.checkReadStoragePermission(context)) {
            Log.v("TrackQualityHelper", "Skipping UHQ task due to lack of READ_EXTERNAL_STORAGE permission");
            return false;
        }
        return true;
    }
}
