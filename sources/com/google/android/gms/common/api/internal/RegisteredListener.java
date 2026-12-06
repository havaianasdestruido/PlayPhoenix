package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public final class RegisteredListener {
    public final Runnable onConnectionSuspended;
    public final RegisterListenerMethod<Api.AnyClient, ?> registerMethod;
    public final UnregisterListenerMethod<Api.AnyClient, ?> unregisterMethod;
}
