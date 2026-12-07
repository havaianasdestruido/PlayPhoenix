package com.google.android.music.api;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gsf.Gservices;
import com.google.android.music.Feature;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import com.google.common.collect.ImmutableSet;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Set;

/* loaded from: classes.dex */
public class WhitelistManager {
    private static final byte[][] ALL_PARTNER_PKGS;
    private static final byte[] GMM_DEV;
    private static final byte[] GMM_DOGFOOD;
    private static final byte[] GMM_FISHFOOD;
    private static final byte[] LGE_SHA1;
    private static final byte[] MUSIX_MATCH_SHA1;
    private static final byte[] RUNTASTIC_SHA1;
    private static final byte[] SAMSUNG_HEALTH_PKG_DEBUG;
    private static final byte[] SAMSUNG_HEALTH_PKG_RELEASE;
    private static final byte[] SAMSUNG_MINUS_ONE_DEBUG;
    private static final byte[] SAMSUNG_MINUS_ONE_RELEASE;
    private static final byte[] SAMSUNG_PKG_DEBUG;
    private static final byte[] SAMSUNG_PKG_RELEASE;
    private static final byte[] SAMSUNG_VOICE_PKG_1;
    private static final byte[] SAMSUNG_VOICE_PKG_2;
    private final Context mContext;
    GoogleSignatureVerifier mGoogleSignatureVerifier;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.BROWSE);
    private static final Set<String> DOWNLOADS_ACTIONS_WHITELIST = ImmutableSet.of("com.google.android.wearable.app", "com.google.android.music");
    private static final Set<String> SETTINGS_CONTENT_PROVIDER_WHITELIST = ImmutableSet.of("com.google.android.music");

    static {
        byte[] bArr = {39, 25, 110, 56, 107, -121, 94, 118, -83, -9, 0, -25, -22, -124, -28, -58, -18, -29, 61, -6};
        SAMSUNG_PKG_DEBUG = bArr;
        byte[] bArr2 = {-100, -91, 23, 15, 56, 25, 25, -33, -32, 68, 111, -51, -85, 24, -79, -102, 20, 59, 49, 99};
        SAMSUNG_PKG_RELEASE = bArr2;
        byte[] bArr3 = {64, 1, 9, -27, 103, -125, 78, -47, 62, -87, 69, -44, 46, -28, -9, 94, -14, -32, 30, 31};
        SAMSUNG_VOICE_PKG_1 = bArr3;
        byte[] bArr4 = {-71, 64, 122, 39, 22, 81, -65, 78, 13, 26, -4, 13, 90, 118, 99, 87, -101, -112, 45, -13};
        SAMSUNG_VOICE_PKG_2 = bArr4;
        byte[] bArr5 = {48, 60, 107, 69, -54, 97, -26, 26, 123, 31, 62, -94, -83, -106, -45, -115, -107, -6, -66, -78};
        SAMSUNG_HEALTH_PKG_DEBUG = bArr5;
        byte[] bArr6 = {-105, 65, -96, -13, 48, -36, 46, -122, 25, -73, 106, 37, -105, -13, 8, -61, 125, -66, 48, -94};
        SAMSUNG_HEALTH_PKG_RELEASE = bArr6;
        byte[] bArr7 = {39, 25, 110, 56, 107, -121, 94, 118, -83, -9, 0, -25, -22, -124, -28, -58, -18, -29, 61, -6};
        SAMSUNG_MINUS_ONE_DEBUG = bArr7;
        byte[] bArr8 = {-100, -91, 23, 15, 56, 25, 25, -33, -32, 68, 111, -51, -85, 24, -79, -102, 20, 59, 49, 99};
        SAMSUNG_MINUS_ONE_RELEASE = bArr8;
        byte[] bArr9 = {76, 46, 111, 85, -33, 12, -42, -58, 20, 35, 38, 37, 57, -65, -11, 88, -120, -15, -126, 61};
        RUNTASTIC_SHA1 = bArr9;
        byte[] bArr10 = {45, -80, -95, -110, -72, -58, 63, -127, -53, -73, 72, -60, -16, -13, 87, 14, -50, -121, 47, -30};
        MUSIX_MATCH_SHA1 = bArr10;
        byte[] bArr11 = {1, -40, 69, -78, 107, 104, -115, -114, -10, 71, 32, 90, 89, 68, -23, 64, 126, 82, -32, 110};
        LGE_SHA1 = bArr11;
        byte[] bArr12 = {36, -69, 36, -64, 94, 71, -32, -82, -6, 104, -91, -118, 118, 97, 121, -39, -74, 19, -90, 0};
        GMM_FISHFOOD = bArr12;
        byte[] bArr13 = {56, -111, -118, 69, 61, 7, 25, -109, 84, -8, -79, -102, -16, 94, -58, 86, 44, -19, 87, -120};
        GMM_DOGFOOD = bArr13;
        byte[] bArr14 = {88, -31, -60, 19, 63, 116, 65, -20, 61, 44, 39, 2, 112, -95, 72, 2, -38, 71, -70, 14};
        GMM_DEV = bArr14;
        ALL_PARTNER_PKGS = new byte[][]{bArr, bArr2, bArr3, bArr4, bArr5, bArr6, bArr7, bArr8, bArr9, bArr10, bArr11, bArr12, bArr13, bArr14};
    }

    public WhitelistManager(Context context) {
        this.mContext = context;
        injectDependencies();
    }

    private void injectDependencies() {
        if (this.mGoogleSignatureVerifier == null) {
            this.mGoogleSignatureVerifier = GoogleSignatureVerifier.getInstance(this.mContext);
        }
    }

    public boolean isWhitelistedForMediaBrowser(final String pkgName) {
        boolean z;
        if (isCarUi() && isPlatformSigned(pkgName)) {
            return true;
        }
        String[] split = Gservices.getString(this.mContext.getContentResolver(), "music_browse_service_packages", getDefaultWhitelistPackages(this.mContext)).split(",");
        int length = split.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else if (!pkgName.equals(split[i])) {
                i++;
            } else {
                z = true;
                break;
            }
        }
        if (z) {
            if (bypassCertificateCheck(pkgName)) {
                if (LOGV) {
                    Log.v("WhitelistManager", String.valueOf(pkgName).concat(" is whitelisted and allowed to bypass certificate checks"));
                }
                return true;
            } else if (isGoogleSigned(pkgName)) {
                if (LOGV) {
                    Log.v("WhitelistManager", String.valueOf(pkgName).concat(" is whitelisted and signed by Google"));
                }
                return true;
            } else if (isPartnerSHA1Fingerprint(pkgName)) {
                if (LOGV) {
                    Log.v("WhitelistManager", String.valueOf(pkgName).concat(" is whitelisted and signed by a known partner SHA1"));
                }
                return true;
            }
        }
        if (LOGV) {
            Log.v("WhitelistManager", String.valueOf(pkgName).concat(" is not whitelisted for access"));
        }
        return false;
    }

    public boolean isWhitelistedForInnerjamInMediaBrowser(final String pkgName) {
        return "com.google.android.music".equals(pkgName) || "com.google.android.music.experimental.mediasessiondemo".equals(pkgName);
    }

    public boolean isWhiteListedForEntityBrowser(final String pkgName) {
        return "com.samsung.android.app.spage".equals(pkgName);
    }

    public boolean isWhitelistedForDownloadActions(final String pkgName) {
        return !TextUtils.isEmpty(pkgName) && DOWNLOADS_ACTIONS_WHITELIST.contains(pkgName) && isGoogleSigned(pkgName);
    }

    public boolean isWhitelistedForPublicContentProvider(String pkgName) {
        return !TextUtils.isEmpty(pkgName) && SETTINGS_CONTENT_PROVIDER_WHITELIST.contains(pkgName) && isGoogleSigned(pkgName);
    }

    private boolean isCarUi() {
        return (this.mContext.getResources().getConfiguration().uiMode & 15) == 3;
    }

    private boolean isPlatformSigned(String pkgName) {
        PackageInfo packageInfo;
        PackageInfo packageInfo2 = getPackageInfo("android");
        return (packageInfo2 == null || packageInfo2.signatures == null || packageInfo2.signatures.length == 0 || (packageInfo = getPackageInfo(pkgName)) == null || packageInfo.signatures == null || packageInfo.signatures.length <= 0 || !packageInfo2.signatures[0].equals(packageInfo.signatures[0])) ? false : true;
    }

    private boolean isPartnerSHA1Fingerprint(String pkgName) {
        byte[][] bArr;
        boolean z;
        PackageInfo packageInfo = getPackageInfo(pkgName);
        if (packageInfo == null) {
            return false;
        }
        try {
            if (false) { throw (CertificateException) null; }
            try {
                try {
                    byte[] digest = MessageDigest.getInstance("SHA1").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(packageInfo.signatures[0].toByteArray()))).getEncoded());
                    for (byte[] bArr2 : ALL_PARTNER_PKGS) {
                        int i = 0;
                        while (true) {
                            if (i < bArr2.length) {
                                if (bArr2[i] == digest[i]) {
                                    i++;
                                } else {
                                    z = false;
                                    break;
                                }
                            } else {
                                z = true;
                                break;
                            }
                        }
                        if (z) {
                            return true;
                        }
                    }
                    String valueOf = String.valueOf(pkgName);
                    Log.w("WhitelistManager", valueOf.length() != 0 ? "No match. SHA1 for ".concat(valueOf) : new String("No match. SHA1 for "));
                    return false;
                } catch (NoSuchAlgorithmException e) {
                    Log.e("WhitelistManager", "NoSuchAlgorithmException");
                    return false;
                } catch (CertificateEncodingException e2) {
                    Log.e("WhitelistManager", "CertificateEncodingException");
                    return false;
                }
            } catch (CertificateException e3) {
                Log.e("WhitelistManager", "Certificate generation exception");
                return false;
            }
        } catch (CertificateException e4) {
            Log.e("WhitelistManager", "Missing CertificateFactory");
            return false;
        }
    }

    private PackageInfo getPackageInfo(String pkgName) {
        try {
            return this.mContext.getPackageManager().getPackageInfo(pkgName, 64);
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(pkgName).length() + 21);
            sb.append("Package ");
            sb.append(pkgName);
            sb.append(" is not found");
            Log.e("WhitelistManager", sb.toString());
            return null;
        }
    }

    private boolean isGoogleSigned(final String clientPkgName) {
        try {
            return this.mGoogleSignatureVerifier.isPackageGoogleSigned(this.mContext.getPackageManager(), clientPkgName);
        } catch (Exception e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(clientPkgName).length() + 67 + String.valueOf(valueOf).length());
            sb.append("Caught exception during Google cert check for package: ");
            sb.append(clientPkgName);
            sb.append(". Exception=");
            sb.append(valueOf);
            Log.e("WhitelistManager", sb.toString());
            return false;
        }
    }

    private boolean bypassCertificateCheck(String pkgName) {
        return pkgName.startsWith("com.google.android") || pkgName.equals("com.android.bluetooth");
    }

    private static String getDefaultWhitelistPackages(Context context) {
        StringBuilder sb = new StringBuilder();
        appendToWhitelist(sb, "com.google.android.projection.gearhead");
        appendToWhitelist(sb, "com.google.android.projection.bumblebee");
        appendToWhitelist(sb, "com.google.android.mediasimulator");
        appendToWhitelist(sb, "com.google.android.wearable.app");
        appendToWhitelist(sb, "com.google.android.music");
        appendToWhitelist(sb, "com.google.android.music.experimental.mediasessiondemo");
        appendToWhitelist(sb, "com.android.bluetooth");
        appendToWhitelist(sb, "com.vlingo.midas");
        appendToWhitelist(sb, "com.samsung.voiceserviceplatform");
        appendToWhitelist(sb, "com.sec.android.app.shealth");
        appendToWhitelist(sb, "com.sec.android.automotive.drivelink");
        appendToWhitelist(sb, "com.google.android.apps.chirp.home");
        appendToWhitelist(sb, "com.google.android.googlequicksearchbox");
        appendToWhitelist(sb, "com.runtastic.android");
        appendToWhitelist(sb, "com.runtastic.android.pro2");
        appendToWhitelist(sb, "com.android.car.media");
        appendToWhitelist(sb, "com.musixmatch.android.lyrify");
        appendToWhitelist(sb, "com.google.android.deskclock");
        appendToWhitelist(sb, "com.google.android.apps.gmm");
        appendToWhitelist(sb, "com.google.android.apps.gmm.fishfood");
        appendToWhitelist(sb, "com.google.android.apps.gmm.dev");
        appendToWhitelist(sb, "com.google.android.apps.gmm.qp");
        appendToWhitelist(sb, "com.google.android.apps.maps");
        if (Feature.get().isEntityBrowserEnabled(context)) {
            appendToWhitelist(sb, "com.samsung.android.app.spage");
        }
        return sb.toString();
    }

    private static void appendToWhitelist(final StringBuilder builder, final String pkg) {
        builder.append(pkg);
        builder.append(",");
    }
}
