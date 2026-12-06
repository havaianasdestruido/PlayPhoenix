package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class RecommendedRadioList extends RadioList {
    public static final Parcelable.Creator<RecommendedRadioList> CREATOR = newParcelableCreator(RecommendedRadioList.class);

    public RecommendedRadioList() {
    }

    public RecommendedRadioList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MusicContent.Playlists.getSuggestedMixesUri();
    }
}
