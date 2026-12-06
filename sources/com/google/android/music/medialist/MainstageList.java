package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.provider.contracts.MainstageContract;

/* loaded from: classes2.dex */
public class MainstageList extends MediaList {
    public static final Parcelable.Creator<MainstageList> CREATOR = newParcelableCreator(MainstageList.class);

    public MainstageList() {
        super(ContentIdentifier.Domain.DEFAULT, true, true);
    }

    public MainstageList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MainstageContract.CONTENT_URI;
    }
}
