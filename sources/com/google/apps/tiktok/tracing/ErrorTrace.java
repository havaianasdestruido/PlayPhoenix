package com.google.apps.tiktok.tracing;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public interface ErrorTrace extends Trace {

    /* loaded from: classes.dex */
    public final class MissingTraceException extends Exception {
    }

    Exception getException();
}
