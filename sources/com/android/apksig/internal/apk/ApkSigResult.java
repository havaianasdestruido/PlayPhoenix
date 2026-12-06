package com.android.apksig.internal.apk;

import com.android.apksig.ApkVerificationIssue;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ApkSigResult {
    public final int signatureSchemeVersion;
    public boolean verified;
    public final List<ApkSignerInfo> mSigners = new ArrayList();
    private final List<ApkVerificationIssue> mWarnings = new ArrayList();
    private final List<ApkVerificationIssue> mErrors = new ArrayList();

    public ApkSigResult(int i) {
        this.signatureSchemeVersion = i;
    }

    public boolean containsErrors() {
        if (this.mErrors.isEmpty()) {
            if (this.mSigners.isEmpty()) {
                return false;
            }
            for (ApkSignerInfo apkSignerInfo : this.mSigners) {
                if (apkSignerInfo.containsErrors()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public boolean containsWarnings() {
        if (this.mWarnings.isEmpty()) {
            if (this.mSigners.isEmpty()) {
                return false;
            }
            for (ApkSignerInfo apkSignerInfo : this.mSigners) {
                if (apkSignerInfo.containsWarnings()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
