package com.google.android.gms.internal;

import android.accounts.Account;
import android.util.Log;

/* loaded from: classes.dex */
public class zzask {
    public static String zzh(Integer num) {
        if (num == null) {
            return "(null)";
        }
        if (Log.isLoggable("GCoreUlr", 2)) {
            return String.valueOf(num);
        }
        StringBuilder sb = new StringBuilder(15);
        sb.append("tag#");
        sb.append(num.intValue() % 20);
        return sb.toString();
    }

    public static String zzi(Account account) {
        if (account == null) {
            return "null";
        }
        boolean isLoggable = Log.isLoggable("GCoreUlr", 2);
        String str = account.name;
        if (isLoggable) {
            return str;
        }
        StringBuilder sb = new StringBuilder(20);
        sb.append("account#");
        sb.append(str.hashCode() % 20);
        sb.append("#");
        return sb.toString();
    }
}
