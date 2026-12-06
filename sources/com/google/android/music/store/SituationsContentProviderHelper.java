package com.google.android.music.store;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.GetSituationsResponse;
import com.google.android.music.cloudclient.SituationJson;
import com.google.android.music.provider.contracts.SituationContract;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.utils.DebugUtils;
import java.util.List;

/* loaded from: classes2.dex */
public class SituationsContentProviderHelper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private final ContentCache mContentCache;
    private final Context mContext;
    private final SituationsCache mSituationsCache;

    public SituationsContentProviderHelper(Context context, SituationsCache situationsCache, ContentCache contentCache) {
        this.mContext = context;
        this.mSituationsCache = situationsCache;
        this.mContentCache = contentCache;
    }

    public synchronized Cursor getTopSituationHeader(String[] projection) {
        if (LOGV) {
            Log.d("SituationsHelper", "getTopSituationHeader");
        }
        GetSituationsResponse situationsResponse = this.mSituationsCache.getSituationsResponse(false);
        if (situationsResponse == null) {
            return createMatrixCursor(projection);
        }
        MatrixCursor createMatrixCursor = createMatrixCursor(projection);
        createMatrixCursor.addRow(new Object[]{situationsResponse.mPrimaryHeader});
        createMatrixCursor.addRow(new Object[]{situationsResponse.mSubHeader});
        createMatrixCursor.setNotificationUri(this.mContext.getContentResolver(), SituationContract.CONTENT_URI);
        return createMatrixCursor;
    }

    public Cursor getTopLevelSituations(String[] projection) {
        if (LOGV) {
            Log.d("SituationsHelper", "getTopLevelSituations");
        }
        GetSituationsResponse situationsResponse = this.mSituationsCache.getSituationsResponse(false);
        if (situationsResponse == null || situationsResponse.mSituations == null || situationsResponse.mSituations.isEmpty()) {
            return createMatrixCursor(projection);
        }
        return responseToTopSituationsColumns(situationsResponse, projection);
    }

    public Cursor getDrivingSituations(String[] projection) {
        if (LOGV) {
            Log.d("SituationsHelper", "getDrivingSituations");
        }
        GetSituationsResponse drivingSituationsResponse = this.mSituationsCache.getDrivingSituationsResponse();
        if (drivingSituationsResponse == null || drivingSituationsResponse.mSituations == null || drivingSituationsResponse.mSituations.isEmpty()) {
            return createMatrixCursor(projection);
        }
        return responseToTopSituationsColumns(drivingSituationsResponse, projection);
    }

    public Cursor getFitnessSituations(String[] projection) {
        if (LOGV) {
            Log.d("SituationsHelper", "getFitnessSituations");
        }
        GetSituationsResponse fitnessSituationsResponse = this.mSituationsCache.getFitnessSituationsResponse();
        if (fitnessSituationsResponse == null || fitnessSituationsResponse.mSituations == null || fitnessSituationsResponse.mSituations.isEmpty()) {
            return createMatrixCursor(projection);
        }
        return responseToTopSituationsColumns(fitnessSituationsResponse, projection);
    }

    public synchronized Cursor getSubSituations(String situationId, String[] projection) {
        if (LOGV) {
            String valueOf = String.valueOf(situationId);
            Log.d("SituationsHelper", valueOf.length() != 0 ? "getSubSituations: situationId=".concat(valueOf) : new String("getSubSituations: situationId="));
        }
        if (TextUtils.isEmpty(situationId)) {
            Log.w("SituationsHelper", "Empty situation id");
            return createMatrixCursor(projection);
        }
        SituationJson situationById = this.mSituationsCache.getSituationById(situationId);
        if (situationById != null && situationById.mSituations != null && !situationById.mSituations.isEmpty()) {
            return situationToSubSituationColumns(situationById, projection);
        }
        return createMatrixCursor(projection);
    }

    public synchronized Cursor getRadioStations(String situationId, String[] projection) {
        if (LOGV) {
            String valueOf = String.valueOf(situationId);
            Log.d("SituationsHelper", valueOf.length() != 0 ? "getRadioStations: situationId=".concat(valueOf) : new String("getRadioStations: situationId="));
        }
        MatrixCursor createMatrixCursor = createMatrixCursor(projection);
        if (TextUtils.isEmpty(situationId)) {
            Log.w("SituationsHelper", "Empty situation id");
            return createMatrixCursor;
        }
        SituationJson situationById = this.mSituationsCache.getSituationById(situationId);
        if (situationById != null) {
            for (SyncableRadioStation syncableRadioStation : situationById.mStations) {
                if (MusicContentProvider.hasCount(projection)) {
                    createMatrixCursor.addRow(new Object[]{Integer.valueOf(syncableRadioStation.size())});
                } else {
                    if (LOGV) {
                        String valueOf2 = String.valueOf(syncableRadioStation);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 21);
                        sb.append("Adding radioStation: ");
                        sb.append(valueOf2);
                        Log.d("SituationsHelper", sb.toString());
                    }
                    createMatrixCursor.addRow(ProjectionUtils.project(syncableRadioStation, projection));
                }
            }
        }
        return createMatrixCursor;
    }

    public synchronized Cursor getDistilledContext() {
        if (LOGV) {
            Log.d("SituationsHelper", "getDistilledContext");
        }
        String distilledContextToken = this.mContentCache.getDistilledContextToken();
        String[] strArr = {"distilled_context"};
        if (distilledContextToken == null) {
            return createMatrixCursor(strArr);
        }
        MatrixCursor createMatrixCursor = createMatrixCursor(strArr);
        createMatrixCursor.addRow(new Object[]{distilledContextToken});
        return createMatrixCursor;
    }

    private Cursor responseToTopSituationsColumns(GetSituationsResponse response, String[] projection) {
        MatrixCursor createMatrixCursor = createMatrixCursor(projection);
        List<SituationJson> list = response.mSituations;
        if (MusicContentProvider.hasCount(projection)) {
            createMatrixCursor.addRow(new Object[]{Integer.valueOf(list.size())});
        } else {
            for (SituationJson situationJson : list) {
                if (LOGV) {
                    String valueOf = String.valueOf(situationJson);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                    sb.append("Adding situation: ");
                    sb.append(valueOf);
                    Log.d("SituationsHelper", sb.toString());
                }
                createMatrixCursor.addRow(ProjectionUtils.project(situationJson, projection));
            }
        }
        return createMatrixCursor;
    }

    private Cursor situationToSubSituationColumns(SituationJson parentSituation, String[] projection) {
        MatrixCursor createMatrixCursor = createMatrixCursor(projection);
        addSubSituations(createMatrixCursor, parentSituation, projection);
        return createMatrixCursor;
    }

    private void addSubSituations(MatrixCursor cursor, SituationJson situation, String[] projection) {
        List<SituationJson> list = situation.mSituations;
        if (!MusicContentProvider.hasCount(projection)) {
            for (SituationJson situationJson : list) {
                if (LOGV) {
                    String valueOf = String.valueOf(situationJson);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                    sb.append("Adding subSituation: ");
                    sb.append(valueOf);
                    Log.d("SituationsHelper", sb.toString());
                }
                cursor.addRow(ProjectionUtils.project(situationJson, projection));
            }
            return;
        }
        cursor.addRow(new Object[]{Integer.valueOf(list.size())});
    }

    private MatrixCursor createMatrixCursor(String[] projection) {
        MatrixCursor matrixCursor = new MatrixCursor(projection);
        matrixCursor.setNotificationUri(this.mContext.getContentResolver(), SituationContract.CONTENT_URI);
        return matrixCursor;
    }
}
