package com.google.android.music.cloudclient.signup;

import android.text.TextUtils;
import com.google.android.music.log.Log;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupLinkDetailsTemplateJson extends GenericJson {
    @Key("details")
    public SignupLinkDetailsJson mLinkDetails;
    @Key("display_details")
    public LinkDisplayDetailsJson mLinkDisplayDetails;
    @Key("type")
    public int mType;

    /* loaded from: classes.dex */
    public static class LinkDisplayDetailsJson extends GenericJson {
        @Key("backgroundColorRgbaHex")
        public String bgColorHex;
        @Key("extra_text")
        public List<String> mLinkExtraTexts;
        @Key("text")
        public String mLinkText;
        @Key("linkText")
        public SignupTextDetailsJson textDetails;
    }

    /* loaded from: classes.dex */
    public static class SignupLinkDetailsJson extends GenericJson {
        @Key("acquire")
        public SignupAcquireLinkDetailsTemplateJson mAcquireLinkDetails;
        @Key("homer")
        public SignupHomerLinkDetailsTemplateJson mHomerLinkDetails;
        @Key("template")
        public SignupTemplateLinkDetailsTemplateJson mTemplateLinkDetails;
        @Key("unicorn")
        public SignupUnicornLinkDetailsTemplateJson mUnicornLinkDetails;
    }

    public boolean isValid() {
        int i = this.mType;
        if (i == 1) {
            return true;
        }
        SignupLinkDetailsJson signupLinkDetailsJson = this.mLinkDetails;
        if (signupLinkDetailsJson == null) {
            return false;
        }
        if (i == 2) {
            if (signupLinkDetailsJson.mAcquireLinkDetails == null || !this.mLinkDetails.mAcquireLinkDetails.isValid()) {
                Log.e("LinkDetailsTemplate", "Acquired link details are missing");
                return false;
            }
            return true;
        } else if (i == 3) {
            if (signupLinkDetailsJson.mTemplateLinkDetails == null || TextUtils.isEmpty(this.mLinkDetails.mTemplateLinkDetails.mTemplateId)) {
                Log.e("LinkDetailsTemplate", "Template link details are missing");
                return false;
            }
            return true;
        } else if (i == 4) {
            if (signupLinkDetailsJson.mUnicornLinkDetails == null || TextUtils.isEmpty(this.mLinkDetails.mUnicornLinkDetails.mFamilySignupToken)) {
                Log.e("LinkDetailsTemplate", "Unicorn link details are missing");
                return false;
            }
            return true;
        } else if (i == 5) {
            if (signupLinkDetailsJson.mHomerLinkDetails == null || TextUtils.isEmpty(this.mLinkDetails.mHomerLinkDetails.mHomerUrl)) {
                Log.e("LinkDetailsTemplate", "Homer link details are missing");
                return false;
            }
            return true;
        } else {
            StringBuilder sb = new StringBuilder(42);
            sb.append("Unsupported signup link type : ");
            sb.append(i);
            Log.e("LinkDetailsTemplate", sb.toString());
            return false;
        }
    }
}
