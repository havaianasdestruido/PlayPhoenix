package com.google.android.gms.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import java.util.Locale;

@zzlz
/* loaded from: classes.dex */
public final class zznd {
    public final int phoneType;
    public final int zzRt;
    public final int zzRu;
    public final String zzUA;
    public final int zzUB;
    public final int zzUC;
    public final int zzUD;
    public final int zzUE;
    public final int zzUF;
    public final double zzUG;
    public final boolean zzUH;
    public final boolean zzUI;
    public final int zzUJ;
    public final String zzUK;
    public final boolean zzUL;
    public final int zzUq;
    public final boolean zzUr;
    public final boolean zzUs;
    public final String zzUt;
    public final String zzUu;
    public final boolean zzUv;
    public final boolean zzUw;
    public final boolean zzUx;
    public final boolean zzUy;
    public final String zzUz;
    public final float zzxD;

    /* loaded from: classes.dex */
    public static final class zza {
        private int phoneType;
        private int zzRt;
        private int zzRu;
        private String zzUA;
        private int zzUB;
        private int zzUC;
        private int zzUD;
        private int zzUE;
        private int zzUF;
        private double zzUG;
        private boolean zzUH;
        private boolean zzUI;
        private int zzUJ;
        private String zzUK;
        private boolean zzUL;
        private int zzUq;
        private boolean zzUr;
        private boolean zzUs;
        private String zzUt;
        private String zzUu;
        private boolean zzUv;
        private boolean zzUw;
        private boolean zzUx;
        private boolean zzUy;
        private String zzUz;
        private float zzxD;

        public zza(Context context) {
            DisplayMetrics displayMetrics;
            PackageManager packageManager = context.getPackageManager();
            zzw(context);
            zzx(context);
            zzy(context);
            Locale locale = Locale.getDefault();
            this.zzUr = zza(packageManager, "geo:0,0?q=donuts") != null;
            this.zzUs = zza(packageManager, "http://www.google.com") != null;
            this.zzUu = locale.getCountry();
            this.zzUv = zzeo.zzfd().zzln();
            this.zzUw = com.google.android.gms.common.util.zzi.zzbi(context);
            this.zzUz = locale.getLanguage();
            this.zzUA = zza(context, packageManager);
            Resources resources = context.getResources();
            if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
                return;
            }
            this.zzxD = displayMetrics.density;
            this.zzRt = displayMetrics.widthPixels;
            this.zzRu = displayMetrics.heightPixels;
        }

        public zza(Context context, zznd zzndVar) {
            context.getPackageManager();
            zzw(context);
            zzx(context);
            zzy(context);
            zzz(context);
            this.zzUr = zzndVar.zzUr;
            this.zzUs = zzndVar.zzUs;
            this.zzUu = zzndVar.zzUu;
            this.zzUv = zzndVar.zzUv;
            this.zzUw = zzndVar.zzUw;
            this.zzUz = zzndVar.zzUz;
            this.zzUA = zzndVar.zzUA;
            this.zzxD = zzndVar.zzxD;
            this.zzRt = zzndVar.zzRt;
            this.zzRu = zzndVar.zzRu;
        }

        private static ResolveInfo zza(PackageManager packageManager, String str) {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), 65536);
        }

        private static String zza(Context context, PackageManager packageManager) {
            ActivityInfo activityInfo;
            ResolveInfo zza = zza(packageManager, "market://details?id=com.google.android.gms.ads");
            if (zza == null || (activityInfo = zza.activityInfo) == null) {
                return null;
            }
            try {
                PackageInfo packageInfo = zzaca.zzbp(context).getPackageInfo(activityInfo.packageName, 0);
                if (packageInfo != null) {
                    int i = packageInfo.versionCode;
                    String valueOf = String.valueOf(activityInfo.packageName);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 12);
                    sb.append(i);
                    sb.append(".");
                    sb.append(valueOf);
                    return sb.toString();
                }
                return null;
            } catch (PackageManager.NameNotFoundException e) {
                return null;
            }
        }

        private void zzw(Context context) {
            AudioManager zzR = com.google.android.gms.ads.internal.zzw.zzcX().zzR(context);
            if (zzR != null) {
                try {
                    this.zzUq = zzR.getMode();
                    this.zzUx = zzR.isMusicActive();
                    this.zzUy = zzR.isSpeakerphoneOn();
                    this.zzUB = zzR.getStreamVolume(3);
                    this.zzUE = zzR.getRingerMode();
                    this.zzUF = zzR.getStreamVolume(2);
                    return;
                } catch (Throwable th) {
                    com.google.android.gms.ads.internal.zzw.zzdb().zza(th, "DeviceInfo.gatherAudioInfo");
                }
            }
            this.zzUq = -2;
            this.zzUx = false;
            this.zzUy = false;
            this.zzUB = 0;
            this.zzUE = 0;
            this.zzUF = 0;
        }

        private void zzx(Context context) {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            this.zzUt = telephonyManager.getNetworkOperator();
            this.zzUD = telephonyManager.getNetworkType();
            this.phoneType = telephonyManager.getPhoneType();
            this.zzUC = -2;
            this.zzUI = false;
            this.zzUJ = -1;
            if (com.google.android.gms.ads.internal.zzw.zzcX().zze(context, context.getPackageName(), "android.permission.ACCESS_NETWORK_STATE")) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    this.zzUC = activeNetworkInfo.getType();
                    this.zzUJ = activeNetworkInfo.getDetailedState().ordinal();
                } else {
                    this.zzUC = -1;
                }
                if (Build.VERSION.SDK_INT >= 16) {
                    this.zzUI = connectivityManager.isActiveNetworkMetered();
                }
            }
        }

        private void zzy(Context context) {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            boolean z = false;
            if (registerReceiver != null) {
                int intExtra = registerReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
                this.zzUG = registerReceiver.getIntExtra("level", -1) / registerReceiver.getIntExtra("scale", -1);
                if (intExtra == 2 || intExtra == 5) {
                    z = true;
                }
            } else {
                this.zzUG = -1.0d;
            }
            this.zzUH = z;
        }

        private void zzz(Context context) {
            this.zzUK = Build.FINGERPRINT;
            this.zzUL = zzgm.zzo(context);
        }

        public zznd zzjI() {
            return new zznd(this.zzUq, this.zzUr, this.zzUs, this.zzUt, this.zzUu, this.zzUv, this.zzUw, this.zzUx, this.zzUy, this.zzUz, this.zzUA, this.zzUB, this.zzUC, this.zzUD, this.phoneType, this.zzUE, this.zzUF, this.zzxD, this.zzRt, this.zzRu, this.zzUG, this.zzUH, this.zzUI, this.zzUJ, this.zzUK, this.zzUL);
        }
    }

    zznd(int i, boolean z, boolean z2, String str, String str2, boolean z3, boolean z4, boolean z5, boolean z6, String str3, String str4, int i2, int i3, int i4, int i5, int i6, int i7, float f, int i8, int i9, double d, boolean z7, boolean z8, int i10, String str5, boolean z9) {
        this.zzUq = i;
        this.zzUr = z;
        this.zzUs = z2;
        this.zzUt = str;
        this.zzUu = str2;
        this.zzUv = z3;
        this.zzUw = z4;
        this.zzUx = z5;
        this.zzUy = z6;
        this.zzUz = str3;
        this.zzUA = str4;
        this.zzUB = i2;
        this.zzUC = i3;
        this.zzUD = i4;
        this.phoneType = i5;
        this.zzUE = i6;
        this.zzUF = i7;
        this.zzxD = f;
        this.zzRt = i8;
        this.zzRu = i9;
        this.zzUG = d;
        this.zzUH = z7;
        this.zzUI = z8;
        this.zzUJ = i10;
        this.zzUK = str5;
        this.zzUL = z9;
    }
}
