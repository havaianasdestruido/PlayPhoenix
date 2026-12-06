package com.google.android.music.medialist;

import android.os.Parcel;
import com.google.android.music.download.ContentIdentifier;

/* loaded from: classes2.dex */
public abstract class PlaylistsList extends MediaList {
    public PlaylistsList() {
        super(ContentIdentifier.Domain.DEFAULT, true, true);
    }

    public PlaylistsList(Parcel in) {
        super(in);
    }
}
