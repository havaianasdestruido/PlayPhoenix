package com.google.android.libraries.phenotype.client;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;
import com.google.common.base.Optional;

/* loaded from: classes.dex */
public final class PhenotypeClientHelper {
    static volatile Optional<Boolean> isValidContentProvider = Optional.absent();
    private static final Object isValidContentProviderLock = new Object();

    private static boolean isGmsCorePreinstalled(Context context) {
        try {
            return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    public static boolean validateContentProvider(Context context, Uri uri) {
        boolean z;
        String authority = uri.getAuthority();
        boolean z2 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            StringBuilder sb = new StringBuilder(String.valueOf(authority).length() + 91);
            sb.append(authority);
            sb.append(" is an unsupported authority. Only ");
            sb.append("com.google.android.gms.phenotype");
            sb.append(" authority is supported.");
            Log.e("PhenotypeClientHelper", sb.toString());
            return false;
        } else if (isValidContentProvider.isPresent()) {
            return isValidContentProvider.get().booleanValue();
        } else {
            synchronized (isValidContentProviderLock) {
                if (isValidContentProvider.isPresent()) {
                    return isValidContentProvider.get().booleanValue();
                }
                if ("com.google.android.gms".equals(context.getPackageName())) {
                    z = true;
                } else {
                    ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 0);
                    z = resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName);
                }
                if (z && isGmsCorePreinstalled(context)) {
                    z2 = true;
                }
                isValidContentProvider = Optional.of(Boolean.valueOf(z2));
                return isValidContentProvider.get().booleanValue();
            }
        }
    }
}
