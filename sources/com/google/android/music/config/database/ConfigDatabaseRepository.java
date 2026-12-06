package com.google.android.music.config.database;

import android.database.Cursor;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.log.Log;
import com.google.android.music.store.ConfigItem;
import com.google.android.music.store.ConfigStore;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.InsertStatement;
import com.google.android.music.store.utils.BatchMutator;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Set;

/* loaded from: classes.dex */
public class ConfigDatabaseRepository {
    private static Set<String> VALID_COLUMNS_CONFIG_TABLE;
    private ConfigStore mConfigStore;

    static {
        ImmutableSet.Builder builder = new ImmutableSet.Builder();
        builder.add((ImmutableSet.Builder) "id");
        builder.add((ImmutableSet.Builder) PublicContentProviderConstants.Account.NAME_COLUMN);
        builder.add((ImmutableSet.Builder) PublicContentProviderConstants.Account.TYPE_COLUMN);
        builder.add((ImmutableSet.Builder) "Value");
        VALID_COLUMNS_CONFIG_TABLE = builder.build();
    }

    public ConfigDatabaseRepository(ConfigStore configStore) {
        this.mConfigStore = configStore;
    }

    public ConfigStore getConfigStore() {
        return this.mConfigStore;
    }

    private Cursor query(DatabaseWrapper databaseWrapper, ImmutableList<String> projection, String selection, ImmutableList<String> selectionArgs) {
        Preconditions.checkNotNull(projection);
        Preconditions.checkNotNull(selection);
        Preconditions.checkNotNull(selectionArgs);
        throwExceptionIfProjectionIsInvalid(projection);
        return databaseWrapper.query("CONFIG", (String[]) projection.toArray(new String[projection.size()]), selection, (String[]) selectionArgs.toArray(new String[selectionArgs.size()]), (String) null, (String) null, (String) null);
    }

    public Cursor queryByType(DatabaseWrapper databaseWrapper, int type, ImmutableList<String> projection) {
        return query(databaseWrapper, projection, "Type=?", ImmutableList.of(Integer.toString(type)));
    }

    public Cursor queryByTypeAndName(DatabaseWrapper databaseWrapper, int type, String name, ImmutableList<String> projection) {
        return query(databaseWrapper, projection, "Type=? AND Name=?", ImmutableList.of(Integer.toString(type), name));
    }

    public int deleteByType(DatabaseWrapper databaseWrapper, int type) {
        return databaseWrapper.delete("CONFIG", "Type=?", new String[]{Integer.toString(type)});
    }

    public int deleteByTypeAndName(DatabaseWrapper databaseWrapper, int type, String name) {
        return databaseWrapper.delete("CONFIG", "Type=? AND Name=?", new String[]{Integer.toString(type), name});
    }

    public void setEntry(DatabaseWrapper databaseWrapper, ConfigItem configItem) {
        BatchMutator<ConfigItem> batchMutator = ConfigItem.getBatchMutator(databaseWrapper);
        try {
            try {
                batchMutator.insert(configItem);
            } catch (InsertStatement.InsertException e) {
                String valueOf = String.valueOf(configItem);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
                sb.append("Unable to insert ConfigItem: ");
                sb.append(valueOf);
                Log.wtf("ConfigDbRepository", sb.toString(), e);
                throw new RuntimeException(e);
            }
        } finally {
            IOUtils.safeClose(batchMutator);
        }
    }

    private void throwExceptionIfProjectionIsInvalid(ImmutableList<String> projection) {
        UnmodifiableIterator<String> it = projection.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!VALID_COLUMNS_CONFIG_TABLE.contains(next)) {
                String valueOf = String.valueOf(next);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Unrecognized projection column: ".concat(valueOf) : new String("Unrecognized projection column: "));
            }
        }
    }
}
