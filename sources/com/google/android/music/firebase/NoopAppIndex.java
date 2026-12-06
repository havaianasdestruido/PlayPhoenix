package com.google.android.music.firebase;

import com.google.android.music.firebase.appindex.AppIndex;

/* loaded from: classes2.dex */
public class NoopAppIndex implements AppIndex {
    @Override // com.google.android.music.firebase.appindex.AppIndex
    public void indexAllTracks() {
    }

    @Override // com.google.android.music.firebase.appindex.AppIndex
    public void indexAllPlaylists() {
    }

    @Override // com.google.android.music.firebase.appindex.AppIndex
    public void indexTrack(long localId) {
    }

    @Override // com.google.android.music.firebase.appindex.AppIndex
    public void indexPlaylist(long localId) {
    }

    @Override // com.google.android.music.firebase.appindex.AppIndex
    public void deleteTrack(long localId) {
    }

    @Override // com.google.android.music.firebase.appindex.AppIndex
    public void deletePlaylist(long localId) {
    }

    @Override // com.google.android.music.firebase.appindex.AppIndex
    public void clear() {
    }

    @Override // com.google.android.music.firebase.appindex.AppIndex
    public void await() {
    }
}
