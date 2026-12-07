package com.google.android.gms.internal;

import android.content.Context;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.google.android.gms.ads.internal.config.Flags;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzlz
/* loaded from: classes.dex */
public class zzrb extends zzqs {
    public zzrb(zzqr zzqrVar, boolean z) {
        super(zzqrVar, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public WebResourceResponse zza(WebView webView, String str, Map<String, String> map) {
        if (!(webView instanceof zzqr)) {
            zzpf.w("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzqr zzqrVar = (zzqr) webView;
        if ("mraid.js".equalsIgnoreCase(new File(str).getName())) {
            if (zzqrVar.zzlA() != null) {
                zzqrVar.zzlA().zzhP();
            }
            try {
                return zzn(zzqrVar.getContext(), zzqrVar.zzlD().zzaZ, (zzqrVar.zzbN().zzzS ? Flags.zzCo : zzqrVar.zzlE() ? Flags.zzCn : Flags.zzCm).get());
            } catch (IOException | InterruptedException | ExecutionException | TimeoutException e) {
                String valueOf = String.valueOf(e.getMessage());
                zzpf.w(valueOf.length() != 0 ? "Could not fetch MRAID JS. ".concat(valueOf) : new String("Could not fetch MRAID JS. "));
                return null;
            }
        }
        return super.shouldInterceptRequest(webView, str);
    }

    protected WebResourceResponse zzn(Context context, String str, String str2) throws IOException, ExecutionException, InterruptedException, TimeoutException {
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", com.google.android.gms.ads.internal.zzw.zzcX().zzu(context, str));
        hashMap.put("Cache-Control", "max-stale=3600");
        String str3 = (String) (new zzpq(context).zzc(str2, hashMap).get(60L, TimeUnit.SECONDS));
        if (str3 == null) {
            return null;
        }
        return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(str3.getBytes("UTF-8")));
    }
}
