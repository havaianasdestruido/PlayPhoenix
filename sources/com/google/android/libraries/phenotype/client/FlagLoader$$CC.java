package com.google.android.libraries.phenotype.client;

import android.os.Binder;
import com.google.android.libraries.phenotype.client.FlagLoader;

/* loaded from: classes.dex */
public abstract /* synthetic */ class FlagLoader$$CC {
    public static <V> V executeBinderAware$$STATIC$$(FlagLoader.BinderAwareFunction<V> function) {
        try {
            return function.execute();
        } catch (SecurityException e) {
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return function.execute();
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
    }
}
