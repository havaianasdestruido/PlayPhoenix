package com.google.android.music.cloudclient.signup;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupOfferErrorTemplateJson extends GenericJson {
    @Key("error_message")
    public List<String> errorMessages;
    @Key("action")
    public SignupLinkDetailsTemplateJson linkDetails_action;
    @Key("cancel")
    public SignupLinkDetailsTemplateJson linkDetails_cancel;
    @Key("header")
    public SignupOfferTemplateHeaderTemplateJson offerHeader;

    public boolean hasValidErrorMessage() {
        List<String> list = this.errorMessages;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
