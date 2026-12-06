package com.google.android.gms.auth;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.auth.firstparty.shared.Status;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.internal.zzn;
import com.google.android.gms.common.util.zzt;
import com.google.android.gms.internal.zzabm;
import com.google.android.gms.internal.zzcb;
import java.io.IOException;

/* loaded from: classes.dex */
public class GoogleAuthUtilLight {
    public static final String KEY_ANDROID_PACKAGE_NAME;
    public static final String KEY_CALLER_UID;
    private static final String[] zzakK = {"com.google", "com.google.work", "cn.google"};
    private static final ComponentName zzakL;
    private static final zzabm zzakM;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface zza<T> {
        T exec(IBinder iBinder) throws RemoteException, IOException, GoogleAuthException;
    }

    static {
        int i = Build.VERSION.SDK_INT;
        KEY_CALLER_UID = "callerUid";
        int i2 = Build.VERSION.SDK_INT;
        KEY_ANDROID_PACKAGE_NAME = "androidPackageName";
        zzakL = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");
        zzakM = zzd.zzb("GoogleAuthUtil");
    }

    public static Account[] getAccounts(Context context, String str) throws RemoteException, GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        zzac.zzdc(str);
        return zzt.zzBb() ? zzz(context, str) : AccountManager.get(context).getAccountsByType(str);
    }

    public static TokenData getTokenWithDetails(Context context, final Account account, final String str, Bundle bundle) throws IOException, UserRecoverableAuthException, GoogleAuthException {
        zzac.zzcV("Calling this from your main thread can lead to deadlock");
        zzac.zzi(str, "Scope cannot be empty or null.");
        zzb(account);
        zzau(context);
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        String str2 = context.getApplicationInfo().packageName;
        bundle2.putString("clientPackageName", str2);
        if (TextUtils.isEmpty(bundle2.getString(KEY_ANDROID_PACKAGE_NAME))) {
            bundle2.putString(KEY_ANDROID_PACKAGE_NAME, str2);
        }
        bundle2.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
        return (TokenData) zza(context, zzakL, new zza<TokenData>() { // from class: com.google.android.gms.auth.GoogleAuthUtilLight.1
            @Override // com.google.android.gms.auth.GoogleAuthUtilLight.zza
            /* renamed from: zzaF */
            public TokenData exec(IBinder iBinder) throws RemoteException, IOException, GoogleAuthException {
                Bundle bundle3 = (Bundle) GoogleAuthUtilLight.zzq(zzcb.zza.zza(iBinder).zza(account, str, bundle2));
                TokenData fromWrappedBundle = TokenData.fromWrappedBundle(bundle3, "tokenDetails");
                if (fromWrappedBundle != null) {
                    return fromWrappedBundle;
                }
                String string = bundle3.getString("Error");
                Intent intent = (Intent) bundle3.getParcelable("userRecoveryIntent");
                Status fromWireCode = Status.fromWireCode(string);
                if (!Status.isUserRecoverableError(fromWireCode)) {
                    if (Status.isRetryableError(fromWireCode)) {
                        throw new IOException(string);
                    }
                    throw new GoogleAuthException(string);
                }
                zzabm zzabmVar = GoogleAuthUtilLight.zzakM;
                String valueOf = String.valueOf(fromWireCode);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 31);
                sb.append("isUserRecoverableError status: ");
                sb.append(valueOf);
                zzabmVar.zzf("GoogleAuthUtil", sb.toString());
                throw new UserRecoverableAuthException(string, intent);
            }
        });
    }

    private static <T> T zza(Context context, ComponentName componentName, zza<T> zzaVar) throws IOException, GoogleAuthException {
        com.google.android.gms.common.zza zzaVar2 = new com.google.android.gms.common.zza();
        zzn zzbb = zzn.zzbb(context);
        try {
            if (zzbb.zza(componentName, zzaVar2, "GoogleAuthUtil")) {
                try {
                    return zzaVar.exec(zzaVar2.zzwK());
                } catch (RemoteException | InterruptedException e) {
                    zzakM.zze("GoogleAuthUtil", "Error on service connection.", e);
                    throw new IOException("Error on service connection.", e);
                }
            }
            throw new IOException("Could not bind to service.");
        } finally {
            zzbb.zzb(componentName, zzaVar2, "GoogleAuthUtil");
        }
    }

    private static void zzau(Context context) throws GoogleAuthException {
        try {
            GooglePlayServicesUtilLight.zzau(context.getApplicationContext());
        } catch (GooglePlayServicesNotAvailableException e) {
            throw new GoogleAuthException(e.getMessage());
        } catch (GooglePlayServicesRepairableException e2) {
            throw new GooglePlayServicesAvailabilityException(e2.getConnectionStatusCode(), e2.getMessage(), e2.getIntent());
        }
    }

    private static void zzb(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Account cannot be null");
        }
        if (TextUtils.isEmpty(account.name)) {
            throw new IllegalArgumentException("Account name cannot be empty!");
        }
        for (String str : zzakK) {
            if (str.equals(account.type)) {
                return;
            }
        }
        throw new IllegalArgumentException("Account type not supported");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T zzq(T t) throws IOException {
        if (t != null) {
            return t;
        }
        zzakM.zzf("GoogleAuthUtil", "Binder call returned null.");
        throw new IOException("Service unavailable.");
    }

    private static Account[] zzz(Context context, String str) throws RemoteException, GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        GoogleApiAvailabilityLight.getInstance().zzaN(context);
        ContentProviderClient acquireContentProviderClient = ((Context) zzac.zzC(context)).getContentResolver().acquireContentProviderClient("com.google.android.gms.auth.accounts");
        if (acquireContentProviderClient != null) {
            try {
                try {
                    Parcelable[] parcelableArray = acquireContentProviderClient.call("get_accounts", str, new Bundle()).getParcelableArray("accounts");
                    Account[] accountArr = new Account[parcelableArray.length];
                    for (int i = 0; i < parcelableArray.length; i++) {
                        accountArr[i] = (Account) parcelableArray[i];
                    }
                    return accountArr;
                } catch (Exception e) {
                    String valueOf = String.valueOf(e.getMessage());
                    throw new RemoteException(valueOf.length() != 0 ? "Accounts ContentProvider failed: ".concat(valueOf) : new String("Accounts ContentProvider failed: "));
                }
            } finally {
                acquireContentProviderClient.release();
            }
        }
        throw new RemoteException("The com.google.android.gms.auth.accounts provider is not available.");
    }
}
