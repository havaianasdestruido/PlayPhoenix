package com.google.android.music.cloudclient.signup;

import com.google.android.music.R;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupOfferListItemDetailsTemplateJson extends GenericJson {
    @Key("icon")
    private int icon;
    @Key("is_header")
    public boolean isHeader;
    @Key("text")
    public String text;

    public boolean showIcon() {
        return this.icon != 0;
    }

    public int getIconResourceId() {
        int i = this.icon;
        if (i != 1) {
            if (i == 2) {
                return R.drawable.ic_family_24dp;
            }
            return R.drawable.ic_music_note_black;
        }
        return R.drawable.ic_music_note_black;
    }
}
