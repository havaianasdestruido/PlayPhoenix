package com.google.android.music.store.upgrades;

import com.google.android.music.store.DatabaseUpgrade;
import com.google.android.music.store.DatabaseWrapper;

/* loaded from: classes2.dex */
public class MusicDatabaseUpgradeV140 implements DatabaseUpgrade {
    @Override // com.google.android.music.store.DatabaseUpgrade
    public int getVersion() {
        return 140;
    }

    @Override // com.google.android.music.store.DatabaseUpgrade
    public void upgrade(DatabaseWrapper db) {
        db.execSQL("ALTER TABLE ACTIVITY_EVENTS ADD COLUMN ContextRadioSeedSourceType INTEGER NOT NULL DEFAULT 0");
        db.execSQL("ALTER TABLE ACTIVITY_EVENTS ADD COLUMN ContextRadioSeedSourceId STRING NOT NULL DEFAULT ''");
    }
}
