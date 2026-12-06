package com.google.android.play.image;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.play.image.ImageExperiments;
import com.google.android.play.utils.NetworkInfoUtil;
import com.google.android.play.utils.config.PlayG;

/* loaded from: classes2.dex */
public class FifeUrlUtils {
    private static boolean WEBP_ENABLED;

    static {
        WEBP_ENABLED = PlayG.webpFifeImagesEnabled.get().booleanValue() && Build.VERSION.SDK_INT >= 17;
    }

    public static float getNetworkScaleFactor(Context context) {
        if (ImageExperiments.get().getQualityBucketExperiment() != null) {
            return 1.0f;
        }
        return getNetworkTypeScaleFactor(context);
    }

    public static float getDpiScaleFactor() {
        ImageExperiments.DpiScaleFactorExperiment dpiScaleFactorExperiment = ImageExperiments.get().getDpiScaleFactorExperiment();
        if (dpiScaleFactorExperiment == null) {
            return 1.0f;
        }
        return dpiScaleFactorExperiment.getDpiScaleFactor();
    }

    private static float getNetworkTypeScaleFactor(Context context) {
        int networkType = NetworkInfoUtil.getNetworkType(context);
        if (networkType != 1) {
            if (networkType != 2) {
                if (networkType != 3) {
                    if (networkType == 4 || networkType == 6) {
                        return PlayG.percentOfImageSizeWifi.get().floatValue();
                    }
                    return PlayG.percentOfImageSize3G.get().floatValue();
                }
                return PlayG.percentOfImageSize4G.get().floatValue();
            }
            return PlayG.percentOfImageSize3G.get().floatValue();
        }
        return PlayG.percentOfImageSize2G.get().floatValue();
    }

    public static String buildFifeUrl(String url, int desiredWidth, int desiredHeight) {
        ImageExperiments.QualityBucketExperiment qualityBucketExperiment = ImageExperiments.get().getQualityBucketExperiment();
        if (qualityBucketExperiment != null) {
            return buildFifeUrl(url, desiredWidth, desiredHeight, qualityBucketExperiment.getQualityBucket());
        }
        return buildFifeUrl(url, desiredWidth, desiredHeight, -1);
    }

    public static String buildFifeUrl(String url, int desiredWidth, int desiredHeight, int qualityBucket) {
        ImageExperiments.TtlExperiment ttlExperiment = ImageExperiments.get().getTtlExperiment();
        if (ttlExperiment != null) {
            return buildFifeUrl(url, desiredWidth, desiredHeight, qualityBucket, ttlExperiment.getTtlInDays());
        }
        return buildFifeUrl(url, desiredWidth, desiredHeight, qualityBucket, -1L);
    }

    public static String buildFifeUrl(String url, int desiredWidth, int desiredHeight, int qualityBucket, long ttlInDays) {
        if (TextUtils.isEmpty(url)) {
            return url;
        }
        String buildUrlParams = buildUrlParams(desiredWidth, desiredHeight, qualityBucket, ttlInDays);
        if (buildUrlParams.length() == 0) {
            return url;
        }
        return addFifeOptions(url, buildUrlParams);
    }

    static String addFifeOptions(String url, String options) {
        Uri parse = Uri.parse(url);
        if (parse.getQueryParameter("fife") != null) {
            StringBuilder sb = new StringBuilder(url);
            if (url.indexOf(61) >= 0) {
                sb.append("-");
            } else {
                sb.append("=");
            }
            sb.append(options);
            return sb.toString();
        }
        String imageUriOptions = FifeUrlUtilsHelper.getImageUriOptions(parse);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(imageUriOptions)) {
            sb2.append(imageUriOptions);
            sb2.append('-');
        }
        sb2.append(options);
        return FifeUrlUtilsHelper.makeUriString(FifeUrlUtilsHelper.setImageUriOptions(sb2.toString(), parse));
    }

    private static String buildUrlParams(int desiredWidth, int desiredHeight, int qualityBucket, long ttlInDays) {
        StringBuilder sb = new StringBuilder();
        if (WEBP_ENABLED) {
            sb.append("rw");
        }
        if (desiredWidth > 0) {
            if (sb.length() != 0) {
                sb.append('-');
            }
            sb.append('w');
            sb.append(desiredWidth);
        }
        if (desiredHeight > 0) {
            if (sb.length() != 0) {
                sb.append('-');
            }
            sb.append('h');
            sb.append(desiredHeight);
        }
        if (qualityBucket >= 0) {
            if (sb.length() != 0) {
                sb.append('-');
            }
            sb.append('v');
            sb.append(qualityBucket);
        }
        if (ttlInDays >= 0) {
            if (sb.length() != 0) {
                sb.append('-');
            }
            sb.append('e');
            sb.append(ttlInDays);
        }
        return sb.toString();
    }
}
