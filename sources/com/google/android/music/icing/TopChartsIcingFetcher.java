package com.google.android.music.icing;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.cloudclient.AlbumJson;
import com.google.android.music.cloudclient.GetTopChartResponse;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.icing.database.TopAlbumsDatabaseRepository;
import com.google.android.music.icing.database.TopArtistsDatabaseRepository;
import com.google.android.music.icing.database.TopTracksDatabaseRepository;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MetajamUriProvider;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class TopChartsIcingFetcher {
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.TOP_CHARTS_ICING);
    private Clock mClock;
    private Context mContext;
    private TopChartsIcingFetcherConfig mFetcherConfig;
    private MusicCloud mMusicCloud;
    private Random mRandom;
    private TopAlbumsDatabaseRepository mTopAlbumsDatabaseRepository;
    private TopArtistsDatabaseRepository mTopArtistsDatabaseRepository;
    private TopTracksDatabaseRepository mTopTracksDatabaseRepository;

    public TopChartsIcingFetcher(Context context, TopAlbumsDatabaseRepository topAlbumsDatabaseRepository, TopTracksDatabaseRepository topTracksDatabaseRepository, TopArtistsDatabaseRepository topArtistsDatabaseRepository, MusicCloud musicCloud, TopChartsIcingFetcherConfig fetcherConfig, Random random, Clock clock) {
        this.mContext = context;
        this.mTopAlbumsDatabaseRepository = topAlbumsDatabaseRepository;
        this.mTopTracksDatabaseRepository = topTracksDatabaseRepository;
        this.mTopArtistsDatabaseRepository = topArtistsDatabaseRepository;
        this.mFetcherConfig = fetcherConfig;
        this.mMusicCloud = musicCloud;
        this.mRandom = random;
        this.mClock = clock;
    }

    public void run() {
        if (Feature.get().isTopChartsIcingEnabled(this.mContext)) {
            retrieveCharts();
            return;
        }
        emptyTables();
        resetFetcherConfig();
    }

    private void retrieveCharts() {
        if (DEBUG) {
            MusicPreferences musicPreferences = Factory.getMusicPreferences(this.mContext);
            Log.v("TopChartsIcing", "Attempting to retrieve top charts...");
            boolean isNautilusEnabled = musicPreferences.isNautilusEnabled();
            StringBuilder sb = new StringBuilder(24);
            sb.append("isNautilusEnabled: ");
            sb.append(isNautilusEnabled);
            Log.v("TopChartsIcing", sb.toString());
            boolean isWoodstockUser = ConfigUtils.isWoodstockUser();
            StringBuilder sb2 = new StringBuilder(22);
            sb2.append("isWoodstockUser: ");
            sb2.append(isWoodstockUser);
            Log.v("TopChartsIcing", sb2.toString());
        }
        this.mFetcherConfig.setEmptiedTables(false);
        if (shouldFullyRetrieveCharts()) {
            downloadCharts(false);
        } else if (this.mFetcherConfig.getDownloadOffset() > 0) {
            downloadCharts(true);
        } else if (DEBUG) {
            Log.v("TopChartsIcing", "Not retrieving top charts");
        }
    }

    private void downloadCharts(boolean resume) {
        int version;
        int i;
        if (resume) {
            i = this.mFetcherConfig.getDownloadOffset();
            version = this.mFetcherConfig.getVersion();
        } else {
            version = this.mFetcherConfig.getVersion() + 1;
            Date nowAsDate = this.mClock.nowAsDate();
            this.mFetcherConfig.setDownloadOffset(0);
            this.mFetcherConfig.setVersion(version);
            this.mFetcherConfig.setDownloadTimestampSec(TimeUnit.MILLISECONDS.toSeconds(nowAsDate.getTime()));
            i = 0;
        }
        int maxSize = this.mFetcherConfig.getMaxSize();
        int pageSize = this.mFetcherConfig.getPageSize();
        if (DEBUG) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("Downloading top charts (resume: ");
            sb.append(resume);
            sb.append(")");
            Log.v("TopChartsIcing", sb.toString());
            StringBuilder sb2 = new StringBuilder(19);
            sb2.append("offset: ");
            sb2.append(i);
            Log.v("TopChartsIcing", sb2.toString());
            StringBuilder sb3 = new StringBuilder(20);
            sb3.append("version: ");
            sb3.append(version);
            Log.v("TopChartsIcing", sb3.toString());
            StringBuilder sb4 = new StringBuilder(20);
            sb4.append("maxSize: ");
            sb4.append(maxSize);
            Log.v("TopChartsIcing", sb4.toString());
            StringBuilder sb5 = new StringBuilder(21);
            sb5.append("pageSize: ");
            sb5.append(pageSize);
            Log.v("TopChartsIcing", sb5.toString());
        }
        while (true) {
            if (i >= maxSize) {
                break;
            }
            try {
                GetTopChartResponse topCharts = this.mMusicCloud.getTopCharts(i, pageSize);
                if (topCharts == null || topCharts.mTopChart == null) {
                    break;
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                if (topCharts.mTopChart.mTracks != null) {
                    for (Track track : topCharts.mTopChart.mTracks) {
                        if (isValidTrack(track)) {
                            arrayList.add(createIcingTrack(track, version));
                            if (hasValidArtist(track)) {
                                hashSet.add(createIcingArtist(track, version));
                            }
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                if (topCharts.mTopChart.mAlbums != null) {
                    for (AlbumJson albumJson : topCharts.mTopChart.mAlbums) {
                        if (isValidAlbum(albumJson)) {
                            arrayList2.add(createIcingAlbum(albumJson, version));
                            if (hasValidArtist(albumJson)) {
                                hashSet.add(createIcingArtist(albumJson, version));
                            }
                        }
                    }
                }
                this.mTopTracksDatabaseRepository.add(arrayList);
                this.mTopAlbumsDatabaseRepository.add(arrayList2);
                this.mTopArtistsDatabaseRepository.add(hashSet);
                int size = topCharts.mTopChart.mTracks == null ? 0 : topCharts.mTopChart.mTracks.size();
                int size2 = topCharts.mTopChart.mAlbums == null ? 0 : topCharts.mTopChart.mAlbums.size();
                if (DEBUG) {
                    StringBuilder sb6 = new StringBuilder(37);
                    sb6.append("Retrieved page at offset: ");
                    sb6.append(i);
                    Log.v("TopChartsIcing", sb6.toString());
                    StringBuilder sb7 = new StringBuilder(23);
                    sb7.append("trackCount: ");
                    sb7.append(size);
                    Log.v("TopChartsIcing", sb7.toString());
                    StringBuilder sb8 = new StringBuilder(23);
                    sb8.append("albumCount: ");
                    sb8.append(size2);
                    Log.v("TopChartsIcing", sb8.toString());
                }
                if (size == 0 && size2 == 0) {
                    if (DEBUG) {
                        Log.v("TopChartsIcing", "No more tracks and albums to fetch");
                    }
                } else {
                    i += Math.max(size, size2);
                    this.mFetcherConfig.setDownloadOffset(i);
                }
            } catch (Exception e) {
                String valueOf = String.valueOf(MusicUrl.forTopCharts(this.mContext, i, pageSize).toString());
                Log.e("TopChartsIcing", valueOf.length() != 0 ? "Error when downloading top charts, url: ".concat(valueOf) : new String("Error when downloading top charts, url: "), e);
                return;
            }
        }
        if (DEBUG) {
            Log.v("TopChartsIcing", "No top charts obtained");
        }
        if (DEBUG) {
            Log.v("TopChartsIcing", "Completed downloading top charts");
        }
        purgeDelistedItems(version);
        this.mFetcherConfig.setDownloadOffset(0);
    }

    private IcingTrack createIcingTrack(Track track, int version) {
        return IcingTrack.newBuilder().setArtistName(track.mArtist).setId(track.mStoreId).setName(track.mTitle).setUrl(MetajamUriProvider.getUri(track.mStoreId).toString()).setVersion(version).build();
    }

    private IcingAlbum createIcingAlbum(AlbumJson album, int version) {
        return IcingAlbum.newBuilder().setArtistName(album.mArtist).setId(album.mAlbumId).setName(album.mName).setUrl(MetajamUriProvider.getUri(album.mAlbumId).toString()).setVersion(version).build();
    }

    private IcingArtist createIcingArtist(Track track, int version) {
        String str = track.mArtistId.get(0);
        return IcingArtist.newBuilder().setId(str).setName(track.mArtist).setUrl(MetajamUriProvider.getUri(str).toString()).setVersion(version).build();
    }

    private IcingArtist createIcingArtist(AlbumJson album, int version) {
        String str = album.mArtistId.get(0);
        return IcingArtist.newBuilder().setId(str).setName(album.mArtist).setUrl(MetajamUriProvider.getUri(str).toString()).setVersion(version).build();
    }

    private boolean isValidTrack(Track track) {
        return (TextUtils.isEmpty(track.mStoreId) || TextUtils.isEmpty(track.mTitle) || TextUtils.isEmpty(track.mArtist)) ? false : true;
    }

    private boolean isValidAlbum(AlbumJson album) {
        return (TextUtils.isEmpty(album.mAlbumId) || TextUtils.isEmpty(album.mName) || TextUtils.isEmpty(album.mArtist)) ? false : true;
    }

    private boolean hasValidArtist(Track track) {
        return track.mArtistId != null && track.mArtistId.size() > 0;
    }

    private boolean hasValidArtist(AlbumJson album) {
        return album.mArtistId != null && album.mArtistId.size() > 0;
    }

    private void purgeDelistedItems(int latestVersion) {
        this.mTopArtistsDatabaseRepository.deleteNotEqualVersions(latestVersion);
        this.mTopTracksDatabaseRepository.deleteNotEqualVersions(latestVersion);
        this.mTopAlbumsDatabaseRepository.deleteNotEqualVersions(latestVersion);
    }

    private void resetFetcherConfig() {
        this.mFetcherConfig.setDownloadTimestampSec(0L);
        this.mFetcherConfig.setDownloadOffset(0);
        this.mFetcherConfig.setVersion(0);
    }

    private boolean shouldFullyRetrieveCharts() {
        double d = 0.0d;
        long downloadTimestampSec = this.mFetcherConfig.getDownloadTimestampSec();
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.mClock.nowAsDate().getTime());
        int updatePeriodSec = this.mFetcherConfig.getUpdatePeriodSec();
        if (DEBUG) {
            StringBuilder sb = new StringBuilder(42);
            sb.append("downloadTimestampSec: ");
            sb.append(downloadTimestampSec);
            Log.v("TopChartsIcing", sb.toString());
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("currentTimestampSec: ");
            sb2.append(seconds);
            Log.v("TopChartsIcing", sb2.toString());
            StringBuilder sb3 = new StringBuilder(27);
            sb3.append("delta: ");
            sb3.append(seconds - downloadTimestampSec);
            Log.v("TopChartsIcing", sb3.toString());
            StringBuilder sb4 = new StringBuilder(28);
            sb4.append("updatePeriodSec: ");
            sb4.append(updatePeriodSec);
            Log.v("TopChartsIcing", sb4.toString());
        }
        if (downloadTimestampSec == 0) {
            double nextDouble = this.mRandom.nextDouble();
            Double.isNaN(updatePeriodSec);
            downloadTimestampSec = seconds - ((int) (nextDouble * d));
            this.mFetcherConfig.setDownloadTimestampSec(downloadTimestampSec);
        }
        return seconds - downloadTimestampSec >= ((long) updatePeriodSec);
    }

    private void emptyTables() {
        if (DEBUG) {
            Log.v("TopChartsIcing", "Truncating top charts tables...");
        }
        this.mTopAlbumsDatabaseRepository.clean();
        this.mTopArtistsDatabaseRepository.clean();
        this.mTopTracksDatabaseRepository.clean();
        this.mFetcherConfig.setEmptiedTables(true);
    }
}
