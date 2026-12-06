package com.google.android.gms.internal;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.zzgv;
import com.google.android.gms.internal.zzha;
import com.google.android.gms.internal.zzlr;
import com.google.android.gms.internal.zzqs;
import com.google.android.music.cloudclient.TrackJson;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzgw implements zzgv {
    private final Context mContext;
    private final JSONObject zzGB;
    private final zzlr zzGC;
    private final zzgv.zza zzGD;
    private final zzaw zzGE;
    boolean zzGF;
    private String zzGG;
    private final com.google.android.gms.ads.internal.zzs zzGy;
    private final zzqc zztM;
    private zzoq zztY;
    private final Object zzrU = new Object();
    private WeakReference<View> zzGH = null;

    /* loaded from: classes.dex */
    private static class zza {
        private final WeakReference<zzqr> zzGJ;
        private String zzGK;

        public zza(zzqr zzqrVar) {
            this.zzGJ = new WeakReference<>(zzqrVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public zzhy zzf(final zzje zzjeVar) {
            return new zzhy() { // from class: com.google.android.gms.internal.zzgw.zza.1
                @Override // com.google.android.gms.internal.zzhy
                public void zza(zzqr zzqrVar, final Map<String, String> map) {
                    zzqr zzqrVar2 = (zzqr) zza.this.zzGJ.get();
                    if (zzqrVar2 == null) {
                        zzjeVar.zzb("/loadHtml", this);
                        return;
                    }
                    zzqrVar2.zzlA().zza(new zzqs.zza() { // from class: com.google.android.gms.internal.zzgw.zza.1.1
                        @Override // com.google.android.gms.internal.zzqs.zza
                        public void zza(zzqr zzqrVar3, boolean z) {
                            zza.this.zzGK = (String) map.get("id");
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("messageType", "htmlLoaded");
                                jSONObject.put("id", zza.this.zzGK);
                                zzjeVar.zzb("sendMessageToNativeJs", jSONObject);
                            } catch (JSONException e) {
                                zzpf.e("Unable to dispatch sendMessageToNativeJs event", e);
                            }
                        }
                    });
                    String str = map.get("overlayHtml");
                    String str2 = map.get("baseUrl");
                    if (TextUtils.isEmpty(str2)) {
                        zzqrVar2.loadData(str, "text/html", "UTF-8");
                    } else {
                        zzqrVar2.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                    }
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public zzhy zzg(final zzje zzjeVar) {
            return new zzhy() { // from class: com.google.android.gms.internal.zzgw.zza.2
                @Override // com.google.android.gms.internal.zzhy
                public void zza(zzqr zzqrVar, Map<String, String> map) {
                    zzqr zzqrVar2 = (zzqr) zza.this.zzGJ.get();
                    if (zzqrVar2 == null) {
                        zzjeVar.zzb("/showOverlay", this);
                    } else {
                        zzqrVar2.getView().setVisibility(0);
                    }
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public zzhy zzh(final zzje zzjeVar) {
            return new zzhy() { // from class: com.google.android.gms.internal.zzgw.zza.3
                @Override // com.google.android.gms.internal.zzhy
                public void zza(zzqr zzqrVar, Map<String, String> map) {
                    zzqr zzqrVar2 = (zzqr) zza.this.zzGJ.get();
                    if (zzqrVar2 == null) {
                        zzjeVar.zzb("/hideOverlay", this);
                    } else {
                        zzqrVar2.getView().setVisibility(8);
                    }
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public zzhy zzi(final zzje zzjeVar) {
            return new zzhy() { // from class: com.google.android.gms.internal.zzgw.zza.4
                @Override // com.google.android.gms.internal.zzhy
                public void zza(zzqr zzqrVar, Map<String, String> map) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        for (String str : map.keySet()) {
                            jSONObject.put(str, map.get(str));
                        }
                        jSONObject.put("id", zza.this.zzGK);
                        zzjeVar.zzb("sendMessageToNativeJs", jSONObject);
                    } catch (JSONException e) {
                        zzpf.e("Unable to dispatch sendMessageToNativeJs event", e);
                    }
                }
            };
        }

        public zzlr.zza zzgq() {
            return new zzlr.zza() { // from class: com.google.android.gms.internal.zzgw.zza.5
                @Override // com.google.android.gms.internal.zzlr.zza
                public void zze(zzje zzjeVar) {
                    zzqr zzqrVar = (zzqr) zza.this.zzGJ.get();
                    if (zzqrVar == null) {
                        return;
                    }
                    zzjeVar.zza("/loadHtml", zza.this.zzf(zzjeVar));
                    zzjeVar.zza("/showOverlay", zza.this.zzg(zzjeVar));
                    zzjeVar.zza("/hideOverlay", zza.this.zzh(zzjeVar));
                    zzqrVar.zzlA().zza("/sendMessageToSdk", zza.this.zzi(zzjeVar));
                }
            };
        }
    }

    public zzgw(Context context, com.google.android.gms.ads.internal.zzs zzsVar, zzlr zzlrVar, zzaw zzawVar, JSONObject jSONObject, zzgv.zza zzaVar, zzqc zzqcVar, String str) {
        this.mContext = context;
        this.zzGy = zzsVar;
        this.zzGC = zzlrVar;
        this.zzGE = zzawVar;
        this.zzGB = jSONObject;
        this.zzGD = zzaVar;
        this.zztM = zzqcVar;
        this.zzGG = str;
    }

    private JSONObject zza(Map<String, WeakReference<View>> map, View view) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && view != null) {
            try {
                int[] zzk = zzk(view);
                for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                    View view2 = entry.getValue().get();
                    if (view2 != null) {
                        int[] zzk2 = zzk(view2);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("width", zzG(zzl(view2)));
                        jSONObject2.put("height", zzG(zzm(view2)));
                        jSONObject2.put("x", zzG(zzk2[0] - zzk[0]));
                        jSONObject2.put("y", zzG(zzk2[1] - zzk[1]));
                        jSONObject.put(entry.getKey(), jSONObject2);
                    }
                }
            } catch (JSONException e) {
                zzpf.w("Unable to get all view rectangles");
            }
        }
        return jSONObject;
    }

    private JSONObject zzb(Rect rect) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("x", zzG(rect.left));
        jSONObject.put("y", zzG(rect.top));
        jSONObject.put("width", zzG(rect.right - rect.left));
        jSONObject.put("height", zzG(rect.bottom - rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    private JSONObject zzb(Map<String, WeakReference<View>> map, View view) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (map != null && view != null) {
            int[] zzk = zzk(view);
            for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                View view2 = entry.getValue().get();
                if (view2 != null) {
                    int[] zzk2 = zzk(view2);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.put("width", zzG(zzl(view2)));
                        jSONObject4.put("height", zzG(zzm(view2)));
                        jSONObject4.put("x", zzG(zzk2[0] - zzk[0]));
                        jSONObject4.put("y", zzG(zzk2[1] - zzk[1]));
                        jSONObject4.put("relative_to", "ad_view");
                        jSONObject3.put("frame", jSONObject4);
                        Rect rect = new Rect();
                        if (view2.getLocalVisibleRect(rect)) {
                            jSONObject = zzb(rect);
                        } else {
                            jSONObject = new JSONObject();
                            jSONObject.put("x", zzG(zzk2[0] - zzk[0]));
                            jSONObject.put("y", zzG(zzk2[1] - zzk[1]));
                            jSONObject.put("width", 0);
                            jSONObject.put("height", 0);
                            jSONObject.put("relative_to", "ad_view");
                        }
                        jSONObject3.put("visible_bounds", jSONObject);
                        if (view2 instanceof TextView) {
                            TextView textView = (TextView) view2;
                            jSONObject3.put("text_color", textView.getCurrentTextColor());
                            jSONObject3.put("font_size", textView.getTextSize());
                            jSONObject3.put("text", textView.getText());
                        }
                        jSONObject2.put(entry.getKey(), jSONObject3);
                    } catch (JSONException e) {
                        zzpf.w("Unable to get asset views information");
                    }
                }
            }
        }
        return jSONObject2;
    }

    private JSONObject zzn(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("width", zzG(zzl(view)));
            jSONObject.put("height", zzG(zzm(view)));
        } catch (Exception e) {
            zzpf.w("Unable to get native ad view bounding box");
        }
        return jSONObject;
    }

    private JSONObject zzo(View view) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (view == null) {
            return jSONObject2;
        }
        try {
            int[] zzk = zzk(view);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("width", zzG(zzl(view)));
            jSONObject3.put("height", zzG(zzm(view)));
            jSONObject3.put("x", zzG(zzk[0]));
            jSONObject3.put("y", zzG(zzk[1]));
            jSONObject3.put("relative_to", "window");
            jSONObject2.put("frame", jSONObject3);
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect)) {
                jSONObject = zzb(rect);
            } else {
                jSONObject = new JSONObject();
                jSONObject.put("x", zzG(zzk[0]));
                jSONObject.put("y", zzG(zzk[1]));
                jSONObject.put("width", 0);
                jSONObject.put("height", 0);
                jSONObject.put("relative_to", "window");
            }
            jSONObject2.put("visible_bounds", jSONObject);
        } catch (Exception e) {
            zzpf.w("Unable to get native ad view bounding box");
        }
        return jSONObject2;
    }

    @Override // com.google.android.gms.internal.zzgv
    public Context getContext() {
        return this.mContext;
    }

    int zzG(int i) {
        return zzeo.zzfd().zzc(this.mContext, i);
    }

    @Override // com.google.android.gms.internal.zzgv
    public View zza(View.OnClickListener onClickListener, boolean z) {
        zzgn zzgc = this.zzGD.zzgc();
        if (zzgc == null) {
            return null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (!z) {
            int zzfW = zzgc.zzfW();
            if (zzfW != 0) {
                if (zzfW == 2) {
                    layoutParams.addRule(12);
                } else if (zzfW != 3) {
                    layoutParams.addRule(10);
                } else {
                    layoutParams.addRule(12);
                }
                layoutParams.addRule(11);
            } else {
                layoutParams.addRule(10);
            }
            layoutParams.addRule(9);
        }
        zzgo zzgoVar = new zzgo(this.mContext, zzgc, layoutParams);
        zzgoVar.setOnClickListener(onClickListener);
        zzgoVar.setContentDescription(Flags.zzEz.get());
        return zzgoVar;
    }

    @Override // com.google.android.gms.internal.zzgv
    public void zza(View view, zzgt zzgtVar) {
        zzha zzf;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View zzgd = this.zzGD.zzgd();
        if (zzgd != null) {
            ViewParent parent = zzgd.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(zzgd);
            }
            ((FrameLayout) view).addView(zzgd, layoutParams);
            this.zzGy.zza(zzgtVar);
            return;
        }
        zzgv.zza zzaVar = this.zzGD;
        if (zzaVar instanceof zzgv.zzb) {
            zzgv.zzb zzbVar = (zzgv.zzb) zzaVar;
            if (zzbVar.getImages() == null || zzbVar.getImages().size() <= 0 || (zzf = zzf(zzbVar.getImages().get(0))) == null) {
                return;
            }
            try {
                IObjectWrapper zzfY = zzf.zzfY();
                if (zzfY != null) {
                    ImageView zzgo = zzgo();
                    zzgo.setImageDrawable((Drawable) com.google.android.gms.dynamic.zzd.zzI(zzfY));
                    zzgo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ((FrameLayout) view).addView(zzgo, layoutParams);
                }
            } catch (RemoteException e) {
                zzpf.w("Could not get drawable from image");
            }
        }
    }

    @Override // com.google.android.gms.internal.zzgv
    public void zza(View view, String str, JSONObject jSONObject, Map<String, WeakReference<View>> map, View view2) {
        String str2;
        JSONObject zzn;
        com.google.android.gms.common.internal.zzac.zzcU("performClick must be called on the main UI thread.");
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("asset", str);
            jSONObject2.put("template", this.zzGD.zzgb());
            final JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ad", this.zzGB);
            jSONObject3.put("click", jSONObject2);
            jSONObject3.put("has_custom_click_handler", this.zzGy.zzy(this.zzGD.getCustomTemplateId()) != null);
            if (Flags.zzEB.get().booleanValue()) {
                if (Flags.zzEC.get().booleanValue()) {
                    jSONObject3.put("asset_view_signal", zzb(map, view2));
                    str2 = "ad_view_signal";
                    zzn = zzo(view2);
                } else {
                    jSONObject3.put("view_rectangles", zza(map, view2));
                    str2 = "native_view_rectangle";
                    zzn = zzn(view2);
                }
                jSONObject3.put(str2, zzn);
            }
            if (jSONObject != null) {
                jSONObject3.put("click_point", jSONObject);
            }
            try {
                JSONObject optJSONObject = this.zzGB.optJSONObject("tracking_urls_and_actions");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                jSONObject2.put("click_signals", this.zzGE.zzS().zza(this.mContext, optJSONObject.optString("click_string"), view));
            } catch (Exception e) {
                zzpf.e("Exception obtaining click signals", e);
            }
            jSONObject3.put("ads_id", this.zzGG);
            this.zzGC.zza(new zzlr.zza(this) { // from class: com.google.android.gms.internal.zzgw.1
                @Override // com.google.android.gms.internal.zzlr.zza
                public void zze(zzje zzjeVar) {
                    zzjeVar.zza("google.afma.nativeAds.handleClickGmsg", jSONObject3);
                }
            });
        } catch (JSONException e2) {
            zzpf.e("Unable to create click JSON.", e2);
        }
    }

    public void zza(View view, Map<String, WeakReference<View>> map, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        if (Flags.zzEw.get().booleanValue()) {
            view.setOnTouchListener(onTouchListener);
            view.setClickable(true);
            view.setOnClickListener(onClickListener);
            if (map == null) {
                return;
            }
            for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                View view2 = entry.getValue().get();
                if (view2 != null) {
                    view2.setOnTouchListener(onTouchListener);
                    view2.setClickable(true);
                    view2.setOnClickListener(onClickListener);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.zzgv
    public void zza(View view, Map<String, WeakReference<View>> map, JSONObject jSONObject, View view2) {
        String str;
        com.google.android.gms.common.internal.zzac.zzcU("performClick must be called on the main UI thread.");
        if (map != null) {
            for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                if (view.equals(entry.getValue().get())) {
                    zza(view, entry.getKey(), jSONObject, map, view2);
                    return;
                }
            }
        }
        if (TrackJson.MEDIA_TYPE_PODCAST_EPISODE.equals(this.zzGD.zzgb())) {
            str = "2099";
        } else if (!TrackJson.MEDIA_TYPE_TRACK.equals(this.zzGD.zzgb())) {
            return;
        } else {
            str = "1099";
        }
        zza(view, str, jSONObject, map, view2);
    }

    @Override // com.google.android.gms.internal.zzgv
    public void zzb(View view, Map<String, WeakReference<View>> map) {
        String str;
        JSONObject zzn;
        com.google.android.gms.common.internal.zzac.zzcU("recordImpression must be called on the main UI thread.");
        zzq(true);
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.zzGB);
            jSONObject.put("ads_id", this.zzGG);
            if (Flags.zzEB.get().booleanValue()) {
                if (Flags.zzEC.get().booleanValue()) {
                    jSONObject.put("asset_view_signal", zzb(map, view));
                    str = "ad_view_signal";
                    zzn = zzo(view);
                } else {
                    jSONObject.put("view_rectangles", zza(map, view));
                    str = "native_view_rectangle";
                    zzn = zzn(view);
                }
                jSONObject.put(str, zzn);
            }
            this.zzGC.zza(new zzlr.zza(this) { // from class: com.google.android.gms.internal.zzgw.2
                @Override // com.google.android.gms.internal.zzlr.zza
                public void zze(zzje zzjeVar) {
                    zzjeVar.zza("google.afma.nativeAds.handleImpressionPing", jSONObject);
                }
            });
        } catch (JSONException e) {
            zzpf.e("Unable to create impression JSON.", e);
        }
        this.zzGy.zza(this);
        this.zzGy.zzbW();
    }

    @Override // com.google.android.gms.internal.zzgv
    public void zzc(MotionEvent motionEvent) {
        this.zzGE.addTouchEvent(motionEvent);
    }

    @Override // com.google.android.gms.internal.zzgv
    public void zzc(View view, Map<String, WeakReference<View>> map) {
        if (Flags.zzEv.get().booleanValue()) {
            return;
        }
        view.setOnTouchListener(null);
        view.setClickable(false);
        view.setOnClickListener(null);
        if (map == null) {
            return;
        }
        for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
            View view2 = entry.getValue().get();
            if (view2 != null) {
                view2.setOnTouchListener(null);
                view2.setClickable(false);
                view2.setOnClickListener(null);
            }
        }
    }

    @Override // com.google.android.gms.internal.zzgv
    public void zzd(View view, Map<String, WeakReference<View>> map) {
        synchronized (this.zzrU) {
            if (this.zzGF) {
                return;
            }
            if (view.isShown()) {
                if (view.getGlobalVisibleRect(new Rect(), null)) {
                    zzb(view, map);
                }
            }
        }
    }

    zzha zzf(Object obj) {
        if (obj instanceof IBinder) {
            return zzha.zza.zzB((IBinder) obj);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.zzgv
    public boolean zzgh() {
        zzgn zzgc = this.zzGD.zzgc();
        return zzgc != null && zzgc.zzfX();
    }

    public zzqr zzgk() {
        JSONObject jSONObject = this.zzGB;
        if (jSONObject == null || jSONObject.optJSONObject("overlay") == null) {
            return null;
        }
        zzqr zzgn = zzgn();
        zzgn.getView().setVisibility(8);
        this.zzGC.zza(new zza(zzgn).zzgq());
        return zzgn;
    }

    @Override // com.google.android.gms.internal.zzgv
    public View zzgl() {
        WeakReference<View> weakReference = this.zzGH;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void zzgm() {
        this.zzGy.zzcG();
    }

    zzqr zzgn() {
        zzqt zzcY = com.google.android.gms.ads.internal.zzw.zzcY();
        Context context = this.mContext;
        return zzcY.zza(context, zzej.zzk(context), false, false, this.zzGE, this.zztM);
    }

    ImageView zzgo() {
        return new ImageView(this.mContext);
    }

    public zzoq zzgp() {
        if (com.google.android.gms.ads.internal.zzw.zzdw().zzjY()) {
            if (this.zztY == null) {
                this.zztY = new zzoq(this.mContext, this.zzGy.getAdUnitId());
            }
            return this.zztY;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.zzgv
    public void zzj(View view) {
        this.zzGH = new WeakReference<>(view);
    }

    int[] zzk(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    int zzl(View view) {
        return view.getMeasuredWidth();
    }

    int zzm(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zzq(boolean z) {
        this.zzGF = z;
    }
}
