package com.google.android.music.store;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.ExploreEntityGroupJson;
import com.google.android.music.cloudclient.ExploreEntityJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.MusicGenreJson;
import com.google.android.music.cloudclient.MusicGenresResponseJson;
import com.google.android.music.cloudclient.RecommendedNewReleasesJson;
import com.google.android.music.cloudclient.TabJson;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ExploreContentProviderHelper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private static boolean sNewReleaseGetResponseError = false;
    private static long sRecNewReleasesLastResponseTime;

    public static Cursor query(Context context, Uri uri, int matchUri, String[] projection) {
        String str;
        MusicCloud musicCloud = Factory.getMusicCloud(context);
        MatrixCursor matrixCursor = new MatrixCursor(projection);
        boolean z = Gservices.getBoolean(context.getContentResolver(), "music_enable_shared_playlists", true);
        if (matchUri != 1600) {
            if (matchUri != 1601) {
                if (matchUri != 1610) {
                    if (matchUri != 1611) {
                        if (matchUri != 1620) {
                            if (matchUri != 1621) {
                                if (matchUri == 1630) {
                                    str = null;
                                } else if (matchUri == 1631) {
                                    str = uri.getLastPathSegment();
                                } else {
                                    if (matchUri == 1640) {
                                        List<ExploreEntityJson> recommendedNewReleases = getRecommendedNewReleases(context);
                                        if (recommendedNewReleases == null) {
                                            invalideNewReleaseCache(context);
                                            return null;
                                        }
                                        for (ExploreEntityJson exploreEntityJson : recommendedNewReleases) {
                                            matrixCursor.addRow(ProjectionUtils.project(exploreEntityJson.mAlbum, projection));
                                        }
                                    }
                                    return matrixCursor;
                                }
                                String queryParameter = uri.getQueryParameter("subgenreId");
                                MusicGenresResponseJson genres = getGenres(context, musicCloud, str);
                                if (genres == null) {
                                    return null;
                                }
                                List<MusicGenreJson> list = genres.mGenres;
                                if (MusicContentProvider.hasCount(projection)) {
                                    matrixCursor.addRow(new Object[]{Integer.valueOf(list.size())});
                                } else {
                                    for (MusicGenreJson musicGenreJson : list) {
                                        if (TextUtils.isEmpty(queryParameter) || queryParameter.equals(musicGenreJson.mId)) {
                                            matrixCursor.addRow(ProjectionUtils.project(musicGenreJson, projection));
                                        }
                                    }
                                }
                                return matrixCursor;
                            }
                        }
                    }
                }
            }
            int parseId = (int) ContentUris.parseId(uri);
            if (parseId < 0) {
                Log.w("MusicExploreCPHelper", "id out of range");
                return null;
            }
            MusicUrl.ExploreTabType tabType = getTabType(matchUri);
            String queryParameter2 = uri.getQueryParameter("genreid");
            TabJson tab = getTab(context, musicCloud, tabType, queryParameter2);
            if (tab == null || tab.mGroups == null || tab.mGroups.isEmpty()) {
                Log.w("MusicExploreCPHelper", "Incomplete data");
                invalidateCache(context, tabType, queryParameter2);
                return null;
            } else if (parseId > tab.mGroups.size() - 1) {
                Log.w("MusicExploreCPHelper", "id out of range");
                return null;
            } else {
                List<ExploreEntityJson> list2 = tab.mGroups.get(parseId).mEntities;
                if (list2 == null) {
                    StringBuilder sb = new StringBuilder(36);
                    sb.append("Group has empty entities:");
                    sb.append(parseId);
                    Log.w("MusicExploreCPHelper", sb.toString());
                    invalidateCache(context, tabType, queryParameter2);
                    return null;
                }
                if (MusicContentProvider.hasCount(projection)) {
                    matrixCursor.addRow(new Object[]{Integer.valueOf(list2.size())});
                } else {
                    for (ExploreEntityJson exploreEntityJson2 : list2) {
                        if (exploreEntityJson2.mAlbum != null) {
                            matrixCursor.addRow(ProjectionUtils.project(exploreEntityJson2.mAlbum, projection));
                        } else if (exploreEntityJson2.mTrack != null) {
                            matrixCursor.addRow(ProjectionUtils.project(exploreEntityJson2.mTrack, projection));
                        } else if (z && exploreEntityJson2.mPlaylist != null) {
                            matrixCursor.addRow(ProjectionUtils.project(exploreEntityJson2.mPlaylist, projection));
                        }
                    }
                }
                return matrixCursor;
            }
        }
        MusicUrl.ExploreTabType tabType2 = getTabType(matchUri);
        String queryParameter3 = uri.getQueryParameter("genreid");
        TabJson tab2 = getTab(context, musicCloud, tabType2, queryParameter3);
        if (tab2 == null || tab2.mGroups == null || tab2.mGroups.isEmpty()) {
            Log.w("MusicExploreCPHelper", "Incomplete data");
            invalidateCache(context, tabType2, queryParameter3);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ExploreEntityGroupJson exploreEntityGroupJson : tab2.mGroups) {
            arrayList.add(exploreEntityGroupJson);
        }
        if (MusicContentProvider.hasCount(projection)) {
            matrixCursor.addRow(new Object[]{Integer.valueOf(arrayList.size())});
        } else {
            for (int i = 0; i < arrayList.size(); i++) {
                ExploreEntityGroupJson exploreEntityGroupJson2 = (ExploreEntityGroupJson) arrayList.get(i);
                exploreEntityGroupJson2.mId = i;
                matrixCursor.addRow(ProjectionUtils.project(exploreEntityGroupJson2, projection));
            }
        }
        return matrixCursor;
    }

    private static MusicUrl.ExploreTabType getTabType(int matchUri) {
        if (matchUri == 1600 || matchUri == 1601) {
            return MusicUrl.ExploreTabType.RECOMMENDED;
        }
        if (matchUri == 1610 || matchUri == 1611) {
            return MusicUrl.ExploreTabType.TOP_CHARTS;
        }
        if (matchUri == 1620 || matchUri == 1621) {
            return MusicUrl.ExploreTabType.NEW_RELEASES;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append("Invalid Uri type: ");
        sb.append(matchUri);
        throw new IllegalArgumentException(sb.toString());
    }

    public static synchronized List<ExploreEntityJson> getRecommendedNewReleases(Context context) {
        synchronized (ExploreContentProviderHelper.class) {
            ContentCache contentCache = ContentCache.getInstance(context);
            RecommendedNewReleasesJson recommendedNewReleaseResponse = contentCache.getRecommendedNewReleaseResponse();
            if (recommendedNewReleaseResponse == null) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - sRecNewReleasesLastResponseTime >= 1800000 || sNewReleaseGetResponseError) {
                    try {
                        recommendedNewReleaseResponse = Factory.getMusicCloud(context).getNewReleases();
                        if (recommendedNewReleaseResponse == null) {
                            Log.w("MusicExploreCPHelper", "Error in getting recommended new releases");
                            sNewReleaseGetResponseError = true;
                            return null;
                        }
                        sNewReleaseGetResponseError = false;
                        if (recommendedNewReleaseResponse.mGroups != null && !recommendedNewReleaseResponse.mGroups.isEmpty()) {
                            contentCache.putRecommendedNewReleasesResponse(recommendedNewReleaseResponse);
                            sRecNewReleasesLastResponseTime = currentTimeMillis;
                        }
                        Log.w("MusicExploreCPHelper", "No recommended new releases");
                        return null;
                    } catch (IOException e) {
                        Log.w("MusicExploreCPHelper", e.getMessage(), e);
                        return null;
                    } catch (InterruptedException e2) {
                        Log.w("MusicExploreCPHelper", e2.getMessage(), e2);
                        return null;
                    }
                }
                return null;
            }
            ExploreEntityGroupJson exploreEntityGroupJson = recommendedNewReleaseResponse.mGroups.get(0);
            if (exploreEntityGroupJson != null && exploreEntityGroupJson.mEntities != null && !exploreEntityGroupJson.mEntities.isEmpty()) {
                return exploreEntityGroupJson.mEntities;
            }
            Log.w("MusicExploreCPHelper", "No recommended new releases");
            return null;
        }
    }

    public static MusicGenresResponseJson getGenres(Context context, MusicCloud client, String parentGenreId) {
        ContentCache contentCache = ContentCache.getInstance(context);
        MusicGenresResponseJson musicGenresResponse = contentCache.getMusicGenresResponse(parentGenreId);
        if (musicGenresResponse == null) {
            try {
                MusicGenresResponseJson exploreGenres = client.getExploreGenres(parentGenreId);
                if (exploreGenres != null) {
                    try {
                        if (false) { throw (IOException) null; }
                        if (false) { throw (InterruptedException) null; }
                        if (exploreGenres.mGenres != null && !exploreGenres.mGenres.isEmpty() && exploreGenres.mGenres.get(0).mId != null) {
                            contentCache.putMusicGenresResponse(parentGenreId, exploreGenres);
                            return exploreGenres;
                        }
                    } catch (IOException e) {
                        e = e;
                        musicGenresResponse = exploreGenres;
                        Log.w("MusicExploreCPHelper", e.getMessage(), e);
                        return musicGenresResponse;
                    } catch (InterruptedException e) {
                        musicGenresResponse = exploreGenres;
                        Log.w("MusicExploreCPHelper", e.getMessage(), e);
                        return musicGenresResponse;
                    }
                }
                Log.w("MusicExploreCPHelper", "Incomplete data");
                return null;
            } catch (IOException e) {
            } catch (InterruptedException e) {
            }
        }
        return musicGenresResponse;
    }

    private static TabJson getTab(Context context, MusicCloud client, MusicUrl.ExploreTabType tabType, String genreId) {
        int i = Gservices.getInt(context.getContentResolver(), "music_explore_num_entities", 100);
        TabJson exploreResponse = ContentCache.getInstance(context).getExploreResponse(tabType, genreId);
        if (exploreResponse == null) {
            try {
                exploreResponse = client.getTab(tabType, i, genreId);
                ContentCache.getInstance(context).putExploreResponse(tabType, genreId, exploreResponse);
                return exploreResponse;
            } catch (IOException e) {
                Log.w("MusicExploreCPHelper", e.getMessage(), e);
                return exploreResponse;
            } catch (InterruptedException e2) {
                Log.w("MusicExploreCPHelper", e2.getMessage(), e2);
                return exploreResponse;
            }
        }
        return exploreResponse;
    }

    private static void invalidateCache(Context context, MusicUrl.ExploreTabType tabType, String genreId) {
        ContentCache.getInstance(context).removeExploreResponse(tabType, genreId);
    }

    private static void invalideNewReleaseCache(Context context) {
        ContentCache.getInstance(context).removeNewReleaseResponse();
    }
}
