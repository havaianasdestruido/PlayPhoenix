package com.google.android.music.store;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.ApplicationSetup;
import com.google.android.music.Factory;
import com.google.android.music.config.backends.ConfigDatabaseConfigBackend;
import com.google.android.music.config.backends.SharedPreferencesConfigBackend;
import com.google.android.music.config.database.ConfigDatabaseRepository;
import com.google.android.music.config.framework.ConfigBackend;
import com.google.android.music.config.framework.ConfigEntry;
import com.google.android.music.config.provider.ConfigContentProviderMutation;
import com.google.android.music.config.provider.NamespacedConfigEntry;
import com.google.android.music.config.provider.NamespacedConfigEntryMapper;
import com.google.android.music.content.models.ContentProviderQuery;
import com.google.android.music.log.Log;
import com.google.android.music.provider.LazyInitializedContentProvider;
import com.google.android.music.provider.columns.ConfigColumns;
import com.google.android.music.store.ConfigContent;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MatrixCursorBuilder;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ConfigContentProvider extends LazyInitializedContentProvider {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private Map<Integer, ConfigBackend> mNamespaceToConfigBackendMap;
    private UriMatcher mUriMatcher;

    private void injectDependencies() {
        if (this.mNamespaceToConfigBackendMap == null) {
            ConfigDatabaseRepository configDatabaseRepository = new ConfigDatabaseRepository(Factory.getConfigStore(getContext()));
            this.mNamespaceToConfigBackendMap = ImmutableMap.<Integer, ConfigBackend>builder().put(0, new ConfigDatabaseConfigBackend(configDatabaseRepository, ConfigContent.getSchemaType(0))).put(1, new SharedPreferencesConfigBackend(getContext().getSharedPreferences("MusicPreferences", 4))).put(3, new ConfigDatabaseConfigBackend(configDatabaseRepository, ConfigContent.getSchemaType(3))).build();
        }
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected void initialize() {
        ApplicationSetup.init(getContext());
        injectDependencies();
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.mUriMatcher = uriMatcher;
        uriMatcher.addURI("com.google.android.music.ConfigContent", "all-keys/*", 1);
        this.mUriMatcher.addURI("com.google.android.music.ConfigContent", "one-key/*/*", 2);
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected Cursor queryImpl(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        ContentProviderQuery build = ContentProviderQuery.newBuilder().setUri(uri).setProjection(projection).setSelection(selection).setSelectionArguments(selectionArgs).setSortOrder(sortOrder).build();
        if (LOGV) {
            Log.d("ConfigContentProvider", String.format("query: %s", build));
        }
        build.assertProjectionIn(ConfigColumns.FULL_PROJECTION).assertNoSelection().assertNoSort();
        int match = this.mUriMatcher.match(build.getUri());
        if (match != 1) {
            if (match == 2) {
                return queryKeyByName(build);
            }
            String valueOf = String.valueOf(build.getUri());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 16);
            sb.append("Unsupported uri:");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        }
        return queryAllKeys(build);
    }

    private Cursor queryAllKeys(ContentProviderQuery query) {
        int namespaceFromUriForAllKeysOfNamespace = ConfigContent.getNamespaceFromUriForAllKeysOfNamespace(query.getUri());
        return cursorFromConfigEntries(query, namespaceFromUriForAllKeysOfNamespace, getConfigBackend(namespaceFromUriForAllKeysOfNamespace).getAll());
    }

    private Cursor queryKeyByName(ContentProviderQuery query) {
        ImmutableList of;
        ConfigContent.NamespaceAndName namespaceAndNameFromUriForKey = ConfigContent.getNamespaceAndNameFromUriForKey(query.getUri());
        Optional<ConfigEntry> entry = getConfigBackend(namespaceAndNameFromUriForKey.getNamespace()).getEntry(namespaceAndNameFromUriForKey.getName());
        if (entry.isPresent()) {
            of = ImmutableList.of(entry.get());
        } else {
            of = ImmutableList.of();
        }
        return cursorFromConfigEntries(query, namespaceAndNameFromUriForKey.getNamespace(), of);
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected String getTypeImpl(Uri uri) {
        int match = this.mUriMatcher.match(uri);
        if (match != 1) {
            if (match == 2) {
                return "vnd.android.cursor.item/vnd.google.music.config";
            }
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
            sb.append("Unmatched uri: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        return "vnd.android.cursor.dir/vnd.google.music.config";
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected Uri insertImpl(Uri uri, ContentValues values) {
        if (LOGV) {
            Log.d("ConfigContentProvider", String.format("insert: %s - %s", uri, values));
        }
        if (this.mUriMatcher.match(uri) == 1) {
            return insertAllKeys(uri, values);
        }
        String valueOf = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
        sb.append("Unsupported insert uri: ");
        sb.append(valueOf);
        throw new IllegalStateException(sb.toString());
    }

    private Uri insertAllKeys(Uri uri, ContentValues values) {
        int namespaceFromUriForAllKeysOfNamespace = ConfigContent.getNamespaceFromUriForAllKeysOfNamespace(uri);
        NamespacedConfigEntry fromContentValues = NamespacedConfigEntryMapper.fromContentValues(values);
        Preconditions.checkArgument(fromContentValues.namespace() == namespaceFromUriForAllKeysOfNamespace);
        getConfigBackend(fromContentValues.namespace()).setEntry(fromContentValues.configEntry());
        ConfigContentProviderMutation newMutationForKey = ConfigContentProviderMutation.newMutationForKey(0, fromContentValues.namespace(), fromContentValues.configEntry().name());
        broadcastChanges(uri, newMutationForKey);
        return ConfigContent.getUriForKey(fromContentValues.namespace(), newMutationForKey.getName());
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected int deleteImpl(Uri uri, String selection, String[] selectionArgs) {
        boolean z = false;
        if (LOGV) {
            Log.d("ConfigContentProvider", String.format("delete: %s - %s - %s", uri, selection, selectionArgs));
        }
        Preconditions.checkArgument(TextUtils.isEmpty(selection));
        Preconditions.checkArgument((selectionArgs == null || selectionArgs.length == 0) ? true : true);
        int match = this.mUriMatcher.match(uri);
        if (match != 1) {
            if (match == 2) {
                return deleteKeyByName(uri);
            }
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
            sb.append("Unmatched uri: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        return deleteAllKeys(uri);
    }

    private int deleteAllKeys(Uri uri) {
        int namespaceFromUriForAllKeysOfNamespace = ConfigContent.getNamespaceFromUriForAllKeysOfNamespace(uri);
        getConfigBackend(namespaceFromUriForAllKeysOfNamespace).deleteAll();
        broadcastChanges(uri, ConfigContentProviderMutation.newMutation(1, namespaceFromUriForAllKeysOfNamespace));
        return 1;
    }

    private int deleteKeyByName(Uri uri) {
        ConfigContent.NamespaceAndName namespaceAndNameFromUriForKey = ConfigContent.getNamespaceAndNameFromUriForKey(uri);
        getConfigBackend(namespaceAndNameFromUriForKey.getNamespace()).delete(namespaceAndNameFromUriForKey.getName());
        broadcastChanges(uri, ConfigContentProviderMutation.newMutationForKey(1, namespaceAndNameFromUriForKey.getNamespace(), namespaceAndNameFromUriForKey.getName()));
        return 1;
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected int updateImpl(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        throw new UnsupportedOperationException();
    }

    private void broadcastChanges(Uri uri, ConfigContentProviderMutation mutation) {
        getContext().sendBroadcast(mutation.toIntent());
        getContext().getContentResolver().notifyChange(uri, (ContentObserver) null, false);
    }

    private ConfigBackend getConfigBackend(int namespace) {
        ConfigBackend configBackend = this.mNamespaceToConfigBackendMap.get(Integer.valueOf(namespace));
        if (configBackend == null) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Invalid config namespace: ");
            sb.append(namespace);
            throw new IllegalArgumentException(sb.toString());
        }
        return configBackend;
    }

    private Cursor cursorFromConfigEntries(ContentProviderQuery query, int namespace, List<ConfigEntry> configEntryList) {
        MatrixCursorBuilder matrixCursorBuilder = new MatrixCursorBuilder(query.getEffectiveProjection(ConfigColumns.FULL_PROJECTION), configEntryList.size());
        for (ConfigEntry configEntry : configEntryList) {
            NamespacedConfigEntryMapper.toRowBuilder(NamespacedConfigEntry.create(namespace, configEntry), matrixCursorBuilder).addRowAndReset();
        }
        MatrixCursor build = matrixCursorBuilder.build();
        build.setNotificationUri(getContext().getContentResolver(), query.getUri());
        return build;
    }
}
