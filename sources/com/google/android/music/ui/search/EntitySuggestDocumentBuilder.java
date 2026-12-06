package com.google.android.music.ui.search;

import android.content.Context;
import android.net.Uri;
import com.google.android.music.Factory;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.provider.contracts.ArtistContract;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.search.models.SuggestionEntry;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class EntitySuggestDocumentBuilder {
    private int mAction;
    private Context mContext;
    private Document mDocument;
    private DocumentConsumer mDocumentConsumer;
    private boolean mIsNautilusEnabled;
    private SuggestionEntry mSuggestionEntry;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface DocumentConsumer {
        void accept(Document document);
    }

    public EntitySuggestDocumentBuilder(Context context, SuggestionEntry entry, int action, DocumentConsumer documentConsumer) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(entry);
        Preconditions.checkNotNull(documentConsumer);
        this.mContext = context;
        this.mSuggestionEntry = entry;
        this.mAction = action;
        this.mDocumentConsumer = documentConsumer;
        this.mIsNautilusEnabled = Factory.getMusicPreferences(context).isNautilusEnabled();
    }

    public void build() {
        Document document = new Document();
        this.mDocument = document;
        document.setTitle(this.mSuggestionEntry.suggestion());
        this.mDocument.setArtUrl(this.mSuggestionEntry.thumbnailUrl());
        this.mDocument.setIsNautilus(this.mIsNautilusEnabled);
        this.mDocument.setType(this.mSuggestionEntry.getDocumentType());
        int searchType = this.mSuggestionEntry.searchType();
        if (searchType == 1) {
            buildTrackDocument();
        } else if (searchType == 2) {
            buildArtistDocument();
        } else if (searchType == 3) {
            buildAlbumDocument();
        } else if (searchType == 6) {
            buildStationDocument();
        } else if (searchType == 7) {
            buildSituationDocument();
        } else if (searchType == 9) {
            buildPodcastSeriesDocument();
        } else {
            int searchType2 = this.mSuggestionEntry.searchType();
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported entity type: ");
            sb.append(searchType2);
            Log.e("EntityDocumentBuilder", sb.toString());
        }
    }

    private void buildAlbumDocument() {
        this.mDocument.setAlbumName(this.mSuggestionEntry.suggestion());
        this.mDocument.setAlbumMetajamId(this.mSuggestionEntry.metajamId());
        this.mDocument.setAlbumId(this.mSuggestionEntry.localId());
        if (this.mIsNautilusEnabled) {
            this.mDocumentConsumer.accept(this.mDocument);
        } else {
            checkForLocalAlbumOrArtistContent(AlbumContract.getAudioInAlbumUri(this.mSuggestionEntry.localId()).buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_ALL).build(), 3);
        }
    }

    private void buildArtistDocument() {
        this.mDocument.setArtistName(this.mSuggestionEntry.suggestion());
        this.mDocument.setArtistMetajamId(this.mSuggestionEntry.metajamId());
        this.mDocument.setArtistId(this.mSuggestionEntry.localId());
        if (this.mIsNautilusEnabled) {
            this.mDocumentConsumer.accept(this.mDocument);
        } else {
            checkForLocalAlbumOrArtistContent(ArtistContract.getAudioByArtistUri(this.mSuggestionEntry.localId(), null).buildUpon().appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_ALL).build(), 4);
        }
    }

    private void checkForLocalAlbumOrArtistContent(final Uri uri, final int seedType) {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.search.EntitySuggestDocumentBuilder.1
            private boolean mHasLocalContent;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mHasLocalContent = MusicContent.existsContent(EntitySuggestDocumentBuilder.this.mContext, uri, new String[]{"_id"}, false, false);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!this.mHasLocalContent) {
                    EntitySuggestDocumentBuilder.this.mDocument.setType(Document.Type.RADIO);
                    EntitySuggestDocumentBuilder.this.mDocument.setId(ProjectionUtils.generateFakeNumericIdForServerContent());
                    EntitySuggestDocumentBuilder.this.mDocument.setRadioSeedType(seedType);
                    EntitySuggestDocumentBuilder.this.mDocument.setRadioSeedId(EntitySuggestDocumentBuilder.this.mSuggestionEntry.metajamId());
                }
                EntitySuggestDocumentBuilder.this.mDocumentConsumer.accept(EntitySuggestDocumentBuilder.this.mDocument);
            }
        });
    }

    private void buildTrackDocument() {
        if (this.mIsNautilusEnabled) {
            int i = this.mAction;
            if (i == 1) {
                this.mDocument.setType(Document.Type.ALBUM);
                this.mDocument.setAlbumMetajamId(this.mSuggestionEntry.albumMetajamId());
                this.mDocument.setTrackMetajamId(this.mSuggestionEntry.metajamId());
                this.mDocument.setTitle(this.mSuggestionEntry.suggestion());
                this.mDocument.setTrackNumber(this.mSuggestionEntry.trackNumber() - 1);
            } else if (i == 2) {
                this.mDocument.setType(Document.Type.RADIO);
                this.mDocument.setRadioSeedType(2);
                this.mDocument.setRadioSeedId(this.mSuggestionEntry.metajamId());
            }
            this.mDocumentConsumer.accept(this.mDocument);
            return;
        }
        checkForLocalTrack(this.mSuggestionEntry.localId());
    }

    private void checkForLocalTrack(final long songId) {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.search.EntitySuggestDocumentBuilder.2
            private long mAlbumId;
            private boolean mHasLocalContent;
            private long mMusicId;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                Uri.Builder buildUpon = AudioContract.CONTENT_URI.buildUpon();
                buildUpon.appendQueryParameter("songId", Long.toString(songId));
                buildUpon.appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_ALL);
                ColumnIndexableCursor query = MusicUtils.query(EntitySuggestDocumentBuilder.this.mContext, buildUpon.build(), new String[]{"audio_id", "album_id"}, null, null, null, false, false);
                if (query == null) {
                    this.mHasLocalContent = false;
                    return;
                }
                try {
                    boolean moveToFirst = query.moveToFirst();
                    this.mHasLocalContent = moveToFirst;
                    if (!moveToFirst) {
                        return;
                    }
                    this.mMusicId = query.getLong(query.getColumnIndex("audio_id"));
                    this.mAlbumId = query.getLong(query.getColumnIndex("album_id"));
                } finally {
                    IOUtils.safeClose(query);
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!this.mHasLocalContent) {
                    EntitySuggestDocumentBuilder.this.mDocument.setType(Document.Type.RADIO);
                    EntitySuggestDocumentBuilder.this.mDocument.setId(ProjectionUtils.generateFakeNumericIdForServerContent());
                    EntitySuggestDocumentBuilder.this.mDocument.setRadioSeedType(2);
                    EntitySuggestDocumentBuilder.this.mDocument.setRadioSeedId(EntitySuggestDocumentBuilder.this.mSuggestionEntry.metajamId());
                } else {
                    EntitySuggestDocumentBuilder.this.mDocument.setType(Document.Type.TRACK);
                    EntitySuggestDocumentBuilder.this.mDocument.setId(this.mMusicId);
                    EntitySuggestDocumentBuilder.this.mDocument.setAlbumId(this.mAlbumId);
                }
                EntitySuggestDocumentBuilder.this.mDocumentConsumer.accept(EntitySuggestDocumentBuilder.this.mDocument);
            }
        });
    }

    private void buildStationDocument() {
        this.mDocument.setTitle(this.mSuggestionEntry.suggestion());
        this.mDocument.setRadioSeedId(this.mSuggestionEntry.stationSeedId());
        this.mDocument.setRadioSeedType(this.mSuggestionEntry.stationSeedType());
        this.mDocumentConsumer.accept(this.mDocument);
    }

    private void buildSituationDocument() {
        this.mDocument.setTitle(this.mSuggestionEntry.suggestion());
        this.mDocument.setSituationId(this.mSuggestionEntry.metajamId());
        this.mDocument.setSituationWideArtUrl(this.mSuggestionEntry.wideArtUrl());
        this.mDocumentConsumer.accept(this.mDocument);
    }

    private void buildPodcastSeriesDocument() {
        this.mDocument.setTitle(this.mSuggestionEntry.suggestion());
        this.mDocument.setPodcastSeriesId(this.mSuggestionEntry.metajamId());
        this.mDocumentConsumer.accept(this.mDocument);
    }
}
