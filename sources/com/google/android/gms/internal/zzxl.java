package com.google.android.gms.internal;

import android.text.TextUtils;
import com.google.android.gms.common.images.WebImage;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class zzxl {
    private static final String zzaHH;
    private static final zzxg zzaxG = new zzxg("MetadataUtils");
    private static final String[] zzaHG = {"Z", "+hh", "+hhmm", "+hh:mm"};

    static {
        String valueOf = String.valueOf("yyyyMMdd'T'HHmmss");
        String valueOf2 = String.valueOf(zzaHG[0]);
        zzaHH = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public static void zza(List<WebImage> list, JSONObject jSONObject) {
        try {
            list.clear();
            JSONArray jSONArray = jSONObject.getJSONArray("images");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    list.add(new WebImage(jSONArray.getJSONObject(i)));
                } catch (IllegalArgumentException e) {
                }
            }
        } catch (JSONException e2) {
        }
    }

    public static void zza(JSONObject jSONObject, List<WebImage> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (WebImage webImage : list) {
            jSONArray.put(webImage.toJson());
        }
        try {
            jSONObject.put("images", jSONArray);
        } catch (JSONException e) {
        }
    }

    public static Calendar zzcB(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            zzaxG.zzb("Input string is empty or null", new Object[0]);
            return null;
        }
        String zzcC = zzcC(str);
        if (TextUtils.isEmpty(zzcC)) {
            zzaxG.zzb("Invalid date format", new Object[0]);
            return null;
        }
        String zzcD = zzcD(str);
        if (TextUtils.isEmpty(zzcD)) {
            str2 = "yyyyMMdd";
        } else {
            String valueOf = String.valueOf(zzcC);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(zzcD).length());
            sb.append(valueOf);
            sb.append("T");
            sb.append(zzcD);
            zzcC = sb.toString();
            str2 = zzcD.length() == "HHmmss".length() ? "yyyyMMdd'T'HHmmss" : zzaHH;
        }
        Calendar gregorianCalendar = GregorianCalendar.getInstance();
        try {
            gregorianCalendar.setTime(new SimpleDateFormat(str2).parse(zzcC));
            return gregorianCalendar;
        } catch (ParseException e) {
            zzaxG.zzb("Error parsing string: %s", e.getMessage());
            return null;
        }
    }

    private static String zzcC(String str) {
        if (TextUtils.isEmpty(str)) {
            zzaxG.zzb("Input string is empty or null", new Object[0]);
            return null;
        }
        try {
            return str.substring(0, "yyyyMMdd".length());
        } catch (IndexOutOfBoundsException e) {
            zzaxG.zze("Error extracting the date: %s", e.getMessage());
            return null;
        }
    }

    private static String zzcD(String str) {
        if (TextUtils.isEmpty(str)) {
            zzaxG.zzb("string is empty or null", new Object[0]);
            return null;
        }
        int indexOf = str.indexOf(84);
        int i = indexOf + 1;
        if (indexOf != "yyyyMMdd".length()) {
            zzaxG.zzb("T delimeter is not found", new Object[0]);
            return null;
        }
        try {
            String substring = str.substring(i);
            if (substring.length() == "HHmmss".length()) {
                return substring;
            }
            char charAt = substring.charAt("HHmmss".length());
            if (charAt != '+' && charAt != '-') {
                if (charAt == 'Z' && substring.length() == "HHmmss".length() + zzaHG[0].length()) {
                    String valueOf = String.valueOf(substring.substring(0, substring.length() - 1));
                    String valueOf2 = String.valueOf("+0000");
                    return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                }
                return null;
            } else if (zzcE(substring)) {
                return substring.replaceAll("([\\+\\-]\\d\\d):(\\d\\d)", "$1$2");
            }
            return null;
        } catch (IndexOutOfBoundsException e) {
            zzaxG.zzb("Error extracting the time substring: %s", e.getMessage());
            return null;
        }
    }

    private static boolean zzcE(String str) {
        int length = str.length();
        int length2 = "HHmmss".length();
        return length == zzaHG[1].length() + length2 || length == zzaHG[2].length() + length2 || length == length2 + zzaHG[3].length();
    }
}
