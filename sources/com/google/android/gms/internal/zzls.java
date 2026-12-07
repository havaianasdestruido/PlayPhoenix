package com.google.android.gms.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzgv;
import com.google.android.gms.internal.zzlr;
import com.google.android.gms.internal.zzow;
import com.google.android.gms.internal.zzpq;
import com.google.android.gms.internal.zzqg;
import com.google.android.music.cloudclient.TrackJson;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzls implements Callable<zzow> {
    static long zzPY = TimeUnit.SECONDS.toMillis(60);
    private final Context mContext;
    private final zzlr zzGC;
    private final zzaw zzGE;
    private final zzow.zza zzPE;
    private int zzPL;
    private final zzpq zzQh;
    private final com.google.android.gms.ads.internal.zzs zzQi;
    private boolean zzQj;
    private List<String> zzQk;
    private JSONObject zzQl;
    private String zzQm;
    private final Object zzrU = new Object();
    private final zzgg zzsG;

    /* loaded from: classes.dex */
    public interface zza<T extends zzgv.zza> {
        T zza(zzls zzlsVar, JSONObject jSONObject) throws JSONException, InterruptedException, ExecutionException;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class zzb {
        public zzhy zzQH;

        zzb(zzls zzlsVar) {
        }
    }

    public zzls(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzpq zzpqVar, zzaw zzawVar, zzow.zza zzaVar, zzgg zzggVar) {
        this.mContext = context;
        this.zzQi = zzsVar;
        this.zzQh = zzpqVar;
        this.zzPE = zzaVar;
        this.zzGE = zzawVar;
        this.zzsG = zzggVar;
        zzlr zza2 = zza(context, zzaVar, zzsVar, zzawVar);
        this.zzGC = zza2;
        zza2.zziZ();
        this.zzQj = false;
        this.zzPL = -2;
        this.zzQk = null;
        this.zzQm = null;
    }

    private zzgv.zza zza(zza zzaVar, JSONObject jSONObject, String str) throws ExecutionException, InterruptedException, JSONException {
        if (zzjl() || zzaVar == null || jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("tracking_urls_and_actions");
        String[] zzd = zzd(jSONObject2, "impression_tracking_urls");
        this.zzQk = zzd == null ? null : Arrays.asList(zzd);
        this.zzQl = jSONObject2.optJSONObject("active_view");
        this.zzQm = jSONObject.optString("debug_signals");
        zzgv.zza zza2 = zzaVar.zza(this, jSONObject);
        if (zza2 == null) {
            zzpf.e("Failed to retrieve ad assets.");
            return null;
        }
        zza2.zzb(new zzgw(this.mContext, this.zzQi, this.zzGC, this.zzGE, jSONObject, zza2, this.zzPE.zzSU.zzvG, str));
        return zza2;
    }

    private zzqh<zzgp> zza(JSONObject jSONObject, final boolean z, boolean z2) throws JSONException {
        String string = z ? jSONObject.getString("url") : jSONObject.optString("url");
        final double optDouble = jSONObject.optDouble("scale", 1.0d);
        final boolean optBoolean = jSONObject.optBoolean("is_transparent", true);
        if (TextUtils.isEmpty(string)) {
            zza(0, z);
            return new zzqf(null);
        } else if (z2) {
            return new zzqf(new zzgp(null, Uri.parse(string), optDouble));
        } else {
            final String str = string;
            return this.zzQh.zza(string, new zzpq.zza<zzgp>() { // from class: com.google.android.gms.internal.zzls.6
                @Override // com.google.android.gms.internal.zzpq.zza
                /* renamed from: zzg */
                public zzgp zzh(InputStream inputStream) {
                    Bitmap bitmap;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inDensity = (int) (optDouble * 160.0d);
                    if (!optBoolean) {
                        options.inPreferredConfig = Bitmap.Config.RGB_565;
                    }
                    long uptimeMillis = SystemClock.uptimeMillis();
                    try {
                        bitmap = BitmapFactory.decodeStream(inputStream, null, options);
                    } catch (Exception e) {
                        zzpf.e("Error grabbing image.", e);
                        bitmap = null;
                    }
                    if (bitmap == null) {
                        zzls.this.zza(2, z);
                        return null;
                    }
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    if (com.google.android.gms.common.util.zzt.zzAW() && zzpf.zzkN()) {
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        int allocationByteCount = bitmap.getAllocationByteCount();
                        long j = uptimeMillis2 - uptimeMillis;
                        boolean z3 = Looper.getMainLooper().getThread() == Thread.currentThread();
                        StringBuilder sb = new StringBuilder(108);
                        sb.append("Decoded image w: ");
                        sb.append(width);
                        sb.append(" h:");
                        sb.append(height);
                        sb.append(" bytes: ");
                        sb.append(allocationByteCount);
                        sb.append(" time: ");
                        sb.append(j);
                        sb.append(" on ui thread: ");
                        sb.append(z3);
                        zzpf.v(sb.toString());
                    }
                    return new zzgp(new BitmapDrawable(Resources.getSystem(), bitmap), Uri.parse(str), optDouble);
                }

                @Override // com.google.android.gms.internal.zzpq.zza
                /* renamed from: zzjn */
                public zzgp zzjo() {
                    zzls.this.zza(2, z);
                    return null;
                }
            });
        }
    }

    private void zza(zzgv.zza zzaVar) {
        if (zzaVar instanceof zzgs) {
            final zzgs zzgsVar = (zzgs) zzaVar;
            zzb zzbVar = new zzb(this);
            final zzhy zzhyVar = new zzhy() { // from class: com.google.android.gms.internal.zzls.3
                @Override // com.google.android.gms.internal.zzhy
                public void zza(zzqr zzqrVar, Map<String, String> map) {
                    zzls.this.zzb(zzgsVar, map.get("asset"));
                }
            };
            zzbVar.zzQH = zzhyVar;
            this.zzGC.zza(new zzlr.zza(this) { // from class: com.google.android.gms.internal.zzls.4
                @Override // com.google.android.gms.internal.zzlr.zza
                public void zze(zzje zzjeVar) {
                    zzjeVar.zza("/nativeAdCustomClick", zzhyVar);
                }
            });
        }
    }

    private JSONObject zzaG(final String str) throws ExecutionException, InterruptedException, TimeoutException, JSONException {
        if (zzjl()) {
            return null;
        }
        final zzqe zzqeVar = new zzqe();
        final zzb zzbVar = new zzb(this);
        this.zzGC.zza(new zzlr.zza() { // from class: com.google.android.gms.internal.zzls.1
            @Override // com.google.android.gms.internal.zzlr.zza
            public void zze(final zzje zzjeVar) {
                zzhy zzhyVar = new zzhy() { // from class: com.google.android.gms.internal.zzls.1.1
                    @Override // com.google.android.gms.internal.zzhy
                    public void zza(zzqr zzqrVar, Map<String, String> map) {
                        JSONObject jSONObject = null;
                        boolean z = false;
                        try {
                            String str2 = map.get("success");
                            String str3 = map.get("failure");
                            if (TextUtils.isEmpty(str3)) {
                                jSONObject = new JSONObject(str2);
                                z = true;
                            } else {
                                jSONObject = new JSONObject(str3);
                                z = false;
                            }
                        } catch (JSONException e){
                            zzpf.e("Malformed native JSON response.", e);
                        }
                        if (str.equals(jSONObject.optString("ads_id", ""))) {
                            zzjeVar.zzb("/nativeAdPreProcess", zzbVar.zzQH);
                            if (z) {
                                JSONArray optJSONArray = jSONObject.optJSONArray("ads");
                                if (optJSONArray != null && optJSONArray.length() > 0) {
                                    try {
                                        try {
                                    } catch (Exception e2) {
                                    }
                                        zzqeVar.zzi(optJSONArray.getJSONObject(0));
                                    } catch (Exception e2) {
                                    }
                                    return;
                                }
                                zzls.this.zzY(3);
                                zzqeVar.zzi(null);
                                return;
                            }
                            zzls.this.zzY(0);
                            com.google.android.gms.common.internal.zzac.zza(zzls.this.zzjl(), "Unable to set the ad state error!");
                            zzqeVar.zzi(null);
                        }
                    }
                };
                zzbVar.zzQH = zzhyVar;
                zzjeVar.zza("/nativeAdPreProcess", zzhyVar);
                try {
                    JSONObject jSONObject = new JSONObject(zzls.this.zzPE.zzVU.body);
                    jSONObject.put("ads_id", str);
                    zzjeVar.zza("google.afma.nativeAds.preProcessJsonGmsg", jSONObject);
                } catch (JSONException e) {
                    zzpf.w("Exception occurred while invoking javascript", e);
                    zzqeVar.zzi(null);
                }
            }

            @Override // com.google.android.gms.internal.zzlr.zza
            public void zzjj() {
                zzqeVar.zzi(null);
            }
        });
        return (JSONObject) zzqeVar.get(zzPY, TimeUnit.MILLISECONDS);
    }

    private zzow zzb(zzgv.zza zzaVar) {
        int i;
        synchronized (this.zzrU) {
            i = (zzaVar == null && this.zzPL == -2) ? 0 : this.zzPL;
        }
        return new zzow(this.zzPE.zzSU.zzRk, null, this.zzPE.zzVU.zzKu, i, this.zzPE.zzVU.zzKv, this.zzQk, this.zzPE.zzVU.orientation, this.zzPE.zzVU.zzKA, this.zzPE.zzSU.zzRn, false, null, null, null, null, null, 0L, this.zzPE.zzvK, this.zzPE.zzVU.zzRY, this.zzPE.zzVO, this.zzPE.zzVP, this.zzPE.zzVU.zzSe, this.zzQl, i != -2 ? null : zzaVar, null, null, null, this.zzPE.zzVU.zzSr, this.zzPE.zzVU.zzSs, null, this.zzPE.zzVU.zzKx, this.zzQm);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzqr zzb(zzqh<zzqr> zzqhVar) {
        CancellationException e = null;
        try {
            return zzqhVar.get(Flags.zzEx.get().intValue(), TimeUnit.SECONDS);
        } catch (InterruptedException e_caught) {
            zzpf.w("InterruptedException occurred while waiting for video to load", e_caught);
            Thread.currentThread().interrupt();
            return null;
        } catch (CancellationException e2) {
            zzpf.w("Exception occurred while waiting for video to load", e2);
            return null;
        } catch (ExecutionException e3) {
            zzpf.w("Exception occurred while waiting for video to load", e3);
            return null;
        } catch (TimeoutException e4) {
            zzpf.w("Exception occurred while waiting for video to load", e4);
            return null;
        }
    }

    private Integer zzb(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzb(zzhi zzhiVar, String str) {
        try {
            zzhm zzy = this.zzQi.zzy(zzhiVar.getCustomTemplateId());
            if (zzy != null) {
                zzy.zza(zzhiVar, str);
            }
        } catch (RemoteException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
            sb.append("Failed to call onCustomClick for asset ");
            sb.append(str);
            sb.append(".");
            zzpf.w(sb.toString(), e);
        }
    }

    private String[] zzd(JSONObject jSONObject, String str) throws JSONException {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return null;
        }
        String[] strArr = new String[optJSONArray.length()];
        for (int i = 0; i < optJSONArray.length(); i++) {
            strArr[i] = optJSONArray.getString(i);
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<Drawable> zzh(List<zzgp> list) throws RemoteException {
        ArrayList arrayList = new ArrayList();
        for (zzgp zzgpVar : list) {
            arrayList.add((Drawable) com.google.android.gms.dynamic.zzd.zzI(zzgpVar.zzfY()));
        }
        return arrayList;
    }

    public void zzY(int i) {
        synchronized (this.zzrU) {
            this.zzQj = true;
            this.zzPL = i;
        }
    }

    zzlr zza(Context context, zzow.zza zzaVar, com.google.android.gms.ads.internal.zzs zzsVar, zzaw zzawVar) {
        return new zzlr(context, zzaVar, zzsVar, zzawVar);
    }

    zzlt zza(Context context, zzaw zzawVar, zzow.zza zzaVar, zzgg zzggVar, com.google.android.gms.ads.internal.zzs zzsVar) {
        return new zzlt(context, zzawVar, zzaVar, zzggVar, zzsVar);
    }

    public zzqh<zzgp> zza(JSONObject jSONObject, String str, boolean z, boolean z2) throws JSONException {
        JSONObject jSONObject2 = z ? jSONObject.getJSONObject(str) : jSONObject.optJSONObject(str);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        return zza(jSONObject2, z, z2);
    }

    public List<zzqh<zzgp>> zza(JSONObject jSONObject, String str, boolean z, boolean z2, boolean z3) throws JSONException {
        JSONArray jSONArray = z ? jSONObject.getJSONArray(str) : jSONObject.optJSONArray(str);
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null || jSONArray.length() == 0) {
            zza(0, z);
            return arrayList;
        }
        int length = z3 ? jSONArray.length() : 1;
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            arrayList.add(zza(jSONObject2, z, z2));
        }
        return arrayList;
    }

    public Future<zzgp> zza(JSONObject jSONObject, String str, boolean z) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        boolean optBoolean = jSONObject2.optBoolean("require", true);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        return zza(jSONObject2, optBoolean, z);
    }

    public void zza(int i, boolean z) {
        if (z) {
            zzY(i);
        }
    }

    protected zza zzc(JSONObject jSONObject) throws ExecutionException, InterruptedException, JSONException, TimeoutException {
        if (!zzjl() && jSONObject != null) {
            String string = jSONObject.getString("template_id");
            boolean z = this.zzPE.zzSU.zzvY != null ? this.zzPE.zzSU.zzvY.zzGP : false;
            boolean z2 = this.zzPE.zzSU.zzvY != null ? this.zzPE.zzSU.zzvY.zzGR : false;
            if (TrackJson.MEDIA_TYPE_PODCAST_EPISODE.equals(string)) {
                return new zzlu(z, z2);
            }
            if (TrackJson.MEDIA_TYPE_TRACK.equals(string)) {
                return new zzlv(z, z2);
            }
            if ("3".equals(string)) {
                final String string2 = jSONObject.getString("custom_template_id");
                final zzqe zzqeVar = new zzqe();
                zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzls.2
                    @Override // java.lang.Runnable
                    public void run() {
                        zzqeVar.zzi(zzls.this.zzQi.zzcF().get(string2));
                    }
                });
                if (zzqeVar.get(zzPY, TimeUnit.MILLISECONDS) != null) {
                    return new zzlw(z);
                }
                String valueOf = String.valueOf(jSONObject.getString("custom_template_id"));
                zzpf.e(valueOf.length() != 0 ? "No handler for custom template: ".concat(valueOf) : new String("No handler for custom template: "));
            } else {
                zzY(0);
            }
        }
        return null;
    }

    public zzqh<zzqr> zzc(JSONObject jSONObject, String str) throws JSONException {
        JSONObject optJSONObject = jSONObject.optJSONObject(str);
        if (optJSONObject == null) {
            return new zzqf(null);
        }
        if (TextUtils.isEmpty(optJSONObject.optString("vast_xml"))) {
            zzpf.w("Required field 'vast_xml' is missing");
            return new zzqf(null);
        }
        return zza(this.mContext, this.zzGE, this.zzPE, this.zzsG, this.zzQi).zze(optJSONObject);
    }

    public zzqh<zzgn> zzd(JSONObject jSONObject) throws JSONException {
        JSONObject optJSONObject = jSONObject.optJSONObject("attribution");
        if (optJSONObject == null) {
            return new zzqf(null);
        }
        final String optString = optJSONObject.optString("text");
        final int optInt = optJSONObject.optInt("text_size", -1);
        final Integer zzb2 = zzb(optJSONObject, "text_color");
        final Integer zzb3 = zzb(optJSONObject, "bg_color");
        final int optInt2 = optJSONObject.optInt("animation_ms", 1000);
        final int optInt3 = optJSONObject.optInt("presentation_ms", 4000);
        final int i = (this.zzPE.zzSU.zzvY == null || this.zzPE.zzSU.zzvY.versionCode < 2) ? 1 : this.zzPE.zzSU.zzvY.zzGS;
        final boolean optBoolean = optJSONObject.optBoolean("allow_pub_rendering");
        List<zzqh<zzgp>> arrayList = new ArrayList<>();
        if (optJSONObject.optJSONArray("images") != null) {
            arrayList = zza(optJSONObject, "images", false, false, true);
        } else {
            arrayList.add(zza(optJSONObject, "image", false, false));
        }
        return zzqg.zza(zzqg.zzo(arrayList), new zzqg.zza<List<zzgp>, zzgn>(this) { // from class: com.google.android.gms.internal.zzls.5
            @Override // com.google.android.gms.internal.zzqg.zza
            /* renamed from: zzj */
            public zzgn apply(List<zzgp> list) {
                if (list != null) {
                    try {
                        if (list.isEmpty()) {
                            return null;
                        }
                        return new zzgn(optString, zzls.zzh(list), zzb3, zzb2, optInt > 0 ? Integer.valueOf(optInt) : null, optInt3 + optInt2, i, optBoolean);
                    } catch (RemoteException e) {
                        zzpf.e("Could not get attribution icon", e);
                        return null;
                    }
                }
                return null;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    @Override // java.util.concurrent.Callable
    /* renamed from: zzjk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.gms.internal.zzow call() {
        /*
            r3 = this;
            com.google.android.gms.internal.zzlr r0 = r3.zzGC     // Catch: java.util.concurrent.TimeoutException -> L1d org.json.JSONException -> L21 java.lang.InterruptedException -> L28 java.util.concurrent.ExecutionException -> L2a java.util.concurrent.CancellationException -> L2c
            r0.zzja()     // Catch: java.util.concurrent.TimeoutException -> L1d org.json.JSONException -> L21 java.lang.InterruptedException -> L28 java.util.concurrent.ExecutionException -> L2a java.util.concurrent.CancellationException -> L2c
            java.lang.String r0 = r3.zzjm()     // Catch: java.util.concurrent.TimeoutException -> L1d org.json.JSONException -> L21 java.lang.InterruptedException -> L28 java.util.concurrent.ExecutionException -> L2a java.util.concurrent.CancellationException -> L2c
            org.json.JSONObject r1 = r3.zzaG(r0)     // Catch: java.util.concurrent.TimeoutException -> L1d org.json.JSONException -> L21 java.lang.InterruptedException -> L28 java.util.concurrent.ExecutionException -> L2a java.util.concurrent.CancellationException -> L2c
            com.google.android.gms.internal.zzls$zza r2 = r3.zzc(r1)     // Catch: java.util.concurrent.TimeoutException -> L1d org.json.JSONException -> L21 java.lang.InterruptedException -> L28 java.util.concurrent.ExecutionException -> L2a java.util.concurrent.CancellationException -> L2c
            com.google.android.gms.internal.zzgv$zza r0 = r3.zza(r2, r1, r0)     // Catch: java.util.concurrent.TimeoutException -> L1d org.json.JSONException -> L21 java.lang.InterruptedException -> L28 java.util.concurrent.ExecutionException -> L2a java.util.concurrent.CancellationException -> L2c
            r3.zza(r0)     // Catch: java.util.concurrent.TimeoutException -> L1d org.json.JSONException -> L21 java.lang.InterruptedException -> L28 java.util.concurrent.ExecutionException -> L2a java.util.concurrent.CancellationException -> L2c
            com.google.android.gms.internal.zzow r0 = r3.zzb(r0)     // Catch: java.util.concurrent.TimeoutException -> L1d org.json.JSONException -> L21 java.lang.InterruptedException -> L28 java.util.concurrent.ExecutionException -> L2a java.util.concurrent.CancellationException -> L2c
            return r0
        L1d:
            r0 = move-exception
            java.lang.String r1 = "Timeout when loading native ad."
            goto L24
        L21:
            r0 = move-exception
            java.lang.String r1 = "Malformed native JSON response."
        L24:
            com.google.android.gms.internal.zzpf.w(r1, r0)
            goto L2d
        L28:
            r0 = move-exception
            goto L2d
        L2a:
            r0 = move-exception
            goto L2d
        L2c:
            r0 = move-exception
        L2d:
            boolean r0 = r3.zzQj
            if (r0 != 0) goto L35
            r0 = 0
            r3.zzY(r0)
        L35:
            r0 = 0
            com.google.android.gms.internal.zzow r0 = r3.zzb(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzls.call():com.google.android.gms.internal.zzow");
    }

    public boolean zzjl() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzQj;
        }
        return z;
    }

    String zzjm() {
        return UUID.randomUUID().toString();
    }
}
