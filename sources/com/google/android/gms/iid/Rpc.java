package com.google.android.gms.iid;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.zzt;
import com.google.android.music.cloudclient.TrackJson;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.interfaces.RSAPrivateKey;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* loaded from: classes.dex */
public class Rpc {
    static String zzbAM = null;
    static boolean zzbAN = false;
    static int zzbAO = 0;
    static int zzbAP = 0;
    static int zzbAQ = 0;
    static BroadcastReceiver zzbAR = null;
    Map<String, Object> zzbAS = new HashMap();
    Messenger zzbAT;
    MessengerCompat zzbAU;
    long zzbAV;
    long zzbAW;
    int zzbAX;
    int zzbAY;
    long zzbAZ;
    Messenger zzbxA;
    PendingIntent zzbxw;
    Context zzqm;

    public Rpc(Context context) {
        this.zzqm = context;
    }

    public static String findIidPackage(Context context) {
        String str = zzbAM;
        if (str != null) {
            return str;
        }
        zzbAO = Process.myUid();
        PackageManager packageManager = context.getPackageManager();
        if (zzt.zzBc()) {
            if (zzb(packageManager) || zza(packageManager)) {
                return zzbAM;
            }
        } else if (zza(packageManager) || zzb(packageManager)) {
            return zzbAM;
        }
        Log.w("InstanceID/Rpc", "Failed to resolve IID implementation package, falling back");
        if (zzb(packageManager, "com.google.android.gms")) {
            zzbAN = zzt.zzBc();
            return zzbAM;
        } else if (Build.VERSION.SDK_INT >= 21 || !zzb(packageManager, "com.google.android.gsf")) {
            Log.w("InstanceID/Rpc", "Google Play services is missing, unable to get tokens");
            return null;
        } else {
            zzbAN = false;
            return zzbAM;
        }
    }

    public static synchronized String nextId() {
        String num;
        synchronized (Rpc.class) {
            int i = zzbAQ;
            zzbAQ = i + 1;
            num = Integer.toString(i);
        }
        return num;
    }

    private void zzP(Object obj) {
        synchronized (getClass()) {
            for (String str : this.zzbAS.keySet()) {
                Object obj2 = this.zzbAS.get(str);
                this.zzbAS.put(str, obj);
                zzg(obj2, obj);
            }
        }
    }

    static String zza(KeyPair keyPair, String... strArr) {
        String str;
        try {
            byte[] bytes = TextUtils.join("\n", strArr).getBytes("UTF-8");
            try {
                PrivateKey privateKey = keyPair.getPrivate();
                Signature signature = Signature.getInstance(privateKey instanceof RSAPrivateKey ? "SHA256withRSA" : "SHA256withECDSA");
                signature.initSign(privateKey);
                signature.update(bytes);
                return InstanceID.zzB(signature.sign());
            } catch (GeneralSecurityException e) {
                e = e;
                str = "Unable to sign registration request";
                Log.e("InstanceID/Rpc", str, e);
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            /* JADX unused: e = e2; */
            str = "Unable to encode string";
        }
        return null;
    }

    private static boolean zza(PackageManager packageManager) {
        for (ResolveInfo resolveInfo : packageManager.queryIntentServices(new Intent("com.google.android.c2dm.intent.REGISTER"), 0)) {
            if (zza(packageManager, resolveInfo.serviceInfo.packageName, "com.google.android.c2dm.intent.REGISTER")) {
                zzbAN = false;
                return true;
            }
        }
        return false;
    }

    private static boolean zza(PackageManager packageManager, String str, String str2) {
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", str) == 0) {
            return zzb(packageManager, str);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 56 + String.valueOf(str2).length());
        sb.append("Possible malicious package ");
        sb.append(str);
        sb.append(" declares ");
        sb.append(str2);
        sb.append(" without permission");
        Log.w("InstanceID/Rpc", sb.toString());
        return false;
    }

    private Intent zzb(Bundle bundle, KeyPair keyPair) throws IOException {
        Intent intent;
        ConditionVariable conditionVariable = new ConditionVariable();
        String nextId = nextId();
        synchronized (getClass()) {
            this.zzbAS.put(nextId, conditionVariable);
        }
        zza(bundle, keyPair, nextId);
        conditionVariable.block(30000L);
        synchronized (getClass()) {
            Object remove = this.zzbAS.remove(nextId);
            if (!(remove instanceof Intent)) {
                if (remove instanceof String) {
                    throw new IOException((String) remove);
                }
                String valueOf = String.valueOf(remove);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 12);
                sb.append("No response ");
                sb.append(valueOf);
                Log.w("InstanceID/Rpc", sb.toString());
                throw new IOException("TIMEOUT");
            }
            intent = (Intent) remove;
        }
        return intent;
    }

    private static boolean zzb(PackageManager packageManager) {
        for (ResolveInfo resolveInfo : packageManager.queryBroadcastReceivers(new Intent("com.google.iid.TOKEN_REQUEST"), 0)) {
            if (zza(packageManager, resolveInfo.activityInfo.packageName, "com.google.iid.TOKEN_REQUEST")) {
                zzbAN = true;
                return true;
            }
        }
        return false;
    }

    private static boolean zzb(PackageManager packageManager, String str) {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            zzbAM = applicationInfo.packageName;
            zzbAP = applicationInfo.uid;
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    private static int zzbG(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(findIidPackage(context), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            return -1;
        }
    }

    private void zzeF(String str) {
        if ("com.google.android.gsf".equals(zzbAM)) {
            int i = this.zzbAX + 1;
            this.zzbAX = i;
            if (i < 3) {
                return;
            }
            if (i == 3) {
                this.zzbAY = new Random().nextInt(1000) + 1000;
            }
            this.zzbAY *= 2;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int i2 = this.zzbAY;
            this.zzbAZ = elapsedRealtime + i2;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31);
            sb.append("Backoff due to ");
            sb.append(str);
            sb.append(" for ");
            sb.append(i2);
            Log.w("InstanceID/Rpc", sb.toString());
        }
    }

    private void zzg(Object obj, Object obj2) {
        if (obj instanceof ConditionVariable) {
            ((ConditionVariable) obj).open();
        }
        if (obj instanceof Messenger) {
            Messenger messenger = (Messenger) obj;
            Message obtain = Message.obtain();
            obtain.obj = obj2;
            try {
                messenger.send(obtain);
            } catch (RemoteException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
                sb.append("Failed to send response ");
                sb.append(valueOf);
                Log.w("InstanceID/Rpc", sb.toString());
            }
        }
    }

    private void zzl(String str, Object obj) {
        synchronized (getClass()) {
            Object obj2 = this.zzbAS.get(str);
            this.zzbAS.put(str, obj);
            zzg(obj2, obj);
        }
    }

    public void handleIncomingMessenger(Message message) {
        if (message == null) {
            return;
        }
        if (!(message.obj instanceof Intent)) {
            Log.w("InstanceID/Rpc", "Dropping invalid message");
            return;
        }
        Intent intent = (Intent) message.obj;
        intent.setExtrasClassLoader(MessengerCompat.class.getClassLoader());
        if (intent.hasExtra("google.messenger")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
            if (parcelableExtra instanceof MessengerCompat) {
                this.zzbAU = (MessengerCompat) parcelableExtra;
            }
            if (parcelableExtra instanceof Messenger) {
                this.zzbAT = (Messenger) parcelableExtra;
            }
        }
        zzB((Intent) message.obj);
    }

    protected void sendRequest(Intent intent, String str) {
        this.zzbAV = SystemClock.elapsedRealtime();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 5);
        sb.append("|ID|");
        sb.append(str);
        sb.append("|");
        intent.putExtra("kid", sb.toString());
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 5);
        sb2.append("|ID|");
        sb2.append(str);
        sb2.append("|");
        intent.putExtra("X-kid", sb2.toString());
        boolean equals = "com.google.android.gsf".equals(zzbAM);
        String stringExtra = intent.getStringExtra("useGsf");
        if (stringExtra != null) {
            equals = TrackJson.MEDIA_TYPE_TRACK.equals(stringExtra);
        }
        if (Log.isLoggable("InstanceID/Rpc", 3)) {
            String valueOf = String.valueOf(intent.getExtras());
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 8);
            sb3.append("Sending ");
            sb3.append(valueOf);
            Log.d("InstanceID/Rpc", sb3.toString());
        }
        if (this.zzbAT != null) {
            intent.putExtra("google.messenger", this.zzbxA);
            Message obtain = Message.obtain();
            obtain.obj = intent;
            try {
                this.zzbAT.send(obtain);
                return;
            } catch (RemoteException e) {
                if (Log.isLoggable("InstanceID/Rpc", 3)) {
                    Log.d("InstanceID/Rpc", "Messenger failed, fallback to startService");
                }
            }
        }
        if (equals) {
            zzJU();
            this.zzqm.sendBroadcast(intent);
            return;
        }
        intent.putExtra("google.messenger", this.zzbxA);
        intent.putExtra("messenger2", TrackJson.MEDIA_TYPE_TRACK);
        if (this.zzbAU != null) {
            Message obtain2 = Message.obtain();
            obtain2.obj = intent;
            try {
                this.zzbAU.send(obtain2);
                return;
            } catch (RemoteException e2) {
                if (Log.isLoggable("InstanceID/Rpc", 3)) {
                    Log.d("InstanceID/Rpc", "Messenger failed, fallback to startService");
                }
            }
        }
        if (zzbAN) {
            this.zzqm.sendBroadcast(intent);
        } else {
            this.zzqm.startService(intent);
        }
    }

    void zzA(Intent intent) {
        String stringExtra = intent.getStringExtra("error");
        if (stringExtra == null) {
            String valueOf = String.valueOf(intent.getExtras());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
            sb.append("Unexpected response, no error or registration id ");
            sb.append(valueOf);
            Log.w("InstanceID/Rpc", sb.toString());
            return;
        }
        if (Log.isLoggable("InstanceID/Rpc", 3)) {
            String valueOf2 = String.valueOf(stringExtra);
            Log.d("InstanceID/Rpc", valueOf2.length() != 0 ? "Received InstanceID error ".concat(valueOf2) : new String("Received InstanceID error "));
        }
        String str = null;
        if (stringExtra.startsWith("|")) {
            String[] split = stringExtra.split("\\|");
            if (!"ID".equals(split[1])) {
                String valueOf3 = String.valueOf(stringExtra);
                Log.w("InstanceID/Rpc", valueOf3.length() != 0 ? "Unexpected structured response ".concat(valueOf3) : new String("Unexpected structured response "));
            }
            if (split.length > 2) {
                String str2 = split[2];
                String str3 = split[3];
                if (str3.startsWith(":")) {
                    str3 = str3.substring(1);
                }
                str = str2;
                stringExtra = str3;
            } else {
                stringExtra = "UNKNOWN";
            }
            intent.putExtra("error", stringExtra);
        }
        if (str == null) {
            zzP(stringExtra);
        } else {
            zzl(str, stringExtra);
        }
        long longExtra = intent.getLongExtra("Retry-After", 0L);
        if (longExtra <= 0) {
            if ("SERVICE_NOT_AVAILABLE".equals(stringExtra) || "AUTHENTICATION_FAILED".equals(stringExtra)) {
                zzeF(stringExtra);
                return;
            }
            return;
        }
        this.zzbAW = SystemClock.elapsedRealtime();
        this.zzbAY = ((int) longExtra) * 1000;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = this.zzbAY;
        this.zzbAZ = elapsedRealtime + i;
        StringBuilder sb2 = new StringBuilder(52);
        sb2.append("Explicit request from server to backoff: ");
        sb2.append(i);
        Log.w("InstanceID/Rpc", sb2.toString());
    }

    public void zzB(Intent intent) {
        String str;
        if (intent == null) {
            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                Log.d("InstanceID/Rpc", "Unexpected response: null");
                return;
            }
            return;
        }
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action) && !"com.google.android.gms.iid.InstanceID".equals(action)) {
            if (Log.isLoggable("InstanceID/Rpc", 3)) {
                String valueOf = String.valueOf(intent.getAction());
                Log.d("InstanceID/Rpc", valueOf.length() != 0 ? "Unexpected response ".concat(valueOf) : new String("Unexpected response "));
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("registration_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("unregistered");
        }
        if (stringExtra == null) {
            zzA(intent);
            return;
        }
        this.zzbAV = SystemClock.elapsedRealtime();
        this.zzbAZ = 0L;
        this.zzbAX = 0;
        this.zzbAY = 0;
        if (stringExtra.startsWith("|")) {
            String[] split = stringExtra.split("\\|");
            if (!"ID".equals(split[1])) {
                String valueOf2 = String.valueOf(stringExtra);
                Log.w("InstanceID/Rpc", valueOf2.length() != 0 ? "Unexpected structured response ".concat(valueOf2) : new String("Unexpected structured response "));
            }
            str = split[2];
            if (split.length > 4) {
                if ("SYNC".equals(split[3])) {
                    InstanceIDListenerService.zzbF(this.zzqm);
                } else if ("RST".equals(split[3])) {
                    Context context = this.zzqm;
                    InstanceIDListenerService.zza(context, InstanceID.getInstance(context).zzJR());
                    intent.removeExtra("registration_id");
                    zzl(str, intent);
                    return;
                }
            }
            String str2 = split[split.length - 1];
            if (str2.startsWith(":")) {
                str2 = str2.substring(1);
            }
            intent.putExtra("registration_id", str2);
        } else {
            str = null;
        }
        if (str == null) {
            zzP(intent);
        } else {
            zzl(str, intent);
        }
    }

    void zzJT() {
        if (this.zzbxA != null) {
            return;
        }
        findIidPackage(this.zzqm);
        this.zzbxA = new Messenger(new Handler(Looper.getMainLooper()) { // from class: com.google.android.gms.iid.Rpc.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                Rpc.this.handleIncomingMessenger(message);
            }
        });
    }

    void zzJU() {
        synchronized (this) {
            if (zzbAR == null) {
                zzbAR = new BroadcastReceiver() { // from class: com.google.android.gms.iid.Rpc.2
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        if (Log.isLoggable("InstanceID/Rpc", 3)) {
                            Log.d("InstanceID/Rpc", "Received GSF callback via dynamic receiver");
                        }
                        Rpc.this.zzB(intent);
                    }
                };
                if (Log.isLoggable("InstanceID/Rpc", 3)) {
                    Log.d("InstanceID/Rpc", "Registered GSF callback receiver");
                }
                IntentFilter intentFilter = new IntentFilter("com.google.android.c2dm.intent.REGISTRATION");
                intentFilter.addCategory(this.zzqm.getPackageName());
                this.zzqm.registerReceiver(zzbAR, intentFilter, "com.google.android.c2dm.permission.SEND", null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Intent zza(Bundle bundle, KeyPair keyPair) throws IOException {
        Intent zzb = zzb(bundle, keyPair);
        if (zzb == null || !zzb.hasExtra("google.messenger")) {
            return zzb;
        }
        Intent zzb2 = zzb(bundle, keyPair);
        if (zzb2 == null || !zzb2.hasExtra("google.messenger")) {
            return zzb2;
        }
        return null;
    }

    void zza(Bundle bundle, KeyPair keyPair, String str) throws IOException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.zzbAZ;
        if (j != 0 && elapsedRealtime <= j) {
            int i = this.zzbAY;
            StringBuilder sb = new StringBuilder(78);
            sb.append("Backoff mode, next request attempt: ");
            sb.append(j - elapsedRealtime);
            sb.append(" interval: ");
            sb.append(i);
            Log.w("InstanceID/Rpc", sb.toString());
            throw new IOException("RETRY_LATER");
        }
        zzJT();
        if (zzbAM == null) {
            throw new IOException("MISSING_INSTANCEID_SERVICE");
        }
        this.zzbAV = SystemClock.elapsedRealtime();
        Intent intent = new Intent(zzbAN ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
        intent.setPackage(zzbAM);
        bundle.putString("gmsv", Integer.toString(zzbG(this.zzqm)));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", Integer.toString(InstanceID.zzbD(this.zzqm)));
        bundle.putString("app_ver_name", InstanceID.zzbE(this.zzqm));
        bundle.putString("cliv", "iid-10298000");
        bundle.putString("appid", InstanceID.zza(keyPair));
        String zzB = InstanceID.zzB(keyPair.getPublic().getEncoded());
        bundle.putString("pub2", zzB);
        bundle.putString("sig", zza(keyPair, this.zzqm.getPackageName(), zzB));
        intent.putExtras(bundle);
        zzy(intent);
        sendRequest(intent, str);
    }

    synchronized void zzy(Intent intent) {
        if (this.zzbxw == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.zzbxw = PendingIntent.getBroadcast(this.zzqm, 0, intent2, 0);
        }
        intent.putExtra("app", this.zzbxw);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String zzz(Intent intent) throws IOException {
        if (intent != null) {
            String stringExtra = intent.getStringExtra("registration_id");
            if (stringExtra == null) {
                stringExtra = intent.getStringExtra("unregistered");
            }
            intent.getLongExtra("Retry-After", 0L);
            if (stringExtra == null) {
                String stringExtra2 = intent.getStringExtra("error");
                if (stringExtra2 != null) {
                    throw new IOException(stringExtra2);
                }
                String valueOf = String.valueOf(intent.getExtras());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
                sb.append("Unexpected response from GCM ");
                sb.append(valueOf);
                Log.w("InstanceID/Rpc", sb.toString(), new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
            return stringExtra;
        }
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }
}
