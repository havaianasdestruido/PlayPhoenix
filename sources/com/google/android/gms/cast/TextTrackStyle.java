package com.google.android.gms.cast;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.util.zzp;
import com.google.android.gms.internal.zzwy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TextTrackStyle extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<TextTrackStyle> CREATOR = new zzm();
    private int mBackgroundColor;
    String zzawR;
    private JSONObject zzawS;
    private float zzazN;
    private int zzazO;
    private int zzazP;
    private int zzazQ;
    private int zzazR;
    private int zzazS;
    private int zzazT;
    private String zzazU;
    private int zzazV;
    private int zzazW;

    public TextTrackStyle() {
        this(1.0f, 0, 0, -1, 0, -1, 0, 0, null, -1, -1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TextTrackStyle(float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, String str, int i8, int i9, String str2) {
        this.zzazN = f;
        this.zzazO = i;
        this.mBackgroundColor = i2;
        this.zzazP = i3;
        this.zzazQ = i4;
        this.zzazR = i5;
        this.zzazS = i6;
        this.zzazT = i7;
        this.zzazU = str;
        this.zzazV = i8;
        this.zzazW = i9;
        this.zzawR = str2;
        if (str2 == null) {
            this.zzawS = null;
            return;
        }
        try {
            this.zzawS = new JSONObject(this.zzawR);
        } catch (JSONException e) {
            this.zzawS = null;
            this.zzawR = null;
        }
    }

    private String zzaf(int i) {
        return String.format("#%02X%02X%02X%02X", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Integer.valueOf(Color.alpha(i)));
    }

    private int zzco(String str) {
        if (str != null && str.length() == 9 && str.charAt(0) == '#') {
            try {
                return Color.argb(Integer.parseInt(str.substring(7, 9), 16), Integer.parseInt(str.substring(1, 3), 16), Integer.parseInt(str.substring(3, 5), 16), Integer.parseInt(str.substring(5, 7), 16));
            } catch (NumberFormatException e) {
            }
        }
        return 0;
    }

    public boolean equals(Object obj) {
        JSONObject jSONObject;
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextTrackStyle) {
            TextTrackStyle textTrackStyle = (TextTrackStyle) obj;
            if ((this.zzawS == null) != (textTrackStyle.zzawS == null)) {
                return false;
            }
            JSONObject jSONObject2 = this.zzawS;
            return (jSONObject2 == null || (jSONObject = textTrackStyle.zzawS) == null || zzp.zze(jSONObject2, jSONObject)) && this.zzazN == textTrackStyle.zzazN && this.zzazO == textTrackStyle.zzazO && this.mBackgroundColor == textTrackStyle.mBackgroundColor && this.zzazP == textTrackStyle.zzazP && this.zzazQ == textTrackStyle.zzazQ && this.zzazR == textTrackStyle.zzazR && this.zzazT == textTrackStyle.zzazT && zzwy.zza(this.zzazU, textTrackStyle.zzazU) && this.zzazV == textTrackStyle.zzazV && this.zzazW == textTrackStyle.zzazW;
        }
        return false;
    }

    public int getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public int getEdgeColor() {
        return this.zzazQ;
    }

    public int getEdgeType() {
        return this.zzazP;
    }

    public String getFontFamily() {
        return this.zzazU;
    }

    public int getFontGenericFamily() {
        return this.zzazV;
    }

    public float getFontScale() {
        return this.zzazN;
    }

    public int getFontStyle() {
        return this.zzazW;
    }

    public int getForegroundColor() {
        return this.zzazO;
    }

    public int getWindowColor() {
        return this.zzazS;
    }

    public int getWindowCornerRadius() {
        return this.zzazT;
    }

    public int getWindowType() {
        return this.zzazR;
    }

    public int hashCode() {
        return zzaa.hashCode(Float.valueOf(this.zzazN), Integer.valueOf(this.zzazO), Integer.valueOf(this.mBackgroundColor), Integer.valueOf(this.zzazP), Integer.valueOf(this.zzazQ), Integer.valueOf(this.zzazR), Integer.valueOf(this.zzazS), Integer.valueOf(this.zzazT), this.zzazU, Integer.valueOf(this.zzazV), Integer.valueOf(this.zzazW), String.valueOf(this.zzawS));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dc A[Catch: JSONException -> 0x00eb, TryCatch #0 {JSONException -> 0x00eb, blocks: (B:3:0x0005, B:5:0x0011, B:6:0x001c, B:8:0x0020, B:9:0x002b, B:19:0x0042, B:24:0x0052, B:26:0x0056, B:27:0x0061, B:33:0x006f, B:36:0x007c, B:38:0x0080, B:39:0x008c, B:41:0x0090, B:42:0x0098, B:44:0x009c, B:45:0x00a3, B:50:0x00ad, B:57:0x00c3, B:65:0x00d2, B:69:0x00df, B:71:0x00e3, B:68:0x00dc, B:34:0x0075, B:35:0x0079, B:23:0x004f), top: B:75:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e3 A[Catch: JSONException -> 0x00eb, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00eb, blocks: (B:3:0x0005, B:5:0x0011, B:6:0x001c, B:8:0x0020, B:9:0x002b, B:19:0x0042, B:24:0x0052, B:26:0x0056, B:27:0x0061, B:33:0x006f, B:36:0x007c, B:38:0x0080, B:39:0x008c, B:41:0x0090, B:42:0x0098, B:44:0x009c, B:45:0x00a3, B:50:0x00ad, B:57:0x00c3, B:65:0x00d2, B:69:0x00df, B:71:0x00e3, B:68:0x00dc, B:34:0x0075, B:35:0x0079, B:23:0x004f), top: B:75:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject toJson() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.TextTrackStyle.toJson():org.json.JSONObject");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.zzawS;
        this.zzawR = jSONObject == null ? null : jSONObject.toString();
        zzm.zza(this, parcel, i);
    }

    public void zzn(JSONObject jSONObject) throws JSONException {
        int i;
        this.zzazN = (float) jSONObject.optDouble("fontScale", 1.0d);
        this.zzazO = zzco(jSONObject.optString("foregroundColor"));
        this.mBackgroundColor = zzco(jSONObject.optString("backgroundColor"));
        if (jSONObject.has("edgeType")) {
            String string = jSONObject.getString("edgeType");
            if ("NONE".equals(string)) {
                this.zzazP = 0;
            } else if ("OUTLINE".equals(string)) {
                this.zzazP = 1;
            } else if ("DROP_SHADOW".equals(string)) {
                this.zzazP = 2;
            } else if ("RAISED".equals(string)) {
                this.zzazP = 3;
            } else if ("DEPRESSED".equals(string)) {
                this.zzazP = 4;
            }
        }
        this.zzazQ = zzco(jSONObject.optString("edgeColor"));
        if (jSONObject.has("windowType")) {
            String string2 = jSONObject.getString("windowType");
            if ("NONE".equals(string2)) {
                this.zzazR = 0;
            } else if ("NORMAL".equals(string2)) {
                this.zzazR = 1;
            } else if ("ROUNDED_CORNERS".equals(string2)) {
                this.zzazR = 2;
            }
        }
        this.zzazS = zzco(jSONObject.optString("windowColor"));
        if (this.zzazR == 2) {
            this.zzazT = jSONObject.optInt("windowRoundedCornerRadius", 0);
        }
        this.zzazU = jSONObject.optString("fontFamily", null);
        if (jSONObject.has("fontGenericFamily")) {
            String string3 = jSONObject.getString("fontGenericFamily");
            if ("SANS_SERIF".equals(string3)) {
                this.zzazV = 0;
            } else if ("MONOSPACED_SANS_SERIF".equals(string3)) {
                this.zzazV = 1;
            } else if ("SERIF".equals(string3)) {
                this.zzazV = 2;
            } else if ("MONOSPACED_SERIF".equals(string3)) {
                this.zzazV = 3;
            } else if ("CASUAL".equals(string3)) {
                this.zzazV = 4;
            } else {
                if ("CURSIVE".equals(string3)) {
                    i = 5;
                } else {
                    i = "SMALL_CAPITALS".equals(string3) ? 6 : 6;
                }
                this.zzazV = i;
            }
        }
        if (jSONObject.has("fontStyle")) {
            String string4 = jSONObject.getString("fontStyle");
            if ("NORMAL".equals(string4)) {
                this.zzazW = 0;
            } else if ("BOLD".equals(string4)) {
                this.zzazW = 1;
            } else if ("ITALIC".equals(string4)) {
                this.zzazW = 2;
            } else if ("BOLD_ITALIC".equals(string4)) {
                this.zzazW = 3;
            }
        }
        this.zzawS = jSONObject.optJSONObject("customData");
    }
}
