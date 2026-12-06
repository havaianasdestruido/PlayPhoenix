package com.google.android.music.keepon.database;

import android.content.ContentValues;
import com.google.android.music.keepon.models.ShouldKeepOnItem;
import com.google.android.music.store.utils.Mapper;

/* loaded from: classes2.dex */
public class ShouldKeepOnItemContentValuesMapper implements Mapper<ShouldKeepOnItem, ContentValues> {
    @Override // com.google.android.music.store.utils.Mapper
    public ContentValues map(ShouldKeepOnItem input) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("KeepOnId", input.getId());
        contentValues.put("MusicId", Long.valueOf(input.getMusicId()));
        return contentValues;
    }
}
