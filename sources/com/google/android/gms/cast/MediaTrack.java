package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.util.zzp;
import com.google.android.gms.internal.zzwy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MediaTrack extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaTrack> CREATOR = new zzl();
    private long mId;
    private String mName;
    private String zzacN;
    private int zzahZ;
    String zzawR;
    private JSONObject zzawS;
    private String zzaym;
    private String zzayn;
    private int zzazb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaTrack(long j, int i, String str, String str2, String str3, String str4, int i2, String str5) {
        this.mId = j;
        this.zzahZ = i;
        this.zzaym = str;
        this.zzayn = str2;
        this.mName = str3;
        this.zzacN = str4;
        this.zzazb = i2;
        this.zzawR = str5;
        if (str5 == null) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaTrack(JSONObject jSONObject) throws JSONException {
        this(0L, 0, null, null, null, null, -1, null);
        zzn(jSONObject);
    }

    private void zzn(JSONObject jSONObject) throws JSONException {
        int i;
        this.mId = jSONObject.getLong("trackId");
        String string = jSONObject.getString("type");
        if ("TEXT".equals(string)) {
            this.zzahZ = 1;
        } else if ("AUDIO".equals(string)) {
            this.zzahZ = 2;
        } else if (!"VIDEO".equals(string)) {
            String valueOf = String.valueOf(string);
            throw new JSONException(valueOf.length() != 0 ? "invalid type: ".concat(valueOf) : new String("invalid type: "));
        } else {
            this.zzahZ = 3;
        }
        this.zzaym = jSONObject.optString("trackContentId", null);
        this.zzayn = jSONObject.optString("trackContentType", null);
        this.mName = jSONObject.optString("name", null);
        this.zzacN = jSONObject.optString("language", null);
        if (jSONObject.has("subtype")) {
            String string2 = jSONObject.getString("subtype");
            if ("SUBTITLES".equals(string2)) {
                this.zzazb = 1;
            } else if ("CAPTIONS".equals(string2)) {
                this.zzazb = 2;
            } else if ("DESCRIPTIONS".equals(string2)) {
                this.zzazb = 3;
            } else if ("CHAPTERS".equals(string2)) {
                i = 4;
            } else if (!"METADATA".equals(string2)) {
                String valueOf2 = String.valueOf(string2);
                throw new JSONException(valueOf2.length() != 0 ? "invalid subtype: ".concat(valueOf2) : new String("invalid subtype: "));
            } else {
                i = 5;
            }
            this.zzawS = jSONObject.optJSONObject("customData");
        }
        i = 0;
        this.zzazb = i;
        this.zzawS = jSONObject.optJSONObject("customData");
    }

    public boolean equals(Object obj) {
        JSONObject jSONObject;
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaTrack) {
            MediaTrack mediaTrack = (MediaTrack) obj;
            if ((this.zzawS == null) != (mediaTrack.zzawS == null)) {
                return false;
            }
            JSONObject jSONObject2 = this.zzawS;
            return (jSONObject2 == null || (jSONObject = mediaTrack.zzawS) == null || zzp.zze(jSONObject2, jSONObject)) && this.mId == mediaTrack.mId && this.zzahZ == mediaTrack.zzahZ && zzwy.zza(this.zzaym, mediaTrack.zzaym) && zzwy.zza(this.zzayn, mediaTrack.zzayn) && zzwy.zza(this.mName, mediaTrack.mName) && zzwy.zza(this.zzacN, mediaTrack.zzacN) && this.zzazb == mediaTrack.zzazb;
        }
        return false;
    }

    public String getContentId() {
        return this.zzaym;
    }

    public String getContentType() {
        return this.zzayn;
    }

    public long getId() {
        return this.mId;
    }

    public String getLanguage() {
        return this.zzacN;
    }

    public String getName() {
        return this.mName;
    }

    public int getSubtype() {
        return this.zzazb;
    }

    public int getType() {
        return this.zzahZ;
    }

    public int hashCode() {
        return zzaa.hashCode(Long.valueOf(this.mId), Integer.valueOf(this.zzahZ), this.zzaym, this.zzayn, this.mName, this.zzacN, Integer.valueOf(this.zzazb), String.valueOf(this.zzawS));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a A[Catch: JSONException -> 0x0085, TryCatch #0 {JSONException -> 0x0085, blocks: (B:3:0x0005, B:10:0x001c, B:13:0x0026, B:15:0x002a, B:16:0x0031, B:18:0x0035, B:19:0x003c, B:21:0x0040, B:22:0x0047, B:24:0x004f, B:25:0x0056, B:36:0x0069, B:41:0x0079, B:43:0x007d), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035 A[Catch: JSONException -> 0x0085, TryCatch #0 {JSONException -> 0x0085, blocks: (B:3:0x0005, B:10:0x001c, B:13:0x0026, B:15:0x002a, B:16:0x0031, B:18:0x0035, B:19:0x003c, B:21:0x0040, B:22:0x0047, B:24:0x004f, B:25:0x0056, B:36:0x0069, B:41:0x0079, B:43:0x007d), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[Catch: JSONException -> 0x0085, TryCatch #0 {JSONException -> 0x0085, blocks: (B:3:0x0005, B:10:0x001c, B:13:0x0026, B:15:0x002a, B:16:0x0031, B:18:0x0035, B:19:0x003c, B:21:0x0040, B:22:0x0047, B:24:0x004f, B:25:0x0056, B:36:0x0069, B:41:0x0079, B:43:0x007d), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[Catch: JSONException -> 0x0085, TryCatch #0 {JSONException -> 0x0085, blocks: (B:3:0x0005, B:10:0x001c, B:13:0x0026, B:15:0x002a, B:16:0x0031, B:18:0x0035, B:19:0x003c, B:21:0x0040, B:22:0x0047, B:24:0x004f, B:25:0x0056, B:36:0x0069, B:41:0x0079, B:43:0x007d), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d A[Catch: JSONException -> 0x0085, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0085, blocks: (B:3:0x0005, B:10:0x001c, B:13:0x0026, B:15:0x002a, B:16:0x0031, B:18:0x0035, B:19:0x003c, B:21:0x0040, B:22:0x0047, B:24:0x004f, B:25:0x0056, B:36:0x0069, B:41:0x0079, B:43:0x007d), top: B:47:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject toJson() {
        /*
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "trackId"
            long r2 = r6.mId     // Catch: org.json.JSONException -> L85
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L85
            int r1 = r6.zzahZ     // Catch: org.json.JSONException -> L85
            r2 = 3
            r3 = 2
            r4 = 1
            java.lang.String r5 = "type"
            if (r1 == r4) goto L23
            if (r1 == r3) goto L20
            if (r1 == r2) goto L1a
            goto L26
        L1a:
            java.lang.String r1 = "VIDEO"
        L1c:
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L85
            goto L26
        L20:
            java.lang.String r1 = "AUDIO"
            goto L1c
        L23:
            java.lang.String r1 = "TEXT"
            goto L1c
        L26:
            java.lang.String r1 = r6.zzaym     // Catch: org.json.JSONException -> L85
            if (r1 == 0) goto L31
            java.lang.String r1 = "trackContentId"
            java.lang.String r5 = r6.zzaym     // Catch: org.json.JSONException -> L85
            r0.put(r1, r5)     // Catch: org.json.JSONException -> L85
        L31:
            java.lang.String r1 = r6.zzayn     // Catch: org.json.JSONException -> L85
            if (r1 == 0) goto L3c
            java.lang.String r1 = "trackContentType"
            java.lang.String r5 = r6.zzayn     // Catch: org.json.JSONException -> L85
            r0.put(r1, r5)     // Catch: org.json.JSONException -> L85
        L3c:
            java.lang.String r1 = r6.mName     // Catch: org.json.JSONException -> L85
            if (r1 == 0) goto L47
            java.lang.String r1 = "name"
            java.lang.String r5 = r6.mName     // Catch: org.json.JSONException -> L85
            r0.put(r1, r5)     // Catch: org.json.JSONException -> L85
        L47:
            java.lang.String r1 = r6.zzacN     // Catch: org.json.JSONException -> L85
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> L85
            if (r1 != 0) goto L56
            java.lang.String r1 = "language"
            java.lang.String r5 = r6.zzacN     // Catch: org.json.JSONException -> L85
            r0.put(r1, r5)     // Catch: org.json.JSONException -> L85
        L56:
            int r1 = r6.zzazb     // Catch: org.json.JSONException -> L85
            java.lang.String r5 = "subtype"
            if (r1 == r4) goto L76
            if (r1 == r3) goto L73
            if (r1 == r2) goto L70
            r2 = 4
            if (r1 == r2) goto L6d
            r2 = 5
            if (r1 == r2) goto L67
            goto L79
        L67:
            java.lang.String r1 = "METADATA"
        L69:
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L85
            goto L79
        L6d:
            java.lang.String r1 = "CHAPTERS"
            goto L69
        L70:
            java.lang.String r1 = "DESCRIPTIONS"
            goto L69
        L73:
            java.lang.String r1 = "CAPTIONS"
            goto L69
        L76:
            java.lang.String r1 = "SUBTITLES"
            goto L69
        L79:
            org.json.JSONObject r1 = r6.zzawS     // Catch: org.json.JSONException -> L85
            if (r1 == 0) goto L86
            java.lang.String r1 = "customData"
            org.json.JSONObject r2 = r6.zzawS     // Catch: org.json.JSONException -> L85
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L85
            goto L86
        L85:
            r1 = move-exception
        L86:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.MediaTrack.toJson():org.json.JSONObject");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.zzawS;
        this.zzawR = jSONObject == null ? null : jSONObject.toString();
        zzl.zza(this, parcel, i);
    }
}
