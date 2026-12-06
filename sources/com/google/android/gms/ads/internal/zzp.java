package com.google.android.gms.ads.internal;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.google.android.gms.ads.internal.zzg;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzgq;
import com.google.android.gms.internal.zzgr;
import com.google.android.gms.internal.zzha;
import com.google.android.gms.internal.zzhy;
import com.google.android.gms.internal.zzjq;
import com.google.android.gms.internal.zzjz;
import com.google.android.gms.internal.zzka;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzow;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzqr;
import com.google.android.gms.internal.zzqs;
import com.google.android.music.cloudclient.TrackJson;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzp {
    private static zzgq zza(zzjz zzjzVar) throws RemoteException {
        return new zzgq(zzjzVar.getHeadline(), zzjzVar.getImages(), zzjzVar.getBody(), zzjzVar.zzfZ(), zzjzVar.getCallToAction(), zzjzVar.getStarRating(), zzjzVar.getStore(), zzjzVar.getPrice(), null, zzjzVar.getExtras(), null, null);
    }

    private static zzgr zza(zzka zzkaVar) throws RemoteException {
        return new zzgr(zzkaVar.getHeadline(), zzkaVar.getImages(), zzkaVar.getBody(), zzkaVar.zzge(), zzkaVar.getCallToAction(), zzkaVar.getAdvertiser(), null, zzkaVar.getExtras(), null, null);
    }

    static zzhy zza(final zzjz zzjzVar, final zzka zzkaVar, final zzg.zza zzaVar) {
        return new zzhy() { // from class: com.google.android.gms.ads.internal.zzp.5
            @Override // com.google.android.gms.internal.zzhy
            public void zza(zzqr zzqrVar, Map<String, String> map) {
                zzg.zza zzaVar2;
                View view = zzqrVar.getView();
                if (view == null) {
                    return;
                }
                try {
                    if (zzjz.this != null) {
                        if (!zzjz.this.getOverrideClickHandling()) {
                            zzjz.this.zzl(com.google.android.gms.dynamic.zzd.zzJ(view));
                            zzaVar2 = zzaVar;
                            zzaVar2.onClick();
                            return;
                        }
                        zzp.zza(zzqrVar);
                    } else if (zzkaVar != null) {
                        if (!zzkaVar.getOverrideClickHandling()) {
                            zzkaVar.zzl(com.google.android.gms.dynamic.zzd.zzJ(view));
                            zzaVar2 = zzaVar;
                            zzaVar2.onClick();
                            return;
                        }
                        zzp.zza(zzqrVar);
                    }
                } catch (RemoteException e) {
                    zzpf.w("Unable to call handleClick on mapper", e);
                }
            }
        };
    }

    static zzhy zza(final CountDownLatch countDownLatch) {
        return new zzhy() { // from class: com.google.android.gms.ads.internal.zzp.3
            @Override // com.google.android.gms.internal.zzhy
            public void zza(zzqr zzqrVar, Map<String, String> map) {
                countDownLatch.countDown();
                zzqrVar.getView().setVisibility(0);
            }
        };
    }

    private static String zza(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap == null) {
            zzpf.w("Bitmap is null. Returning empty string");
            return "";
        }
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        String valueOf = String.valueOf("data:image/png;base64,");
        String valueOf2 = String.valueOf(encodeToString);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    static String zza(zzha zzhaVar) {
        if (zzhaVar == null) {
            zzpf.w("Image is null. Returning empty string");
            return "";
        }
        try {
            Uri uri = zzhaVar.getUri();
            if (uri != null) {
                return uri.toString();
            }
        } catch (RemoteException e) {
            zzpf.w("Unable to get image uri. Trying data uri next");
        }
        return zzb(zzhaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject zza(Bundle bundle, String str) throws JSONException {
        String valueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null && !TextUtils.isEmpty(str)) {
            JSONObject jSONObject2 = new JSONObject(str);
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (bundle.containsKey(next)) {
                    if ("image".equals(jSONObject2.getString(next))) {
                        Object obj = bundle.get(next);
                        if (obj instanceof Bitmap) {
                            valueOf = zza((Bitmap) obj);
                            jSONObject.put(next, valueOf);
                        } else {
                            str2 = "Invalid type. An image type extra should return a bitmap";
                            zzpf.w(str2);
                        }
                    } else if (bundle.get(next) instanceof Bitmap) {
                        str2 = "Invalid asset type. Bitmap should be returned only for image type";
                        zzpf.w(str2);
                    } else {
                        valueOf = String.valueOf(bundle.get(next));
                        jSONObject.put(next, valueOf);
                    }
                }
            }
        }
        return jSONObject;
    }

    public static void zza(zzow zzowVar, zzg.zza zzaVar) {
        if (zzowVar == null || !zzh(zzowVar)) {
            return;
        }
        zzqr zzqrVar = zzowVar.zzNu;
        View view = zzqrVar != null ? zzqrVar.getView() : null;
        if (view == null) {
            zzpf.w("AdWebView is null");
            return;
        }
        try {
            List<String> list = zzowVar.zzKX != null ? zzowVar.zzKX.zzKq : null;
            if (list != null && !list.isEmpty()) {
                zzjz zzhl = zzowVar.zzKY != null ? zzowVar.zzKY.zzhl() : null;
                zzka zzhm = zzowVar.zzKY != null ? zzowVar.zzKY.zzhm() : null;
                if (list.contains(TrackJson.MEDIA_TYPE_PODCAST_EPISODE) && zzhl != null) {
                    zzhl.zzm(com.google.android.gms.dynamic.zzd.zzJ(view));
                    if (!zzhl.getOverrideImpressionRecording()) {
                        zzhl.recordImpression();
                    }
                    zzqrVar.zzlA().zza("/nativeExpressViewClicked", zza(zzhl, (zzka) null, zzaVar));
                    return;
                } else if (!list.contains(TrackJson.MEDIA_TYPE_TRACK) || zzhm == null) {
                    zzpf.w("No matching template id and mapper");
                    return;
                } else {
                    zzhm.zzm(com.google.android.gms.dynamic.zzd.zzJ(view));
                    if (!zzhm.getOverrideImpressionRecording()) {
                        zzhm.recordImpression();
                    }
                    zzqrVar.zzlA().zza("/nativeExpressViewClicked", zza((zzjz) null, zzhm, zzaVar));
                    return;
                }
            }
            zzpf.w("No template ids present in mediation response");
        } catch (RemoteException e) {
            zzpf.w("Error occurred while recording impression and registering for clicks", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(zzqr zzqrVar) {
        View.OnClickListener zzlP = zzqrVar.zzlP();
        if (zzlP != null) {
            zzlP.onClick(zzqrVar.getView());
        }
    }

    private static void zza(final zzqr zzqrVar, final zzgq zzgqVar, final String str) {
        zzqrVar.zzlA().zza(new zzqs.zza() { // from class: com.google.android.gms.ads.internal.zzp.1
            @Override // com.google.android.gms.internal.zzqs.zza
            public void zza(zzqr zzqrVar2, boolean z) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("headline", zzgq.this.getHeadline());
                    jSONObject.put("body", zzgq.this.getBody());
                    jSONObject.put("call_to_action", zzgq.this.getCallToAction());
                    jSONObject.put("price", zzgq.this.getPrice());
                    jSONObject.put("star_rating", String.valueOf(zzgq.this.getStarRating()));
                    jSONObject.put("store", zzgq.this.getStore());
                    jSONObject.put("icon", zzp.zza(zzgq.this.zzfZ()));
                    JSONArray jSONArray = new JSONArray();
                    List<Object> images = zzgq.this.getImages();
                    if (images != null) {
                        for (Object obj : images) {
                            jSONArray.put(zzp.zza(zzp.zzf(obj)));
                        }
                    }
                    jSONObject.put("images", jSONArray);
                    jSONObject.put("extras", zzp.zza(zzgq.this.getExtras(), str));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("assets", jSONObject);
                    jSONObject2.put("template_id", TrackJson.MEDIA_TYPE_PODCAST_EPISODE);
                    zzqrVar.zza("google.afma.nativeExpressAds.loadAssets", jSONObject2);
                } catch (JSONException e) {
                    zzpf.w("Exception occurred when loading assets", e);
                }
            }
        });
    }

    private static void zza(final zzqr zzqrVar, final zzgr zzgrVar, final String str) {
        zzqrVar.zzlA().zza(new zzqs.zza() { // from class: com.google.android.gms.ads.internal.zzp.2
            @Override // com.google.android.gms.internal.zzqs.zza
            public void zza(zzqr zzqrVar2, boolean z) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("headline", zzgr.this.getHeadline());
                    jSONObject.put("body", zzgr.this.getBody());
                    jSONObject.put("call_to_action", zzgr.this.getCallToAction());
                    jSONObject.put("advertiser", zzgr.this.getAdvertiser());
                    jSONObject.put("logo", zzp.zza(zzgr.this.zzge()));
                    JSONArray jSONArray = new JSONArray();
                    List<Object> images = zzgr.this.getImages();
                    if (images != null) {
                        for (Object obj : images) {
                            jSONArray.put(zzp.zza(zzp.zzf(obj)));
                        }
                    }
                    jSONObject.put("images", jSONArray);
                    jSONObject.put("extras", zzp.zza(zzgr.this.getExtras(), str));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("assets", jSONObject);
                    jSONObject2.put("template_id", TrackJson.MEDIA_TYPE_TRACK);
                    zzqrVar.zza("google.afma.nativeExpressAds.loadAssets", jSONObject2);
                } catch (JSONException e) {
                    zzpf.w("Exception occurred when loading assets", e);
                }
            }
        });
    }

    private static void zza(zzqr zzqrVar, CountDownLatch countDownLatch) {
        zzqrVar.zzlA().zza("/nativeExpressAssetsLoaded", zza(countDownLatch));
        zzqrVar.zzlA().zza("/nativeExpressAssetsLoadingFailed", zzb(countDownLatch));
    }

    public static boolean zza(zzqr zzqrVar, zzjq zzjqVar, CountDownLatch countDownLatch) {
        boolean z;
        try {
            z = zzb(zzqrVar, zzjqVar, countDownLatch);
        } catch (RemoteException e) {
            zzpf.w("Unable to invoke load assets", e);
            z = false;
        } catch (RuntimeException e2) {
            countDownLatch.countDown();
            throw e2;
        }
        if (!z) {
            countDownLatch.countDown();
        }
        return z;
    }

    static zzhy zzb(final CountDownLatch countDownLatch) {
        return new zzhy() { // from class: com.google.android.gms.ads.internal.zzp.4
            @Override // com.google.android.gms.internal.zzhy
            public void zza(zzqr zzqrVar, Map<String, String> map) {
                zzpf.w("Adapter returned an ad, but assets substitution failed");
                countDownLatch.countDown();
                zzqrVar.destroy();
            }
        };
    }

    private static String zzb(zzha zzhaVar) {
        String str;
        IObjectWrapper zzfY;
        try {
            zzfY = zzhaVar.zzfY();
        } catch (RemoteException e) {
            str = "Unable to get drawable. Returning empty string";
        }
        if (zzfY == null) {
            zzpf.w("Drawable is null. Returning empty string");
            return "";
        }
        Drawable drawable = (Drawable) com.google.android.gms.dynamic.zzd.zzI(zzfY);
        if (drawable instanceof BitmapDrawable) {
            return zza(((BitmapDrawable) drawable).getBitmap());
        }
        str = "Drawable is not an instance of BitmapDrawable. Returning empty string";
        zzpf.w(str);
        return "";
    }

    private static boolean zzb(zzqr zzqrVar, zzjq zzjqVar, CountDownLatch countDownLatch) throws RemoteException {
        String str;
        View view = zzqrVar.getView();
        if (view == null) {
            str = "AdWebView is null";
        } else {
            view.setVisibility(4);
            List<String> list = zzjqVar.zzKX.zzKq;
            if (list != null && !list.isEmpty()) {
                zza(zzqrVar, countDownLatch);
                zzjz zzhl = zzjqVar.zzKY.zzhl();
                zzka zzhm = zzjqVar.zzKY.zzhm();
                if (list.contains(TrackJson.MEDIA_TYPE_PODCAST_EPISODE) && zzhl != null) {
                    zza(zzqrVar, zza(zzhl), zzjqVar.zzKX.zzKp);
                } else if (!list.contains(TrackJson.MEDIA_TYPE_TRACK) || zzhm == null) {
                    str = "No matching template id and mapper";
                } else {
                    zza(zzqrVar, zza(zzhm), zzjqVar.zzKX.zzKp);
                }
                String str2 = zzjqVar.zzKX.zzKn;
                String str3 = zzjqVar.zzKX.zzKo;
                if (str3 != null) {
                    zzqrVar.loadDataWithBaseURL(str3, str2, "text/html", "UTF-8", null);
                    return true;
                }
                zzqrVar.loadData(str2, "text/html", "UTF-8");
                return true;
            }
            str = "No template ids present in mediation response";
        }
        zzpf.w(str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzha zzf(Object obj) {
        if (obj instanceof IBinder) {
            return zzha.zza.zzB((IBinder) obj);
        }
        return null;
    }

    public static View zzg(zzow zzowVar) {
        if (zzowVar == null) {
            zzpf.e("AdState is null");
            return null;
        } else if (!zzh(zzowVar) || zzowVar.zzNu == null) {
            try {
                IObjectWrapper view = zzowVar.zzKY != null ? zzowVar.zzKY.getView() : null;
                if (view == null) {
                    zzpf.w("View in mediation adapter is null.");
                    return null;
                }
                return (View) com.google.android.gms.dynamic.zzd.zzI(view);
            } catch (RemoteException e) {
                zzpf.w("Could not get View from mediation adapter.", e);
                return null;
            }
        } else {
            return zzowVar.zzNu.getView();
        }
    }

    public static boolean zzh(zzow zzowVar) {
        return (zzowVar == null || !zzowVar.zzRZ || zzowVar.zzKX == null || zzowVar.zzKX.zzKn == null) ? false : true;
    }
}
