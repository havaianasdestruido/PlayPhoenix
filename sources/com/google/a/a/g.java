package com.google.a.a;

import android.content.Context;
import android.net.Uri;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class g {
    private static final String[] e = {"/aclk", "/pcs/click"};

    /* renamed from: a  reason: collision with root package name */
    private String f25a = "googleads.g.doubleclick.net";
    private String b = "/pagead/ads";
    private String c = "ad.doubleclick.net";
    private String[] d = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
    private c f;

    public g(c cVar) {
        this.f = cVar;
    }

    public boolean a(Uri uri) {
        if (uri == null) {
            throw null;
        }
        try {
            return uri.getHost().equals(this.c);
        } catch (NullPointerException e2) {
            return false;
        }
    }

    public boolean b(Uri uri) {
        if (uri == null) {
            throw null;
        }
        try {
            String host = uri.getHost();
            for (String str : this.d) {
                if (host.endsWith(str)) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException e2) {
            return false;
        }
    }

    public Uri a(Uri uri, Context context) throws h {
        return a(uri, context, null, false);
    }

    private Uri a(Uri uri, String str, String str2) throws UnsupportedOperationException {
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

    private Uri b(Uri uri, String str, String str2) {
        String uri2 = uri.toString();
        int indexOf = uri2.indexOf(";adurl");
        if (indexOf != -1) {
            int i = indexOf + 1;
            return Uri.parse(uri2.substring(0, i) + str + "=" + str2 + ";" + uri2.substring(i));
        }
        String encodedPath = uri.getEncodedPath();
        int indexOf2 = uri2.indexOf(encodedPath);
        return Uri.parse(uri2.substring(0, encodedPath.length() + indexOf2) + ";" + str + "=" + str2 + ";" + uri2.substring(indexOf2 + encodedPath.length()));
    }

    private Uri a(Uri uri, Context context, String str, boolean z) throws h {
        String a2;
        try {
            boolean a3 = a(uri);
            if (a3) {
                if (uri.toString().contains("dc_ms=")) {
                    throw new h("Parameter already exists: dc_ms");
                }
            } else if (uri.getQueryParameter("ms") != null) {
                throw new h("Query parameter already exists: ms");
            }
            if (z) {
                a2 = this.f.a(context, str);
            } else {
                a2 = this.f.a(context);
            }
            if (a3) {
                return b(uri, "dc_ms", a2);
            }
            return a(uri, "ms", a2);
        } catch (UnsupportedOperationException e2) {
            throw new h("Provided Uri is not in a valid state");
        }
    }
}
