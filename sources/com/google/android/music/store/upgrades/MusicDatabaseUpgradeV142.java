package com.google.android.music.store.upgrades;

import com.google.android.music.store.DatabaseUpgrade;
import com.google.android.music.store.DatabaseWrapper;

/* loaded from: classes2.dex */
public class MusicDatabaseUpgradeV142 implements DatabaseUpgrade {
    @Override // com.google.android.music.store.DatabaseUpgrade
    public int getVersion() {
        return 142;
    }

    @Override // com.google.android.music.store.DatabaseUpgrade
    public void upgrade(DatabaseWrapper db) {
        db.execSQL("ALTER TABLE MUSIC ADD COLUMN LocalCopyQuality INTEGER NOT NULL DEFAULT 0");
        db.execSQL("ALTER TABLE MUSIC_RESTORE ADD COLUMN LocalCopyQuality INTEGER NOT NULL DEFAULT 0");
    }
}
