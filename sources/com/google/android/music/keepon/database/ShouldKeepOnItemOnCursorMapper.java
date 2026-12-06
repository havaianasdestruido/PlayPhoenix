package com.google.android.music.keepon.database;

import com.google.android.music.keepon.models.ShouldKeepOnItem;
import com.google.android.music.store.utils.Mapper;
import com.google.android.music.utils.ColumnIndexableCursor;

/* loaded from: classes2.dex */
public class ShouldKeepOnItemOnCursorMapper implements Mapper<ColumnIndexableCursor, ShouldKeepOnItem> {
    @Override // com.google.android.music.store.utils.Mapper
    public ShouldKeepOnItem map(ColumnIndexableCursor cursor) {
        return ShouldKeepOnItem.newBuilder().setId(Long.valueOf(cursor.getLong("ROWID"))).setKeepOnId(cursor.getLong("KeepOnId")).setMusicId(cursor.getLong("MusicId")).build();
    }
}
