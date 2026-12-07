package com.google.android.gms.internal;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.music.cloudclient.TrackJson;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzpn {
    private final Object zzrU = new Object();
    private String zzXB = "";
    private String zzXC = "";
    private boolean zzXD = false;
    protected String zzXE = "";

    private Uri zzb(Context context, String str, String str2, String str3) {
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        buildUpon.appendQueryParameter("linkedDeviceId", zzY(context));
        buildUpon.appendQueryParameter("adSlotPath", str2);
        buildUpon.appendQueryParameter("afmaVersion", str3);
        return buildUpon.build();
    }

    private void zzm(Context context, String str, String str2) {
        com.google.android.gms.ads.internal.zzw.zzcX().zza(context, zzb(context, Flags.zzFd.get(), str, str2));
    }

    public void zzJ(boolean z) {
        synchronized (this.zzrU) {
            this.zzXD = z;
        }
    }

    public String zzY(Context context) {
        String str;
        synchronized (this.zzrU) {
            if (TextUtils.isEmpty(this.zzXB)) {
                String zzv = com.google.android.gms.ads.internal.zzw.zzcX().zzv(context, "debug_signals_id.txt");
                this.zzXB = zzv;
                if (TextUtils.isEmpty(zzv)) {
                    this.zzXB = com.google.android.gms.ads.internal.zzw.zzcX().zzkQ();
                    com.google.android.gms.ads.internal.zzw.zzcX().zzg(context, "debug_signals_id.txt", this.zzXB);
                }
            }
            str = this.zzXB;
        }
        return str;
    }

    public void zza(Context context, String str, String str2, String str3) {
        Uri.Builder buildUpon = zzb(context, Flags.zzFg.get(), str3, str).buildUpon();
        buildUpon.appendQueryParameter("debugData", str2);
        com.google.android.gms.ads.internal.zzw.zzcX().zzf(context, str, buildUpon.build().toString());
    }

    protected void zza(final Context context, final String str, final boolean z, final boolean z2) {
        if (context instanceof Activity) {
            zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzpn.1
                @Override // java.lang.Runnable
                public void run() {
                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setMessage(str);
                    builder.setTitle(z ? "Error" : "Info");
                    if (z2) {
                        builder.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
                    } else {
                        builder.setPositiveButton("Learn More", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzpn.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                com.google.android.gms.ads.internal.zzw.zzcX().zza(context, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
                            }
                        });
                        builder.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
                    }
                    builder.create().show();
                }
            });
        } else {
            zzpf.i("Can not create dialog without Activity Context");
        }
    }

    public void zzbc(String str) {
        synchronized (this.zzrU) {
            this.zzXC = str;
        }
    }

    public void zzh(Context context, String str, String str2) {
        if (!zzj(context, str, str2)) {
            zza(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
        } else if (TrackJson.MEDIA_TYPE_PODCAST_EPISODE.equals(this.zzXE)) {
            zzpf.d("Creative is not pushed for this device.");
            zza(context, "There was no creative pushed from DFP to the device.", false, false);
        } else if (TrackJson.MEDIA_TYPE_TRACK.equals(this.zzXE)) {
            zzpf.d("The app is not linked for creative preview.");
            zzm(context, str, str2);
        } else if ("0".equals(this.zzXE)) {
            zzpf.d("Device is linked for in app preview.");
            zza(context, "The device is successfully linked for creative preview.", false, true);
        }
    }

    public void zzi(Context context, String str, String str2) {
        if (!zzk(context, str, str2)) {
            zzm(context, str, str2);
            return;
        }
        zzpf.d("Device is linked for debug signals.");
        zza(context, "The device is successfully linked for troubleshooting.", false, true);
    }

    boolean zzj(Context context, String str, String str2) {
        String zzl = zzl(context, zzb(context, Flags.zzFe.get(), str, str2).toString(), str2);
        if (TextUtils.isEmpty(zzl)) {
            zzpf.d("Not linked for in app preview.");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(zzl.trim());
            String optString = jSONObject.optString("gct");
            this.zzXE = jSONObject.optString(NotificationCompat.CATEGORY_STATUS);
            zzbc(optString);
            return true;
        } catch (JSONException e) {
            zzpf.w("Fail to get in app preview response json.", e);
            return false;
        }
    }

    boolean zzk(Context context, String str, String str2) {
        String zzl = zzl(context, zzb(context, Flags.zzFf.get(), str, str2).toString(), str2);
        if (TextUtils.isEmpty(zzl)) {
            zzpf.d("Not linked for debug signals.");
            return false;
        }
        try {
            boolean equals = TrackJson.MEDIA_TYPE_TRACK.equals(new JSONObject(zzl.trim()).optString("debug_mode"));
            zzJ(equals);
            return equals;
        } catch (JSONException e) {
            zzpf.w("Fail to get debug mode response json.", e);
            return false;
        }
    }

    protected String zzl(Context context, String str, String str2) {
        TimeoutException e = null;
        String str3;
        String valueOf;
        String str4;
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", com.google.android.gms.ads.internal.zzw.zzcX().zzu(context, str2));
        zzqh<String> zzc = new zzpq(context).zzc(str, hashMap);
        try {
            return zzc.get(Flags.zzFh.get().intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e_caught) {
            e_caught = e_caught;
            str3 = "Interrupted while retriving a response from: ";
            valueOf = String.valueOf(str);
            if (valueOf.length() == 0) {
                str4 = new String("Interrupted while retriving a response from: ");
                zzpf.e(str4, e_caught);
                zzc.cancel(true);
                return null;
            }
            str4 = str3.concat(valueOf);
            zzpf.e(str4, e_caught);
            zzc.cancel(true);
            return null;
        } catch (TimeoutException e2) {
            str3 = "Timeout while retriving a response from: ";
            valueOf = String.valueOf(str);
            if (valueOf.length() == 0) {
                str4 = new String("Timeout while retriving a response from: ");
                zzpf.e(str4, e2);
                zzc.cancel(true);
                return null;
            }
            str4 = str3.concat(valueOf);
            zzpf.e(str4, e2);
            zzc.cancel(true);
            return null;
        } catch (Exception e3) {
            String valueOf2 = String.valueOf(str);
            zzpf.e(valueOf2.length() != 0 ? "Error retriving a response from: ".concat(valueOf2) : new String("Error retriving a response from: "), e3);
            return null;
        }
    }

    public String zzld() {
        String str;
        synchronized (this.zzrU) {
            str = this.zzXC;
        }
        return str;
    }

    public boolean zzle() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzXD;
        }
        return z;
    }
}
