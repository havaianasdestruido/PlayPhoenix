package com.google.android.music.cloudclient.signup;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupOfferDualSharedTemplateJson extends GenericJson {
    @Key("continue_1")
    public SignupLinkDetailsTemplateJson mLinkDetails_continue_1;
    @Key("continue_2")
    public SignupLinkDetailsTemplateJson mLinkDetails_continue_2;
    @Key("decline")
    public SignupLinkDetailsTemplateJson mLinkDetails_decline;
    @Key("header")
    public SignupOfferTemplateHeaderTemplateJson mOfferHeader;
    @Key("offer_messages")
    public SignupOfferMessagesTemplateJson mOfferMessages;

    public boolean hasValidLinkDetails() {
        SignupLinkDetailsTemplateJson signupLinkDetailsTemplateJson;
        SignupLinkDetailsTemplateJson signupLinkDetailsTemplateJson2;
        SignupLinkDetailsTemplateJson signupLinkDetailsTemplateJson3 = this.mLinkDetails_continue_1;
        return signupLinkDetailsTemplateJson3 != null && signupLinkDetailsTemplateJson3.isValid() && (signupLinkDetailsTemplateJson = this.mLinkDetails_continue_2) != null && signupLinkDetailsTemplateJson.isValid() && (signupLinkDetailsTemplateJson2 = this.mLinkDetails_decline) != null && signupLinkDetailsTemplateJson2.isValid();
    }
}
