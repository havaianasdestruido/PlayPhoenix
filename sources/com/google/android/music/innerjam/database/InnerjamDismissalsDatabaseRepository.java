package com.google.android.music.innerjam.database;

import android.content.ContentValues;
import android.text.TextUtils;
import com.google.android.music.innerjam.models.InnerjamDismissal;
import com.google.android.music.store.InnerjamDismissalType;
import com.google.android.music.store.Store;
import com.google.android.music.store.utils.DatabaseRepositoryHelper;
import com.google.android.music.store.utils.IdExtractor;
import com.google.android.music.store.utils.Mapper;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public class InnerjamDismissalsDatabaseRepository {
    private final Clock mClock;
    private DatabaseRepositoryHelper<InnerjamDismissal> mDatabaseRepositoryHelper;
    private final Store mStore;

    public InnerjamDismissalsDatabaseRepository(Store store, Clock clock) {
        this.mStore = store;
        this.mClock = clock;
        this.mDatabaseRepositoryHelper = new DatabaseRepositoryHelper<>(this.mStore.newDatabaseWrapperProvider(), "INNERJAM_DISMISSALS", "Id", new InnerjamDismissalIdExtractor(), new InnerjamDismissalOnCursorMapper(), new InnerjamDismissalContentValuesMapper());
    }

    /* loaded from: classes2.dex */
    private class InnerjamDismissalIdExtractor implements IdExtractor<InnerjamDismissal> {
        private InnerjamDismissalIdExtractor(final InnerjamDismissalsDatabaseRepository this$0) {
        }

        @Override // com.google.android.music.store.utils.IdExtractor
        public String getIdAsString(InnerjamDismissal item) {
            return Long.toString(item.id().longValue());
        }
    }

    /* loaded from: classes2.dex */
    private class InnerjamDismissalOnCursorMapper implements Mapper<ColumnIndexableCursor, InnerjamDismissal> {
        private InnerjamDismissalOnCursorMapper(final InnerjamDismissalsDatabaseRepository this$0) {
        }

        @Override // com.google.android.music.store.utils.Mapper
        public InnerjamDismissal map(ColumnIndexableCursor cursor) {
            return InnerjamDismissal.builder().id(Long.valueOf(cursor.getLong("Id"))).dismissalType(InnerjamDismissalType.fromSchemaType(cursor.getInt("DismissalType"))).dismissalId(cursor.getString("DismissalId")).dismissalTimestamp(Long.valueOf(cursor.getLong("DismissalTimestamp"))).logToken(cursor.getString("LogToken")).dismissalToken(cursor.getString("DismissalToken", (String) null)).build();
        }
    }

    /* loaded from: classes2.dex */
    private class InnerjamDismissalContentValuesMapper implements Mapper<InnerjamDismissal, ContentValues> {
        private InnerjamDismissalContentValuesMapper(final InnerjamDismissalsDatabaseRepository this$0) {
        }

        @Override // com.google.android.music.store.utils.Mapper
        public ContentValues map(InnerjamDismissal input) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("DismissalType", Integer.valueOf(input.dismissalType().toSchemaType()));
            contentValues.put("DismissalId", input.dismissalId());
            contentValues.put("DismissalTimestamp", input.dismissalTimestamp());
            contentValues.put("LogToken", input.logToken());
            if (!TextUtils.isEmpty(input.dismissalToken())) {
                contentValues.put("DismissalToken", input.dismissalToken());
            }
            return contentValues;
        }
    }

    public List<InnerjamDismissal> getDismissals() {
        return this.mDatabaseRepositoryHelper.query(null, null);
    }

    public List<Boolean> deleteDismissals(List<InnerjamDismissal> dismissals) {
        return this.mDatabaseRepositoryHelper.delete(dismissals);
    }

    public Set<String> getInnerjamDismissalKeys() {
        List<InnerjamDismissal> query = this.mDatabaseRepositoryHelper.query(String.format("%s = ?", "DismissalType"), new String[]{String.valueOf(InnerjamDismissalType.INNERJAM_ITEM.toSchemaType())});
        HashSet hashSet = new HashSet();
        for (InnerjamDismissal innerjamDismissal : query) {
            hashSet.add(innerjamDismissal.dismissalId());
        }
        return hashSet;
    }

    public void addInnerjamDismissal(String dismissalKey, String logToken, String dismissalToken) {
        Preconditions.checkArgument(!TextUtils.isEmpty(logToken));
        Preconditions.checkArgument(!TextUtils.isEmpty(dismissalToken));
        Preconditions.checkArgument(!TextUtils.isEmpty(dismissalKey));
        addDismissal(InnerjamDismissalType.INNERJAM_ITEM, dismissalKey, logToken, dismissalToken);
    }

    private void addDismissal(InnerjamDismissalType dismissalType, String dismissalId, String logToken, String dismissalToken) {
        this.mDatabaseRepositoryHelper.insert((DatabaseRepositoryHelper<InnerjamDismissal>) InnerjamDismissal.builder().dismissalTimestamp(Long.valueOf(this.mClock.nowAsDate().getTime())).dismissalId(dismissalId).dismissalType(dismissalType).logToken(logToken).dismissalToken(dismissalToken).build());
    }
}
