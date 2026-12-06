package com.google.android.music.medialist;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.music.R;
import com.google.android.music.log.Log;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class ThumbsUpSongList extends AutoPlaylistSongList {
    public static final Parcelable.Creator<ThumbsUpSongList> CREATOR = newParcelableCreator(ThumbsUpSongList.class);
    private static final String TAG = "ThumbsUpSongList";

    public ThumbsUpSongList(int sortOrder) {
        super(sortOrder, -4L, true);
    }

    public ThumbsUpSongList(Parcel in) {
        super(in);
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getTitleResourceId() {
        return R.string.thumbsup_list_title;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList
    protected int getListingNameResourceId() {
        return R.string.thumbsup_list;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.MediaList
    public String[] getArgs() {
        return new String[]{Integer.toString(getSortOrder())};
    }

    protected Cursor createSyncCursor(Context context, String[] cols, String selection) {
        Uri contentUri = getContentUri(context);
        if (contentUri == null) {
            return null;
        }
        Uri.Builder buildUpon = contentUri.buildUpon();
        if (ConfigUtils.isWoodstockUser()) {
            buildUpon.appendQueryParameter("queueInternal", String.valueOf(true));
        }
        return MusicUtils.query(context, buildUpon.build(), cols, selection, null, null, this.mShouldFilter, this.mShouldIncludeExternal);
    }

    @Override // com.google.android.music.medialist.SongList
    public boolean containsPlayableItems(Context context) {
        return MusicContent.existsContent(context, getContentUri(context), new String[]{"_id"}, true, !ConfigUtils.isWoodstockUser());
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public boolean isRadioStation() {
        return false;
    }

    @Override // com.google.android.music.medialist.AutoPlaylistSongList, com.google.android.music.medialist.SongList
    public MixDescriptor getMixDescriptor(Context context) {
        return null;
    }

    public int getPlayablePosition(Context context, int position) {
        if (ConfigUtils.isWoodstockUser()) {
            if (position < 0) {
                Log.w(TAG, String.format("Requested position: %d not handled by getPlayablePosition", Integer.valueOf(position)));
                return -1;
            }
            ColumnIndexableCursor query = MusicUtils.query(context, getContentUri(context), new String[]{"Domain"}, null, null, null, getShouldFilter(), mayIncludeExternalContent());
            if (query == null || query.getCount() < 1) {
                return -1;
            }
            int i = 0;
            for (int i2 = 0; i2 < position && query.moveToPosition(i2); i2++) {
                if (query.getInt(0) > 0) {
                    i++;
                }
            }
            return position - i;
        }
        return position;
    }
}
