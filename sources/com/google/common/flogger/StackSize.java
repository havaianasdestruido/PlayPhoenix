package com.google.common.flogger;

/* loaded from: classes2.dex */
public enum StackSize {
    SMALL(10),
    MEDIUM(20),
    LARGE(50),
    FULL(-1),
    NONE(0);
    
    private final int maxDepth;

    StackSize(int value) {
        this.maxDepth = value;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getMaxDepth() {
        return this.maxDepth;
    }
}
