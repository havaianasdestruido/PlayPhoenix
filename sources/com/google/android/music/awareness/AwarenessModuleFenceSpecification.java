package com.google.android.music.awareness;

import com.google.android.gms.awareness.fence.AwarenessFence;

/* loaded from: classes.dex */
public abstract class AwarenessModuleFenceSpecification {
    public abstract AwarenessFence fence();

    public abstract String name();

    public static AwarenessModuleFenceSpecification create(String name, AwarenessFence fence) {
        return new AutoValue_AwarenessModuleFenceSpecification(name, fence);
    }
}
