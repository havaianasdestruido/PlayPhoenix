package com.google.android.music.cloudclient.signup;

import com.google.android.music.cloudclient.ImageRefJson;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupOfferRenderingInstructionsTemplateJson extends GenericJson {
    @Key("background_color_hex_string")
    public String backgroundColor;
    @Key("background_color_override")
    public SignupOfferRenderingInstructionsBackgroundColorOverrideJson backgroundOverride;
    @Key("backgroundImageRef")
    public ImageRefJson bgImageRef;
    @Key("image_ref")
    public ImageRefJson imageRef;
}
