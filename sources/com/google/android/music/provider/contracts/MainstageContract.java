package com.google.android.music.provider.contracts;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.ListenNowSuggestionReason;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.Schema;

/* loaded from: classes2.dex */
public final class MainstageContract {
    public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "Mainstage");

    public static int getBlacklistReasonType(int mainstageReason) {
        if (mainstageReason != 1) {
            if (mainstageReason != 2) {
                if (mainstageReason != 3) {
                    if (mainstageReason != 4) {
                        if (mainstageReason != 7) {
                            if (mainstageReason != 8) {
                                if (mainstageReason == 100) {
                                    return Schema.MainstageBlacklist.REASON_TYPE_VALUE_RECOMMENDED_FOR_YOU_RADIO;
                                }
                                StringBuilder sb = new StringBuilder(37);
                                sb.append("Unknown mainstage reason: ");
                                sb.append(mainstageReason);
                                Log.wtf("MusicContent", sb.toString());
                                return Schema.MainstageBlacklist.REASON_TYPE_VALUE_UNKNOWN;
                            }
                            return Schema.MainstageBlacklist.REASON_TYPE_VALUE_YOUTUBE;
                        }
                        return Schema.MainstageBlacklist.REASON_TYPE_VALUE_RECOMMENDED_FOR_YOU_FROM_LOCKER;
                    }
                    return Schema.MainstageBlacklist.REASON_TYPE_VALUE_SUGGESTED_NEW_RELEASE;
                }
                return Schema.MainstageBlacklist.REASON_TYPE_VALUE_RECENTLY_ADDED;
            }
            return Schema.MainstageBlacklist.REASON_TYPE_VALUE_RECENTLY_PURCHASED;
        }
        return Schema.MainstageBlacklist.REASON_TYPE_VALUE_RECENTLY_PLAYED;
    }

    public static void throwIfInvalidReason(int mainstageReason) {
        if (mainstageReason != 0 && mainstageReason != 1 && mainstageReason != 2 && mainstageReason != 3 && mainstageReason != 4 && mainstageReason != 7 && mainstageReason != 8 && mainstageReason != 9 && mainstageReason != 100) {
            StringBuilder sb = new StringBuilder(57);
            sb.append("Setting unknown mainstage reason to document: ");
            sb.append(mainstageReason);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static void dismissAlbum(ContentResolver cr, int pos, int mainstageReason, String albumTitle, String albumArtist, long albumId, String albumMetajamId) {
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter("reasonType", String.valueOf(getBlacklistReasonType(mainstageReason)));
        buildUpon.appendQueryParameter("dismissPos", String.valueOf(pos));
        if (albumId >= 0) {
            buildUpon.appendQueryParameter("albumLocalId", String.valueOf(albumId));
        }
        if (albumMetajamId != null) {
            buildUpon.appendQueryParameter("albumMetajamId", albumMetajamId);
        }
        if (albumArtist != null) {
            buildUpon.appendQueryParameter("albumArtist", albumArtist);
        }
        if (albumTitle != null) {
            buildUpon.appendQueryParameter("albumTitle", albumTitle);
        }
        cr.update(buildUpon.build(), new ContentValues(0), null, null);
    }

    public static void dismissList(ContentResolver cr, int pos, int mainstageReason, long listId, String listShareToken) {
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter("reasonType", String.valueOf(getBlacklistReasonType(mainstageReason)));
        buildUpon.appendQueryParameter("dismissPos", String.valueOf(pos));
        buildUpon.appendQueryParameter("listLocalId", String.valueOf(listId));
        if (listShareToken != null) {
            buildUpon.appendQueryParameter("listShareToken", listShareToken);
        }
        cr.update(buildUpon.build(), new ContentValues(0), null, null);
    }

    public static void dismissRadioStation(ContentResolver cr, int pos, int mainstageReason, String radioRemoteId, String radioSeedId, int radioSeedType) {
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter("reasonType", String.valueOf(getBlacklistReasonType(mainstageReason)));
        buildUpon.appendQueryParameter("dismissPos", String.valueOf(pos));
        if (!TextUtils.isEmpty(radioRemoteId)) {
            buildUpon.appendQueryParameter("radioRemoteId", radioRemoteId);
        }
        buildUpon.appendQueryParameter("radioSeedId", radioSeedId);
        buildUpon.appendQueryParameter("radioSeedType", String.valueOf(radioSeedType));
        cr.update(buildUpon.build(), new ContentValues(0), null, null);
    }

    public static void dismissPodcastSeries(ContentResolver cr, int pos, int mainstageReason, String seriesMetajamId) {
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter("reasonType", String.valueOf(getBlacklistReasonType(mainstageReason)));
        buildUpon.appendQueryParameter("dismissPos", String.valueOf(pos));
        buildUpon.appendQueryParameter("seriesMetajamId", seriesMetajamId);
        cr.update(buildUpon.build(), new ContentValues(0), null, null);
    }

    public static void dismissPodcastPodlist(ContentResolver cr, int pos, int mainstageReason, String podlistMetajamId) {
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter("reasonType", String.valueOf(getBlacklistReasonType(mainstageReason)));
        buildUpon.appendQueryParameter("dismissPos", String.valueOf(pos));
        buildUpon.appendQueryParameter("podlistMetajamId", podlistMetajamId);
        cr.update(buildUpon.build(), new ContentValues(0), null, null);
    }

    /* renamed from: com.google.android.music.provider.contracts.MainstageContract$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$cloudclient$ListenNowSuggestionReason$SuggestionReason;

        static {
            int[] iArr = new int[ListenNowSuggestionReason.SuggestionReason.values().length];
            $SwitchMap$com$google$android$music$cloudclient$ListenNowSuggestionReason$SuggestionReason = iArr;
            try {
                iArr[ListenNowSuggestionReason.SuggestionReason.RECOMMENDED_FOR_YOU_FROM_LOCKER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$cloudclient$ListenNowSuggestionReason$SuggestionReason[ListenNowSuggestionReason.SuggestionReason.RECOMMENDED_FOR_YOU_RADIO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$cloudclient$ListenNowSuggestionReason$SuggestionReason[ListenNowSuggestionReason.SuggestionReason.YOUTUBE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$cloudclient$ListenNowSuggestionReason$SuggestionReason[ListenNowSuggestionReason.SuggestionReason.SUGGESTED_NEW_RELEASE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    public static int translateLockerRecommendationReason(int lockerRecReason) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$cloudclient$ListenNowSuggestionReason$SuggestionReason[ListenNowSuggestionReason.SuggestionReason.fromValue(lockerRecReason).ordinal()];
        if (i == 1 || i == 2) {
            return 7;
        }
        if (i != 3) {
            if (i != 4) {
                StringBuilder sb = new StringBuilder(45);
                sb.append("Unexpected recommendation reason: ");
                sb.append(lockerRecReason);
                Log.w("MusicContent", sb.toString());
                return 7;
            }
            return 4;
        }
        return 8;
    }
}
