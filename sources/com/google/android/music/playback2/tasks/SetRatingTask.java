package com.google.android.music.playback2.tasks;

import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.SetRatingCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class SetRatingTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final int mRating;
    private final ContentIdentifier mSongId;

    public SetRatingTask(ExecutionContext executionContext, ContentIdentifier songId, int rating) {
        super(executionContext);
        this.mSongId = songId;
        this.mRating = rating;
        if (LOGV) {
            String valueOf = String.valueOf(songId);
            int i = this.mRating;
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 42);
            sb.append("SetRatingTask songId: ");
            sb.append(valueOf);
            sb.append(" rating: ");
            sb.append(i);
            logd(sb.toString());
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new SetRatingCallable(this.mExecutionContext, this.mSongId, this.mRating));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 12) {
            submitToMainThread(m);
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
