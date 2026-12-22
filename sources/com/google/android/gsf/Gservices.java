package com.google.android.gsf;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class Gservices {
    static HashMap<String, String> sCache;
    private static boolean sPreloaded;
    private static Object sVersionToken;
    public static final Uri CONTENT_URI = Uri.parse("content://com.google.android.gsf.gservices");
    public static final Uri CONTENT_PREFIX_URI = Uri.parse("content://com.google.android.gsf.gservices/prefix");
    public static final Pattern TRUE_PATTERN = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
    public static final Pattern FALSE_PATTERN = Pattern.compile("^(0|false|f|off|no|n)$", 2);
    private static final AtomicBoolean sInvalidateCache = new AtomicBoolean();
    static final HashMap<String, Boolean> sBooleanCache = new HashMap<>();
    static final HashMap<String, Integer> sIntCache = new HashMap<>();
    static final HashMap<String, Long> sLongCache = new HashMap<>();
    static final HashMap<String, Float> sFloatCache = new HashMap<>();
    static String[] sPreloadedPrefixes = new String[0];

    private static void ensureCacheInitializedLocked(ContentResolver contentResolver) {
        if (sCache == null) {
            sInvalidateCache.set(false);
            sCache = new HashMap<>();
            sVersionToken = new Object();
            sPreloaded = false;
            try {
                contentResolver.registerContentObserver(CONTENT_URI, true, new ContentObserver(null) { // from class: com.google.android.gsf.Gservices.1
                    @Override // android.database.ContentObserver
                    public void onChange(boolean z) {
                        Gservices.sInvalidateCache.set(true);
                    }
                });
            } catch (SecurityException unavailable) {
                Log.i("Gservices", "Gservices provider unavailable; using local defaults");
            }
        } else if (sInvalidateCache.getAndSet(false)) {
            sCache.clear();
            sBooleanCache.clear();
            sIntCache.clear();
            sLongCache.clear();
            sFloatCache.clear();
            sVersionToken = new Object();
            sPreloaded = false;
        }
    }

    public static String getString(ContentResolver contentResolver, String str, String str2) {
        synchronized (Gservices.class) {
            ensureCacheInitializedLocked(contentResolver);
            Object obj = sVersionToken;
            if (sCache.containsKey(str)) {
                String str3 = sCache.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
                return str3;
            }
            for (String str4 : sPreloadedPrefixes) {
                if (str.startsWith(str4)) {
                    if (!sPreloaded || sCache.isEmpty()) {
                        bulkCacheByPrefixLocked(contentResolver, sPreloadedPrefixes);
                        if (sCache.containsKey(str)) {
                            String str5 = sCache.get(str);
                            if (str5 == null) {
                                str5 = str2;
                            }
                            return str5;
                        }
                    }
                    return str2;
                }
            }
            Cursor query;
            try {
                query = contentResolver.query(CONTENT_URI, null, null, new String[]{str}, null);
            } catch (SecurityException unavailable) {
                return str2;
            }
            if (query == null) {
                return str2;
            }
            try {
                if (!query.moveToFirst()) {
                    putStringCache(obj, str, null);
                    if (query != null) {
                        query.close();
                    }
                    return str2;
                }
                String string = query.getString(1);
                if (string != null && string.equals(str2)) {
                    string = str2;
                }
                putStringCache(obj, str, string);
                if (string != null) {
                    str2 = string;
                }
                if (query != null) {
                    query.close();
                }
                return str2;
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
    }

    private static void putStringCache(Object obj, String str, String str2) {
        synchronized (Gservices.class) {
            if (obj == sVersionToken) {
                sCache.put(str, str2);
            }
        }
    }

    @Deprecated
    public static String getString(ContentResolver contentResolver, String str) {
        return getString(contentResolver, str, null);
    }

    public static int getInt(ContentResolver contentResolver, String str, int i) {
        Object versionToken = getVersionToken(contentResolver);
        Integer num = (Integer) getValue(sIntCache, str, Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        String string = getString(contentResolver, str);
        if (string != null) {
            try {
                int parseInt = Integer.parseInt(string);
                num = Integer.valueOf(parseInt);
                i = parseInt;
            } catch (NumberFormatException e) {
            }
        }
        putValueAndRemoveFromStringCache(versionToken, sIntCache, str, num);
        return i;
    }

    public static float getFloat(ContentResolver contentResolver, String str, float f) {
        Object versionToken = getVersionToken(contentResolver);
        Float f2 = (Float) getValue(sFloatCache, str, Float.valueOf(f));
        if (f2 != null) {
            return f2.floatValue();
        }
        String string = getString(contentResolver, str);
        if (string != null) {
            try {
                float parseFloat = Float.parseFloat(string);
                f2 = Float.valueOf(parseFloat);
                f = parseFloat;
            } catch (NumberFormatException e) {
            }
        }
        putValueAndRemoveFromStringCache(versionToken, sFloatCache, str, f2);
        return f;
    }

    public static long getLong(ContentResolver contentResolver, String str, long j) {
        Object versionToken = getVersionToken(contentResolver);
        Long l = (Long) getValue(sLongCache, str, Long.valueOf(j));
        if (l != null) {
            return l.longValue();
        }
        String string = getString(contentResolver, str);
        if (string != null) {
            try {
                long parseLong = Long.parseLong(string);
                l = Long.valueOf(parseLong);
                j = parseLong;
            } catch (NumberFormatException e) {
            }
        }
        putValueAndRemoveFromStringCache(versionToken, sLongCache, str, l);
        return j;
    }

    public static boolean getBoolean(ContentResolver contentResolver, String str, boolean z) {
        Object versionToken = getVersionToken(contentResolver);
        Boolean bool = (Boolean) getValue(sBooleanCache, str, Boolean.valueOf(z));
        if (bool != null) {
            return bool.booleanValue();
        }
        String string = getString(contentResolver, str);
        if (string != null && !string.equals("")) {
            if (TRUE_PATTERN.matcher(string).matches()) {
                z = true;
                bool = true;
            } else if (FALSE_PATTERN.matcher(string).matches()) {
                z = false;
                bool = false;
            } else {
                Log.w("Gservices", "attempt to read gservices key " + str + " (value \"" + string + "\") as boolean");
            }
        }
        putValueAndRemoveFromStringCache(versionToken, sBooleanCache, str, bool);
        return z;
    }

    public static Map<String, String> getStringsByPrefix(ContentResolver contentResolver, String... strArr) {
        Cursor query;
        try {
            query = contentResolver.query(CONTENT_PREFIX_URI, null, null, strArr, null);
        } catch (SecurityException unavailable) {
            Log.i("Gservices", "Gservices provider unavailable; skipping remote configuration preload");
            return new TreeMap();
        }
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

    public static void bulkCacheByPrefix(ContentResolver contentResolver, String... strArr) {
        if (strArr.length == 0) {
            return;
        }
        synchronized (Gservices.class) {
            ensureCacheInitializedLocked(contentResolver);
            String[] addNewPrefixesLocked = addNewPrefixesLocked(strArr);
            if (sPreloaded && !sCache.isEmpty()) {
                if (addNewPrefixesLocked.length != 0) {
                    bulkCacheByPrefixLocked(contentResolver, addNewPrefixesLocked);
                }
            }
            bulkCacheByPrefixLocked(contentResolver, sPreloadedPrefixes);
        }
    }

    private static String[] addNewPrefixesLocked(String[] strArr) {
        HashSet hashSet = new HashSet((((sPreloadedPrefixes.length + strArr.length) * 4) / 3) + 1);
        hashSet.addAll(Arrays.asList(sPreloadedPrefixes));
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (hashSet.add(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return new String[0];
        }
        sPreloadedPrefixes = (String[]) hashSet.toArray(new String[hashSet.size()]);
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static void bulkCacheByPrefixLocked(ContentResolver contentResolver, String[] strArr) {
        sCache.putAll(getStringsByPrefix(contentResolver, strArr));
        sPreloaded = true;
    }

    public static Object getVersionToken(ContentResolver contentResolver) {
        Object obj;
        synchronized (Gservices.class) {
            ensureCacheInitializedLocked(contentResolver);
            obj = sVersionToken;
        }
        return obj;
    }

    private static <T> T getValue(HashMap<String, T> hashMap, String str, T t) {
        synchronized (Gservices.class) {
            if (hashMap.containsKey(str)) {
                T t2 = hashMap.get(str);
                if (t2 == null) {
                    t2 = t;
                }
                return t2;
            }
            return null;
        }
    }

    private static <T> void putValueAndRemoveFromStringCache(Object obj, HashMap<String, T> hashMap, String str, T t) {
        synchronized (Gservices.class) {
            if (obj == sVersionToken) {
                hashMap.put(str, t);
                sCache.remove(str);
            }
        }
    }
}
