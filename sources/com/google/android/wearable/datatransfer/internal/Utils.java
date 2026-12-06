package com.google.android.wearable.datatransfer.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public final class Utils {
    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Log.w("Utils", "Can't close closeable", e);
            }
        }
    }

    public static void setServiceComponentName(Context context, Intent intent) throws AmbiguousComponentException, ComponentNotFoundException {
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices.size() == 0) {
            throw new ComponentNotFoundException();
        }
        if (queryIntentServices.size() > 1) {
            throw new AmbiguousComponentException();
        }
        intent.setClassName(context, queryIntentServices.get(0).serviceInfo.name);
    }

    public static boolean isServiceRegistered(Context context, Class<? extends Service> serviceClass) {
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(new Intent(context, serviceClass), 0);
        if (queryIntentServices.size() <= 1) {
            return queryIntentServices.size() == 1;
        }
        String valueOf = String.valueOf(serviceClass.getName());
        throw new IllegalStateException(valueOf.length() != 0 ? "more than one component for class: ".concat(valueOf) : new String("more than one component for class: "));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Long minOrNull(Long value1, Long value2) {
        if (value1 == null) {
            return value2;
        }
        if (value2 == null) {
            return value1;
        }
        return Long.valueOf(Math.min(value1.longValue(), value2.longValue()));
    }
}
