package com.google.android.music.store;

import android.text.TextUtils;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.store.InsertStatement;
import com.google.android.music.store.utils.BatchMutator;
import com.google.common.collect.ImmutableList;
import java.io.IOException;

/* loaded from: classes2.dex */
public class ConfigItem {
    private long mId;
    private String mName;
    private int mType;
    private String mValue;

    /* loaded from: classes2.dex */
    private static class ConfigItemBatchMutator implements BatchMutator<ConfigItem> {
        private DatabaseWrapper mDatabaseWrapper;
        private InsertStatement mInsertStatement;

        private ConfigItemBatchMutator(DatabaseWrapper databaseWrapper) {
            this.mDatabaseWrapper = databaseWrapper;
        }

        private InsertStatement getInsertStatement() {
            if (this.mInsertStatement == null) {
                this.mInsertStatement = InsertStatement.newBuilder().setDatabaseWrapper(this.mDatabaseWrapper).setTable("CONFIG").setColumns(ImmutableList.of(PublicContentProviderConstants.Account.NAME_COLUMN, PublicContentProviderConstants.Account.TYPE_COLUMN, "Value")).build();
            }
            return this.mInsertStatement;
        }

        @Override // com.google.android.music.store.utils.BatchMutator
        public long insert(ConfigItem entity) throws InsertStatement.InsertException {
            if (!entity.isValidForInsert()) {
                String valueOf = String.valueOf(entity);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
                sb.append("ConfigItem was not valid: ");
                sb.append(valueOf);
                throw new InsertStatement.InsertException(sb.toString());
            }
            return getInsertStatement().set(PublicContentProviderConstants.Account.NAME_COLUMN, entity.getName()).set(PublicContentProviderConstants.Account.TYPE_COLUMN, Integer.valueOf(entity.getType())).set("Value", entity.getValue()).execute();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InsertStatement insertStatement = this.mInsertStatement;
            if (insertStatement != null) {
                insertStatement.close();
            }
        }
    }

    public void reset() {
        this.mId = 0L;
        this.mName = null;
        this.mValue = null;
        this.mType = 0;
    }

    public String toString() {
        return "[mId=" + this.mId + ",mName=" + this.mName + ",mValue=" + this.mValue + ",mType=" + this.mType + ",]";
    }

    public final String getName() {
        return this.mName;
    }

    public final void setName(String name) {
        this.mName = name;
    }

    public final String getValue() {
        return this.mValue;
    }

    public final void setValue(String value) {
        this.mValue = value;
    }

    public final int getType() {
        return this.mType;
    }

    public void setType(int type) {
        this.mType = type;
    }

    public boolean isValidForInsert() {
        return this.mId == 0 && !TextUtils.isEmpty(this.mName);
    }

    public static BatchMutator<ConfigItem> getBatchMutator(DatabaseWrapper databaseWrapper) {
        return new ConfigItemBatchMutator(databaseWrapper);
    }
}
