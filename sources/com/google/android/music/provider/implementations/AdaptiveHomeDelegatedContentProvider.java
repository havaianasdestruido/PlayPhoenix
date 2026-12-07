package com.google.android.music.provider.implementations;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Pair;
import com.google.android.music.cloudclient.AdaptiveHomeCloudRepository;
import com.google.android.music.cloudclient.VersionedResponse;
import com.google.android.music.content.models.ContentProviderQuery;
import com.google.android.music.content.providers.BaseDelegatedContentProvider;
import com.google.android.music.innerjam.InnerjamDocumentBuilder;
import com.google.android.music.innerjam.parser.InnerjamProtoParser;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AdaptiveHomeContract;
import com.google.android.music.store.ActivityEventsUtils;
import com.google.android.music.store.InnerjamOfflineScreenBuilder;
import com.google.android.music.utils.Clock;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class AdaptiveHomeDelegatedContentProvider extends BaseDelegatedContentProvider {
    private static final ImmutableSet<String> SUPPORTED_PROJECTION = ImmutableSet.copyOf(InnerjamDocumentBuilder.PROJECTION);
    private ActivityEventsUtils mActivityEventsUtils;
    private AdaptiveHomeCloudRepository mAdaptiveHomeCloudRepository;
    private Clock mClock;
    private Context mContext;
    private InnerjamOfflineScreenBuilder mInnerjamOfflineScreenBuilder;
    private MusicPreferences mMusicPreferences;
    private UriMatcher mUriMatcher;

    public AdaptiveHomeDelegatedContentProvider(ActivityEventsUtils activityEventsUtils, AdaptiveHomeCloudRepository adaptiveHomeCloudRepository, Clock clock, InnerjamOfflineScreenBuilder innerjamOfflineScreenBuilder, Context context, MusicPreferences musicPreferences) {
        this.mActivityEventsUtils = activityEventsUtils;
        this.mAdaptiveHomeCloudRepository = adaptiveHomeCloudRepository;
        this.mClock = clock;
        this.mInnerjamOfflineScreenBuilder = innerjamOfflineScreenBuilder;
        this.mContext = context;
        this.mMusicPreferences = musicPreferences;
        UriMatcher uriMatcher = new UriMatcher(0);
        this.mUriMatcher = uriMatcher;
        uriMatcher.addURI("com.google.android.music.MusicContent", "adaptive_home/latest", 1);
        this.mUriMatcher.addURI("com.google.android.music.MusicContent", "adaptive_home/version", 2);
        this.mUriMatcher.addURI("com.google.android.music.MusicContent", "adaptive_home/offline", 3);
        this.mUriMatcher.addURI("com.google.android.music.MusicContent", "adaptive_home/invalidate", 4);
        this.mUriMatcher.addURI("com.google.android.music.MusicContent", "adaptive_home/module/version", 5);
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
        ContentProviderQuery build = ContentProviderQuery.newBuilder().setUri(uri).setProjection(projection).setSelection(selection).setSelectionArguments(selectionArgs).setSortOrder(sortOrder).build();
        build.assertProjectionIn(SUPPORTED_PROJECTION).assertNoSelection().assertNoSort();
        int match = this.mUriMatcher.match(build.getUri());
        if (match != 1) {
            if (match != 2) {
                if (match != 3) {
                    if (match == 5) {
                        return getModuleByVersion(build);
                    }
                    String valueOf = String.valueOf(uri);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
                    sb.append("Unsupported uri: ");
                    sb.append(valueOf);
                    throw new IllegalArgumentException(sb.toString());
                }
                return getOfflineHome(build);
            }
            return getHomeByVersion(build);
        }
        return getHome(build);
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        if (this.mUriMatcher.match(uri) == 4) {
            invalidateHome(uri);
            return 0;
        }
        String valueOf = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
        sb.append("Unsupported uri: ");
        sb.append(valueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    private Cursor getHome(ContentProviderQuery query) {
        ClientContextV1Proto.ClientType fromUriQueryParameters = AdaptiveHomeContract.PARAM_CLIENT_TYPE.getFromUriQueryParameters(query.getUri());
        Boolean fromUriQueryParameters2 = AdaptiveHomeContract.PARAM_ALLOW_EXPIRED.getFromUriQueryParameters(query.getUri());
        try {
            return getHomePageFromResponse(query, this.mAdaptiveHomeCloudRepository.getHome(fromUriQueryParameters, fromUriQueryParameters2.booleanValue(), PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType.forNumber(AdaptiveHomeContract.PARAM_TRIGGER_TYPE.getFromUriQueryParameters(query.getUri()).intValue())));
        } catch (IOException e) {
            String valueOf = String.valueOf(fromUriQueryParameters);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
            sb.append("Unable to fetch adaptive home for ");
            sb.append(valueOf);
            Log.e("AdaptiveHomeDCP", sb.toString(), e);
            return null;
        }
    }

    private Cursor getHomeByVersion(ContentProviderQuery query) {
        VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> homeByVersion = this.mAdaptiveHomeCloudRepository.getHomeByVersion(AdaptiveHomeContract.PARAM_CLIENT_TYPE.getFromUriQueryParameters(query.getUri()), AdaptiveHomeContract.PARAM_VERSION.getFromUriQueryParameters(query.getUri()));
        if (homeByVersion == null) {
            return null;
        }
        return getHomePageFromResponse(query, homeByVersion);
    }

    private Cursor getModuleByVersion(ContentProviderQuery query) {
        String fromUriQueryParameters = AdaptiveHomeContract.PARAM_MODULE_TOKEN.getFromUriQueryParameters(query.getUri());
        VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> homeByVersion = this.mAdaptiveHomeCloudRepository.getHomeByVersion(AdaptiveHomeContract.PARAM_CLIENT_TYPE.getFromUriQueryParameters(query.getUri()), AdaptiveHomeContract.PARAM_VERSION.getFromUriQueryParameters(query.getUri()));
        if (homeByVersion == null) {
            return null;
        }
        return getModuleFromResponse(query, homeByVersion, fromUriQueryParameters);
    }

    private Cursor getOfflineHome(ContentProviderQuery query) {
        return this.mInnerjamOfflineScreenBuilder.get((String[]) query.getProjection().toArray(new String[0]));
    }

    private Cursor getHomePageFromResponse(ContentProviderQuery query, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> response) {
        String[] strArr;
        if (query.getProjection() == null) {
            strArr = InnerjamDocumentBuilder.PROJECTION;
        } else {
            strArr = (String[]) query.getProjection().toArray(new String[0]);
        }
        Cursor parseHomeContentFromHomeResponse = new InnerjamProtoParser(this.mActivityEventsUtils, this.mContext, this.mClock).parseHomeContentFromHomeResponse(response.response(), strArr, response.version(), response.fetchTime(), response.isExpired(), this.mMusicPreferences.getSyncAccount());
        if (parseHomeContentFromHomeResponse != null) {
            parseHomeContentFromHomeResponse.setNotificationUri(this.mContext.getContentResolver(), query.getUri());
        }
        return parseHomeContentFromHomeResponse;
    }

    private Cursor getModuleFromResponse(ContentProviderQuery query, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> response, String moduleToken) {
        String[] strArr;
        if (query.getProjection() == null) {
            strArr = InnerjamDocumentBuilder.PROJECTION;
        } else {
            strArr = (String[]) query.getProjection().toArray(new String[0]);
        }
        Cursor parseModuleContentFromHomeResponse = new InnerjamProtoParser(this.mActivityEventsUtils, this.mContext, this.mClock).parseModuleContentFromHomeResponse(response.response(), moduleToken, strArr, response.version(), response.fetchTime(), response.isExpired(), this.mMusicPreferences.getSyncAccount());
        if (parseModuleContentFromHomeResponse != null) {
            parseModuleContentFromHomeResponse.setNotificationUri(this.mContext.getContentResolver(), query.getUri());
        }
        return parseModuleContentFromHomeResponse;
    }

    private void invalidateHome(Uri uri) {
        this.mAdaptiveHomeCloudRepository.invalidateHome(AdaptiveHomeContract.PARAM_CLIENT_TYPE.getFromUriQueryParameters(uri));
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public List<Pair<String, String>> getSupportedUris() {
        return ImmutableList.of(Pair.create("com.google.android.music.MusicContent", "adaptive_home/latest"), Pair.create("com.google.android.music.MusicContent", "adaptive_home/version"), Pair.create("com.google.android.music.MusicContent", "adaptive_home/offline"), Pair.create("com.google.android.music.MusicContent", "adaptive_home/invalidate"), Pair.create("com.google.android.music.MusicContent", "adaptive_home/module/version"));
    }
}
