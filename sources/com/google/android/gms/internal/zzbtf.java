package com.google.android.gms.internal;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class zzbtf {
    static HashMap<String, String> fV;
    private static Object fW;
    private static boolean fX;
    public static final Uri CONTENT_URI = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri fR = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern fS = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern fT = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    private static final AtomicBoolean fU = new AtomicBoolean();
    static String[] fY = new String[0];

    public static long getLong(ContentResolver contentResolver, String str, long j) {
        String string = getString(contentResolver, str);
        if (string != null) {
            try {
                return Long.parseLong(string);
            } catch (NumberFormatException e) {
                return j;
            }
        }
        return j;
    }

    @Deprecated
    public static String getString(ContentResolver contentResolver, String str) {
        return zza(contentResolver, str, (String) null);
    }

    public static String zza(ContentResolver contentResolver, String str, String str2) {
        synchronized (zzbtf.class) {
            zza(contentResolver);
            Object obj = fW;
            if (fV.containsKey(str)) {
                String str3 = fV.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
                return str3;
            }
            for (String str4 : fY) {
                if (str.startsWith(str4)) {
                    if (!fX || fV.isEmpty()) {
                        zzc(contentResolver, fY);
                        if (fV.containsKey(str)) {
                            String str5 = fV.get(str);
                            if (str5 == null) {
                                str5 = str2;
                            }
                            return str5;
                        }
                    }
                    return str2;
                }
            }
            Cursor query = contentResolver.query(CONTENT_URI, null, null, new String[]{str}, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String string = query.getString(1);
                        if (string != null && string.equals(str2)) {
                            string = str2;
                        }
                        zza(obj, str, string);
                        if (string != null) {
                            str2 = string;
                        }
                        return str2;
                    }
                } finally {
                    if (query != null) {
                        query.close();
                    }
                }
            }
            zza(obj, str, (String) null);
            if (query != null) {
                query.close();
            }
            return str2;
        }
    }

    public static Map<String, String> zza(ContentResolver contentResolver, String... strArr) {
        Cursor query = contentResolver.query(fR, null, null, strArr, null);
        TreeMap treeMap = new TreeMap();
        if (query == null) {
            return treeMap;
        }
        while (query.moveToNext()) {
            try {
                treeMap.put(query.getString(0), query.getString(1));
            } finally {
                query.close();
            }
        }
        return treeMap;
    }

    private static void zza(ContentResolver contentResolver) {
        if (fV == null) {
            fU.set(false);
            fV = new HashMap<>();
            fW = new Object();
            fX = false;
            contentResolver.registerContentObserver(CONTENT_URI, true, new ContentObserver(null) { // from class: com.google.android.gms.internal.zzbtf.1
                @Override // android.database.ContentObserver
                public void onChange(boolean z) {
                    zzbtf.fU.set(true);
                }
            });
        } else if (fU.getAndSet(false)) {
            fV.clear();
            fW = new Object();
            fX = false;
        }
    }

    private static void zza(Object obj, String str, String str2) {
        synchronized (zzbtf.class) {
            if (obj == fW) {
                fV.put(str, str2);
            }
        }
    }

    public static void zzb(ContentResolver contentResolver, String... strArr) {
        if (strArr.length == 0) {
            return;
        }
        synchronized (zzbtf.class) {
            zza(contentResolver);
            String[] zzn = zzn(strArr);
            if (fX && !fV.isEmpty()) {
                if (zzn.length != 0) {
                    zzc(contentResolver, zzn);
                }
            }
            zzc(contentResolver, fY);
        }
    }

    private static void zzc(ContentResolver contentResolver, String[] strArr) {
        fV.putAll(zza(contentResolver, strArr));
        fX = true;
    }

    private static String[] zzn(String[] strArr) {
        HashSet hashSet = new HashSet((((fY.length + strArr.length) * 4) / 3) + 1);
        hashSet.addAll(Arrays.asList(fY));
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (hashSet.add(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return new String[0];
        }
        fY = (String[]) hashSet.toArray(new String[hashSet.size()]);
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
