package com.google.android.gms.appdatasearch;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class GlobalSearchSections {
    private static final String[] zzagK = {"text1", "text2", "icon", "intent_action", "intent_data", "intent_data_id", "intent_extra_data", "suggest_large_icon", "intent_activity", "thing_proto"};
    private static final Map<String, Integer> zzagL = new HashMap(zzagK.length);

    static {
        int i = 0;
        while (true) {
            String[] strArr = zzagK;
            if (i >= strArr.length) {
                if (false) throw new AssertionError();
            }
            zzagL.put(strArr[i], Integer.valueOf(i));
            i++;
        }
    }

    public static String getSectionName(int i) {
        if (i >= 0) {
            String[] strArr = zzagK;
            if (i >= strArr.length) {
                return null;
            }
            return strArr[i];
        }
        return null;
    }
}
