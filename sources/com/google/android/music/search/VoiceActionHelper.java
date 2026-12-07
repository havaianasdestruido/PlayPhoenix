package com.google.android.music.search;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.accounts.Account;
import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.NautilusArtistSongList;
import com.google.android.music.medialist.NautilusSingleSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SingleSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AudioContract;
import com.google.android.music.search.AutoValue_VoiceActionHelper_VoiceAction;
import com.google.android.music.search.AutoValue_VoiceActionHelper_VoiceQuery;
import com.google.android.music.search.CursorSearchResult;
import com.google.android.music.search.MediaMatchHelper;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.utils.ArtistShuffleUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class VoiceActionHelper {
    private final Context mContext;
    private final Activity mHostActivity;
    private boolean mIsCancelled = false;
    private final MusicCloud mMusicCloud;
    private final NetworkPolicyMonitor mNetworkPolicyMonitor;
    private final MusicPreferences mPrefs;
    private String mSearchActivityString;
    public static final String TAG = VoiceActionHelper.class.getSimpleName();
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SEARCH);

    /* loaded from: classes2.dex */
    public interface SearchCallback {
        void onSearchComplete(int code, SongList songList, MixDescriptor mix);
    }

    public VoiceActionHelper(Activity hostActivity, MusicPreferences prefs, MusicCloud musicCloud, NetworkPolicyMonitor networkPolicyMonitor) {
        Preconditions.checkNotNull(hostActivity, "hostActivity must not be null");
        this.mContext = hostActivity;
        this.mPrefs = prefs;
        this.mMusicCloud = musicCloud;
        this.mHostActivity = hostActivity;
        this.mNetworkPolicyMonitor = networkPolicyMonitor;
    }

    public VoiceActionHelper(Service hostService, MusicPreferences prefs, MusicCloud musicCloud, NetworkPolicyMonitor networkPolicyMonitor) {
        Preconditions.checkNotNull(hostService, "hostService must not be null");
        this.mContext = hostService;
        this.mPrefs = prefs;
        this.mMusicCloud = musicCloud;
        this.mNetworkPolicyMonitor = networkPolicyMonitor;
        this.mHostActivity = null;
    }

    public void cancelSearch() {
        this.mIsCancelled = true;
    }

    public void processVoiceQuery(VoiceQuery voiceQuery) {
        Bundle extras = voiceQuery.extras();
        if (extras == null) {
            extras = new Bundle();
        }
        Bundle bundle = extras;
        String str = TAG;
        String query = voiceQuery.query();
        String valueOf = String.valueOf(voiceQuery.mode());
        String bundleToString = DebugUtils.bundleToString(bundle);
        StringBuilder sb = new StringBuilder(String.valueOf(query).length() + 50 + String.valueOf(valueOf).length() + String.valueOf(bundleToString).length());
        sb.append("processVoiceQuery. Query = ");
        sb.append(query);
        sb.append("\nQueryMode = ");
        sb.append(valueOf);
        sb.append("\nExtras = ");
        sb.append(bundleToString);
        Log.d(str, sb.toString());
        AutoPlaylistSongList autoPlaylist = getAutoPlaylist(bundle.getString("AUTO_PLAYLIST"));
        if (TextUtils.isEmpty(voiceQuery.query())) {
            Log.w(TAG, "Provided query is empty!");
            voiceQuery.searchCallback().onSearchComplete(-1, null, null);
            return;
        }
        boolean z = true;
        if (autoPlaylist != null) {
            if (voiceQuery.navigation() != null) {
                voiceQuery.navigation().navigateAutoPlaylist(autoPlaylist, voiceQuery.mode().intValue());
            }
            voiceQuery.searchCallback().onSearchComplete(1, autoPlaylist, null);
            return;
        }
        z = (this.mNetworkPolicyMonitor.isStreamingAvailable() && this.mPrefs.isNautilusEnabled()) ? false : false;
        String string = bundle.getString("android.intent.extra.focus", "");
        if (this.mPrefs.isWoodstockEnabled() && !this.mPrefs.isNautilusEnabled() && "vnd.android.cursor.item/audio".equals(string)) {
            Log.i(TAG, "Replacing track focus with radio for free user.");
            bundle.putString("android.intent.extra.focus", "vnd.android.cursor.item/radio");
        }
        internalSearch(voiceQuery.query(), bundle, voiceQuery.searchCallback(), VoiceActionHelperUtil.getQueryItems(bundle, z), 0, voiceQuery.mode().intValue(), voiceQuery.navigation());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class RawQuerySearchItem {
        private String mMatchingString;
        final TagNormalizer mNormalizer = TagNormalizer.getDefaultInstance();
        private String mQuery;
        private String mType;

        public RawQuerySearchItem(String query, String type, String matchingString) {
            this.mQuery = query;
            this.mType = type;
            this.mMatchingString = matchingString == null ? null : matchingString.toLowerCase();
        }

        public Uri getSearchUri() {
            return MusicContent.Search.getClusteredSearchUri(this.mQuery, 45000);
        }

        public boolean matches(String candidate) {
            String str = this.mMatchingString;
            if (str == null) {
                return true;
            }
            return candidate == null ? str == null : normalizedMatches(candidate) || matchesWithPunctuationBoundaries(candidate);
        }

        public String getType() {
            return this.mType;
        }

        public String toString() {
            String str = this.mQuery;
            String str2 = this.mType;
            String str3 = this.mMatchingString;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(str2).length() + String.valueOf(str3).length());
            sb.append("{ ");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            sb.append(" }");
            return sb.toString();
        }

        private boolean normalizedMatches(String candidate) {
            if (TextUtils.isEmpty(this.mMatchingString) || TextUtils.isEmpty(candidate)) {
                return false;
            }
            String normalize = this.mNormalizer.normalize(this.mMatchingString);
            return !TextUtils.isEmpty(normalize) && normalize.equals(this.mNormalizer.normalize(candidate));
        }

        private boolean matchesWithPunctuationBoundaries(String candidate) {
            String str = this.mMatchingString;
            if (str == null) {
                return str == candidate;
            }
            String lowerCase = candidate.toLowerCase();
            if (lowerCase.contains(this.mMatchingString)) {
                int indexOf = lowerCase.indexOf(this.mMatchingString);
                String trim = lowerCase.substring(0, indexOf).trim();
                String trim2 = lowerCase.substring(indexOf + this.mMatchingString.length()).trim();
                return (trim.isEmpty() || Pattern.matches("\\p{Punct}", trim.substring(trim.length() - 1))) && (trim2.isEmpty() || Pattern.matches("\\p{Punct}", trim2.substring(0, 1)));
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalSearch(String query, Bundle extras, SearchCallback callback, List<RawQuerySearchItem> queryItems, int currentIndex, int queryMode, VoiceQueryNavigation navigation) {
        if (currentIndex >= queryItems.size()) {
            if (queryMode != 0) {
                Log.i(TAG, "Launching Search results since no results found");
                if (navigation != null) {
                    navigation.launchSearch(query);
                }
            }
            callback.onSearchComplete(0, null, null);
            return;
        }
        Uri appendVoiceActionParameters = MusicContent.appendVoiceActionParameters(queryItems.get(currentIndex).getSearchUri(), extras.getString("android.intent.extra.focus"));
        if (LOGV) {
            String str = TAG;
            String bundleToString = DebugUtils.bundleToString(extras);
            String valueOf = String.valueOf(queryItems);
            String valueOf2 = String.valueOf(appendVoiceActionParameters);
            StringBuilder sb = new StringBuilder(String.valueOf(bundleToString).length() + 69 + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length());
            sb.append("Internal Search with : ");
            sb.append(bundleToString);
            sb.append("\nQueryItems = ");
            sb.append(valueOf);
            sb.append("\nQueryMode = ");
            sb.append(queryMode);
            sb.append("; Uri = ");
            sb.append(valueOf2);
            Log.d(str, sb.toString());
        }
        MusicUtils.query(this.mContext, appendVoiceActionParameters, MusicContent.Search.PROJECTION_CLUSTERED_SEARCH, null, null, null, false, true, new QueryCallback(query, extras, callback, queryItems, currentIndex, queryMode, navigation));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class QueryCallback implements MusicUtils.QueryCallback {
        final SearchCallback mCallback;
        final int mCurrentIndex;
        final Bundle mExtras;
        private final MediaMatchHelper mMatchHelper;
        private final VoiceQueryNavigation mNavigation;
        final String mQuery;
        final List<RawQuerySearchItem> mQueryItems;
        final int mQueryMode;
        private final TagNormalizer mTagNormalizer = TagNormalizer.getDefaultInstance();

        QueryCallback(String query, Bundle extras, SearchCallback callback, List<RawQuerySearchItem> queryItems, int currentIndex, int queryMode, VoiceQueryNavigation navigation) {
            this.mQuery = query;
            this.mExtras = extras;
            this.mCallback = callback;
            this.mQueryItems = queryItems;
            this.mCurrentIndex = currentIndex;
            this.mQueryMode = queryMode;
            this.mMatchHelper = new MediaMatchHelper(new MediaMatchHelper.SearchHints(this.mExtras));
            this.mNavigation = navigation;
        }

        @Override // com.google.android.music.utils.MusicUtils.QueryCallback
        public void onQueryComplete(final ColumnIndexableCursor cursor) {
            if (cursor == null) {
                return;
            }
            if (VoiceActionHelper.this.mIsCancelled) {
                IOUtils.safeClose(cursor);
            } else {
                MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.search.VoiceActionHelper.QueryCallback.1
                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void backgroundTask() {
                        String str;
                        boolean z;
                        String string;
                        try {
                            RawQuerySearchItem rawQuerySearchItem = QueryCallback.this.mQueryItems.get(QueryCallback.this.mCurrentIndex);
                            boolean hasGenreFocus = VoiceActionHelper.hasGenreFocus(QueryCallback.this.mExtras);
                            if (VoiceActionHelper.LOGV) {
                                String str2 = VoiceActionHelper.TAG;
                                int count = cursor.getCount();
                                StringBuilder sb = new StringBuilder(40);
                                sb.append("Search returned : [");
                                sb.append(count);
                                sb.append("] results.");
                                Log.d(str2, sb.toString());
                            }
                            while (cursor.moveToNext()) {
                                CursorSearchResult.Builder newBuilder = CursorSearchResult.newBuilder();
                                int i = cursor.getInt("searchType");
                                newBuilder.resultType(Integer.valueOf(i));
                                String string2 = cursor.getString("searchName", "");
                                if (i != 12) {
                                    str = string2;
                                } else {
                                    int columnIndexOrThrow = cursor.getColumnIndexOrThrow("series_title");
                                    if (!cursor.isNull(columnIndexOrThrow)) {
                                        string = cursor.getString(columnIndexOrThrow);
                                    } else {
                                        string = null;
                                    }
                                    str = string;
                                }
                                newBuilder.searchName(str);
                                newBuilder.normalizedTitle(QueryCallback.this.mTagNormalizer.normalize(str));
                                if (!rawQuerySearchItem.matches(str)) {
                                    if (!TextUtils.isEmpty(str) && hasGenreFocus && 10 == i) {
                                        z = !str.toLowerCase().startsWith(rawQuerySearchItem.mQuery.toLowerCase());
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        if (VoiceActionHelper.LOGV) {
                                            String str3 = VoiceActionHelper.TAG;
                                            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 69);
                                            sb2.append("Failed to match with result : searchName : ");
                                            sb2.append(str);
                                            sb2.append(", resultType = ");
                                            sb2.append(i);
                                            Log.d(str3, sb2.toString());
                                        }
                                    }
                                }
                                if (VoiceActionHelper.LOGV) {
                                    String str4 = VoiceActionHelper.TAG;
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 57);
                                    sb3.append("Processing the result : searchName : ");
                                    sb3.append(str);
                                    sb3.append(", type : ");
                                    sb3.append(i);
                                    Log.d(str4, sb3.toString());
                                }
                                String string3 = cursor.getString("name", "");
                                newBuilder.genreName(string3);
                                int i2 = cursor.getInt("ListType");
                                CanonicalIdConverter canonicalIdConverter = new CanonicalIdConverter(VoiceActionHelper.this.mContext, QueryCallback.this.mTagNormalizer);
                                boolean z2 = false;
                                switch (i) {
                                    case 1:
                                    case 2:
                                        long j = cursor.getLong("_id");
                                        newBuilder.artistId(Long.valueOf(j));
                                        ArtistSongList artistSongList = new ArtistSongList(j, str, 0, false);
                                        newBuilder.songList(artistSongList);
                                        newBuilder.canonicalId(canonicalIdConverter.getCanonicalIdFromSongList(artistSongList));
                                        break;
                                    case 3:
                                        long j2 = cursor.getLong("_id");
                                        newBuilder.albumId(Long.valueOf(j2));
                                        AlbumSongList albumSongList = new AlbumSongList(j2, false);
                                        newBuilder.songList(albumSongList);
                                        newBuilder.canonicalId(canonicalIdConverter.getCanonicalIdFromSongList(albumSongList));
                                        break;
                                    case 4:
                                        long j3 = cursor.getLong("_id");
                                        String string4 = cursor.getString("artworkUrl", (String) null);
                                        newBuilder.artUrl(string4);
                                        if (j3 <= 0) {
                                            newBuilder.songList(new SharedWithMeSongList(j3, cursor.getString("ShareToken"), cursor.getString(PublicContentProviderConstants.Account.NAME_COLUMN), cursor.getString("Description"), cursor.getString("OwnerName"), null, cursor.getString("OwnerProfilePhotoUrl")));
                                            break;
                                        } else {
                                            newBuilder.songList(new PlaylistSongList(j3, str, i2, null, null, null, null, string4, false));
                                            break;
                                        }
                                    case 5:
                                        long j4 = cursor.getLong("_id");
                                        newBuilder.trackMetajamId(cursor.getString("Nid"));
                                        newBuilder.trackSongId(Long.valueOf(cursor.getLong("SongId")));
                                        newBuilder.albumId(Long.valueOf(cursor.getLong("AlbumId")));
                                        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("hasRemote");
                                        if (VoiceActionHelper.this.mPrefs.canPlayRadioForSongSearchResult(VoiceActionHelper.this.mContext) && !cursor.isNull(columnIndexOrThrow2) && cursor.getInt(columnIndexOrThrow2) > 0) {
                                            z2 = true;
                                        }
                                        SingleSongList singleSongList = new SingleSongList(ContainerDescriptor.newSearchResultsDescriptor(j4, VoiceActionHelper.this.mSearchActivityString), j4, str);
                                        if (z2) {
                                            newBuilder.mixDescriptor(MusicUtils.getSongListRadioMixDescriptor(VoiceActionHelper.this.mContext, singleSongList));
                                            break;
                                        } else {
                                            newBuilder.songList(singleSongList);
                                            break;
                                        }
                                        // break;
                                    // case 6:
                                        // String string5 = cursor.getString("ArtistMetajamId");
                                        // newBuilder.artistMetajamId(string5);
                                        // if (QueryCallback.this.mQueryMode != 1 && QueryCallback.this.mQueryMode != 2) {
                                            // newBuilder.songList(ArtistShuffleUtils.getTracksSongListForArtist(VoiceActionHelper.this.mContext, VoiceActionHelper.this.mPrefs, VoiceActionHelper.this.mMusicCloud, string5, str));
                                        // }
                                        // newBuilder.canonicalId(canonicalIdConverter.getCanonicalIdFromSongList(new NautilusArtistSongList(string5, str)));
                                        // break;
                                    // case 7:
                                        // String string6 = cursor.getString("StoreAlbumId");
                                        // newBuilder.albumMetajamId(string6);
                                        // NautilusAlbumSongList nautilusAlbumSongList = new NautilusAlbumSongList(string6);
                                        // newBuilder.songList(nautilusAlbumSongList);
                                        // newBuilder.canonicalId(canonicalIdConverter.getCanonicalIdFromSongList(nautilusAlbumSongList));
                                        // break;
                                    // case 8:
                                        // String string7 = cursor.getString("Nid");
                                        // newBuilder.trackMetajamId(string7);
                                        // newBuilder.albumMetajamId(cursor.getString("StoreAlbumId"));
                                        // newBuilder.mixDescriptor(MusicUtils.getSongListRadioMixDescriptor(VoiceActionHelper.this.mContext, new NautilusSingleSongList(ContainerDescriptor.newSearchResultsDescriptor(string7, VoiceActionHelper.this.mSearchActivityString), string7, str)));
                                        // if (QueryCallback.this.mQueryMode != 0 && VoiceActionHelper.this.mHostActivity != null) {
                                            // newBuilder.handlingActivityClosing(true);
                                            // break;
                                        // }
                                        // break;
                                    // case 9:
                                        // String string8 = cursor.getString("genreServerId");
                                        // newBuilder.genreId(string8);
                                        // newBuilder.genreArtUrl(cursor.getString("genreArtUris", ""));
                                        // newBuilder.mixDescriptor(MixDescriptor.forRemoteSeed(string8, MixDescriptor.Type.GENRE_SEED, string3, null, false, null));
                                        // break;
                                    // case 10:
                                        // String string9 = cursor.getString("radio_name", (String) null);
                                        // newBuilder.normalizedRadioName(QueryCallback.this.mTagNormalizer.normalize(string9));
                                        // String string10 = cursor.getString("artworkUrl", (String) null);
                                        // newBuilder.artUrl(string10);
                                        // String string11 = cursor.getString("radio_seed_source_id", (String) null);
                                        // newBuilder.radioSeedId(string11);
                                        // int i3 = cursor.getInt("radio_seed_source_type", 0);
                                        // newBuilder.radioSeedType(Integer.valueOf(i3));
                                        // newBuilder.genreArtUrl(cursor.getString("genreArtUris", ""));
                                        // newBuilder.radioContentCategory(cursor.getString("radio_content_category", ""));
                                        // if (!TextUtils.isEmpty(string9) && !TextUtils.isEmpty(string11) && QueryCallback.this.mQueryMode == 0) {
                                            // newBuilder.mixDescriptor(MixDescriptor.forRemoteSeed(string11, MusicContent.RadioStations.getMixDescriptorSeedType(i3), string9, string10, true, null));
                                            // break;
                                        // }
                                        // break;
                                    // case 11:
                                    // default:
                                        // String str5 = VoiceActionHelper.TAG;
                                        // StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 74);
                                        // sb4.append("Cannot process the result. Unknown resultType = ");
                                        // sb4.append(i);
                                        // sb4.append(", searchName = ");
                                        // sb4.append(str);
                                        // Log.w(str5, sb4.toString());
                                        // break;
                                    // case 12:
                                        // int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("series_id");
                                        // String string12 = cursor.isNull(columnIndexOrThrow3) ? null : cursor.getString(columnIndexOrThrow3);
                                        // newBuilder.podcastSeriesId(string12);
                                        // if (QueryCallback.this.mQueryMode == 0) {
                                            // newBuilder.songList(new PodcastSeriesEpisodeList(string12));
                                            // break;
                                        // }
                                        // break;
                                }
                                QueryCallback.this.mMatchHelper.add(new MediaMatchHelper.SearchResult(cursor.getString("Artist", ""), cursor.getString("Album", ""), string3, i2, newBuilder.build()));
                                if (QueryCallback.this.mMatchHelper.checkIsBestMatch()) {
                                    if (VoiceActionHelper.LOGV) {
                                        String str6 = VoiceActionHelper.TAG;
                                        int i4 = QueryCallback.this.mCurrentIndex;
                                        StringBuilder sb5 = new StringBuilder(93);
                                        sb5.append("There is the best match! Current query index = ");
                                        sb5.append(i4);
                                        sb5.append(". It took = ");
                                        sb5.append(cursor.getPosition() + 1);
                                        sb5.append(" iterations.");
                                        Log.d(str6, sb5.toString());
                                    }
                                    return;
                                }
                            }
                            if (VoiceActionHelper.LOGV) {
                                String str7 = VoiceActionHelper.TAG;
                                int i5 = QueryCallback.this.mCurrentIndex;
                                StringBuilder sb6 = new StringBuilder(79);
                                sb6.append("All results were processed to find the match. Current query index = ");
                                sb6.append(i5);
                                Log.d(str7, sb6.toString());
                            }
                        } finally {
                            IOUtils.safeClose(cursor);
                        }
                    }

                    @Override // com.google.android.music.utils.async.AsyncRunner
                    public void taskCompleted() {
                        boolean booleanValue;
                        MediaMatchHelper.SearchResult match = QueryCallback.this.mMatchHelper.match();
                        if (VoiceActionHelper.LOGV) {
                            String str = VoiceActionHelper.TAG;
                            String valueOf = String.valueOf(match);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
                            sb.append("Found search query result = ");
                            sb.append(valueOf);
                            Log.d(str, sb.toString());
                        }
                        if (match == null) {
                            VoiceActionHelper.this.internalSearch(QueryCallback.this.mQuery, QueryCallback.this.mExtras, QueryCallback.this.mCallback, QueryCallback.this.mQueryItems, QueryCallback.this.mCurrentIndex + 1, QueryCallback.this.mQueryMode, QueryCallback.this.mNavigation);
                            return;
                        }
                        if (match.mCursorSearchResult.handlingActivityClosing() == null) {
                            booleanValue = false;
                        } else {
                            booleanValue = match.mCursorSearchResult.handlingActivityClosing().booleanValue();
                        }
                        if (QueryCallback.this.mNavigation != null) {
                            QueryCallback.this.mNavigation.navigateSearchResult(match.mCursorSearchResult, QueryCallback.this.mQueryMode);
                        }
                        QueryCallback.this.mCallback.onSearchComplete(booleanValue ? 2 : 1, match.mCursorSearchResult.songList(), match.mCursorSearchResult.mixDescriptor());
                    }
                });
            }
        }
    }

    private AutoPlaylistSongList getAutoPlaylist(String playlistIdString) {
        long j;
        if (TextUtils.isEmpty(playlistIdString)) {
            return null;
        }
        if (playlistIdString.equals("THUMBS_UP")) {
            j = -4;
        } else if (playlistIdString.equals("RECENTLY_ADDED")) {
            j = -1;
        } else if (playlistIdString.equals("FREE_AND_PURCHASED")) {
            j = -3;
        } else if (playlistIdString.equals("ALL_SONGS")) {
            j = -2;
        } else {
            Log.w(TAG, "Unable to find autoplaylist by id.");
            return null;
        }
        return AutoPlaylistSongList.getAutoPlaylist(j, false, this.mPrefs);
    }

    public void handleVoiceActionFromActivity(final VoiceAction voiceAction) {
        Account syncAccount;
        Preconditions.checkNotNull(this.mHostActivity, "mHostActivity must not be null");
        Preconditions.checkNotNull(voiceAction.intent(), "Intent must not be null");
        Intent intent = voiceAction.intent();
        String str = TAG;
        String valueOf = String.valueOf(DebugUtils.bundleToString(intent.getExtras()));
        Log.d(str, valueOf.length() != 0 ? "handleVoiceActionFromActivity. Extras = ".concat(valueOf) : new String("handleVoiceActionFromActivity. Extras = "));
        String deeplinkMetajam = getDeeplinkMetajam(intent);
        String stringExtra = intent.getStringExtra("query");
        Factory.getMusicEventLogger(this.mContext).logVoiceActionQuery(stringExtra, deeplinkMetajam, intent.getStringExtra("android.intent.extra.focus"));
        String stringExtra2 = intent.getStringExtra("gsa_account_for_deeplink");
        if (!TextUtils.isEmpty(stringExtra2) && (syncAccount = this.mPrefs.getSyncAccount()) != null && !stringExtra2.equals(syncAccount.name)) {
            Factory.getMusicEventLogger(this.mContext).logAndroidDebugEvent(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.AndroidDebugEventType.GSA_GPM_ACCOUNT_SKEW);
        }
        if (!TextUtils.isEmpty(stringExtra) && this.mPrefs.isDownloadedOnlyMode() && this.mNetworkPolicyMonitor.isStreamingAvailableIgnoringDownloadedOnlyMode()) {
            this.mPrefs.setDownloadOnlyMode(false);
            Context context = this.mContext;
            Toast.makeText(context, context.getResources().getString(R.string.turn_off_download_toast), 0).show();
        }
        if (this.mNetworkPolicyMonitor.isStreamingAvailable() && !TextUtils.isEmpty(deeplinkMetajam)) {
            processMetajamDeeplink(intent, voiceAction.navigation(), voiceAction.closeActivity().booleanValue());
        } else {
            processVoiceQuery(intent, voiceAction.navigation(), voiceAction.closeActivity().booleanValue());
        }
    }

    private void processMetajamDeeplink(Intent intent, VoiceQueryNavigation navigation, boolean closeHostActivity) {
        Preconditions.checkNotNull(this.mHostActivity, "mHostActivity must not be null");
        if (navigation != null) {
            navigation.navigateMetajamId(getDeeplinkMetajam(intent), new VoiceActionOpenMetajamItemCallback(intent, closeHostActivity, navigation));
        }
    }

    void processVoiceQuery(final Intent intent, VoiceQueryNavigation navigation, final boolean closeHostActivity) {
        Preconditions.checkNotNull(this.mHostActivity, "mHostActivity must not be null");
        if (closeHostActivity) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                Log.e(TAG, "No action provided.");
                closeActivity();
                return;
            } else if (!"android.media.action.MEDIA_PLAY_FROM_SEARCH".equals(action)) {
                String str = TAG;
                String valueOf = String.valueOf(action);
                Log.e(str, valueOf.length() != 0 ? "Unsupported action: ".concat(valueOf) : new String("Unsupported action: "));
                closeActivity();
                return;
            }
        }
        String stringExtra = intent.getStringExtra("query");
        if (TextUtils.isEmpty(stringExtra)) {
            playIFLRadio(closeHostActivity);
        } else {
            processVoiceQuery(VoiceQuery.newBuilder().query(stringExtra).extras(intent.getExtras()).searchCallback(buildSearchCallback(closeHostActivity)).mode(1).navigation(navigation).build());
        }
    }

    SearchCallback buildSearchCallback(final boolean closeHostActivity) {
        return new SearchCallback() { // from class: com.google.android.music.search.VoiceActionHelper.1
            @Override // com.google.android.music.search.VoiceActionHelper.SearchCallback
            public void onSearchComplete(int code, SongList songList, MixDescriptor mix) {
                if (closeHostActivity && code != 2) {
                    VoiceActionHelper.this.closeActivity();
                }
            }
        };
    }

    private void playIFLRadio(final boolean closeHostActivity) {
        Preconditions.checkNotNull(this.mHostActivity, "mHostActivity must not be null");
        Log.i(TAG, "No query provided. Playing IFL radio or shuffling music.");
        playIFL();
        AppNavigationHelper.tryStartHome(this.mContext);
        if (closeHostActivity) {
            closeActivity();
        }
    }

    public void playIFL() {
        final boolean z = !this.mPrefs.isNautilusOrWoodstockUser();
        final Context applicationContext = this.mContext.getApplicationContext();
        MusicUtils.runAsyncWithCallback(new AsyncRunner(this) { // from class: com.google.android.music.search.VoiceActionHelper.2
            boolean hasServerAudio = false;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                if (z) {
                    this.hasServerAudio = AudioContract.hasServerAudio(applicationContext);
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (MusicUtils.canStartImFeelingLucky(applicationContext) && (this.hasServerAudio || !z)) {
                    PlaybackClient.getInstance(applicationContext).loadRadio(MixDescriptor.forImFeelingLuckyRadio(applicationContext), true);
                } else {
                    PlaybackClient.getInstance(applicationContext).shuffleAllSongsOnDevice();
                }
            }
        });
    }

    private String getDeeplinkMetajam(Intent intent) {
        String[] stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.inventory_identifier");
        if (stringArrayExtra == null || stringArrayExtra.length == 0) {
            return null;
        }
        return stringArrayExtra[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class VoiceActionOpenMetajamItemCallback implements OpenMetajamItemCallback {
        private final boolean mCloseHostActivity;
        private final Intent mIntent;
        private final VoiceQueryNavigation mNavigation;

        private VoiceActionOpenMetajamItemCallback(Intent intent, boolean closeHostActivity, VoiceQueryNavigation navigation) {
            this.mIntent = intent;
            this.mCloseHostActivity = closeHostActivity;
            this.mNavigation = navigation;
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onSuccess() {
            if (this.mCloseHostActivity) {
                VoiceActionHelper.this.closeActivity();
            }
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onTrackError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onAlbumError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onArtistError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onStationError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onSeriesError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onEpisodeError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onSituationError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onConnectionError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }

        @Override // com.google.android.music.navigation.OpenMetajamItemCallback
        public void onLookupError() {
            VoiceActionHelper.this.processVoiceQuery(this.mIntent, this.mNavigation, this.mCloseHostActivity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasGenreFocus(final Bundle extras) {
        String string = extras.getString("android.intent.extra.focus");
        return "vnd.android.cursor.dir/genre".equals(string) || "vnd.android.cursor.item/genre".equals(string);
    }

    /* loaded from: classes2.dex */
    public static abstract class VoiceAction {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract VoiceAction build();

            public abstract Builder closeActivity(Boolean closeActivity);

            public abstract Builder intent(Intent intent);

            public abstract Builder navigation(VoiceQueryNavigation navigation);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Boolean closeActivity();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Intent intent();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract VoiceQueryNavigation navigation();

        public static Builder newBuilder() {
            return new AutoValue_VoiceActionHelper_VoiceAction.Builder();
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class VoiceQuery {

        /* loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract VoiceQuery build();

            public abstract Builder extras(Bundle extras);

            public abstract Builder mode(Integer queryMode);

            public abstract Builder navigation(VoiceQueryNavigation navigation);

            public abstract Builder query(String query);

            public abstract Builder searchCallback(SearchCallback searchCallback);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Bundle extras();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Integer mode();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract VoiceQueryNavigation navigation();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String query();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract SearchCallback searchCallback();

        public static Builder newBuilder() {
            return new AutoValue_VoiceActionHelper_VoiceQuery.Builder();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeActivity() {
        Activity activity = this.mHostActivity;
        if (activity != null) {
            activity.finish();
        }
    }
}
