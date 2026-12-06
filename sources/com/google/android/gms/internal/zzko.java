package com.google.android.gms.internal;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.android.gms.ads.R;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzko extends zzkr {
    private final Context mContext;
    private final Map<String, String> zzFE;

    public zzko(zzqr zzqrVar, Map<String, String> map) {
        super(zzqrVar, "storePicture");
        this.zzFE = map;
        this.mContext = zzqrVar.zzlw();
    }

    public void execute() {
        if (this.mContext == null) {
            zzay("Activity context is not available");
        } else if (!com.google.android.gms.ads.internal.zzw.zzcX().zzN(this.mContext).zzfx()) {
            zzay("Feature is not supported by the device.");
        } else {
            final String str = this.zzFE.get("iurl");
            if (TextUtils.isEmpty(str)) {
                zzay("Image url cannot be empty.");
            } else if (!URLUtil.isValidUrl(str)) {
                String valueOf = String.valueOf(str);
                zzay(valueOf.length() != 0 ? "Invalid image url: ".concat(valueOf) : new String("Invalid image url: "));
            } else {
                final String zzax = zzax(str);
                if (!com.google.android.gms.ads.internal.zzw.zzcX().zzaY(zzax)) {
                    String valueOf2 = String.valueOf(zzax);
                    zzay(valueOf2.length() != 0 ? "Image type not recognized: ".concat(valueOf2) : new String("Image type not recognized: "));
                    return;
                }
                Resources resources = com.google.android.gms.ads.internal.zzw.zzdb().getResources();
                AlertDialog.Builder zzM = com.google.android.gms.ads.internal.zzw.zzcX().zzM(this.mContext);
                zzM.setTitle(resources != null ? resources.getString(R.string.store_picture_title) : "Save image");
                zzM.setMessage(resources != null ? resources.getString(R.string.store_picture_message) : "Allow Ad to store image in Picture gallery?");
                zzM.setPositiveButton(resources != null ? resources.getString(R.string.accept) : "Accept", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzko.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        try {
                            ((DownloadManager) zzko.this.mContext.getSystemService("download")).enqueue(zzko.this.zzk(str, zzax));
                        } catch (IllegalStateException e) {
                            zzko.this.zzay("Could not store picture.");
                        }
                    }
                });
                zzM.setNegativeButton(resources != null ? resources.getString(R.string.decline) : "Decline", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.internal.zzko.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        zzko.this.zzay("User canceled the download.");
                    }
                });
                zzM.create().show();
            }
        }
    }

    String zzax(String str) {
        return Uri.parse(str).getLastPathSegment();
    }

    DownloadManager.Request zzk(String str, String str2) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, str2);
        com.google.android.gms.ads.internal.zzw.zzcZ().zza(request);
        return request;
    }
}
