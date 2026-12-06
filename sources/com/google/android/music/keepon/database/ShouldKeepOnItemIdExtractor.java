package com.google.android.music.keepon.database;

import com.google.android.music.keepon.models.ShouldKeepOnItem;
import com.google.android.music.store.utils.IdExtractor;

/* loaded from: classes2.dex */
public class ShouldKeepOnItemIdExtractor implements IdExtractor<ShouldKeepOnItem> {
    @Override // com.google.android.music.store.utils.IdExtractor
    public String getIdAsString(ShouldKeepOnItem item) {
        return Long.toString(item.getId().longValue());
    }
}
