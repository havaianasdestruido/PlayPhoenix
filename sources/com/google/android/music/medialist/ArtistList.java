package com.google.android.music.medialist;

import android.os.Parcel;
import com.google.android.music.download.ContentIdentifier;

/* loaded from: classes2.dex */
public abstract class ArtistList extends MediaList {
    public ArtistList(boolean shouldFilter) {
        super(ContentIdentifier.Domain.DEFAULT, shouldFilter, false);
    }

    public ArtistList(ContentIdentifier.Domain domain, boolean shouldFilter, boolean includeExternal) {
        super(domain, shouldFilter, includeExternal);
    }

    public ArtistList(Parcel in) {
        super(in);
    }
}
