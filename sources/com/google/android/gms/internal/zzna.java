package com.google.android.gms.internal;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzna {
    private String zzGg;
    private final zzmf zzLd;
    private List<String> zzQk;
    private String zzTD;
    private String zzTE;
    private List<String> zzTF;
    private String zzTG;
    private String zzTH;
    private String zzTI;
    private List<String> zzTJ;
    private zzoj zzTV;
    private List<String> zzTW;
    private List<String> zzTX;
    private zzmk zzTZ;
    private String zzUb;
    private List<String> zzUc;
    private boolean zzUd;
    private String zzUe;
    private zzom zzUf;
    private boolean zzUg;
    private long zzTK = -1;
    private boolean zzTL = false;
    private final long zzTM = -1;
    private long zzTN = -1;
    private int mOrientation = -1;
    private boolean zzTO = false;
    private boolean zzTP = false;
    private boolean zzTQ = false;
    private boolean zzTR = true;
    private boolean zzTS = true;
    private String zzTT = "";
    private boolean zzTU = false;
    private boolean zzKP = false;
    private boolean zzTY = false;
    private boolean zzUa = false;

    public zzna(zzmf zzmfVar, String str) {
        this.zzTE = str;
        this.zzLd = zzmfVar;
    }

    private void zzA(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Use-HTTPS");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzTQ = Boolean.valueOf(list.get(0)).booleanValue();
    }

    private void zzB(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Content-Url-Opted-Out");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzTR = Boolean.valueOf(list.get(0)).booleanValue();
    }

    private void zzC(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Content-Vertical-Opted-Out");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzTS = Boolean.valueOf(list.get(0)).booleanValue();
    }

    private void zzD(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Gws-Query-Id");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzTT = list.get(0);
    }

    private void zzE(Map<String, List<String>> map) {
        String zzc = zzc(map, "X-Afma-Fluid");
        if (zzc == null || !zzc.equals("height")) {
            return;
        }
        this.zzTU = true;
    }

    private void zzF(Map<String, List<String>> map) {
        this.zzKP = "native_express".equals(zzc(map, "X-Afma-Ad-Format"));
    }

    private void zzG(Map<String, List<String>> map) {
        this.zzTV = zzoj.zzaQ(zzc(map, "X-Afma-Rewards"));
    }

    private void zzH(Map<String, List<String>> map) {
        if (this.zzTW != null) {
            return;
        }
        this.zzTW = zze(map, "X-Afma-Reward-Video-Start-Urls");
    }

    private void zzI(Map<String, List<String>> map) {
        if (this.zzTX != null) {
            return;
        }
        this.zzTX = zze(map, "X-Afma-Reward-Video-Complete-Urls");
    }

    private void zzJ(Map<String, List<String>> map) {
        this.zzTY = zzf(map, "X-Afma-Use-Displayed-Impression") | this.zzTY;
    }

    private void zzK(Map<String, List<String>> map) {
        this.zzUa = zzf(map, "X-Afma-Auto-Collect-Location") | this.zzUa;
    }

    private void zzL(Map<String, List<String>> map) {
        List<String> zze = zze(map, "X-Afma-Remote-Ping-Urls");
        if (zze != null) {
            this.zzUc = zze;
        }
    }

    private void zzM(Map<String, List<String>> map) {
        String zzc = zzc(map, "X-Afma-Auto-Protection-Configuration");
        if (zzc != null && !TextUtils.isEmpty(zzc)) {
            try {
                this.zzTZ = zzmk.zzf(new JSONObject(zzc));
                return;
            } catch (JSONException e) {
                zzpf.w("Error parsing configuration JSON", e);
                this.zzTZ = new zzmk();
                return;
            }
        }
        Uri.Builder buildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204").buildUpon();
        buildUpon.appendQueryParameter("id", "gmob-apps-blocked-navigation");
        if (!TextUtils.isEmpty(this.zzTH)) {
            buildUpon.appendQueryParameter("debugDialog", this.zzTH);
        }
        boolean booleanValue = Flags.zzBH.get().booleanValue();
        String valueOf = String.valueOf(buildUpon.toString());
        String valueOf2 = String.valueOf("navigationURL");
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18 + String.valueOf(valueOf2).length());
        sb.append(valueOf);
        sb.append("&");
        sb.append(valueOf2);
        sb.append("={NAVIGATION_URL}");
        this.zzTZ = new zzmk(booleanValue, Arrays.asList(sb.toString()));
    }

    private void zzN(Map<String, List<String>> map) {
        this.zzUb = zzc(map, "Set-Cookie");
    }

    private void zzO(Map<String, List<String>> map) {
        String zzc = zzc(map, "X-Afma-Safe-Browsing");
        if (TextUtils.isEmpty(zzc)) {
            return;
        }
        try {
            this.zzUf = zzom.zzh(new JSONObject(zzc));
        } catch (JSONException e) {
            zzpf.w("Error parsing safe browsing header", e);
        }
    }

    private void zzP(Map<String, List<String>> map) {
        String zzc = zzc(map, "X-Afma-Pool");
        if (TextUtils.isEmpty(zzc)) {
            return;
        }
        try {
            this.zzUg = new JSONObject(zzc).getBoolean("never_pool");
        } catch (JSONException e) {
            zzpf.w("Error parsing interstitial pool header", e);
        }
    }

    static String zzc(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    static long zzd(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        if (list == null || list.isEmpty()) {
            return -1L;
        }
        String str2 = list.get(0);
        try {
            return (long) (Float.parseFloat(str2) * 1000.0f);
        } catch (NumberFormatException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length());
            sb.append("Could not parse float from ");
            sb.append(str);
            sb.append(" header: ");
            sb.append(str2);
            zzpf.w(sb.toString());
            return -1L;
        }
    }

    static List<String> zze(Map<String, List<String>> map, String str) {
        String str2;
        List<String> list = map.get(str);
        if (list == null || list.isEmpty() || (str2 = list.get(0)) == null) {
            return null;
        }
        return Arrays.asList(str2.trim().split("\\s+"));
    }

    private boolean zzf(Map<String, List<String>> map, String str) {
        List<String> list = map.get(str);
        return (list == null || list.isEmpty() || !Boolean.valueOf(list.get(0)).booleanValue()) ? false : true;
    }

    private void zzl(Map<String, List<String>> map) {
        this.zzTD = zzc(map, "X-Afma-Ad-Size");
    }

    private void zzm(Map<String, List<String>> map) {
        this.zzUe = zzc(map, "X-Afma-Ad-Slot-Size");
    }

    private void zzn(Map<String, List<String>> map) {
        List<String> zze = zze(map, "X-Afma-Click-Tracking-Urls");
        if (zze != null) {
            this.zzTF = zze;
        }
    }

    private void zzo(Map<String, List<String>> map) {
        this.zzTG = zzc(map, "X-Afma-Debug-Signals");
    }

    private void zzp(Map<String, List<String>> map) {
        List<String> list = map.get("X-Afma-Debug-Dialog");
        if (list == null || list.isEmpty()) {
            return;
        }
        this.zzTH = list.get(0);
    }

    private void zzq(Map<String, List<String>> map) {
        List<String> zze = zze(map, "X-Afma-Tracking-Urls");
        if (zze != null) {
            this.zzTJ = zze;
        }
    }

    private void zzr(Map<String, List<String>> map) {
        long zzd = zzd(map, "X-Afma-Interstitial-Timeout");
        if (zzd != -1) {
            this.zzTK = zzd;
        }
    }

    private void zzs(Map<String, List<String>> map) {
        this.zzTI = zzc(map, "X-Afma-ActiveView");
    }

    private void zzt(Map<String, List<String>> map) {
        this.zzTP = "native".equals(zzc(map, "X-Afma-Ad-Format"));
    }

    private void zzu(Map<String, List<String>> map) {
        this.zzTO = zzf(map, "X-Afma-Custom-Rendering-Allowed") | this.zzTO;
    }

    private void zzv(Map<String, List<String>> map) {
        this.zzTL = zzf(map, "X-Afma-Mediation") | this.zzTL;
    }

    private void zzw(Map<String, List<String>> map) {
        this.zzUd = zzf(map, "X-Afma-Render-In-Browser") | this.zzUd;
    }

    private void zzx(Map<String, List<String>> map) {
        List<String> zze = zze(map, "X-Afma-Manual-Tracking-Urls");
        if (zze != null) {
            this.zzQk = zze;
        }
    }

    private void zzy(Map<String, List<String>> map) {
        long zzd = zzd(map, "X-Afma-Refresh-Rate");
        if (zzd != -1) {
            this.zzTN = zzd;
        }
    }

    private void zzz(Map<String, List<String>> map) {
        int zzkV;
        List<String> list = map.get("X-Afma-Orientation");
        if (list == null || list.isEmpty()) {
            return;
        }
        String str = list.get(0);
        if ("portrait".equalsIgnoreCase(str)) {
            zzkV = com.google.android.gms.ads.internal.zzw.zzcZ().zzkW();
        } else if (!"landscape".equalsIgnoreCase(str)) {
            return;
        } else {
            zzkV = com.google.android.gms.ads.internal.zzw.zzcZ().zzkV();
        }
        this.mOrientation = zzkV;
    }

    public void zzb(String str, Map<String, List<String>> map, String str2) {
        this.zzGg = str2;
        zzk(map);
    }

    public void zzk(Map<String, List<String>> map) {
        zzl(map);
        zzm(map);
        zzn(map);
        zzo(map);
        zzp(map);
        zzq(map);
        zzr(map);
        zzv(map);
        zzx(map);
        zzy(map);
        zzz(map);
        zzs(map);
        zzA(map);
        zzu(map);
        zzt(map);
        zzB(map);
        zzC(map);
        zzD(map);
        zzE(map);
        zzF(map);
        zzG(map);
        zzH(map);
        zzI(map);
        zzJ(map);
        zzK(map);
        zzN(map);
        zzM(map);
        zzL(map);
        zzO(map);
        zzw(map);
        zzP(map);
    }

    public zzmi zzo(long j) {
        return new zzmi(this.zzLd, this.zzTE, this.zzGg, this.zzTF, this.zzTJ, this.zzTK, this.zzTL, -1L, this.zzQk, this.zzTN, this.mOrientation, this.zzTD, j, this.zzTH, this.zzTI, this.zzTO, this.zzTP, this.zzTQ, this.zzTR, false, this.zzTT, this.zzTU, this.zzKP, this.zzTV, this.zzTW, this.zzTX, this.zzTY, this.zzTZ, this.zzUa, this.zzUb, this.zzUc, this.zzUd, this.zzUe, this.zzUf, this.zzTG, this.zzTS, this.zzUg);
    }
}
