package com.google.android.music.store;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.GetStationCategoriesResponse;
import com.google.android.music.cloudclient.GetStationsResponse;
import com.google.android.music.cloudclient.StationCategoryJson;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.utils.DebugUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class BrowseStationsContentProviderHelper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private final BrowseStationsCache mBrowseStationsCache;
    private final Context mContext;

    public BrowseStationsContentProviderHelper(Context context, BrowseStationsCache cache) {
        this.mContext = context;
        this.mBrowseStationsCache = cache;
    }

    public Cursor getTopCategories(Uri uri, String[] projection) {
        if (LOGV) {
            Log.d("MusicStationsHelper", "getTopCategories");
        }
        GetStationCategoriesResponse stationCategoriesResponse = this.mBrowseStationsCache.getStationCategoriesResponse();
        if (stationCategoriesResponse == null || stationCategoriesResponse.mResponse == null || stationCategoriesResponse.mResponse.isEmpty()) {
            return createMatrixCursor(uri, projection);
        }
        return responseToTopCategoryColumns(uri, stationCategoriesResponse, projection);
    }

    public Cursor getSubCategories(Uri uri, String[] projection, String categoryId) {
        if (LOGV) {
            Log.d("MusicStationsHelper", "getSubCategories");
        }
        GetStationCategoriesResponse stationCategoriesResponse = this.mBrowseStationsCache.getStationCategoriesResponse();
        if (stationCategoriesResponse == null || stationCategoriesResponse.mResponse == null || stationCategoriesResponse.mResponse.mSubCategories.isEmpty()) {
            return createMatrixCursor(uri, projection);
        }
        return responseToSubCategoryColumns(uri, stationCategoriesResponse, projection, categoryId);
    }

    public Cursor getRadioStations(Uri uri, String[] projection, String categoryId) {
        if (LOGV) {
            String valueOf = String.valueOf(categoryId);
            Log.d("MusicStationsHelper", valueOf.length() != 0 ? "get stations in category : ".concat(valueOf) : new String("get stations in category : "));
        }
        MatrixCursor createMatrixCursor = createMatrixCursor(uri, projection);
        GetStationsResponse stationsResponse = this.mBrowseStationsCache.getStationsResponse(categoryId);
        if (stationsResponse == null || stationsResponse.mStations == null || stationsResponse.mStations.isEmpty()) {
            return createMatrixCursor;
        }
        for (SyncableRadioStation syncableRadioStation : stationsResponse.mStations) {
            if (MusicContentProvider.hasCount(projection)) {
                createMatrixCursor.addRow(new Object[]{Integer.valueOf(syncableRadioStation.size())});
            } else {
                if (LOGV) {
                    String valueOf2 = String.valueOf(syncableRadioStation);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 21);
                    sb.append("Adding radioStation: ");
                    sb.append(valueOf2);
                    Log.d("MusicStationsHelper", sb.toString());
                }
                createMatrixCursor.addRow(ProjectionUtils.project(syncableRadioStation, projection));
            }
        }
        return createMatrixCursor;
    }

    private Cursor responseToTopCategoryColumns(Uri uri, GetStationCategoriesResponse response, String[] projection) {
        MatrixCursor createMatrixCursor = createMatrixCursor(uri, projection);
        List<StationCategoryJson> list = response.mResponse.mSubCategories;
        if (MusicContentProvider.hasCount(projection)) {
            createMatrixCursor.addRow(new Object[]{Integer.valueOf(list.size())});
        } else {
            for (StationCategoryJson stationCategoryJson : list) {
                if (LOGV) {
                    String valueOf = String.valueOf(stationCategoryJson);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
                    sb.append("Adding top level category: ");
                    sb.append(valueOf);
                    Log.d("MusicStationsHelper", sb.toString());
                }
                createMatrixCursor.addRow(ProjectionUtils.project(stationCategoryJson, projection));
            }
        }
        return createMatrixCursor;
    }

    private Cursor responseToSubCategoryColumns(Uri uri, GetStationCategoriesResponse response, String[] projection, String categoryId) {
        List<StationCategoryJson> list;
        MatrixCursor createMatrixCursor = createMatrixCursor(uri, projection);
        if (TextUtils.isEmpty(categoryId)) {
            Log.w("MusicStationsHelper", "Empty category id");
            return createMatrixCursor;
        }
        for (StationCategoryJson stationCategoryJson : response.mResponse.mSubCategories) {
            if (stationCategoryJson.mId.equals(categoryId) && (list = stationCategoryJson.mSubCategories) != null) {
                if (MusicContentProvider.hasCount(projection)) {
                    createMatrixCursor.addRow(new Object[]{Integer.valueOf(list.size())});
                } else {
                    for (StationCategoryJson stationCategoryJson2 : list) {
                        if (LOGV) {
                            String valueOf = String.valueOf(stationCategoryJson2);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
                            sb.append("Adding sub level category: ");
                            sb.append(valueOf);
                            Log.d("MusicStationsHelper", sb.toString());
                        }
                        createMatrixCursor.addRow(ProjectionUtils.project(stationCategoryJson2, projection));
                    }
                }
            }
        }
        return createMatrixCursor;
    }

    private MatrixCursor createMatrixCursor(Uri uri, String[] projection) {
        MatrixCursor matrixCursor = new MatrixCursor(projection);
        matrixCursor.setNotificationUri(this.mContext.getContentResolver(), uri);
        return matrixCursor;
    }
}
