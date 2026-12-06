package com.google.android.music.cloudclient.signup;

import android.text.TextUtils;
import android.util.Log;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupAcquireLinkDetailsTemplateJson extends GenericJson {
    @Key("service_provider")
    public int acquireServiceProvider;
    @Key("details")
    public AcquireLinkDetailsJson mAcquireLinkDetails;
    @Key("type")
    public int mAcquireLinkType;

    /* loaded from: classes.dex */
    public static class AcquireLinkDetailsJson extends GenericJson {
        @Key("fopless")
        public SignupFoplessOfferDetailsTemplateJson mFoplessOfferDetails;
        @Key("purchase")
        public SignupPurchaseOfferDetailsTemplateJson mPurchaseOfferDetails;
    }

    public boolean isValid() {
        AcquireLinkDetailsJson acquireLinkDetailsJson = this.mAcquireLinkDetails;
        if (acquireLinkDetailsJson == null) {
            return false;
        }
        int i = this.mAcquireLinkType;
        if (i == 1) {
            if (acquireLinkDetailsJson.mPurchaseOfferDetails == null) {
                Log.e("AcquireLinkDetails", "purchase offer is missing");
                return false;
            } else if (this.mAcquireLinkDetails.mPurchaseOfferDetails.isValid()) {
                return true;
            } else {
                Log.e("AcquireLinkDetails", "purchase offer missing docId");
                return false;
            }
        } else if (i == 2) {
            if (acquireLinkDetailsJson.mFoplessOfferDetails == null) {
                Log.e("AcquireLinkDetails", "fopless offer is missing");
                return false;
            } else if (TextUtils.isEmpty(this.mAcquireLinkDetails.mFoplessOfferDetails.mFoplessOfferId)) {
                Log.e("AcquireLinkDetails", "fopless offer has no offer Id");
                return false;
            } else {
                return true;
            }
        } else {
            StringBuilder sb = new StringBuilder(43);
            sb.append("unsupported acquire link type : ");
            sb.append(i);
            Log.e("AcquireLinkDetails", sb.toString());
            return false;
        }
    }
}
