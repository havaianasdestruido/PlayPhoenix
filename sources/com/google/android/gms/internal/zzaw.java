package com.google.android.gms.internal;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes.dex */
public class zzaw {
    private static final String[] zzqb = {"/aclk", "/pcs/click"};
    private String zzpX = "googleads.g.doubleclick.net";
    private String zzpY = "/pagead/ads";
    private String zzpZ = "ad.doubleclick.net";
    private String[] zzqa = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
    private zzar zzqc;

    public zzaw(zzar zzarVar) {
        this.zzqc = zzarVar;
    }

    private Uri zza(Uri uri, Context context, String str, boolean z, View view) throws zzax {
        try {
            boolean zzb = zzb(uri);
            if (zzb) {
                if (uri.toString().contains("dc_ms=")) {
                    throw new zzax("Parameter already exists: dc_ms");
                }
            } else if (uri.getQueryParameter("ms") != null) {
                throw new zzax("Query parameter already exists: ms");
            }
            String zza = z ? this.zzqc.zza(context, str, view) : this.zzqc.zzb(context);
            return zzb ? zzb(uri, "dc_ms", zza) : zza(uri, "ms", zza);
        } catch (UnsupportedOperationException e) {
            throw new zzax("Provided Uri is not in a valid state");
        }
    }

    private Uri zza(Uri uri, String str, String str2) throws UnsupportedOperationException {
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf("&adurl");
        if (indexOf == -1) {
            indexOf = uri2.indexOf("?adurl");
        }
        if (indexOf != -1) {
            int i = indexOf + 1;
            return Uri.parse(uri2.substring(0, i) + str + "=" + str2 + "&" + uri2.substring(i));
        }
        return uri.buildUpon().appendQueryParameter(str, str2).build();
    }

    private Uri zzb(Uri uri, String str, String str2) {
        String encodedPath = null;
        String str3;
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf(";adurl");
        if (indexOf != -1) {
            int i = indexOf + 1;
            str3 = uri2.substring(0, i) + str + "=" + str2 + ";" + uri2.substring(i);
        } else {
            int indexOf2 = uri2.indexOf(uri.getEncodedPath());
            str3 = uri2.substring(0, encodedPath.length() + indexOf2) + ";" + str + "=" + str2 + ";" + uri2.substring(indexOf2 + encodedPath.length());
        }
        return Uri.parse(str3);
    }

    public void addTouchEvent(MotionEvent motionEvent) {
        this.zzqc.addTouchEvent(motionEvent);
    }

    public boolean isGoogleAdUrl(Uri uri) {
        if (uri != null) {
            try {
                String host = uri.getHost();
                for (String str : this.zzqa) {
                    if (host.endsWith(str)) {
                        return true;
                    }
                }
                return false;
            } catch (NullPointerException e) {
                return false;
            }
        }
        throw null;
    }

    public void setAdSenseDomainAndPath(String str, String str2) {
        this.zzpX = str;
        this.zzpY = str2;
    }

    public void setGoogleAdUrlSuffixes(String str) {
        this.zzqa = str.split(",");
    }

    public zzar zzS() {
        return this.zzqc;
    }

    public Uri zza(Uri uri, Context context) throws zzax {
        return zza(uri, context, null, false, null);
    }

    public Uri zza(Uri uri, Context context, View view) throws zzax {
        try {
            return zza(uri, context, uri.getQueryParameter("ai"), true, view);
        } catch (UnsupportedOperationException e) {
            throw new zzax("Provided Uri is not in a valid state");
        }
    }

    public boolean zza(Uri uri) {
        if (uri != null) {
            try {
                if (uri.getHost().equals(this.zzpX)) {
                    return uri.getPath().equals(this.zzpY);
                }
                return false;
            } catch (NullPointerException e) {
                return false;
            }
        }
        throw null;
    }

    @Deprecated
    public Uri zzb(Uri uri, Context context) throws zzax {
        return zza(uri, context, (View) null);
    }

    public boolean zzb(Uri uri) {
        if (uri != null) {
            try {
                return uri.getHost().equals(this.zzpZ);
            } catch (NullPointerException e) {
                return false;
            }
        }
        throw null;
    }

    public boolean zzc(Uri uri) {
        if (isGoogleAdUrl(uri)) {
            for (String str : zzqb) {
                if (uri.getPath().endsWith(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
