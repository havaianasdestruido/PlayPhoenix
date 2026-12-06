package com.google.android.music.medialist;

import android.os.Parcel;
import com.google.android.music.download.ContentIdentifier;

/* loaded from: classes2.dex */
public abstract class AlbumList extends MediaList {
    public AlbumList(boolean shouldFilter) {
        super(ContentIdentifier.Domain.DEFAULT, shouldFilter, false);
    }

    public AlbumList(ContentIdentifier.Domain domain, boolean shouldFilter, boolean includeExternal) {
        super(domain, shouldFilter, includeExternal);
    }

    public AlbumList(Parcel in) {
        super(in);
    }
}
