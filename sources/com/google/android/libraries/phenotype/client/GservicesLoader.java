package com.google.android.libraries.phenotype.client;

import android.content.Context;
import android.database.ContentObserver;
import android.support.v4.content.PermissionChecker;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.libraries.phenotype.client.FlagLoader;

/* loaded from: classes.dex */
final class GservicesLoader implements FlagLoader {
    private static GservicesLoader loader;
    private final Context context;
    private final ContentObserver observer;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GservicesLoader getLoader(Context context) {
        GservicesLoader gservicesLoader;
        synchronized (GservicesLoader.class) {
            if (loader == null) {
                loader = PermissionChecker.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new GservicesLoader(context) : new GservicesLoader();
            }
            gservicesLoader = loader;
        }
        return gservicesLoader;
    }

    private GservicesLoader(Context context) {
        this.context = context;
        this.observer = new ContentObserver(this, null) { // from class: com.google.android.libraries.phenotype.client.GservicesLoader.1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                PhenotypeFlag.invalidateProcessCache();
            }
        };
        context.getContentResolver().registerContentObserver(Gservices.CONTENT_URI, true, this.observer);
    }

    private GservicesLoader() {
        this.context = null;
        this.observer = null;
    }

    @Override // com.google.android.libraries.phenotype.client.FlagLoader
    public String getFlag(final String flagName) {
        if (this.context == null) {
            return null;
        }
        try {
            return (String) FlagLoader$$CC.executeBinderAware$$STATIC$$(new FlagLoader.BinderAwareFunction() { // from class: com.google.android.libraries.phenotype.client.GservicesLoader$$Lambda$0
                private final GservicesLoader arg$1;
                private final String arg$2;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = GservicesLoader.this;
                    this.arg$2 = flagName;
                }

                @Override // com.google.android.libraries.phenotype.client.FlagLoader.BinderAwareFunction
                public Object execute() {
                    return this.arg$1.lambda$getFlag$0$GservicesLoader(this.arg$2);
                }
            });
        } catch (IllegalStateException | SecurityException e) {
            String valueOf = String.valueOf(flagName);
            Log.e("GservicesLoader", valueOf.length() != 0 ? "Unable to read GServices for: ".concat(valueOf) : new String("Unable to read GServices for: "), e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String lambda$getFlag$0$GservicesLoader(String str) {
        return Gservices.getString(this.context.getContentResolver(), str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean getBooleanFlagOrFalse(String flagName) {
        String flag = getFlag(flagName);
        return flag != null && Gservices.TRUE_PATTERN.matcher(flag).matches();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void clearLoader() {
        synchronized (GservicesLoader.class) {
            if (loader != null && loader.context != null && loader.observer != null) {
                loader.context.getContentResolver().unregisterContentObserver(loader.observer);
            }
            loader = null;
        }
    }
}
