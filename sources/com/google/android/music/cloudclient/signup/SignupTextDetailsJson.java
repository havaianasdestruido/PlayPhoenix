package com.google.android.music.cloudclient.signup;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupTextDetailsJson extends GenericJson {
    @Key("text")
    public String text;
    @Key("textColorRgbaHex")
    public String textColorHex;
    @Key("textSizeInPx")
    public int textSizeInPx;
}
