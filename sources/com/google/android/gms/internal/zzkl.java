package com.google.android.gms.internal;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.provider.CalendarContract;
import android.text.TextUtils;
import com.google.android.gms.ads.R;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzkl extends zzkr {
    private final Context mContext;
    private final Map<String, String> zzFE;
    private String zzLH;
    private long zzLI;
    private long zzLJ;
    private String zzLK;
    private String zzLL;

    public zzkl(zzqr zzqrVar, Map<String, String> map) {
        super(zzqrVar, "createCalendarEvent");
        this.zzFE = map;
        this.mContext = zzqrVar.zzlw();
        zzhs();
    }

    private String zzav(String str) {
        return TextUtils.isEmpty(this.zzFE.get(str)) ? "" : this.zzFE.get(str);
    }

    private long zzaw(String str) {
        String str2 = this.zzFE.get(str);
        if (str2 == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private void zzhs() {
        this.zzLH = zzav("description");
        this.zzLK = zzav("summary");
        this.zzLI = zzaw("start_ticks");
        this.zzLJ = zzaw("end_ticks");
        this.zzLL = zzav("location");
    }

    Intent createIntent() {
        Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
        data.putExtra("title", this.zzLH);
        data.putExtra("eventLocation", this.zzLL);
        data.putExtra("description", this.zzLK);
        long j = this.zzLI;
        if (j > -1) {
            data.putExtra("beginTime", j);
        }
        long j2 = this.zzLJ;
        if (j2 > -1) {
            data.putExtra("endTime", j2);
        }
        data.setFlags(268435456);
        return data;
    }

    public void execute() {
        if (this.mContext == null) {
            zzay("Activity context is not available.");
        } else if (!com.google.android.gms.ads.internal.zzw.zzcX().zzN(this.mContext).zzfz()) {
            zzay("This feature is not available on the device.");
        } else {
            AlertDialog.Builder zzM = com.google.android.gms.ads.internal.zzw.zzcX().zzM(this.mContext);
            Resources resources = com.google.android.gms.ads.internal.zzw.zzdb().getResources();
            zzM.setTitle(resources != null ? resources.getString(R.string.create_calendar_title) : "Create calendar event");
            zzM.setMessage(resources != null ? resources.getString(R.string.create_calendar_message) : "Allow Ad to create a calendar event?");
            zzM.setPositiveButton(resources != null ? resources.getString(R.string.accept) : "Accept", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzkl.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    com.google.android.gms.ads.internal.zzw.zzcX().zzb(zzkl.this.mContext, zzkl.this.createIntent());
                }
            });
            zzM.setNegativeButton(resources != null ? resources.getString(R.string.decline) : "Decline", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzkl.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    zzkl.this.zzay("Operation denied by user.");
                }
            });
            zzM.create().show();
        }
    }
}
