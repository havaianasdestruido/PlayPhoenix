package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.UserManager;
import android.support.v4.app.FragmentTransaction;
import android.util.Log;
import com.google.android.gms.common.GmsSignatureVerifier;
import com.google.android.gms.common.GoogleSourceStampsResult;
import com.google.android.gms.common.internal.BuildConstants;
import com.google.android.gms.common.internal.MetadataValueReader;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.GmsVersionParser;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class GooglePlayServicesUtilLight {
    @Deprecated
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = getGooglePlayServicesVersionCode();
    public static boolean sIsTestMode = false;
    public static boolean sTestIsUserBuild = false;
    private static boolean sIsTestKeys = false;
    static boolean sCachedFieldsPopulated = false;
    static final AtomicBoolean sCanceledAvailabilityNotification = new AtomicBoolean();
    private static final AtomicBoolean sUsingApkIndependentContext = new AtomicBoolean();
    private static boolean explicitlyVerifySourceStamp = false;

    static int checkPackages(Context context, boolean z, int i) {
        return checkPackages(context, z, i, null);
    }

    static int checkPackages(Context context, boolean z, int i, GmsSignatureVerifier gmsSignatureVerifier) {
        PackageInfo packageInfo;
        String concat;
        String valueOf;
        String str;
        Preconditions.checkArgument(i >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        if (z) {
            try {
                packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
            } catch (PackageManager.NameNotFoundException e) {
                concat = String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing.");
            }
        } else {
            packageInfo = null;
        }
        try {
            PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
            if (gmsSignatureVerifier == null) {
                GoogleSignatureVerifier googleSignatureVerifier = GoogleSignatureVerifier.getInstance(context);
                if (!googleSignatureVerifier.isGooglePublicSignedPackage(packageInfo2, true)) {
                    valueOf = String.valueOf(packageName);
                    str = " requires Google Play services, but their signature is invalid.";
                } else if (z && !googleSignatureVerifier.isGooglePublicSignedPackage((PackageInfo) Preconditions.checkNotNull(packageInfo), true)) {
                    valueOf = String.valueOf(packageName);
                    str = " requires Google Play Store, but its signature is invalid.";
                }
                concat = valueOf.concat(str);
                Log.w("GooglePlayServicesUtil", concat);
                return 9;
            }
            try {
                GmsSignatureVerifier.Result isGmsSignedAndStamped = gmsSignatureVerifier.isGmsSignedAndStamped(true);
                if (!isGmsSignedAndStamped.isAllowed()) {
                    logErrorMessage(packageName, "com.google.android.gms", isGmsSignedAndStamped);
                    return 9;
                } else if (z) {
                    GmsSignatureVerifier.Result isPlayStoreSignedAndStamped = gmsSignatureVerifier.isPlayStoreSignedAndStamped(true);
                    if (!isPlayStoreSignedAndStamped.isAllowed()) {
                        logErrorMessage(packageName, "com.android.vending", isPlayStoreSignedAndStamped);
                        return 9;
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
                return 1;
            }
            if (z && packageInfo != null && !packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                valueOf = String.valueOf(packageName);
                str = " requires Google Play Store, but its signature doesn't match that of Google Play services.";
                concat = valueOf.concat(str);
                Log.w("GooglePlayServicesUtil", concat);
                return 9;
            } else if (GmsVersionParser.parseBuildVersion(packageInfo2.versionCode) < GmsVersionParser.parseBuildVersion(i)) {
                Log.w("GooglePlayServicesUtil", new StringBuilder(String.valueOf(packageName).length() + 82).append("Google Play services out of date for ").append(packageName).append(".  Requires ").append(i).append(" but found ").append(packageInfo2.versionCode).toString());
                return 2;
            } else {
                ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                if (applicationInfo == null) {
                    try {
                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                    } catch (PackageManager.NameNotFoundException e3) {
                        Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e3);
                        return 1;
                    }
                }
                return !applicationInfo.enabled ? 3 : 0;
            }
        } catch (PackageManager.NameNotFoundException e4) {
            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
            return 1;
        }
    }

    @Deprecated
    public static String getErrorString(int i) {
        return ConnectionResult.getStatusString(i);
    }

    private static int getGooglePlayServicesVersionCode() {
        return 210790000;
    }

    public static Resources getRemoteResource(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    @Deprecated
    public static int isGooglePlayServicesAvailable(Context context, int i) {
        boolean z = false;
        if (BuildConstants.IS_PACKAGE_SIDE) {
            return 0;
        }
        try {
            context.getResources().getString(R$string.common_google_play_services_unknown_issue);
        } catch (Throwable th) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            verifyVersionDeclaredInAppMetadata(context);
        }
        if (!DeviceProperties.isWearableWithoutPlayStore(context) && !DeviceProperties.isIoT(context)) {
            z = true;
        }
        return verifySourceStamp() ? checkPackages(context, z, i, new GmsSignatureVerifier(context)) : checkPackages(context, z, i);
    }

    @Deprecated
    public static boolean isPlayServicesPossiblyUpdating(Context context, int i) {
        if (i == 18) {
            return true;
        }
        if (i == 1) {
            return isUninstalledAppPossiblyUpdating(context, "com.google.android.gms");
        }
        return false;
    }

    public static boolean isRestrictedUserProfile(Context context) {
        Bundle applicationRestrictions;
        return PlatformVersion.isAtLeastJellyBeanMR2() && (applicationRestrictions = ((UserManager) Preconditions.checkNotNull(context.getSystemService("user"))).getApplicationRestrictions(context.getPackageName())) != null && "true".equals(applicationRestrictions.getString("restricted_profile"));
    }

    static boolean isUninstalledAppPossiblyUpdating(Context context, String str) {
        boolean equals = str.equals("com.google.android.gms");
        if (equals && ClientLibraryUtils.isPackageSide()) {
            return false;
        }
        if (PlatformVersion.isAtLeastLollipop()) {
            try {
                for (PackageInstaller.SessionInfo sessionInfo : context.getPackageManager().getPackageInstaller().getAllSessions()) {
                    if (str.equals(sessionInfo.getAppPackageName())) {
                        return true;
                    }
                }
            } catch (Exception e) {
                return false;
            }
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, FragmentTransaction.TRANSIT_EXIT_MASK);
            return equals ? applicationInfo.enabled : applicationInfo.enabled && !isRestrictedUserProfile(context);
        } catch (PackageManager.NameNotFoundException e2) {
            return false;
        }
    }

    @Deprecated
    public static boolean isUserRecoverableError(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static void logErrorMessage(String str, String str2, GmsSignatureVerifier.Result result) {
        StringBuilder append;
        String str3;
        if (result.getSignatureStatus() == GmsSignatureVerifier.SignatureStatus.NOT_RECOGNIZED) {
            append = new StringBuilder(String.valueOf(str).length() + 41 + String.valueOf(str2).length()).append(str).append(" requires ").append(str2);
            str3 = ", but its signature is invalid.";
        } else if (result.getStampStatus() == GoogleSourceStampsResult.Status.NO_STAMP || result.getStampStatus() == GoogleSourceStampsResult.Status.UNKNOWN_STAMP) {
            append = new StringBuilder(String.valueOf(str).length() + 44 + String.valueOf(str2).length()).append(str).append(" requires ").append(str2);
            str3 = ", but its source stamp is invalid.";
        } else {
            append = new StringBuilder(String.valueOf(str).length() + 63 + String.valueOf(str2).length()).append(str).append(" requires ").append(str2);
            str3 = ", but there is a problem with its signature or stamp.";
        }
        Log.w("GooglePlayServicesUtil", append.append(str3).toString());
    }

    private static boolean verifySourceStamp() {
        return explicitlyVerifySourceStamp;
    }

    private static void verifyVersionDeclaredInAppMetadata(Context context) {
        if (sUsingApkIndependentContext.get()) {
            return;
        }
        int googlePlayServicesVersion = MetadataValueReader.getGooglePlayServicesVersion(context);
        if (googlePlayServicesVersion == 0) {
            throw new GooglePlayServicesMissingManifestValueException();
        }
        if (googlePlayServicesVersion != GOOGLE_PLAY_SERVICES_VERSION_CODE) {
            throw new GooglePlayServicesIncorrectManifestValueException(googlePlayServicesVersion);
        }
    }
}
