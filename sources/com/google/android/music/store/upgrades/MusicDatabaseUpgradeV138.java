package com.google.android.music.store.upgrades;

import android.content.ContentValues;
import com.google.android.music.store.DatabaseUpgrade;
import com.google.android.music.store.DatabaseWrapper;
import java.util.Calendar;

/* loaded from: classes2.dex */
public class MusicDatabaseUpgradeV138 implements DatabaseUpgrade {
    private final int mStartVersion;

    public MusicDatabaseUpgradeV138(int startVersion) {
        this.mStartVersion = startVersion;
    }

    @Override // com.google.android.music.store.DatabaseUpgrade
    public int getVersion() {
        return 138;
    }

    @Override // com.google.android.music.store.DatabaseUpgrade
    public void upgrade(DatabaseWrapper db) {
        int i = this.mStartVersion;
        if (i != 136 && i != 137) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(2016, 6, 31);
        ContentValues contentValues = new ContentValues();
        contentValues.putNull("LocalCopyPath");
        contentValues.put("LocalCopyType", (Integer) 0);
        contentValues.put("LocalCopyStorageType", (Integer) 0);
        contentValues.put("LocalCopySize", (Integer) 0);
        contentValues.putNull("LocalCopyStorageVolumeId");
        contentValues.put("CacheDate", (Integer) 0);
        contentValues.putNull("CpData");
        contentValues.put("LocalCopyStreamFidelity", (Integer) 0);
        contentValues.putNull("LocalCopyStreamAuthId");
        contentValues.put("LocalCopyStreamAuthTimestampMillisec", (Integer) 0);
        contentValues.put("LocalCopyBitrate", (Integer) 0);
        long timeInMillis = calendar.getTimeInMillis();
        StringBuilder sb = new StringBuilder(87);
        sb.append("LocalCopyType=100 AND LocalCopyStreamFidelity != 1 AND CacheDate > ");
        sb.append(timeInMillis);
        db.update("MUSIC", contentValues, sb.toString(), null);
    }
}
