package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Log;
import com.android.apksig.SourceStampVerifier;
import com.google.android.gms.common.GoogleSourceStamps;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class GoogleSourceStampsChecker {
    private final Context context;
    private final long minPackageVersionWithStamp;
    private final String packageName;
    private SourceStampVerifier testingSourceStampVerifier;

    public GoogleSourceStampsChecker(Context context, String str, long j) {
        this.context = context;
        this.packageName = str;
        this.minPackageVersionWithStamp = j;
    }

    private static byte[] certificateToBytes(X509Certificate x509Certificate) {
        try {
            return x509Certificate.getEncoded();
        } catch (CertificateEncodingException e) {
            Log.w("GoogleSourceStampsChkr", "Unable to encode certificate", e);
            return null;
        }
    }

    private static boolean doesStampMatch(ImmutableList<X509Certificate> immutableList, ImmutableList<GoogleSourceStamps.SourceStamp> immutableList2) {
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            byte[] certificateToBytes = certificateToBytes(immutableList.get(i));
            if (certificateToBytes == null) {
                Log.w("GoogleSourceStampsChkr", "Unable to encode stamp from X509Certificate");
            } else {
                int size2 = immutableList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    int i3 = i2 + 1;
                    if (Arrays.equals(certificateToBytes, immutableList2.get(i2).getBytes())) {
                        return true;
                    }
                    i2 = i3;
                }
                continue;
            }
        }
        return false;
    }

    private ImmutableList<X509Certificate> getAllStampCertificates(SourceStampVerifier.Result.SourceStampInfo sourceStampInfo) {
        return (sourceStampInfo.getCertificatesInLineage() == null || sourceStampInfo.getCertificatesInLineage().isEmpty()) ? sourceStampInfo.getCertificate() != null ? ImmutableList.of(sourceStampInfo.getCertificate()) : ImmutableList.of() : ImmutableList.copyOf((Collection) sourceStampInfo.getCertificatesInLineage());
    }

    private static long getApkVersionCode(Context context, String str) {
        PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo(str, 0);
        if (packageInfo == null) {
            return Long.MAX_VALUE;
        }
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }

    private static SourceStampVerifier getSourceStampVerifierForPackage(Context context, String str) {
        return new SourceStampVerifier.Builder(new File(Wrappers.packageManager(context).getApplicationInfo(str, 0).sourceDir)).setMinCheckedPlatformVersion(Build.VERSION.SDK_INT).setMaxCheckedPlatformVersion(Build.VERSION.SDK_INT).build();
    }

    private static GoogleSourceStampsResult verifyCertsMatch(SourceStampVerifier.Result result, byte[] bArr, ImmutableList<X509Certificate> immutableList) {
        List<SourceStampVerifier.Result.SignerInfo> v2SchemeSigners;
        String str;
        if (bArr == null) {
            str = "Cannot retrieve certificate from platform.";
        } else if (result.getV2SchemeSigners().size() > 1 || result.getV3SchemeSigners().size() > 1) {
            return GoogleSourceStampsResult.multipleSignersInvalid(immutableList);
        } else {
            if (!result.getV3SchemeSigners().isEmpty()) {
                v2SchemeSigners = result.getV3SchemeSigners();
            } else if (result.getV2SchemeSigners().isEmpty()) {
                return GoogleSourceStampsResult.apkNotSigned(immutableList);
            } else {
                v2SchemeSigners = result.getV2SchemeSigners();
            }
            byte[] certificateToBytes = certificateToBytes(v2SchemeSigners.get(0).getSigningCertificate());
            if (certificateToBytes != null) {
                return Arrays.equals(certificateToBytes, bArr) ? GoogleSourceStampsResult.allowed(immutableList) : GoogleSourceStampsResult.signingCertMismatch(immutableList);
            }
            str = "Signing cert cannot be encoded";
        }
        return GoogleSourceStampsResult.genericError(str, immutableList);
    }

    public GoogleSourceStampsResult isPackageSourceStamped() {
        if (getApkVersionCode(this.context, this.packageName) < this.minPackageVersionWithStamp) {
            return GoogleSourceStampsResult.versionTooLowStampNotChecked();
        }
        SourceStampVerifier sourceStampVerifier = this.testingSourceStampVerifier;
        if (sourceStampVerifier == null) {
            sourceStampVerifier = getSourceStampVerifierForPackage(this.context, this.packageName);
        }
        SourceStampVerifier.Result verifySourceStamp = sourceStampVerifier.verifySourceStamp();
        if (verifySourceStamp.isVerified()) {
            ImmutableList<X509Certificate> allStampCertificates = getAllStampCertificates(verifySourceStamp.getSourceStampInfo());
            return !doesStampMatch(allStampCertificates, GoogleSourceStamps.SOURCE_STAMP_LIST) ? GoogleSourceStampsResult.unknownStamp(allStampCertificates) : verifyCertsMatch(verifySourceStamp, AndroidUtilsLight.getNewestAvailablePackageCertificateRawBytes(this.context, this.packageName), allStampCertificates);
        }
        return GoogleSourceStampsResult.cannotVerify();
    }
}
