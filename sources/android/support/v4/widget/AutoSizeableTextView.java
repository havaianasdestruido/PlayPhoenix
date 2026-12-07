package android.support.v4.widget;

import android.os.Build;

/* loaded from: classes.dex */
public interface AutoSizeableTextView {
    /* PHASE 01 fix: interfaces cannot contain static initializer blocks; the
     * constant initializer moved to the field declaration (same runtime value). */
    public static final boolean PLATFORM_SUPPORTS_AUTOSIZE = Build.VERSION.SDK_INT >= 27;
}
