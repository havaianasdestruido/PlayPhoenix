package com.google.android.gms.internal;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.google.android.gms.ads.R;
import com.google.android.gms.ads.internal.config.Flags;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzpm {
    private final Context mContext;
    private int mState;
    private final float zzMm;
    private String zzXs;
    private float zzXt;
    private float zzXu;
    private float zzXv;
    private String zztL;
    private String zzww;

    public zzpm(Context context) {
        this.mState = 0;
        this.mContext = context;
        this.zzMm = context.getResources().getDisplayMetrics().density;
    }

    public zzpm(Context context, String str) {
        this(context);
        this.zzXs = str;
    }

    private int zza(List<String> list, String str, boolean z) {
        if (z) {
            list.add(str);
            return list.size() - 1;
        }
        return -1;
    }

    static String zzbb(String str) {
        if (TextUtils.isEmpty(str)) {
            return "No debug information";
        }
        Uri build = new Uri.Builder().encodedQuery(str.replaceAll("\\+", "%20")).build();
        StringBuilder sb = new StringBuilder();
        Map<String, String> zzf = com.google.android.gms.ads.internal.zzw.zzcX().zzf(build);
        for (String str2 : zzf.keySet()) {
            sb.append(str2);
            sb.append(" = ");
            sb.append(zzf.get(str2));
            sb.append("\n\n");
        }
        String trim = sb.toString().trim();
        return !TextUtils.isEmpty(trim) ? trim : "No debug information";
    }

    private void zzkZ() {
        if (!(this.mContext instanceof Activity)) {
            zzpf.i("Can not create dialog without Activity Context");
            return;
        }
        Resources resources = com.google.android.gms.ads.internal.zzw.zzdb().getResources();
        String string = resources != null ? resources.getString(R.string.debug_menu_title) : "Select a Debug Mode";
        String string2 = resources != null ? resources.getString(R.string.debug_menu_ad_information) : "Ad Information";
        String string3 = resources != null ? resources.getString(R.string.debug_menu_creative_preview) : "Creative Preview";
        String string4 = resources != null ? resources.getString(R.string.debug_menu_troubleshooting) : "Troubleshooting";
        ArrayList arrayList = new ArrayList();
        final int zza = zza((List<String>) arrayList, string2, true);
        final int zza2 = zza(arrayList, string3, Flags.zzFb.get().booleanValue());
        final int zza3 = zza(arrayList, string4, Flags.zzFc.get().booleanValue());
        new AlertDialog.Builder(this.mContext).setTitle(string).setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzpm.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (i == zza) {
                    zzpm.this.zzla();
                } else if (i == zza2 && Flags.zzFb.get().booleanValue()) {
                    zzpm.this.zzlb();
                } else if (i == zza3 && Flags.zzFc.get().booleanValue()) {
                    zzpm.this.zzlc();
                }
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzla() {
        if (!(this.mContext instanceof Activity)) {
            zzpf.i("Can not create dialog without Activity Context");
            return;
        }
        final String zzbb = zzbb(this.zzXs);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
        builder.setMessage(zzbb);
        builder.setTitle("Ad Information");
        builder.setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzpm.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                com.google.android.gms.ads.internal.zzw.zzcX().zzb(zzpm.this.mContext, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", zzbb), "Share via"));
            }
        });
        builder.setNegativeButton("Close", new DialogInterface.OnClickListener(this) { // from class: com.google.android.gms.internal.zzpm.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzlb() {
        zzpf.d("Debug mode [Creative Preview] selected.");
        zzpi.zza(new Runnable() { // from class: com.google.android.gms.internal.zzpm.4
            @Override // java.lang.Runnable
            public void run() {
                com.google.android.gms.ads.internal.zzw.zzdf().zzh(zzpm.this.mContext, zzpm.this.zztL, zzpm.this.zzww);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzlc() {
        zzpf.d("Debug mode [Troubleshooting] selected.");
        zzpi.zza(new Runnable() { // from class: com.google.android.gms.internal.zzpm.5
            @Override // java.lang.Runnable
            public void run() {
                com.google.android.gms.ads.internal.zzw.zzdf().zzi(zzpm.this.mContext, zzpm.this.zztL, zzpm.this.zzww);
            }
        });
    }

    public void setAdUnitId(String str) {
        this.zztL = str;
    }

    public void showDialog() {
        if (Flags.zzFc.get().booleanValue() || Flags.zzFb.get().booleanValue()) {
            zzkZ();
        } else {
            zzla();
        }
    }

    void zza(int i, float f, float f2) {
        if (i == 0) {
            this.mState = 0;
            this.zzXt = f;
            this.zzXu = f2;
            this.zzXv = f2;
            return;
        }
        int i2 = this.mState;
        if (i2 == -1) {
            return;
        }
        if (i != 2) {
            if (i == 1 && i2 == 4) {
                showDialog();
                return;
            }
            return;
        }
        if (f2 > this.zzXu) {
            this.zzXu = f2;
        } else if (f2 < this.zzXv) {
            this.zzXv = f2;
        }
        if (this.zzXu - this.zzXv > this.zzMm * 30.0f) {
            this.mState = -1;
            return;
        }
        int i3 = this.mState;
        if (i3 == 0 || i3 == 2 ? f - this.zzXt >= this.zzMm * 50.0f : !((i3 != 1 && i3 != 3) || f - this.zzXt > this.zzMm * (-50.0f))) {
            this.zzXt = f;
            this.mState++;
        }
        int i4 = this.mState;
        if (i4 == 1 || i4 == 3) {
            if (f <= this.zzXt) {
                return;
            }
        } else if (i4 != 2 || f >= this.zzXt) {
            return;
        }
        this.zzXt = f;
    }

    public void zzaZ(String str) {
        this.zzww = str;
    }

    public void zzba(String str) {
        this.zzXs = str;
    }

    public void zzf(MotionEvent motionEvent) {
        int historySize = motionEvent.getHistorySize();
        for (int i = 0; i < historySize; i++) {
            zza(motionEvent.getActionMasked(), motionEvent.getHistoricalX(0, i), motionEvent.getHistoricalY(0, i));
        }
        zza(motionEvent.getActionMasked(), motionEvent.getX(), motionEvent.getY());
    }
}
