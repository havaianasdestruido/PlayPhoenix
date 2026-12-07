package com.google.android.gms.gcm;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.TrackJson;
import java.util.Iterator;
import java.util.List;
import java.util.MissingFormatArgumentException;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zza {
    static zza zzbxd;
    private final Context mContext;

    private zza(Context context) {
        this.mContext = context.getApplicationContext();
    }

    private int zzJm() {
        return (int) SystemClock.uptimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzM(Bundle bundle) {
        return TrackJson.MEDIA_TYPE_TRACK.equals(zze(bundle, "gcm.n.e")) || zze(bundle, "gcm.n.icon") != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zzN(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            String next = it.next();
            String string = bundle.getString(next);
            if (next.startsWith("gcm.notification.")) {
                next = next.replace("gcm.notification.", "gcm.n.");
            }
            if (next.startsWith("gcm.n.")) {
                if (!"gcm.n.e".equals(next)) {
                    bundle2.putString(next.substring("gcm.n.".length()), string);
                }
                it.remove();
            }
        }
        String string2 = bundle2.getString("sound2");
        if (string2 != null) {
            bundle2.remove("sound2");
            bundle2.putString("sound", string2);
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("notification", bundle2);
    }

    private Notification zzP(Bundle bundle) {
        CharSequence zzf = zzf(bundle, "gcm.n.title");
        String zzf2 = zzf(bundle, "gcm.n.body");
        int zzew = zzew(zze(bundle, "gcm.n.icon"));
        String zze = zze(bundle, "gcm.n.color");
        Uri zzex = zzex(zze(bundle, "gcm.n.sound2"));
        PendingIntent zzQ = zzQ(bundle);
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(this.mContext).setAutoCancel(true).setSmallIcon(zzew);
        if (TextUtils.isEmpty(zzf)) {
            zzf = this.mContext.getApplicationInfo().loadLabel(this.mContext.getPackageManager());
        }
        smallIcon.setContentTitle(zzf);
        if (!TextUtils.isEmpty(zzf2)) {
            smallIcon.setContentText(zzf2);
        }
        if (!TextUtils.isEmpty(zze)) {
            smallIcon.setColor(Color.parseColor(zze));
        }
        if (zzex != null) {
            smallIcon.setSound(zzex);
        }
        if (zzQ != null) {
            smallIcon.setContentIntent(zzQ);
        }
        return smallIcon.build();
    }

    private PendingIntent zzQ(Bundle bundle) {
        Intent launchIntentForPackage;
        String zze = zze(bundle, "gcm.n.click_action");
        if (TextUtils.isEmpty(zze)) {
            launchIntentForPackage = this.mContext.getPackageManager().getLaunchIntentForPackage(this.mContext.getPackageName());
            if (launchIntentForPackage == null) {
                Log.w("GcmNotification", "No activity found to launch app");
                return null;
            }
        } else {
            launchIntentForPackage = new Intent(zze);
            launchIntentForPackage.setPackage(this.mContext.getPackageName());
            launchIntentForPackage.setFlags(268435456);
        }
        Bundle bundle2 = new Bundle(bundle);
        GcmListenerService.zzL(bundle2);
        launchIntentForPackage.putExtras(bundle2);
        for (String str : bundle2.keySet()) {
            if (str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                launchIntentForPackage.removeExtra(str);
            }
        }
        return PendingIntent.getActivity(this.mContext, zzJm(), launchIntentForPackage, 1073741824);
    }

    private void zza(String str, Notification notification) {
        if (Log.isLoggable("GcmNotification", 3)) {
            Log.d("GcmNotification", "Showing notification");
        }
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        if (TextUtils.isEmpty(str)) {
            long uptimeMillis = SystemClock.uptimeMillis();
            StringBuilder sb = new StringBuilder(37);
            sb.append("GCM-Notification:");
            sb.append(uptimeMillis);
            str = sb.toString();
        }
        notificationManager.notify(str, 0, notification);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized zza zzbA(Context context) {
        zza zzaVar;
        synchronized (zza.class) {
            if (zzbxd == null) {
                zzbxd = new zza(context);
            }
            zzaVar = zzbxd;
        }
        return zzaVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean zzbB(Context context) {
        if (((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        int myPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.importance == 100;
                }
            }
            return false;
        }
        return false;
    }

    static String zze(Bundle bundle, String str) {
        String string = bundle.getString(str);
        return string == null ? bundle.getString(str.replace("gcm.n.", "gcm.notification.")) : string;
    }

    private String zzev(String str) {
        return str.substring("gcm.n.".length());
    }

    private int zzew(String str) {
        if (!TextUtils.isEmpty(str)) {
            Resources resources = this.mContext.getResources();
            int identifier = resources.getIdentifier(str, "drawable", this.mContext.getPackageName());
            if (identifier != 0) {
                return identifier;
            }
            int identifier2 = resources.getIdentifier(str, "mipmap", this.mContext.getPackageName());
            if (identifier2 != 0) {
                return identifier2;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 57);
            sb.append("Icon resource ");
            sb.append(str);
            sb.append(" not found. Notification will use app icon.");
            Log.w("GcmNotification", sb.toString());
        }
        int i = this.mContext.getApplicationInfo().icon;
        if (i == 0) {
            return 17301651;
        }
        return i;
    }

    private Uri zzex(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if ("default".equals(str) || this.mContext.getResources().getIdentifier(str, "raw", this.mContext.getPackageName()) == 0) {
            return RingtoneManager.getDefaultUri(2);
        }
        String valueOf = String.valueOf("android.resource://");
        String valueOf2 = String.valueOf(this.mContext.getPackageName());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 5 + String.valueOf(valueOf2).length() + String.valueOf(str).length());
        sb.append(valueOf);
        sb.append(valueOf2);
        sb.append("/raw/");
        sb.append(str);
        return Uri.parse(sb.toString());
    }

    private String zzf(Bundle bundle, String str) {
        String zze = zze(bundle, str);
        if (TextUtils.isEmpty(zze)) {
            String valueOf = String.valueOf(str);
            String valueOf2 = String.valueOf("_loc_key");
            String zze2 = zze(bundle, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
            if (TextUtils.isEmpty(zze2)) {
                return null;
            }
            Resources resources = this.mContext.getResources();
            int identifier = resources.getIdentifier(zze2, "string", this.mContext.getPackageName());
            if (identifier == 0) {
                String valueOf3 = String.valueOf(str);
                String valueOf4 = String.valueOf("_loc_key");
                String valueOf5 = String.valueOf(zzev(valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3)));
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf5).length() + 49 + String.valueOf(zze2).length());
                sb.append(valueOf5);
                sb.append(" resource not found: ");
                sb.append(zze2);
                sb.append(" Default value will be used.");
                Log.w("GcmNotification", sb.toString());
                return null;
            }
            String valueOf6 = String.valueOf(str);
            String valueOf7 = String.valueOf("_loc_args");
            String zze3 = zze(bundle, valueOf7.length() != 0 ? valueOf6.concat(valueOf7) : new String(valueOf6));
            if (TextUtils.isEmpty(zze3)) {
                return resources.getString(identifier);
            }
            try {
                JSONArray jSONArray = new JSONArray(zze3);
                int length = jSONArray.length();
                Object[] objArr = new String[length];
                for (int i = 0; i < length; i++) {
                    objArr[i] = jSONArray.opt(i);
                }
                return resources.getString(identifier, objArr);
            } catch (MissingFormatArgumentException e) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(zze2).length() + 58 + String.valueOf(zze3).length());
                sb2.append("Missing format argument for ");
                sb2.append(zze2);
                sb2.append(": ");
                sb2.append(zze3);
                sb2.append(" Default value will be used.");
                Log.w("GcmNotification", sb2.toString(), e);
                return null;
            } catch (JSONException e2) {
                String valueOf8 = String.valueOf(str);
                String valueOf9 = String.valueOf("_loc_args");
                String valueOf10 = String.valueOf(zzev(valueOf9.length() != 0 ? valueOf8.concat(valueOf9) : new String(valueOf8)));
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf10).length() + 41 + String.valueOf(zze3).length());
                sb3.append("Malformed ");
                sb3.append(valueOf10);
                sb3.append(": ");
                sb3.append(zze3);
                sb3.append("  Default value will be used.");
                Log.w("GcmNotification", sb3.toString());
                return null;
            }
        }
        return zze;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean zzO(Bundle bundle) {
        zza(zze(bundle, "gcm.n.tag"), zzP(bundle));
        return true;
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzc extends ExtendableMessageNano<zzc> {
        public zzc clear() {
            return this;
        }

        @Override
        public zzc mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class C0019zza extends ExtendableMessageNano<C0019zza> {
        public C0019zza clear() {
            return this;
        }

        @Override
        public C0019zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
