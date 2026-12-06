package com.google.android.music.sync.google.gcm;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class IntentUtils {
    public static void setParcelable(Intent intent, String key, Parcelable parcelable) {
        Preconditions.checkNotNull(intent);
        Preconditions.checkNotNull(key);
        intent.putExtra(key, getInnerBundle(parcelable));
    }

    public static void setParcelable(Bundle extras, String key, Parcelable parcelable) {
        Preconditions.checkNotNull(extras);
        Preconditions.checkNotNull(key);
        extras.putBundle(key, getInnerBundle(parcelable));
    }

    private static Bundle getInnerBundle(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("parcelable", parcelable);
        return bundle;
    }

    public static <T extends Parcelable> T getParcelable(Intent intent, String key) {
        Preconditions.checkNotNull(intent);
        if (intent.getExtras() == null) {
            return null;
        }
        return (T) getParcelable(intent.getExtras(), key);
    }

    public static <T extends Parcelable> T getParcelable(Bundle extras, String key) {
        Preconditions.checkNotNull(extras);
        Preconditions.checkNotNull(key);
        Bundle bundle = extras.getBundle(key);
        if (bundle == null) {
            return null;
        }
        return (T) bundle.getParcelable("parcelable");
    }
}
