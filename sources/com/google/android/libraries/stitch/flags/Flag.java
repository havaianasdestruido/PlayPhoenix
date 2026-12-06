package com.google.android.libraries.stitch.flags;

/* loaded from: classes.dex */
public abstract class Flag {
    private final String name;

    /* JADX INFO: Access modifiers changed from: protected */
    public Flag(String name) {
        this.name = name;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String getName() {
        return this.name;
    }
}
