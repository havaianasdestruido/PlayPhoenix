package com.google.android.music.playback2.callables;

import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.store.PlayQueue;

/* loaded from: classes2.dex */
public class SetRatingCallable implements TaskCallable<PlayQueueItem> {
    private final ContentIdentifier mContentIdentifier;
    private final ExecutionContext mExecutionContext;
    private final int mRating;

    public SetRatingCallable(ExecutionContext context, ContentIdentifier songId, int rating) {
        this.mExecutionContext = context;
        this.mContentIdentifier = songId;
        this.mRating = rating;
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 12;
    }

    @Override // java.util.concurrent.Callable
    public PlayQueueItem call() throws Exception {
        ContentIdentifier contentIdentifier = this.mContentIdentifier;
        if (contentIdentifier != null && (contentIdentifier.isDefaultDomain() || this.mContentIdentifier.isNautilusDomain() || this.mContentIdentifier.isWoodstockDomain())) {
            AudioContract.setRating(this.mExecutionContext.context().getContentResolver(), this.mContentIdentifier.getId(), this.mRating);
        }
        PlayQueue playQueue = this.mExecutionContext.playQueue();
        PlayQueueItem playQueueItem = playQueue.getPlayQueueItem(playQueue.getCurrentPosition());
        if (playQueueItem != null && playQueueItem.getId().equals(this.mContentIdentifier)) {
            return playQueueItem;
        }
        return null;
    }
}
