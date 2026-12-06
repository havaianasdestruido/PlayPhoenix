package com.google.android.music.ui.search;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.AutoPlaylistSongList;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.search.CursorSearchResult;
import com.google.android.music.search.VoiceQueryNavigation;
import com.google.android.music.ui.TrackContainerActivity;
import com.google.android.music.ui.mylibrary.PodcastEpisodeContainerActivity;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.playback.PlaybackUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.OpenMetajamItemInfo;
import com.google.common.base.Optional;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class PhoneVoiceQueryNavigation implements VoiceQueryNavigation {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SEARCH);
    private final WeakReference<Activity> mWeakActivity;

    public PhoneVoiceQueryNavigation(final Activity activity) {
        this.mWeakActivity = new WeakReference<>(activity);
    }

    @Override // com.google.android.music.search.VoiceQueryNavigation
    public void navigateSearchResult(CursorSearchResult result, int queryMode) {
        Integer resultType = result.resultType();
        if (resultType == null) {
            Log.wtf("PhoneVoiceQueryNavigation", "Cannot navigateSearchResult by match. Result type is null!");
            return;
        }
        switch (resultType.intValue()) {
            case 1:
            case 2:
                navigateArtistOrAlbumArtist(result, queryMode);
                return;
            case 3:
                navigateAlbum(result, queryMode);
                return;
            case 4:
                navigatePlaylist(result, queryMode);
                return;
            case 5:
                navigateTrack(result, queryMode);
                return;
            case 6:
                navigateArtistNautilus(result, queryMode);
                return;
            case 7:
                navigateAlbumNautilus(result, queryMode);
                return;
            case 8:
                navigateTrackNautilus(result, queryMode);
                return;
            case 9:
                navigateGenreNautilus(result, queryMode);
                return;
            case 10:
                navigateRadioNautilus(result, queryMode);
                return;
            case 11:
            default:
                String valueOf = String.valueOf(result.resultType());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 45);
                sb.append("Cannot navigateSearchResult by result type = ");
                sb.append(valueOf);
                Log.w("PhoneVoiceQueryNavigation", sb.toString());
                return;
            case 12:
                navigatePodcastSeries(result, queryMode);
                return;
        }
    }

    @Override // com.google.android.music.search.VoiceQueryNavigation
    public void navigateMetajamId(final String metajamId, final OpenMetajamItemCallback callback) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateMetajamId, Activity released!");
            return;
        }
        OpenMetajamItemInfo openMetajamItemInfo = new OpenMetajamItemInfo();
        openMetajamItemInfo.setItemId(metajamId);
        openMetajamItemInfo.setSignUpForced(false);
        openMetajamItemInfo.setSignUpIfNeeded(false);
        openMetajamItemInfo.setAutoPlay(true);
        AppNavigation.openMetajamItem(activity, openMetajamItemInfo, callback);
    }

    @Override // com.google.android.music.search.VoiceQueryNavigation
    public void navigateAutoPlaylist(final AutoPlaylistSongList autoPlaylist, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateAutoPlaylist, Activity released!");
        } else if (queryMode == 1) {
            TrackContainerActivity.showAndPlayAlbum(activity, autoPlaylist, -1L);
        }
    }

    @Override // com.google.android.music.search.VoiceQueryNavigation
    public void launchSearch(String query) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "launchSearch, Activity released!");
        } else {
            SearchUIController.showSearchFromExplicitQuery(activity, query);
        }
    }

    private void navigateArtistOrAlbumArtist(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateArtistOrAlbumArtist, Activity released!");
            return;
        }
        Uri.Builder buildUpon = Uri.parse(result.canonicalId()).buildUpon();
        if (queryMode == 1) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play Artist with name = ".concat(valueOf) : new String("Show and Play Artist with name = "));
            }
            buildUpon.appendQueryParameter("shouldPlay", Boolean.TRUE.toString());
            AppNavigationHelper.tryStartActivityWithData(activity, buildUpon.build());
        } else if (queryMode == 2) {
            if (LOGV) {
                String valueOf2 = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show Artist with name = ".concat(valueOf2) : new String("Show Artist with name = "));
            }
            buildUpon.appendQueryParameter("shouldPlay", Boolean.FALSE.toString());
            AppNavigationHelper.tryStartActivityWithData(activity, buildUpon.build());
        }
    }

    private void navigateArtistNautilus(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateArtistNautilus, Activity released!");
            return;
        }
        Uri.Builder buildUpon = Uri.parse(result.canonicalId()).buildUpon();
        if (queryMode == 1) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play NautilusArtist with name = ".concat(valueOf) : new String("Show and Play NautilusArtist with name = "));
            }
            buildUpon.appendQueryParameter("shouldPlay", Boolean.TRUE.toString());
            AppNavigationHelper.tryStartActivityWithData(activity, buildUpon.build());
        } else if (queryMode == 2) {
            if (LOGV) {
                String valueOf2 = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show NautilusArtist with name = ".concat(valueOf2) : new String("Show NautilusArtist with name = "));
            }
            buildUpon.appendQueryParameter("shouldPlay", Boolean.FALSE.toString());
            AppNavigationHelper.tryStartActivityWithData(activity, buildUpon.build());
        }
    }

    private void navigateAlbum(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateAlbum, Activity released!");
            return;
        }
        Uri.Builder buildUpon = Uri.parse(result.canonicalId()).buildUpon();
        if (queryMode == 1) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play Album with name = ".concat(valueOf) : new String("Show and Play Album with name = "));
            }
            buildUpon.appendQueryParameter("shouldPlay", Boolean.TRUE.toString());
            AppNavigationHelper.tryStartActivityWithData(activity, buildUpon.build());
        } else if (queryMode == 2) {
            if (result.albumId() == null) {
                Log.e("PhoneVoiceQueryNavigation", "Cannot show Album! albumId is null!");
                return;
            }
            if (LOGV) {
                String valueOf2 = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show Album with name = ".concat(valueOf2) : new String("Show Album with name = "));
            }
            buildUpon.appendQueryParameter("shouldPlay", Boolean.FALSE.toString());
            AppNavigationHelper.tryStartActivityWithData(activity, buildUpon.build());
        }
    }

    private void navigateAlbumNautilus(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateAlbumNautilus, Activity released!");
            return;
        }
        Uri.Builder buildUpon = Uri.parse(result.canonicalId()).buildUpon();
        if (queryMode == 1) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play NautilusAlbum with name = ".concat(valueOf) : new String("Show and Play NautilusAlbum with name = "));
            }
            buildUpon.appendQueryParameter("shouldPlay", Boolean.TRUE.toString());
            AppNavigationHelper.tryStartActivityWithData(activity, buildUpon.build());
        } else if (queryMode == 2) {
            if (LOGV) {
                String valueOf2 = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show NautilusAlbum with name = ".concat(valueOf2) : new String("Show NautilusAlbum with name = "));
            }
            buildUpon.appendQueryParameter("shouldPlay", Boolean.FALSE.toString());
            AppNavigationHelper.tryStartActivityWithData(activity, buildUpon.build());
        }
    }

    private void navigatePlaylist(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigatePlaylist, Activity released!");
        } else if (queryMode == 1) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play Playlist with name = ".concat(valueOf) : new String("Show and Play Playlist with name = "));
            }
            TrackContainerActivity.showAndPlayPlaylist(activity, result.songList());
        } else if (queryMode == 2) {
            if (LOGV) {
                String valueOf2 = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show Playlist with name = ".concat(valueOf2) : new String("Show Playlist with name = "));
            }
            TrackContainerActivity.showPlaylist(activity, result.songList());
        }
    }

    private void navigateTrack(CursorSearchResult result, int queryMode) {
        long longValue;
        long longValue2;
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateTrack, Activity released!");
            return;
        }
        if (result.albumId() == null) {
            longValue = -1;
        } else {
            longValue = result.albumId().longValue();
        }
        if (result.trackSongId() == null) {
            longValue2 = -1;
        } else {
            longValue2 = result.trackSongId().longValue();
        }
        if (queryMode == 1) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play Track with name = ".concat(valueOf) : new String("Show and Play Track with name = "));
            }
            TrackContainerActivity.showAndPlayAlbum(activity, new AlbumSongList(longValue, false), longValue2);
        } else if (queryMode == 2) {
            if (LOGV) {
                String valueOf2 = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show Track with name = ".concat(valueOf2) : new String("Show Track with name = "));
            }
            TrackContainerActivity.showAlbum(activity, longValue, null, false, longValue2, null);
        }
    }

    private void navigateTrackNautilus(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateTrackNautilus, Activity released!");
        } else if (queryMode != 0) {
            if (queryMode == 1) {
                if (LOGV) {
                    String valueOf = String.valueOf(result.searchName());
                    Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play Radio with name = ".concat(valueOf) : new String("Show and Play Radio with name = "));
                }
                PlaybackUtils.launchAndPlayRadioAndCloseActivity(activity, activity, result.mixDescriptor());
            } else if (queryMode == 2) {
                if (LOGV) {
                    String valueOf2 = String.valueOf(result.searchName());
                    Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show Radio with name = ".concat(valueOf2) : new String("Show Radio with name = "));
                }
                TrackContainerActivity.showNautilusAlbum(activity, result.albumMetajamId(), (Document) null, result.trackMetajamId(), (View) null);
            }
        }
    }

    private void navigatePodcastSeries(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigatePodcastSeries, Activity released!");
        } else if (queryMode != 0) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show Podcast Series with name = ".concat(valueOf) : new String("Show Podcast Series with name = "));
            }
            PodcastEpisodeContainerActivity.showSeries(activity, result.podcastSeriesId(), queryMode == 1);
        }
    }

    private void navigateGenreNautilus(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateGenreNautilus, Activity released!");
        } else if (queryMode == 1) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play NautilusGenre Radio with name = ".concat(valueOf) : new String("Show and Play NautilusGenre Radio with name = "));
            }
            PlaybackUtils.launchAndPlayGenreRadio(activity, result.genreName(), result.genreId(), result.genreArtUrl());
        } else if (queryMode == 2) {
            if (LOGV) {
                String valueOf2 = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show NautilusGenre Radio with name = ".concat(valueOf2) : new String("Show NautilusGenre Radio with name = "));
            }
            PlaybackUtils.launchGenreRadioPage(activity, result.genreName(), result.genreId(), result.genreArtUrl(), null);
        }
    }

    private void navigateRadioNautilus(CursorSearchResult result, int queryMode) {
        Activity activity = this.mWeakActivity.get();
        if (!MusicUtils.isContextValid(activity)) {
            Log.wtf("PhoneVoiceQueryNavigation", "navigateRadioNautilus, Activity released!");
            return;
        }
        int intValue = result.radioSeedType() == null ? -1 : result.radioSeedType().intValue();
        if (queryMode == 1) {
            if (LOGV) {
                String valueOf = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf.length() != 0 ? "Show and Play NautilusRadio with name = ".concat(valueOf) : new String("Show and Play NautilusRadio with name = "));
            }
            PlaybackUtils.launchAndPlayRecommendedRadio(activity, result.radioSeedId(), intValue, result.normalizedRadioName(), result.artUrl(), result.radioContentCategory(), Optional.absent());
        } else if (queryMode == 2) {
            if (LOGV) {
                String valueOf2 = String.valueOf(result.searchName());
                Log.d("PhoneVoiceQueryNavigation", valueOf2.length() != 0 ? "Show NautilusRadio with name = ".concat(valueOf2) : new String("Show NautilusRadio with name = "));
            }
            PlaybackUtils.launchRecommendedRadioPage(activity, result.radioSeedId(), intValue, result.normalizedRadioName(), result.artUrl(), result.radioContentCategory(), Optional.absent(), null);
        }
    }
}
