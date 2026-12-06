package com.google.android.music.playback2.callables;

import android.content.Context;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.Store;

/* loaded from: classes2.dex */
public class GetMusicFileCallable implements TaskCallable<MusicFile> {
    private final Context mContext;
    private final PlayQueueItem mQueueItem;

    public GetMusicFileCallable(Context context, PlayQueueItem item) {
        this.mContext = context;
        this.mQueueItem = item;
    }

    @Override // java.util.concurrent.Callable
    public MusicFile call() throws Exception {
        ContentIdentifier id = this.mQueueItem.getId();
        if (id == null) {
            Log.w("GetMusicFileCallable", "getMusicFile: null id");
            return null;
        }
        try {
            return MusicFile.getSummaryMusicFile(Store.getInstance(this.mContext), id.getId());
        } catch (DataNotFoundException e) {
            String valueOf = String.valueOf(id);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
            sb.append("failed to load musicFile for id=");
            sb.append(valueOf);
            Log.w("GetMusicFileCallable", sb.toString());
            return null;
        }
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 18;
    }
}
