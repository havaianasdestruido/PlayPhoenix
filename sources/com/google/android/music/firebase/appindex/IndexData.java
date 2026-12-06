package com.google.android.music.firebase.appindex;

/* loaded from: classes2.dex */
public abstract class IndexData {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract long getId();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getType();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IndexData createAddTrack(long id) {
        return new AutoValue_IndexData(id, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IndexData createAddPlaylist(long id) {
        return new AutoValue_IndexData(id, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IndexData createRemoveTrack(long id) {
        return new AutoValue_IndexData(id, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IndexData createRemovePlaylist(long id) {
        return new AutoValue_IndexData(id, 3);
    }
}
