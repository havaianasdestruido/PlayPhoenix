package com.google.android.music.sync.google.gcm;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class GcmPreferences {
    private SharedPreferences mSharedPreferences;

    GcmPreferences(SharedPreferences sharedPreferences) {
        this.mSharedPreferences = sharedPreferences;
    }

    public static GcmPreferences getInstance(Context context) {
        if (!MusicUtils.isMainProcess(context)) {
            throw new IllegalStateException("GcmPreferences should only be initialized in the main process.");
        }
        return new GcmPreferences(context.getSharedPreferences("gcmRegistration.prefs", 0));
    }

    public String getInstanceIdToken() {
        return this.mSharedPreferences.getString("currentInstanceIdToken", null);
    }

    String getAccountDeviceGroupKey(Account account) {
        AccountUtils.assertValidAccount(account);
        String valueOf = String.valueOf("deviceGroup:");
        String valueOf2 = String.valueOf(account.name);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    private boolean isAccountDeviceGroupKey(String key) {
        Preconditions.checkNotNull(key, "Key must not be null");
        return key.startsWith("deviceGroup");
    }

    public String getDeviceGroup(Account account) {
        return this.mSharedPreferences.getString(getAccountDeviceGroupKey(account), null);
    }

    public void setUnregisteredInstanceIdToken(String instanceIdToken) {
        if (TextUtils.isEmpty(instanceIdToken)) {
            throw new IllegalArgumentException("instanceIdToken cannot be an empty string");
        }
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        edit.putString("currentInstanceIdToken", instanceIdToken);
        for (String str : this.mSharedPreferences.getAll().keySet()) {
            if (isAccountDeviceGroupKey(str)) {
                edit.remove(str);
            }
        }
        edit.remove("deviceGroup");
        edit.apply();
    }

    public void setDeviceGroup(Account account, String deviceGroup) {
        AccountUtils.assertValidAccount(account);
        if (TextUtils.isEmpty(deviceGroup)) {
            throw new IllegalArgumentException("deviceGroup cannot be an empty string");
        }
        if (getInstanceIdToken() == null) {
            throw new IllegalStateException("deviceGroup cannot be stored unless there is a current InstanceID token stored.");
        }
        this.mSharedPreferences.edit().putString(getAccountDeviceGroupKey(account), deviceGroup).apply();
    }

    public void deleteDeviceGroup(Account account) {
        AccountUtils.assertValidAccount(account);
        this.mSharedPreferences.edit().remove(getAccountDeviceGroupKey(account)).apply();
    }
}
