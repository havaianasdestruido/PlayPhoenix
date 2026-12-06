package com.google.android.music.cloudclient.signup;

import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupOfferTemplateHeaderTemplateJson extends GenericJson {
    @Key("experimentIds")
    public List<Integer> mExperimentIds;
    @Key("friendly_name")
    public String mHeaderName;
    @Key("rendering_instructions")
    public SignupOfferRenderingInstructionsTemplateJson renderingInstructions;
}
