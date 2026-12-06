package com.google.android.music.keepon.database;

import android.content.ContentValues;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.keepon.models.KeepOnItem;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class KeepOnTableHelper {
    private static final String[] FULL_PROJECTION;
    private static final ImmutableMap<Integer, String> sKeepOnTypeToColumnMap = new ImmutableMap.Builder().put(0, "AlbumId").put(2, "AutoListId").put(1, "ListId").put(4, "PodcastEpisodeId").put(5, "PodcastSeriesId").put(3, "RadioStationId").build();

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("KeepOnId");
        arrayList.add("SongCount");
        arrayList.add("DownloadedSongCount");
        arrayList.add("ContainerSizeBytes");
        arrayList.add("DateAdded");
        UnmodifiableIterator<String> it = sKeepOnTypeToColumnMap.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        FULL_PROJECTION = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private KeepOnItem getKeepOnItemFromFullProjectionCursor(ColumnIndexableCursor cursor) {
        long j = cursor.getLong("KeepOnId");
        UnmodifiableIterator<Map.Entry<Integer, String>> it = sKeepOnTypeToColumnMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, String> next = it.next();
            if (!cursor.isNull(next.getValue())) {
                return KeepOnItem.newBuilder().setId(j).setItem(KeepOnManager.Item.newBuilder().setId(cursor.getLong(next.getValue())).setType(next.getKey().intValue()).build()).setSongCount(cursor.getInt("SongCount", 0)).setDownloadedSongCount(cursor.getInt("DownloadedSongCount", 0)).setContainerSizeInBytes(cursor.getLong("ContainerSizeBytes", 0L)).setDateAdded(cursor.getInt("DateAdded", 0)).build();
            }
        }
        StringBuilder sb = new StringBuilder(75);
        sb.append("Unable to map cursor row to KeepOnItem for row with id:");
        sb.append(j);
        throw new IllegalStateException(sb.toString());
    }

    public List<KeepOnItem> getAll(DatabaseWrapper databaseWrapper) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = databaseWrapper.query("KEEPON", FULL_PROJECTION);
            while (columnIndexableCursor.moveToNext()) {
                builder.add((ImmutableList.Builder) getKeepOnItemFromFullProjectionCursor(columnIndexableCursor));
            }
            IOUtils.safeClose(columnIndexableCursor);
            return builder.build();
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            throw th;
        }
    }

    public List<KeepOnItem> getById(DatabaseWrapper databaseWrapper, Collection<Long> keepOnIds) {
        if (keepOnIds.size() == 0) {
            return ImmutableList.of();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        StringBuilder sb = new StringBuilder(keepOnIds.size() * 10);
        for (Long l : keepOnIds) {
            sb.append(l);
            sb.append(',');
        }
        sb.setLength(sb.length() - 1);
        String sb2 = sb.toString();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            String[] strArr = FULL_PROJECTION;
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 14);
            sb3.append("KeepOnId IN (");
            sb3.append(sb2);
            sb3.append(")");
            columnIndexableCursor = databaseWrapper.query("KEEPON", strArr, sb3.toString(), null);
            while (columnIndexableCursor.moveToNext()) {
                builder.add((ImmutableList.Builder) getKeepOnItemFromFullProjectionCursor(columnIndexableCursor));
            }
            IOUtils.safeClose(columnIndexableCursor);
            return builder.build();
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            throw th;
        }
    }

    public KeepOnItem getByItem(DatabaseWrapper databaseWrapper, KeepOnManager.Item item) throws DataNotFoundException {
        try {
            ColumnIndexableCursor query = databaseWrapper.query("KEEPON", FULL_PROJECTION, String.format("%s = ?", sKeepOnTypeToColumnMap.get(Integer.valueOf(item.getType()))), new String[]{Long.toString(item.getId())});
            if (query != null && query.moveToFirst()) {
                KeepOnItem keepOnItemFromFullProjectionCursor = getKeepOnItemFromFullProjectionCursor(query);
                IOUtils.safeClose(query);
                return keepOnItemFromFullProjectionCursor;
            }
            String valueOf = String.valueOf(item);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
            sb.append("Unable to find KeepOnItem for: ");
            sb.append(valueOf);
            throw new DataNotFoundException(sb.toString());
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public boolean update(DatabaseWrapper databaseWrapper, KeepOnItem item) {
        ContentValues contentValues = new ContentValues();
        String str = sKeepOnTypeToColumnMap.get(Integer.valueOf(item.getItem().getType()));
        UnmodifiableIterator<String> it = sKeepOnTypeToColumnMap.values().iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (next.equals(str)) {
                contentValues.put(next, Long.valueOf(item.getItem().getId()));
            } else {
                contentValues.putNull(next);
            }
        }
        contentValues.put("SongCount", Long.valueOf(item.getSongCount()));
        contentValues.put("DownloadedSongCount", Long.valueOf(item.getDownloadedSongCount()));
        contentValues.put("ContainerSizeBytes", Long.valueOf(item.getContainerSizeInBytes()));
        return databaseWrapper.update("KEEPON", contentValues, "KEEPON.KeepOnId = ?", new String[]{Long.toString(item.getId())}) == 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x003c, code lost:
        if (r0.moveToNext() != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean exists(com.google.android.music.store.DatabaseWrapper r10, com.google.android.music.activitymanagement.KeepOnManager.Item r11) {
        /*
            r9 = this;
            r0 = 0
            com.google.common.collect.ImmutableMap<java.lang.Integer, java.lang.String> r1 = com.google.android.music.keepon.database.KeepOnTableHelper.sKeepOnTypeToColumnMap     // Catch: java.lang.Throwable -> L44
            int r2 = r11.getType()     // Catch: java.lang.Throwable -> L44
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L44
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L44
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L44
            java.lang.String r2 = "KEEPON"
            r3 = 1
            java.lang.String[] r4 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L44
            java.lang.String r5 = "KeepOnId"
            r6 = 0
            r4[r6] = r5     // Catch: java.lang.Throwable -> L44
            java.lang.String r5 = "%s = ?"
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L44
            r7[r6] = r1     // Catch: java.lang.Throwable -> L44
            java.lang.String r1 = java.lang.String.format(r5, r7)     // Catch: java.lang.Throwable -> L44
            java.lang.String[] r5 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L44
            long r7 = r11.getId()     // Catch: java.lang.Throwable -> L44
            java.lang.String r11 = java.lang.Long.toString(r7)     // Catch: java.lang.Throwable -> L44
            r5[r6] = r11     // Catch: java.lang.Throwable -> L44
            com.google.android.music.utils.ColumnIndexableCursor r0 = r10.query(r2, r4, r1, r5)     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L3f
            boolean r10 = r0.moveToNext()     // Catch: java.lang.Throwable -> L44
            if (r10 == 0) goto L3f
            goto L40
        L3f:
            r3 = 0
        L40:
            com.google.android.music.utils.IOUtils.safeClose(r0)
            return r3
        L44:
            r10 = move-exception
            com.google.android.music.utils.IOUtils.safeClose(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.keepon.database.KeepOnTableHelper.exists(com.google.android.music.store.DatabaseWrapper, com.google.android.music.activitymanagement.KeepOnManager$Item):boolean");
    }

    public Optional<Long> insertItem(DatabaseWrapper databaseWrapper, KeepOnManager.Item item) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(sKeepOnTypeToColumnMap.get(Integer.valueOf(item.getType())), Long.valueOf(item.getId()));
        long insert = databaseWrapper.insert("KEEPON", contentValues);
        if (insert == -1) {
            return Optional.absent();
        }
        return Optional.of(Long.valueOf(insert));
    }

    public boolean deleteItem(DatabaseWrapper databaseWrapper, KeepOnManager.Item item) {
        return databaseWrapper.delete("KEEPON", String.format("%s = ?", sKeepOnTypeToColumnMap.get(Integer.valueOf(item.getType()))), new String[]{Long.toString(item.getId())}) > 0;
    }
}
