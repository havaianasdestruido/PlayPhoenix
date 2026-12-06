package com.google.android.music.store;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import com.google.android.music.R;
import com.google.android.music.innerjam.models.InnerjamCluster;
import com.google.android.music.innerjam.models.InnerjamItem;
import com.google.android.music.innerjam.models.InnerjamPage;
import com.google.android.music.innerjam.models.InnerjamScreen;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public class InnerjamOfflineScreenBuilder {
    private final String TAG = "IJOffline";
    private final Context mContext;
    private List<InnerjamItem> mInnerjamItemList;
    private String[] mProjection;
    private MatrixCursor mReturnCursor;
    private int mReturnCursorIndex;

    public InnerjamOfflineScreenBuilder(Context context) {
        this.mContext = context;
    }

    public synchronized Cursor get(String[] projection) {
        ColumnIndexableCursor newCursor;
        Preconditions.checkNotNull(projection);
        Preconditions.checkArgument(projection.length > 0);
        this.mReturnCursor = new MatrixCursor(projection);
        this.mReturnCursorIndex = 0;
        this.mProjection = projection;
        this.mInnerjamItemList = new ArrayList();
        updateCachedPlaylist();
        updateOfflineRecentContents();
        ArrayList arrayList = new ArrayList();
        arrayList.add(InnerjamCluster.newBuilder().setClusterDisplayType(1).setItemList(this.mInnerjamItemList).build());
        InnerjamPage build = InnerjamPage.newBuilder().setPageDisplayType(3).setClusterList(arrayList).setTitle(this.mContext.getString(R.string.ij_offline_recent)).setShowShuffleButton(true).build();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(build);
        newCursor = ColumnIndexableCursor.newCursor(this.mReturnCursor);
        InnerjamScreen.setPageListOnCursor(newCursor, arrayList2);
        InnerjamScreen.setVersionOnCursor(newCursor, UUID.randomUUID().toString());
        return newCursor;
    }

    private void updateCachedPlaylist() {
        MatrixCursor buildCursor = MusicContent.existsContent(this.mContext, MusicContent.AutoPlaylists.getAutoPlaylistUri(-5L).buildUpon().appendPath("members").build(), null, true, ConfigUtils.isWoodstockUser() ^ true) ? new AutoPlaylistCursorFactory(this.mContext, new long[]{-5}).buildCursor(this.mProjection) : null;
        if (buildCursor != null) {
            ColumnIndexableCursor newCursor = ColumnIndexableCursor.newCursor(buildCursor);
            if (newCursor.moveToNext()) {
                copyRecentCursorRowIntoDocumentCursor(newCursor);
            }
        }
    }

    private void updateOfflineRecentContents() {
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = MusicUtils.safeQuery(this.mContext, MusicContent.Recent.CONTENT_URI.buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_LOCAL_AND_KEPT).build(), this.mProjection, null, null, null);
            while (columnIndexableCursor.moveToNext()) {
                copyRecentCursorRowIntoDocumentCursor(columnIndexableCursor);
            }
        } catch (MusicUtils.QueryException e) {
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    private void copyRecentCursorRowIntoDocumentCursor(ColumnIndexableCursor data) {
        Object[] objArr = new Object[this.mProjection.length];
        for (int i = 0; i < this.mProjection.length; i++) {
            int type = data.getType(i);
            if (type == 1) {
                objArr[i] = Long.valueOf(data.getLong(i));
            } else if (type == 3) {
                objArr[i] = data.getString(i);
            } else {
                objArr[i] = null;
            }
        }
        trySettingObjectOnColumn(objArr, "client_side_downloaded_only", "innerjam_page_token");
        trySettingObjectOnColumn(objArr, Integer.valueOf(this.mReturnCursorIndex), "innerjam_pos_in_page");
        this.mInnerjamItemList.add(InnerjamItem.newBuilder().setCursorIndex(this.mReturnCursorIndex).build());
        this.mReturnCursor.addRow(objArr);
        this.mReturnCursorIndex++;
    }

    void trySettingObjectOnColumn(Object[] row, Object object, String col) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(col);
        int columnIndex = this.mReturnCursor.getColumnIndex(col);
        if (columnIndex >= 0) {
            row[columnIndex] = object;
        }
    }
}
