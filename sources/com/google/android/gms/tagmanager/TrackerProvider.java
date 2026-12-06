package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.Tracker;

/* loaded from: classes.dex */
public class TrackerProvider {
    private Context mContext;
    private Tracker zzabo;
    private GoogleAnalytics zzabq;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class zza implements com.google.android.gms.analytics.Logger {
        zza() {
        }

        private static int zzwu(int i) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    return 1;
                }
                return i != 5 ? 3 : 2;
            }
            return 0;
        }

        @Override // com.google.android.gms.analytics.Logger
        public void error(String str) {
            Log.e(str);
        }

        @Override // com.google.android.gms.analytics.Logger
        public int getLogLevel() {
            return zzwu(Log.getLogLevel());
        }

        @Override // com.google.android.gms.analytics.Logger
        public void warn(String str) {
            Log.w(str);
        }
    }

    public TrackerProvider(Context context) {
        this.mContext = context;
    }

    private synchronized void zzjY(String str) {
        if (this.zzabq == null) {
            GoogleAnalytics googleAnalytics = GoogleAnalytics.getInstance(this.mContext);
            this.zzabq = googleAnalytics;
            googleAnalytics.setLogger(new zza());
            this.zzabo = this.zzabq.newTracker(str);
        }
    }

    public Tracker getTracker(String str) {
        zzjY(str);
        return this.zzabo;
    }
}
