package com.google.ads.interactivemedia.v3.impl.data;

import android.util.Log;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class j {
    public String adBreakTime;
    public List<Float> adCuePoints;
    public b adData;
    public long adTimeUpdateMs;
    public String adUiStyle;
    public double bufferedTime;
    public Map<String, CompanionData> companions;
    public double currentTime;
    public double duration;
    public int errorCode;
    public String errorMessage;
    public String eventId;
    public String innerError;
    public SortedSet<Float> internalCuePoints;
    public String ln;
    public a logData;
    public String m;
    public String minutes;
    public boolean monitorAppLifecycle;
    public String n;
    public String queryId;
    public String seconds;
    public String streamUrl;
    public String translation;
    public String vastEvent;
    public String videoUrl;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public class a {
        public int errorCode;
        public String errorMessage;
        public String innerError;
        public String type;

        public a() {
        }

        public Map<String, String> constructMap() {
            HashMap hashMap = new HashMap();
            hashMap.put("type", this.type);
            hashMap.put("errorCode", String.valueOf(this.errorCode));
            hashMap.put("errorMessage", this.errorMessage);
            String str = this.innerError;
            if (str != null) {
                hashMap.put("innerError", str);
            }
            return hashMap;
        }

        public String toString() {
            return String.format("Log[type=%s, errorCode=%s, errorMessage=%s, innerError=%s]", this.type, Integer.valueOf(this.errorCode), this.errorMessage, this.innerError);
        }
    }

    public boolean equals(Object obj) {
        return a1.a.a.a.a2.b.a(this, obj, new String[0]);
    }

    public int hashCode() {
        return a1.a.a.a.a2.c.a(this, new String[0]);
    }

    public String toString() {
        Field[] fields;
        StringBuilder sb = new StringBuilder();
        sb.append("JavaScriptMsgData[");
        for (Field field : j.class.getFields()) {
            try {
                Object obj = field.get(this);
                sb.append(field.getName());
                sb.append(":");
                sb.append(obj);
                sb.append(",");
            } catch (IllegalAccessException e) {
                Log.e("IMASDK", "IllegalAccessException occurred", e);
            } catch (IllegalArgumentException e2) {
                Log.e("IMASDK", "IllegalArgumentException occurred", e2);
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
