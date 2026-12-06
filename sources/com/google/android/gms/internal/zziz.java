package com.google.android.gms.internal;

import android.os.Parcel;
import android.util.Base64;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: Access modifiers changed from: package-private */
@zzlz
/* loaded from: classes.dex */
public class zziz {
    final int zzIU;
    final String zztL;
    final zzef zzuF;

    zziz(zzef zzefVar, String str, int i) {
        this.zzuF = zzefVar;
        this.zztL = str;
        this.zzIU = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zziz(zziw zziwVar) {
        this(zziwVar.zzgG(), zziwVar.getAdUnitId(), zziwVar.getNetworkType());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zziz zzak(String str) throws IOException {
        String[] split = str.split("\u0000");
        if (split.length != 3) {
            throw new IOException("Incorrect field count for QueueSeed.");
        }
        Parcel obtain = Parcel.obtain();
        try {
            String str2 = new String(Base64.decode(split[0], 0), "UTF-8");
            int parseInt = Integer.parseInt(split[1]);
            byte[] decode = Base64.decode(split[2], 0);
            obtain.unmarshall(decode, 0, decode.length);
            obtain.setDataPosition(0);
            return new zziz(zzef.CREATOR.createFromParcel(obtain), str2, parseInt);
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String zzgU() {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                String encodeToString = Base64.encodeToString(this.zztL.getBytes("UTF-8"), 0);
                String num = Integer.toString(this.zzIU);
                this.zzuF.writeToParcel(obtain, 0);
                String encodeToString2 = Base64.encodeToString(obtain.marshall(), 0);
                StringBuilder sb = new StringBuilder(String.valueOf(encodeToString).length() + 2 + String.valueOf(num).length() + String.valueOf(encodeToString2).length());
                sb.append(encodeToString);
                sb.append("\u0000");
                sb.append(num);
                sb.append("\u0000");
                sb.append(encodeToString2);
                return sb.toString();
            } catch (UnsupportedEncodingException e) {
                zzpf.e("QueueSeed encode failed because UTF-8 is not available.");
                obtain.recycle();
                return "";
            }
        } finally {
            obtain.recycle();
        }
    }
}
