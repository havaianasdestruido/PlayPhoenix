package com.google.android.gms.internal;

import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzkr {
    private final zzqr zzIh;
    private final String zzMs;

    public zzkr(zzqr zzqrVar) {
        this(zzqrVar, "");
    }

    public zzkr(zzqr zzqrVar, String str) {
        this.zzIh = zzqrVar;
        this.zzMs = str;
    }

    public void zza(int i, int i2, int i3, int i4, float f, int i5) {
        try {
            this.zzIh.zzb("onScreenInfoChanged", new JSONObject().put("width", i).put("height", i2).put("maxSizeWidth", i3).put("maxSizeHeight", i4).put("density", f).put("rotation", i5));
        } catch (JSONException e) {
            zzpf.e("Error occured while obtaining screen information.", e);
        }
    }

    public void zzaA(String str) {
        try {
            this.zzIh.zzb("onStateChanged", new JSONObject().put("state", str));
        } catch (JSONException e) {
            zzpf.e("Error occured while dispatching state change.", e);
        }
    }

    public void zzay(String str) {
        try {
            this.zzIh.zzb("onError", new JSONObject().put("message", str).put("action", this.zzMs));
        } catch (JSONException e) {
            zzpf.e("Error occurred while dispatching error event.", e);
        }
    }

    public void zzaz(String str) {
        try {
            this.zzIh.zzb("onReadyEventReceived", new JSONObject().put("js", str));
        } catch (JSONException e) {
            zzpf.e("Error occured while dispatching ready Event.", e);
        }
    }

    public void zzb(int i, int i2, int i3, int i4) {
        try {
            this.zzIh.zzb("onSizeChanged", new JSONObject().put("x", i).put("y", i2).put("width", i3).put("height", i4));
        } catch (JSONException e) {
            zzpf.e("Error occured while dispatching size change.", e);
        }
    }

    public void zzc(int i, int i2, int i3, int i4) {
        try {
            this.zzIh.zzb("onDefaultPositionReceived", new JSONObject().put("x", i).put("y", i2).put("width", i3).put("height", i4));
        } catch (JSONException e) {
            zzpf.e("Error occured while dispatching default position.", e);
        }
    }
}
