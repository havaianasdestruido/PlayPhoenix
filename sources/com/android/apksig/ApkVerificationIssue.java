package com.android.apksig;

/* loaded from: classes.dex */
public class ApkVerificationIssue {
    private final String mFormat = null;
    private final int mIssueId;
    private final Object[] mParams;

    public ApkVerificationIssue(int i, Object... objArr) {
        this.mIssueId = i;
        this.mParams = objArr;
    }

    public String toString() {
        String str = this.mFormat;
        if (str != null) {
            return String.format(str, this.mParams);
        }
        StringBuilder append = new StringBuilder("mIssueId: ").append(this.mIssueId);
        for (Object obj : this.mParams) {
            append.append(", ").append(obj.toString());
        }
        return append.toString();
    }
}
