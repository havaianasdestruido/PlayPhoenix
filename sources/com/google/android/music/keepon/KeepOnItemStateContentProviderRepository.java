package com.google.android.music.keepon;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.provider.contracts.KeepOnItemStateContract;
import com.google.android.music.provider.utils.ParcelableFromCursorRowMapper;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class KeepOnItemStateContentProviderRepository {
    private final Context mContext;
    private final ParcelableFromCursorRowMapper<KeepOnManager.ItemState> mItemStateParcelableFromCursorRowMapper = new ParcelableFromCursorRowMapper<>();

    public KeepOnItemStateContentProviderRepository(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public KeepOnManager.ItemState getItemState(KeepOnManager.Item item) throws MusicUtils.QueryException {
        try {
            ColumnIndexableCursor safeQuery = MusicUtils.safeQuery(this.mContext, KeepOnItemStateContract.getUriForItem(item), null, null, null, null);
            if (safeQuery.moveToNext()) {
                KeepOnManager.ItemState map = this.mItemStateParcelableFromCursorRowMapper.map((Cursor) safeQuery);
                IOUtils.safeClose(safeQuery);
                return map;
            }
            KeepOnManager.ItemState newUnPinnedState = KeepOnManager.ItemState.newUnPinnedState();
            IOUtils.safeClose(safeQuery);
            return newUnPinnedState;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public void pinItem(KeepOnManager.Item item, boolean userInitiated) {
        this.mContext.getContentResolver().call(MusicContent.CONTENT_URI, "keep-on-item/pin", (String) null, getBundleForMethodCall(item, userInitiated));
    }

    public void unpinItem(KeepOnManager.Item item, boolean userInitiated) {
        this.mContext.getContentResolver().call(MusicContent.CONTENT_URI, "keep-on-item/unpin", (String) null, getBundleForMethodCall(item, userInitiated));
    }

    private Bundle getBundleForMethodCall(KeepOnManager.Item item, boolean userInitiated) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("item", item);
        bundle.putBoolean("userInitiated", userInitiated);
        return bundle;
    }
}
