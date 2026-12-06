package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.TextureView;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzgc;
import com.google.android.gms.internal.zzge;
import com.google.android.gms.internal.zzgg;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpp;
import com.google.android.gms.internal.zzqc;
import java.util.concurrent.TimeUnit;

@zzlz
/* loaded from: classes.dex */
public class zzz {
    private final Context mContext;
    private final zzgg zzNH;
    private boolean zzNL;
    private final String zzOI;
    private final zzge zzOJ;
    private final long[] zzOL;
    private final String[] zzOM;
    private zzj zzOR;
    private boolean zzOS;
    private boolean zzOT;
    private final zzqc zzuv;
    private final zzpp zzOK = new zzpp.zzb().zza("min_1", Double.MIN_VALUE, 1.0d).zza("1_5", 1.0d, 5.0d).zza("5_10", 5.0d, 10.0d).zza("10_20", 10.0d, 20.0d).zza("20_30", 20.0d, 30.0d).zza("30_max", 30.0d, Double.MAX_VALUE).zzlf();
    private boolean zzON = false;
    private boolean zzOO = false;
    private boolean zzOP = false;
    private boolean zzOQ = false;
    private long zzOU = -1;

    public zzz(Context context, zzqc zzqcVar, String str, zzgg zzggVar, zzge zzgeVar) {
        this.mContext = context;
        this.zzuv = zzqcVar;
        this.zzOI = str;
        this.zzNH = zzggVar;
        this.zzOJ = zzgeVar;
        String str2 = Flags.zzBW.get();
        if (str2 == null) {
            this.zzOM = new String[0];
            this.zzOL = new long[0];
            return;
        }
        String[] split = TextUtils.split(str2, ",");
        this.zzOM = new String[split.length];
        this.zzOL = new long[split.length];
        for (int i = 0; i < split.length; i++) {
            try {
                this.zzOL[i] = Long.parseLong(split[i]);
            } catch (NumberFormatException e) {
                zzpf.w("Unable to parse frame hash target time number.", e);
                this.zzOL[i] = -1;
            }
        }
    }

    private void zzc(zzj zzjVar) {
        long longValue = Flags.zzBX.get().longValue();
        long currentPosition = zzjVar.getCurrentPosition();
        int i = 0;
        while (true) {
            String[] strArr = this.zzOM;
            if (i >= strArr.length) {
                return;
            }
            if (strArr[i] == null && longValue > Math.abs(currentPosition - this.zzOL[i])) {
                this.zzOM[i] = zza((TextureView) zzjVar);
                return;
            }
            i++;
        }
    }

    private void zziC() {
        if (this.zzOP && !this.zzOQ) {
            zzgc.zza(this.zzNH, this.zzOJ, "vff2");
            this.zzOQ = true;
        }
        long nanoTime = com.google.android.gms.ads.internal.zzw.zzdd().nanoTime();
        if (this.zzNL && this.zzOT && this.zzOU != -1) {
            double nanos = TimeUnit.SECONDS.toNanos(1L);
            double d = nanoTime - this.zzOU;
            Double.isNaN(nanos);
            Double.isNaN(d);
            this.zzOK.zza(nanos / d);
        }
        this.zzOT = this.zzNL;
        this.zzOU = nanoTime;
    }

    public void onStop() {
        if (!Flags.zzBV.get().booleanValue() || this.zzOS) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("type", "native-player-metrics");
        bundle.putString("request", this.zzOI);
        bundle.putString("player", this.zzOR.zzhH());
        for (zzpp.zza zzaVar : this.zzOK.getBuckets()) {
            String valueOf = String.valueOf("fps_c_");
            String valueOf2 = String.valueOf(zzaVar.name);
            bundle.putString(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), Integer.toString(zzaVar.count));
            String valueOf3 = String.valueOf("fps_p_");
            String valueOf4 = String.valueOf(zzaVar.name);
            bundle.putString(valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3), Double.toString(zzaVar.zzXQ));
        }
        for (int i = 0; i < this.zzOL.length; i++) {
            String str = this.zzOM[i];
            if (str != null) {
                String valueOf5 = String.valueOf("fh_");
                String valueOf6 = String.valueOf(Long.valueOf(this.zzOL[i]));
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length());
                sb.append(valueOf5);
                sb.append(valueOf6);
                bundle.putString(sb.toString(), str);
            }
        }
        com.google.android.gms.ads.internal.zzw.zzcX().zza(this.mContext, this.zzuv.zzaZ, "gmob-apps", bundle, true);
        this.zzOS = true;
    }

    String zza(TextureView textureView) {
        Bitmap bitmap = textureView.getBitmap(8, 8);
        long j = 63;
        int i = 0;
        long j2 = 0;
        while (i < 8) {
            long j3 = j;
            long j4 = j2;
            int i2 = 0;
            while (i2 < 8) {
                int pixel = bitmap.getPixel(i2, i);
                j4 |= ((Color.blue(pixel) + Color.red(pixel)) + Color.green(pixel) > 128 ? 1L : 0L) << ((int) j3);
                i2++;
                j3--;
            }
            i++;
            j2 = j4;
            j = j3;
        }
        return String.format("%016X", Long.valueOf(j2));
    }

    public void zza(zzj zzjVar) {
        zzgc.zza(this.zzNH, this.zzOJ, "vpc2");
        this.zzON = true;
        zzgg zzggVar = this.zzNH;
        if (zzggVar != null) {
            zzggVar.zzh("vpn", zzjVar.zzhH());
        }
        this.zzOR = zzjVar;
    }

    public void zzb(zzj zzjVar) {
        zziC();
        zzc(zzjVar);
    }

    public void zziD() {
        this.zzNL = true;
        if (!this.zzOO || this.zzOP) {
            return;
        }
        zzgc.zza(this.zzNH, this.zzOJ, "vfp2");
        this.zzOP = true;
    }

    public void zziE() {
        this.zzNL = false;
    }

    public void zzid() {
        if (!this.zzON || this.zzOO) {
            return;
        }
        zzgc.zza(this.zzNH, this.zzOJ, "vfr2");
        this.zzOO = true;
    }
}
