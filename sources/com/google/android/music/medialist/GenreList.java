package com.google.android.music.medialist;

import android.os.Parcel;
import com.google.android.music.download.ContentIdentifier;

/* loaded from: classes2.dex */
public abstract class GenreList extends MediaList {
    public GenreList(boolean shouldFilter) {
        super(ContentIdentifier.Domain.DEFAULT, shouldFilter, false);
    }

    public GenreList(ContentIdentifier.Domain domain, boolean shouldFilter, boolean includeExternal) {
        super(domain, shouldFilter, includeExternal);
    }

    public GenreList(Parcel in) {
        super(in);
    }
}
