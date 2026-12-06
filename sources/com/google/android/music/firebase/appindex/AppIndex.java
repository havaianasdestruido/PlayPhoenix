package com.google.android.music.firebase.appindex;

/* loaded from: classes2.dex */
public interface AppIndex {
    void await();

    void clear();

    void deletePlaylist(long localId);

    void deleteTrack(long localId);

    void indexAllPlaylists();

    void indexAllTracks();

    void indexPlaylist(long localId);

    void indexTrack(long localId);
}
