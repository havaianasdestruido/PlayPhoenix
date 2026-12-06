package com.google.android.gms.tagmanager;

/* loaded from: classes.dex */
public class DefaultLogger implements Logger {
    private int zzaeL = 5;

    @Override // com.google.android.gms.tagmanager.Logger
    public void d(String str) {
        if (this.zzaeL <= 3) {
            android.util.Log.d("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.Logger
    public void e(String str) {
        if (this.zzaeL <= 6) {
            android.util.Log.e("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.Logger
    public void e(String str, Throwable th) {
        if (this.zzaeL <= 6) {
            android.util.Log.e("GoogleTagManager", str, th);
        }
    }

    @Override // com.google.android.gms.tagmanager.Logger
    public void i(String str) {
        if (this.zzaeL <= 4) {
            android.util.Log.i("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.Logger
    public void setLogLevel(int i) {
        this.zzaeL = i;
    }

    @Override // com.google.android.gms.tagmanager.Logger
    public void v(String str) {
        if (this.zzaeL <= 2) {
            android.util.Log.v("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.Logger
    public void w(String str) {
        if (this.zzaeL <= 5) {
            android.util.Log.w("GoogleTagManager", str);
        }
    }

    @Override // com.google.android.gms.tagmanager.Logger
    public void w(String str, Throwable th) {
        if (this.zzaeL <= 5) {
            android.util.Log.w("GoogleTagManager", str, th);
        }
    }
}
