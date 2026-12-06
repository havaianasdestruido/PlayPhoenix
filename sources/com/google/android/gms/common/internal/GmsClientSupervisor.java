package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.android.chimera.BoundService;
import com.google.android.gms.common.util.ClientLibraryUtils;

/* loaded from: classes.dex */
public abstract class GmsClientSupervisor {
    private static GmsClientSupervisor singletonInstance;
    private static int defaultBindFlags = 4225;
    private static final Object singletonLock = new Object();

    /* loaded from: classes.dex */
    public final class ConnectionStatusConfig {
        private static final Uri CONTENT_PROVIDER_AUTHORITY = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();
        private final String action;
        private final int bindFlags;
        private final ComponentName componentName = null;
        private final String packageName;
        private final boolean useDynamicLookup;

        public ConnectionStatusConfig(String str, String str2, int i, boolean z) {
            this.action = Preconditions.checkNotEmpty(str);
            this.packageName = Preconditions.checkNotEmpty(str2);
            this.bindFlags = i;
            this.useDynamicLookup = z;
        }

        private Intent resolveStartServiceIntentDynamic(Context context) {
            Bundle bundle;
            Bundle bundle2 = new Bundle();
            bundle2.putString("serviceActionBundleKey", this.action);
            try {
                bundle = context.getContentResolver().call(CONTENT_PROVIDER_AUTHORITY, "serviceIntentCall", (String) null, bundle2);
            } catch (IllegalArgumentException e) {
                String valueOf = String.valueOf(e);
                Log.w("ConnectionStatusConfig", new StringBuilder(String.valueOf(valueOf).length() + 34).append("Dynamic intent resolution failed: ").append(valueOf).toString());
                bundle = null;
            }
            Intent intent = bundle != null ? (Intent) bundle.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                String valueOf2 = String.valueOf(this.action);
                Log.w("ConnectionStatusConfig", valueOf2.length() != 0 ? "Dynamic lookup for intent failed for action: ".concat(valueOf2) : new String("Dynamic lookup for intent failed for action: "));
            }
            return intent;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ConnectionStatusConfig) {
                ConnectionStatusConfig connectionStatusConfig = (ConnectionStatusConfig) obj;
                return Objects.equal(this.action, connectionStatusConfig.action) && Objects.equal(this.packageName, connectionStatusConfig.packageName) && Objects.equal(this.componentName, connectionStatusConfig.componentName) && this.bindFlags == connectionStatusConfig.bindFlags && this.useDynamicLookup == connectionStatusConfig.useDynamicLookup;
            }
            return false;
        }

        public int getBindFlags() {
            return this.bindFlags;
        }

        public ComponentName getComponentName() {
            return this.componentName;
        }

        public String getPackage() {
            return this.packageName;
        }

        public Intent getStartServiceIntent(Context context) {
            if (this.action != null) {
                Intent startIntent = ClientLibraryUtils.isPackageSide() ? BoundService.getStartIntent(context, this.action) : this.useDynamicLookup ? resolveStartServiceIntentDynamic(context) : null;
                return startIntent != null ? startIntent : new Intent(this.action).setPackage(this.packageName);
            }
            return new Intent().setComponent(this.componentName);
        }

        public int hashCode() {
            return Objects.hashCode(this.action, this.packageName, this.componentName, Integer.valueOf(this.bindFlags), Boolean.valueOf(this.useDynamicLookup));
        }

        public String toString() {
            String str = this.action;
            if (str == null) {
                Preconditions.checkNotNull(this.componentName);
                return this.componentName.flattenToString();
            }
            return str;
        }
    }

    public static int getDefaultBindFlags() {
        return defaultBindFlags;
    }

    public static GmsClientSupervisor getInstance(Context context) {
        synchronized (singletonLock) {
            if (singletonInstance == null) {
                singletonInstance = new GmsClientSupervisorImpl(context.getApplicationContext());
            }
        }
        return singletonInstance;
    }

    protected abstract boolean bindService(ConnectionStatusConfig connectionStatusConfig, ServiceConnection serviceConnection, String str);

    public boolean bindService(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        return bindService(new ConnectionStatusConfig(str, str2, i, z), serviceConnection, str3);
    }

    protected abstract void unbindService(ConnectionStatusConfig connectionStatusConfig, ServiceConnection serviceConnection, String str);

    public void unbindService(String str, String str2, int i, ServiceConnection serviceConnection, String str3, boolean z) {
        unbindService(new ConnectionStatusConfig(str, str2, i, z), serviceConnection, str3);
    }
}
