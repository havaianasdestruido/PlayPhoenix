package com.google.android.music.medialist;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public class RecentRadioStationsList extends RadioList {
    public static final Parcelable.Creator<RecentRadioStationsList> CREATOR = newParcelableCreator(RecentRadioStationsList.class);
    private static final short LIMIT = -1;

    public RecentRadioStationsList() {
    }

    public RecentRadioStationsList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.MediaList
    public Uri getContentUri(Context context) {
        return MusicContent.RadioStations.getRecentRadioStationUri(-1);
    }
}
