package com.google.android.gms.internal;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.internal.zzdb;
import java.util.Map;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public interface zzqr extends com.google.android.gms.ads.internal.zzu, zzdb.zzb, zzje {
    void destroy();

    Context getContext();

    ViewGroup.LayoutParams getLayoutParams();

    void getLocationOnScreen(int[] iArr);

    int getMeasuredHeight();

    int getMeasuredWidth();

    ViewParent getParent();

    String getRequestId();

    int getRequestedOrientation();

    View getView();

    WebView getWebView();

    boolean isDestroyed();

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    void measure(int i, int i2);

    void onPause();

    void onResume();

    void setBackgroundColor(int i);

    void setContext(Context context);

    void setOnClickListener(View.OnClickListener onClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setRequestedOrientation(int i);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    void stopLoading();

    void zzK(boolean z);

    void zzL(boolean z);

    void zzM(boolean z);

    void zzN(boolean z);

    void zzQ(int i);

    void zza(Context context, zzej zzejVar, zzgg zzggVar);

    void zza(zzej zzejVar);

    void zza(zzqw zzqwVar);

    void zza(String str, Map<String, ?> map);

    @Override // com.google.android.gms.internal.zzje
    void zza(String str, JSONObject jSONObject);

    void zzb(com.google.android.gms.ads.internal.overlay.zze zzeVar);

    void zzb(zzgt zzgtVar);

    com.google.android.gms.ads.internal.zze zzbJ();

    zzej zzbN();

    void zzbe(String str);

    void zzbf(String str);

    void zzc(com.google.android.gms.ads.internal.overlay.zze zzeVar);

    void zzhT();

    @Override // com.google.android.gms.internal.zzje
    void zzj(String str, String str2);

    zzqs zzlA();

    boolean zzlB();

    zzaw zzlC();

    zzqc zzlD();

    boolean zzlE();

    void zzlF();

    boolean zzlG();

    boolean zzlH();

    zzqq zzlI();

    zzge zzlJ();

    zzgf zzlK();

    zzqw zzlL();

    boolean zzlM();

    void zzlN();

    void zzlO();

    View.OnClickListener zzlP();

    zzgt zzlQ();

    void zzlR();

    void zzlu();

    void zzlv();

    Activity zzlw();

    Context zzlx();

    com.google.android.gms.ads.internal.overlay.zze zzly();

    com.google.android.gms.ads.internal.overlay.zze zzlz();
}
