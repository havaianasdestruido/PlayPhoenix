package com.google.android.music.firebase.appindex;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class IndexableQueue {
    private final Set<IndexData> queue = Collections.synchronizedSet(new LinkedHashSet());

    public void addTrack(long localId) {
        this.queue.add(IndexData.createAddTrack(localId));
    }

    public void addPlaylist(long localId) {
        this.queue.add(IndexData.createAddPlaylist(localId));
    }

    public int count() {
        return this.queue.size();
    }

    public void removePlaylist(long localId) {
        this.queue.remove(IndexData.createAddPlaylist(localId));
        this.queue.add(IndexData.createRemovePlaylist(localId));
    }

    public void removeTrack(long localId) {
        this.queue.remove(IndexData.createAddTrack(localId));
        this.queue.add(IndexData.createRemoveTrack(localId));
    }

    public Collection<IndexData> nextBatch(int maxCount) {
        ArrayList arrayList = new ArrayList(maxCount);
        synchronized (this.queue) {
            Iterator<IndexData> it = this.queue.iterator();
            for (int i = 0; i < maxCount && it.hasNext(); i++) {
                it.remove();
                arrayList.add(it.next());
            }
        }
        return arrayList;
    }
}
