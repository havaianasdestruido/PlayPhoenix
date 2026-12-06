package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.zzac;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* loaded from: classes.dex */
public class zzn {
    private static final Lock zzane = new ReentrantLock();
    private static zzn zzanf;
    private final Lock zzang = new ReentrantLock();
    private final SharedPreferences zzanh;

    zzn(Context context) {
        this.zzanh = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    private String zzF(String str, String str2) {
        String valueOf = String.valueOf(":");
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(valueOf).length() + String.valueOf(str2).length());
        sb.append(str);
        sb.append(valueOf);
        sb.append(str2);
        return sb.toString();
    }

    public static zzn zzaw(Context context) {
        zzac.zzC(context);
        zzane.lock();
        try {
            if (zzanf == null) {
                zzanf = new zzn(context.getApplicationContext());
            }
            return zzanf;
        } finally {
            zzane.unlock();
        }
    }

    protected void zzE(String str, String str2) {
        this.zzang.lock();
        try {
            this.zzanh.edit().putString(str, str2).apply();
        } finally {
            this.zzang.unlock();
        }
    }

    void zza(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        zzac.zzC(googleSignInAccount);
        zzac.zzC(googleSignInOptions);
        String zzqD = googleSignInAccount.zzqD();
        zzE(zzF("googleSignInAccount", zzqD), googleSignInAccount.zzqF());
        zzE(zzF("googleSignInOptions", zzqD), googleSignInOptions.zzqE());
    }

    public void zzb(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        zzac.zzC(googleSignInAccount);
        zzac.zzC(googleSignInOptions);
        zzE("defaultGoogleSignInAccount", googleSignInAccount.zzqD());
        zza(googleSignInAccount, googleSignInOptions);
    }

    GoogleSignInAccount zzcb(String str) {
        String zzcd;
        if (TextUtils.isEmpty(str) || (zzcd = zzcd(zzF("googleSignInAccount", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.zzbX(zzcd);
        } catch (JSONException e) {
            return null;
        }
    }

    GoogleSignInOptions zzcc(String str) {
        String zzcd;
        if (TextUtils.isEmpty(str) || (zzcd = zzcd(zzF("googleSignInOptions", str))) == null) {
            return null;
        }
        try {
            return GoogleSignInOptions.zzbZ(zzcd);
        } catch (JSONException e) {
            return null;
        }
    }

    protected String zzcd(String str) {
        this.zzang.lock();
        try {
            return this.zzanh.getString(str, null);
        } finally {
            this.zzang.unlock();
        }
    }

    void zzce(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        zzcf(zzF("googleSignInAccount", str));
        zzcf(zzF("googleSignInOptions", str));
    }

    protected void zzcf(String str) {
        this.zzang.lock();
        try {
            this.zzanh.edit().remove(str).apply();
        } finally {
            this.zzang.unlock();
        }
    }

    public GoogleSignInAccount zzqZ() {
        return zzcb(zzcd("defaultGoogleSignInAccount"));
    }

    public GoogleSignInOptions zzra() {
        return zzcc(zzcd("defaultGoogleSignInAccount"));
    }

    public void zzrb() {
        String zzcd = zzcd("defaultGoogleSignInAccount");
        zzcf("defaultGoogleSignInAccount");
        zzce(zzcd);
    }
}
