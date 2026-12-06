package com.google.android.music.cloudclient.signup;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class SignupOfferRenderingInstructionsBackgroundColorOverrideGradientJson extends GenericJson {
    @Key("first_color_hex_string")
    public String firstColorHex;
    @Key("gradient_type")
    public int gradientType;
    @Key("second_color_hex_string")
    public String secondColorHex;

    public GradientDrawable.Orientation getGradientOrientation() {
        int i = this.gradientType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return GradientDrawable.Orientation.BL_TR;
                    }
                    return GradientDrawable.Orientation.LEFT_RIGHT;
                }
                return GradientDrawable.Orientation.TL_BR;
            }
            return GradientDrawable.Orientation.TOP_BOTTOM;
        }
        return GradientDrawable.Orientation.LEFT_RIGHT;
    }

    public int[] getColorArray() {
        int[] iArr = new int[2];
        try {
            iArr[0] = Color.parseColor(this.firstColorHex);
        } catch (IllegalArgumentException e) {
            String valueOf = String.valueOf(this.firstColorHex);
            Log.e("OverrideGradientJson", valueOf.length() != 0 ? "Unable to parse first color: ".concat(valueOf) : new String("Unable to parse first color: "));
        }
        try {
            iArr[1] = Color.parseColor(this.secondColorHex);
        } catch (IllegalArgumentException e2) {
            String valueOf2 = String.valueOf(this.secondColorHex);
            Log.e("OverrideGradientJson", valueOf2.length() != 0 ? "Unable to parse second color: ".concat(valueOf2) : new String("Unable to parse second color: "));
        }
        return iArr;
    }
}
