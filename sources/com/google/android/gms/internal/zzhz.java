package com.google.android.gms.internal;

import android.content.Context;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzhz implements zzhy {
    private final Context mContext;
    private final zzqc zztM;

    /* JADX INFO: Access modifiers changed from: package-private */
    @zzlz
    /* loaded from: classes.dex */
    public static class zza {
        private final String mValue;
        private final String zzBp;

        public zza(String str, String str2) {
            this.zzBp = str;
            this.mValue = str2;
        }

        public String getKey() {
            return this.zzBp;
        }

        public String getValue() {
            return this.mValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @zzlz
    /* loaded from: classes.dex */
    public static class zzb {
        private final String zzHS;
        private final URL zzHT;
        private final ArrayList<zza> zzHU;
        private final String zzHV;

        public zzb(String str, URL url, ArrayList<zza> arrayList, String str2) {
            this.zzHS = str;
            this.zzHT = url;
            if (arrayList == null) {
                this.zzHU = new ArrayList<>();
            } else {
                this.zzHU = arrayList;
            }
            this.zzHV = str2;
        }

        public String zzgu() {
            return this.zzHS;
        }

        public URL zzgv() {
            return this.zzHT;
        }

        public ArrayList<zza> zzgw() {
            return this.zzHU;
        }

        public String zzgx() {
            return this.zzHV;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @zzlz
    /* loaded from: classes.dex */
    public class zzc {
        private final zzd zzHW;
        private final boolean zzHX;
        private final String zzHY;

        public zzc(zzhz zzhzVar, boolean z, zzd zzdVar, String str) {
            this.zzHX = z;
            this.zzHW = zzdVar;
            this.zzHY = str;
        }

        public String getReason() {
            return this.zzHY;
        }

        public boolean isSuccess() {
            return this.zzHX;
        }

        public zzd zzgy() {
            return this.zzHW;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @zzlz
    /* loaded from: classes.dex */
    public static class zzd {
        private final String zzGg;
        private final String zzHS;
        private final int zzHZ;
        private final List<zza> zzIa;

        public zzd(String str, int i, List<zza> list, String str2) {
            this.zzHS = str;
            this.zzHZ = i;
            if (list == null) {
                this.zzIa = new ArrayList();
            } else {
                this.zzIa = list;
            }
            this.zzGg = str2;
        }

        public String getBody() {
            return this.zzGg;
        }

        public int getResponseCode() {
            return this.zzHZ;
        }

        public String zzgu() {
            return this.zzHS;
        }

        public Iterable<zza> zzgz() {
            return this.zzIa;
        }
    }

    public zzhz(Context context, zzqc zzqcVar) {
        this.mContext = context;
        this.zztM = zzqcVar;
    }

    public JSONObject zzZ(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = new JSONObject();
            String str2 = "";
            try {
                str2 = jSONObject.optString("http_request_id");
                zzc zza2 = zza(zzb(jSONObject));
                if (zza2.isSuccess()) {
                    jSONObject2.put("response", zza(zza2.zzgy()));
                    jSONObject2.put("success", true);
                } else {
                    jSONObject2.put("response", new JSONObject().put("http_request_id", str2));
                    jSONObject2.put("success", false);
                    jSONObject2.put("reason", zza2.getReason());
                }
            } catch (Exception e) {
                try {
                    jSONObject2.put("response", new JSONObject().put("http_request_id", str2));
                    jSONObject2.put("success", false);
                    jSONObject2.put("reason", e.toString());
                } catch (JSONException e2) {
                }
            }
            return jSONObject2;
        } catch (JSONException e3) {
            zzpf.e("The request is not a valid JSON.");
            try {
                return new JSONObject().put("success", false);
            } catch (JSONException e4) {
                return new JSONObject();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.gms.internal.zzhz.zzc zza(com.google.android.gms.internal.zzhz.zzb r12) {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            java.net.URL r2 = r12.zzgv()     // Catch: java.lang.Throwable -> Ld5 java.lang.Exception -> Ld8
            java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Throwable -> Ld5 java.lang.Exception -> Ld8
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch: java.lang.Throwable -> Ld5 java.lang.Exception -> Ld8
            com.google.android.gms.internal.zzpj r3 = com.google.android.gms.ads.internal.zzw.zzcX()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            android.content.Context r4 = r11.mContext     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            com.google.android.gms.internal.zzqc r5 = r11.zztM     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.String r5 = r5.zzaZ     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r3.zza(r4, r5, r0, r2)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.util.ArrayList r3 = r12.zzgw()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
        L21:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            if (r4 == 0) goto L39
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            com.google.android.gms.internal.zzhz$zza r4 = (com.google.android.gms.internal.zzhz.zza) r4     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.String r5 = r4.getKey()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.String r4 = r4.getValue()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r2.addRequestProperty(r5, r4)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            goto L21
        L39:
            java.lang.String r3 = r12.zzgx()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r4 = 1
            if (r3 != 0) goto L62
            r2.setDoOutput(r4)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.String r3 = r12.zzgx()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            byte[] r3 = r3.getBytes()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            int r5 = r3.length     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r2.setFixedLengthStreamingMode(r5)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.io.OutputStream r6 = r2.getOutputStream()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r5.<init>(r6)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r5.write(r3)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r5.close()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
        L62:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r3.<init>()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.util.Map r5 = r2.getHeaderFields()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            if (r5 == 0) goto Laa
            java.util.Map r5 = r2.getHeaderFields()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.util.Set r5 = r5.entrySet()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
        L79:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            if (r6 == 0) goto Laa
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.Object r7 = r6.getValue()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
        L8f:
            boolean r8 = r7.hasNext()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            if (r8 == 0) goto L79
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            com.google.android.gms.internal.zzhz$zza r9 = new com.google.android.gms.internal.zzhz$zza     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.Object r10 = r6.getKey()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r9.<init>(r10, r8)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r3.add(r9)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            goto L8f
        Laa:
            com.google.android.gms.internal.zzhz$zzd r5 = new com.google.android.gms.internal.zzhz$zzd     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.String r12 = r12.zzgu()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            int r6 = r2.getResponseCode()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            com.google.android.gms.internal.zzpj r7 = com.google.android.gms.ads.internal.zzw.zzcX()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.io.InputStreamReader r8 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.io.InputStream r9 = r2.getInputStream()     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r8.<init>(r9)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            java.lang.String r7 = r7.zza(r8)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r5.<init>(r12, r6, r3, r7)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            com.google.android.gms.internal.zzhz$zzc r12 = new com.google.android.gms.internal.zzhz$zzc     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            r12.<init>(r11, r4, r5, r1)     // Catch: java.lang.Exception -> Ld3 java.lang.Throwable -> Le9
            if (r2 == 0) goto Ld2
            r2.disconnect()
        Ld2:
            return r12
        Ld3:
            r12 = move-exception
            goto Lda
        Ld5:
            r12 = move-exception
            r2 = r1
            goto Lea
        Ld8:
            r12 = move-exception
            r2 = r1
        Lda:
            com.google.android.gms.internal.zzhz$zzc r3 = new com.google.android.gms.internal.zzhz$zzc     // Catch: java.lang.Throwable -> Le9
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> Le9
            r3.<init>(r11, r0, r1, r12)     // Catch: java.lang.Throwable -> Le9
            if (r2 == 0) goto Le8
            r2.disconnect()
        Le8:
            return r3
        Le9:
            r12 = move-exception
        Lea:
            if (r2 == 0) goto Lef
            r2.disconnect()
        Lef:
            goto Lf1
        Lf0:
            throw r12
        Lf1:
            goto Lf0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzhz.zza(com.google.android.gms.internal.zzhz$zzb):com.google.android.gms.internal.zzhz$zzc");
    }

    protected JSONObject zza(zzd zzdVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_request_id", zzdVar.zzgu());
            if (zzdVar.getBody() != null) {
                jSONObject.put("body", zzdVar.getBody());
            }
            JSONArray jSONArray = new JSONArray();
            for (zza zzaVar : zzdVar.zzgz()) {
                jSONArray.put(new JSONObject().put("key", zzaVar.getKey()).put("value", zzaVar.getValue()));
            }
            jSONObject.put("headers", jSONArray);
            jSONObject.put("response_code", zzdVar.getResponseCode());
        } catch (JSONException e) {
            zzpf.e("Error constructing JSON for http response.", e);
        }
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.zzhy
    public void zza(final zzqr zzqrVar, final Map<String, String> map) {
        zzpi.zza(new Runnable() { // from class: com.google.android.gms.internal.zzhz.1
            @Override // java.lang.Runnable
            public void run() {
                zzpf.d("Received Http request.");
                final JSONObject zzZ = zzhz.this.zzZ((String) map.get("http_request"));
                if (zzZ == null) {
                    zzpf.e("Response should not be null.");
                } else {
                    zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzhz.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            zzqrVar.zzb("fetchHttpRequestCompleted", zzZ);
                            zzpf.d("Dispatched http response.");
                        }
                    });
                }
            }
        });
    }

    protected zzb zzb(JSONObject jSONObject) {
        String optString = jSONObject.optString("http_request_id");
        String optString2 = jSONObject.optString("url");
        URL url = null;
        String optString3 = jSONObject.optString("post_body", null);
        try {
            url = new URL(optString2);
        } catch (MalformedURLException e) {
            zzpf.e("Error constructing http request.", e);
        }
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("headers");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                arrayList.add(new zza(optJSONObject.optString("key"), optJSONObject.optString("value")));
            }
        }
        return new zzb(optString, url, arrayList, optString3);
    }
}
