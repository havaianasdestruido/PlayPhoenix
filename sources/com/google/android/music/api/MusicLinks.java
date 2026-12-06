package com.google.android.music.api;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.document.Document;
import com.google.android.music.models.Coupon;
import com.google.android.music.models.ValidationException;
import com.google.common.base.Optional;

/* loaded from: classes.dex */
public class MusicLinks {
    private static String generateLinkText(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("[^A-Za-z0-9 ]", " ").replaceAll("[ ]+", " ").trim().replaceAll(" ", "_");
    }

    public static Uri getBaseUri() {
        return Uri.parse("https://play.google.com/music");
    }

    /* renamed from: com.google.android.music.api.MusicLinks$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ARTIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.RADIO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    public static String generateDetailsPageUriFromDocument(Document document) {
        Uri.Builder buildUpon = getBaseUri().buildUpon();
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()];
        if (i == 1) {
            buildUpon.appendPath("m").appendPath(document.getAlbumMetajamId());
        } else if (i == 2) {
            buildUpon.appendPath("m").appendPath(document.getArtistMetajamId());
        } else if (i == 3) {
            buildUpon.appendPath("m").appendPath(document.getTrackMetajamId());
        } else if (i != 4) {
            if (i == 5) {
                buildUpon.appendPath("playlist").appendPath(document.getPlaylistShareToken());
            } else {
                String valueOf = String.valueOf(document.toString());
                Log.e("MusicLinks", valueOf.length() != 0 ? "Couldn't generate details page URI from document: ".concat(valueOf) : new String("Couldn't generate details page URI from document: "));
            }
        } else if (!TextUtils.isEmpty(document.getRadioSeedId())) {
            buildUpon.appendPath("r").appendPath("m").appendPath(document.getRadioSeedId());
        } else if (!TextUtils.isEmpty(document.getRadioTrackSeedMetajamId())) {
            buildUpon.appendPath("r").appendPath("m").appendPath(document.getRadioTrackSeedMetajamId());
        } else if (!TextUtils.isEmpty(document.getPlaylistShareToken())) {
            buildUpon.appendPath("r").appendPath("playlist").appendPath(document.getPlaylistShareToken());
        } else {
            Log.e("MusicLinks", "Couldn't generate radio details page URI from document without a seed, track seed, or share token");
        }
        String builder = buildUpon.toString();
        String valueOf2 = String.valueOf(builder);
        Log.i("MusicLinks", valueOf2.length() != 0 ? "Generated details URI: ".concat(valueOf2) : new String("Generated details URI: "));
        return builder;
    }

    public static void appendLinkText(Document doc, Uri.Builder builder) {
        String generateLinkText = generateLinkText(doc.getTitle());
        String generateLinkText2 = generateLinkText(doc.getArtistName());
        String generateLinkText3 = generateLinkText(doc.getPodcastSeriesTitle());
        boolean z = !TextUtils.isEmpty(generateLinkText2) && ((doc.getType() == Document.Type.RADIO && (doc.getRadioSeedType() == 1 || doc.getRadioSeedType() == 2 || doc.getRadioSeedType() == 3)) || doc.getType() == Document.Type.TRACK || doc.getType() == Document.Type.ALBUM);
        boolean z2 = !TextUtils.isEmpty(generateLinkText3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(generateLinkText)) {
            sb.append(generateLinkText);
            if (z) {
                sb.append("_-_");
                sb.append(generateLinkText2);
            } else if (z2) {
                sb.append("_-_");
                sb.append(generateLinkText3);
            }
        }
        if (sb.length() > 0) {
            if (sb.length() > 100) {
                builder.appendQueryParameter("t", sb.substring(0, 100));
            } else {
                builder.appendQueryParameter("t", sb.toString());
            }
        }
    }

    public static Optional<Coupon> getCoupon(Uri uri) {
        String queryParameter = uri.getQueryParameter("coupon");
        String queryParameter2 = uri.getQueryParameter("coupontype");
        if (queryParameter == null || queryParameter2 == null) {
            return Optional.absent();
        }
        try {
            return Optional.of(Coupon.newBuilder().setCode(queryParameter).setType(queryParameter2).build());
        } catch (ValidationException e) {
            Log.e("MusicLinks", "Signup linked contained invalid coupon: ", e);
            return Optional.absent();
        }
    }

    public static boolean hasSignUpFlowType(Uri uri) {
        return uri.getQueryParameterNames().contains("flow_type");
    }

    public static boolean hasSignUpContent(Uri uri) {
        return uri.getQueryParameterNames().contains(MediaSessionConstants.AUDIO_PREVIEW_CONTENT);
    }

    public static boolean isSignUpFlowTypeSubscription(Uri uri) {
        return "subscription".equals(uri.getQueryParameter("flow_type"));
    }

    public static boolean isSignUpFlowTypeUpgrade(Uri uri) {
        return "upgrade".equals(uri.getQueryParameter("flow_type"));
    }

    public static boolean isSignUpFlowTypeBasic(Uri uri) {
        return "basic".equals(uri.getQueryParameter("flow_type"));
    }

    public static boolean isForceSignUpEnabled(Uri uri) {
        return TrackJson.MEDIA_TYPE_TRACK.equals(uri.getQueryParameter("signup"));
    }

    public static boolean isForceSignUpNonFamilyEnabled(Uri uri) {
        return TrackJson.MEDIA_TYPE_TRACK.equals(uri.getQueryParameter("signupNonFamily"));
    }

    public static boolean isManageDeviceParameterSet(Uri uri) {
        return "settings_pl".equals(uri.getQueryParameter("view"));
    }

    public static boolean isManageFormOfPaymentParameterSet(Uri uri) {
        return "settings_manage_fop".equals(uri.getQueryParameter("view"));
    }

    public static boolean isSkipWarmWelcomeSet(Uri uri) {
        return "0".equals(uri.getQueryParameter("welcome"));
    }

    public static boolean isSignUpIfNeededSet(Uri uri) {
        return TrackJson.MEDIA_TYPE_TRACK.equals(uri.getQueryParameter("signup_if_needed"));
    }

    public static boolean isAutoPlaySet(Uri uri) {
        return TrackJson.MEDIA_TYPE_TRACK.equals(uri.getQueryParameter("play"));
    }

    public static String getShareLinkText(Uri uri) {
        return uri.getQueryParameter("t");
    }

    public static boolean isListenNowParamSet(Uri uri) {
        return TrackJson.MEDIA_TYPE_TRACK.equals(uri.getQueryParameter("ln"));
    }

    public static boolean isGSASoundSearchResult(Uri uri) {
        return "sound_search_music".equals(uri.getQueryParameter("utm_source"));
    }
}
