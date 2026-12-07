package com.google.android.music.store;

import android.accounts.Account;
import android.content.ContentValues;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class BlacklistItemDatabaseRepository {
    private Store mStore;

    public BlacklistItemDatabaseRepository(Store store) {
        this.mStore = store;
    }

    public boolean blacklistAlbum(Account account, String albumTitle, String albumArtist, long albumLocalId, String albumMetajamId, int reason) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        sb.append("ReasonType=?");
        arrayList.add(String.valueOf(reason));
        contentValues.put("ReasonType", Integer.valueOf(reason));
        boolean z = false;
        boolean z2 = albumLocalId >= 0;
        boolean z3 = !TextUtils.isEmpty(albumMetajamId);
        if (!z2 && !z3) {
            throw new IllegalArgumentException("Trying to blacklist an album without an album id");
        }
        if (z2 && this.mStore.isAlbumArtistDerived(albumLocalId)) {
            z = true;
        }
        if (z2 && !MusicFile.useArtistForAlbumId(albumTitle, albumArtist, z)) {
            albumArtist = null;
        }
        if (!z2) {
            albumLocalId = MusicFile.calculateAlbumId(albumTitle, albumArtist, z);
        }
        sb.append(" AND (");
        sb.append("AlbumLocalId=?");
        arrayList.add(String.valueOf(albumLocalId));
        contentValues.put("AlbumLocalId", Long.valueOf(albumLocalId));
        if (z3) {
            sb.append(" AND ");
            sb.append("AlbumMetajamId=?");
            arrayList.add(albumMetajamId);
            contentValues.put("AlbumMetajamId", albumMetajamId);
        }
        sb.append(")");
        if (!TextUtils.isEmpty(albumTitle)) {
            contentValues.put("AlbumTitle", albumTitle);
        }
        if (!TextUtils.isEmpty(albumArtist)) {
            contentValues.put("AlbumArtist", albumArtist);
        }
        contentValues.put("_sync_dirty", (Integer) 1);
        contentValues.put("DismissDate", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("SourceAccount", Integer.valueOf(Store.computeAccountHash(account)));
        return commitToBlacklist(contentValues, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public boolean blacklistSuggestedSeed(Account account, long listLocalId, int reason) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        sb.append("ReasonType=?");
        arrayList.add(String.valueOf(reason));
        contentValues.put("ReasonType", Integer.valueOf(reason));
        String suggestedRadioSeedId = this.mStore.getSuggestedRadioSeedId(listLocalId);
        if (TextUtils.isEmpty(suggestedRadioSeedId)) {
            throw new IllegalArgumentException("Trying to blacklist a suggested seed without seed id");
        }
        sb.append(" AND ");
        sb.append("RadioSeedId=?");
        arrayList.add(suggestedRadioSeedId);
        contentValues.put("RadioSeedId", suggestedRadioSeedId);
        contentValues.put("RadioSeedType", Integer.valueOf(RadioStation.getSuggestedRadioSeedType(suggestedRadioSeedId)));
        contentValues.put("_sync_dirty", (Integer) 1);
        contentValues.put("DismissDate", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("SourceAccount", Integer.valueOf(Store.computeAccountHash(account)));
        return commitToBlacklist(contentValues, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public boolean blacklistList(Account account, long listLocalId, String listShareToken, int reason) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        sb.append("ReasonType=?");
        arrayList.add(String.valueOf(reason));
        contentValues.put("ReasonType", Integer.valueOf(reason));
        sb.append(" AND (");
        boolean z = listLocalId >= 0;
        boolean z2 = !TextUtils.isEmpty(listShareToken);
        if (!z && !z2) {
            throw new IllegalArgumentException("Trying to blacklist a list without a list id or share token.");
        }
        if (z) {
            sb.append("ListLocalId=?");
            arrayList.add(String.valueOf(listLocalId));
            contentValues.put("ListLocalId", Long.valueOf(listLocalId));
        }
        if (z2) {
            if (z) {
                sb.append(" OR ");
            }
            sb.append("ListShareToken=?");
            arrayList.add(listShareToken);
            contentValues.put("ListShareToken", listShareToken);
        }
        sb.append(")");
        contentValues.put("_sync_dirty", (Integer) 1);
        contentValues.put("DismissDate", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("SourceAccount", Integer.valueOf(Store.computeAccountHash(account)));
        return commitToBlacklist(contentValues, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    private boolean commitToBlacklist(ContentValues values, String where, String[] whereArgs) {
        boolean z;
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            int update = beginWriteTxn.update("MAINSTAGE_BLACKLIST", values, where, whereArgs);
            z = update > 0;
            if (update > 1 || update < 0) {
                try {
                    StringBuilder sb = new StringBuilder(62);
                    sb.append("Unexpected result in updating Mainstage Blacklist: ");
                    sb.append(update);
                    Log.wtf("BlacklistItemDbRepo", sb.toString());
                } catch (Throwable th) {
                    th = th;
                    this.mStore.endWriteTxn(beginWriteTxn, z);
                    throw th;
                }
            }
            if (!z) {
                z = beginWriteTxn.insert("MAINSTAGE_BLACKLIST", values) != -1;
            }
            this.mStore.endWriteTxn(beginWriteTxn, z);
            return z;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            z = false;
        }
        return false;
    }

    public boolean blacklistSeries(Account account, String seriesMetajamId, int reason) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        sb.append("ReasonType=?");
        arrayList.add(String.valueOf(reason));
        contentValues.put("ReasonType", Integer.valueOf(reason));
        if (!TextUtils.isEmpty(seriesMetajamId)) {
            sb.append(" AND ");
            sb.append("SeriesMetajamId=?");
            arrayList.add(seriesMetajamId);
            contentValues.put("SeriesMetajamId", seriesMetajamId);
            boolean z = false;
            contentValues.put("_sync_dirty", (Integer) 0);
            contentValues.put("DismissDate", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("SourceAccount", Integer.valueOf(Store.computeAccountHash(account)));
            DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
            try {
                boolean z2 = beginWriteTxn.update("MAINSTAGE_BLACKLIST", contentValues, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()])) != 0;
                if (!z2) {
                    try {
                        z2 = beginWriteTxn.insert("MAINSTAGE_BLACKLIST", contentValues) != -1;
                    } catch (Throwable th) {
                        boolean z3 = z2;
                        th = th;
                        z = z3;
                        this.mStore.endWriteTxn(beginWriteTxn, z);
                        throw th;
                    }
                }
                this.mStore.endWriteTxn(beginWriteTxn, z2);
                return z2;
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
            }
        } else {
            throw new IllegalArgumentException("Trying to blacklist a series without series id");
        }
        return false;
    }

    public boolean blacklistPodlist(Account account, String podlistMetajamId, int reason) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        sb.append("ReasonType=?");
        arrayList.add(String.valueOf(reason));
        contentValues.put("ReasonType", Integer.valueOf(reason));
        if (!TextUtils.isEmpty(podlistMetajamId)) {
            sb.append(" AND ");
            sb.append("PodlistMetajamId=?");
            arrayList.add(podlistMetajamId);
            contentValues.put("PodlistMetajamId", podlistMetajamId);
            boolean z = false;
            contentValues.put("_sync_dirty", (Integer) 0);
            contentValues.put("DismissDate", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("SourceAccount", Integer.valueOf(Store.computeAccountHash(account)));
            DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
            try {
                boolean z2 = beginWriteTxn.update("MAINSTAGE_BLACKLIST", contentValues, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()])) != 0;
                if (!z2) {
                    try {
                        z2 = beginWriteTxn.insert("MAINSTAGE_BLACKLIST", contentValues) != -1;
                    } catch (Throwable th) {
                        boolean z3 = z2;
                        th = th;
                        z = z3;
                        this.mStore.endWriteTxn(beginWriteTxn, z);
                        throw th;
                    }
                }
                this.mStore.endWriteTxn(beginWriteTxn, z2);
                return z2;
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
            }
        } else {
            throw new IllegalArgumentException("Trying to blacklist a series without series id");
        }
        return false;
    }

    public boolean blacklistRadio(Account account, String radioRemoteId, String radioSeedId, int radioSeedType, int reason) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        ContentValues contentValues = new ContentValues();
        sb.append("ReasonType=?");
        arrayList.add(String.valueOf(reason));
        contentValues.put("ReasonType", Integer.valueOf(reason));
        if (!TextUtils.isEmpty(radioSeedId) && radioSeedType > 0) {
            sb.append(" AND ");
            sb.append("RadioSeedId=?");
            arrayList.add(radioSeedId);
            contentValues.put("RadioSeedId", radioSeedId);
            sb.append(" AND ");
            sb.append("RadioSeedType=?");
            arrayList.add(String.valueOf(radioSeedType));
            contentValues.put("RadioSeedType", Integer.valueOf(radioSeedType));
            if (!TextUtils.isEmpty(radioRemoteId)) {
                contentValues.put("RadioRemoteId", radioRemoteId);
            }
            contentValues.put("_sync_dirty", (Integer) 1);
            contentValues.put("DismissDate", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("SourceAccount", Integer.valueOf(Store.computeAccountHash(account)));
            DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
            boolean z = false;
            try {
                boolean z2 = beginWriteTxn.update("MAINSTAGE_BLACKLIST", contentValues, sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()])) != 0;
                if (!z2) {
                    try {
                        z2 = beginWriteTxn.insert("MAINSTAGE_BLACKLIST", contentValues) != -1;
                    } catch (Throwable th) {
                        th = th;
                        z = z2;
                        this.mStore.endWriteTxn(beginWriteTxn, z);
                        throw th;
                    }
                }
                this.mStore.endWriteTxn(beginWriteTxn, z2);
                return z2;
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
            }
        } else {
            throw new IllegalArgumentException("Trying to blacklist a radio station without radio seed id/type");
        }
        return false;
    }
}
