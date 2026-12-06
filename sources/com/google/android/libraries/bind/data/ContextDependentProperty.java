package com.google.android.libraries.bind.data;

import android.content.Context;

/* loaded from: classes.dex */
public interface ContextDependentProperty<ReturnT> {
    ReturnT apply(Context context, Data self);
}
