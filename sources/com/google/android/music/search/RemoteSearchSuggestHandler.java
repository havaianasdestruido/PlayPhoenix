package com.google.android.music.search;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.CancellationSignal;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.DeleteSuggestionResponse;
import com.google.android.music.cloudclient.QuerySuggestionResponse;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.search.models.SearchSuggestionSource;
import com.google.android.music.store.ContentCache;
import com.google.android.music.store.Store;
import com.google.android.music.utils.MetajamIdUtils;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public class RemoteSearchSuggestHandler extends SearchSuggestHandler {
    public RemoteSearchSuggestHandler(Context context, Store store, ExecutorService executor, String searchQuery, int limit, String[] projection, int filterIndex, CancellationSignal cancellationSignal) {
        super(context, projection, searchQuery, limit, cancellationSignal);
    }

    @Override // com.google.android.music.search.SearchSuggestHandler
    public Cursor querySuggest() {
        validateProjectionForSuggest();
        if (!checkUser()) {
            return new MatrixCursor(this.mProjection);
        }
        return runSuggestQuery();
    }

    public int deleteSuggest() {
        DeleteSuggestionResponse deleteSuggestionResponse = null;
        try {
            deleteSuggestionResponse = Factory.getMusicCloud(this.mContext).deleteSuggest(this.mSearchQuery);
            ContentCache.getInstance(this.mContext).clear();
        } catch (IOException e) {
            String valueOf = String.valueOf(this.mSearchQuery);
            Log.e("RemoteSuggestHandler", valueOf.length() != 0 ? "Failure occurred when trying to delete suggestion ".concat(valueOf) : new String("Failure occurred when trying to delete suggestion "));
        } catch (InterruptedException e2) {
            String valueOf2 = String.valueOf(this.mSearchQuery);
            Log.e("RemoteSuggestHandler", valueOf2.length() != 0 ? "Failure occurred when trying to delete suggestion ".concat(valueOf2) : new String("Failure occurred when trying to delete suggestion "));
        }
        return deleteSuggestionResponse != null ? 1 : 0;
    }

    private boolean checkUser() {
        Object obj = new Object();
        try {
            return MusicPreferences.getMusicPreferences(this.mContext, obj).isNautilusOrWoodstockUser();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Cursor runSuggestQuery() {
        char c;
        RemoteSuggestQuery remoteSuggestQuery = new RemoteSuggestQuery(this.mContext, this.mSearchQuery);
        remoteSuggestQuery.blockingQuerySuggest();
        QuerySuggestionResponse response = remoteSuggestQuery.getResponse();
        if (response == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(this.mProjection);
        for (QuerySuggestionResponse.QuerySuggestionResponseEntry querySuggestionResponseEntry : response.suggestions) {
            Object[] objArr = new Object[this.mProjection.length];
            for (int i = 0; i < this.mProjection.length; i++) {
                String str = this.mProjection[i];
                switch (str.hashCode()) {
                    case -2060497896:
                        if (str.equals("subtitle")) {
                            c = 3;
                            break;
                        }
                        c = 65535;
                        break;
                    case -1156177415:
                        if (str.equals("album_metajam_id")) {
                            c = '\f';
                            break;
                        }
                        c = 65535;
                        break;
                    case -942415107:
                        if (str.equals("station_seed_type")) {
                            c = 11;
                            break;
                        }
                        c = 65535;
                        break;
                    case -896505829:
                        if (str.equals("source")) {
                            c = 1;
                            break;
                        }
                        c = 65535;
                        break;
                    case -732658285:
                        if (str.equals("art_url")) {
                            c = 4;
                            break;
                        }
                        c = 65535;
                        break;
                    case -539219087:
                        if (str.equals("search_type")) {
                            c = 5;
                            break;
                        }
                        c = 65535;
                        break;
                    case -235579353:
                        if (str.equals("wide_art_url")) {
                            c = '\r';
                            break;
                        }
                        c = 65535;
                        break;
                    case 50511102:
                        if (str.equals("category")) {
                            c = 2;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1196783006:
                        if (str.equals("station_seed_id")) {
                            c = '\n';
                            break;
                        }
                        c = 65535;
                        break;
                    case 1197722116:
                        if (str.equals("suggestion")) {
                            c = 0;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1509250601:
                        if (str.equals("metajam_id")) {
                            c = 6;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1879139982:
                        if (str.equals("playable")) {
                            c = 7;
                            break;
                        }
                        c = 65535;
                        break;
                    case 1900795503:
                        if (str.equals("local_id")) {
                            c = '\b';
                            break;
                        }
                        c = 65535;
                        break;
                    case 2139614397:
                        if (str.equals("track_number")) {
                            c = '\t';
                            break;
                        }
                        c = 65535;
                        break;
                    default:
                        c = 65535;
                        break;
                }
                switch (c) {
                    case 0:
                        objArr[i] = querySuggestionResponseEntry.getSuggestion();
                        break;
                    case 1:
                        objArr[i] = Integer.valueOf(SearchSuggestionSource.fromServerValue(querySuggestionResponseEntry.type).canonicalValue);
                        break;
                    case 2:
                        objArr[i] = Integer.valueOf(querySuggestionResponseEntry.category);
                        break;
                    case 3:
                        objArr[i] = querySuggestionResponseEntry.getSubtitle();
                        break;
                    case 4:
                        objArr[i] = querySuggestionResponseEntry.getArtUrl();
                        break;
                    case 5:
                        objArr[i] = Integer.valueOf(querySuggestionResponseEntry.getSearchType());
                        break;
                    case 6:
                        objArr[i] = querySuggestionResponseEntry.getMetajamId();
                        break;
                    case 7:
                        objArr[i] = Integer.valueOf(querySuggestionResponseEntry.isPlayable() ? 1 : 0);
                        break;
                    case '\b':
                        objArr[i] = Long.valueOf(querySuggestionResponseEntry.getLocalId());
                        break;
                    case '\t':
                        if (querySuggestionResponseEntry.category == 2 && querySuggestionResponseEntry.getSearchType() == 1) {
                            objArr[i] = Integer.valueOf(querySuggestionResponseEntry.entity.track.getTrackNumber());
                            break;
                        }
                        break;
                    case '\n':
                        if (querySuggestionResponseEntry.category == 2 && querySuggestionResponseEntry.getSearchType() == 6) {
                            objArr[i] = querySuggestionResponseEntry.entity.station.mSeed.getSourceIdAndType().first;
                            break;
                        }
                        break;
                    case 11:
                        if (querySuggestionResponseEntry.category == 2 && querySuggestionResponseEntry.getSearchType() == 6) {
                            objArr[i] = querySuggestionResponseEntry.entity.station.mSeed.getSourceIdAndType().second;
                            break;
                        }
                        break;
                    case '\f':
                        if (querySuggestionResponseEntry.category == 2 && querySuggestionResponseEntry.getSearchType() == 1) {
                            objArr[i] = MetajamIdUtils.IdType.ALBUM.prependIdPrefixIfAbsent(querySuggestionResponseEntry.entity.track.mAlbumId);
                            break;
                        }
                        break;
                    case '\r':
                        if (querySuggestionResponseEntry.category == 2 && querySuggestionResponseEntry.getSearchType() == 7) {
                            objArr[i] = querySuggestionResponseEntry.entity.situation.mWideImageUrl;
                            break;
                        }
                        break;
                }
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }
}
