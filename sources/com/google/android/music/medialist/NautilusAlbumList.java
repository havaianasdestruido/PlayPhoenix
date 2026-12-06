package com.google.android.music.medialist;

import android.os.Parcel;
import com.google.android.music.download.ContentIdentifier;

/* loaded from: classes2.dex */
public abstract class NautilusAlbumList extends AlbumList implements NautilusMediaList {
    public NautilusAlbumList() {
        super(ContentIdentifier.Domain.NAUTILUS, false, false);
    }

    public NautilusAlbumList(Parcel in) {
        super(in);
    }
}
