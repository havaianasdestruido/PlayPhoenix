package com.google.android.music.config.backends;

import android.database.Cursor;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.config.database.ConfigDatabaseRepository;
import com.google.android.music.config.framework.ConfigBackend;
import com.google.android.music.config.framework.ConfigEntry;
import com.google.android.music.store.ConfigItem;
import com.google.android.music.store.ConfigStore;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes.dex */
public class ConfigDatabaseConfigBackend implements ConfigBackend {
    private final int mConfigType;
    private final ConfigDatabaseRepository mDb;

    public ConfigDatabaseConfigBackend(ConfigDatabaseRepository db, int configType) {
        this.mDb = db;
        this.mConfigType = configType;
    }

    @Override // com.google.android.music.config.framework.ConfigBackend
    public List<ConfigEntry> getAll() {
        ConfigStore configStore = this.mDb.getConfigStore();
        DatabaseWrapper beginRead = configStore.beginRead();
        try {
            Cursor queryByType = this.mDb.queryByType(beginRead, this.mConfigType, ImmutableList.of(PublicContentProviderConstants.Account.NAME_COLUMN, "Value"));
            if (queryByType == null) {
                ImmutableList of = ImmutableList.of();
                IOUtils.safeClose(queryByType);
                configStore.endRead(beginRead);
                return of;
            }
            ImmutableList.Builder builder = new ImmutableList.Builder();
            while (queryByType.moveToNext()) {
                builder.add((ImmutableList.Builder) ConfigEntry.create(queryByType.getString(0), queryByType.getString(1)));
            }
            ImmutableList build = builder.build();
            IOUtils.safeClose(queryByType);
            configStore.endRead(beginRead);
            return build;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            configStore.endRead(beginRead);
            throw th;
        }
    }

    @Override // com.google.android.music.config.framework.ConfigBackend
    public Optional<ConfigEntry> getEntry(String name) {
        ConfigStore configStore = this.mDb.getConfigStore();
        DatabaseWrapper beginRead = configStore.beginRead();
        try {
            Cursor queryByTypeAndName = this.mDb.queryByTypeAndName(beginRead, this.mConfigType, name, ImmutableList.of("Value"));
            if (queryByTypeAndName != null && queryByTypeAndName.moveToNext()) {
                Optional<ConfigEntry> of = Optional.of(ConfigEntry.create(name, queryByTypeAndName.getString(0)));
                IOUtils.safeClose(queryByTypeAndName);
                configStore.endRead(beginRead);
                return of;
            }
            Optional<ConfigEntry> absent = Optional.absent();
            IOUtils.safeClose(queryByTypeAndName);
            configStore.endRead(beginRead);
            return absent;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            configStore.endRead(beginRead);
            throw th;
        }
    }

    @Override // com.google.android.music.config.framework.ConfigBackend
    public void setEntry(ConfigEntry configEntry) {
        if (configEntry.dataType() != 0) {
            throw new IllegalArgumentException(String.format("Unsupported dataType: %s, currently only %s is supported", Integer.valueOf(configEntry.dataType()), 0));
        }
        ConfigItem configItem = new ConfigItem();
        configItem.setType(this.mConfigType);
        configItem.setName(configEntry.name());
        configItem.setValue(configEntry.stringValue());
        Preconditions.checkArgument(configItem.isValidForInsert());
        ConfigStore configStore = this.mDb.getConfigStore();
        DatabaseWrapper beginWriteTxn = configStore.beginWriteTxn();
        try {
            this.mDb.setEntry(beginWriteTxn, configItem);
            configStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            configStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    @Override // com.google.android.music.config.framework.ConfigBackend
    public void delete(String name) {
        ConfigStore configStore = this.mDb.getConfigStore();
        DatabaseWrapper beginWriteTxn = configStore.beginWriteTxn();
        try {
            this.mDb.deleteByTypeAndName(beginWriteTxn, this.mConfigType, name);
            configStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            configStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    @Override // com.google.android.music.config.framework.ConfigBackend
    public void deleteAll() {
        ConfigStore configStore = this.mDb.getConfigStore();
        DatabaseWrapper beginWriteTxn = configStore.beginWriteTxn();
        try {
            this.mDb.deleteByType(beginWriteTxn, this.mConfigType);
            configStore.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            configStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }
}
