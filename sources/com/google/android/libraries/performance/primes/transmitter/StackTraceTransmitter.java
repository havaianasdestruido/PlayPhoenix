package com.google.android.libraries.performance.primes.transmitter;

import com.google.android.libraries.performance.primes.NoPiiString;

/* loaded from: classes.dex */
public interface StackTraceTransmitter {
    public static final StackTraceTransmitter NOOP_TRANSMITTER = StackTraceTransmitter$$Lambda$0.$instance;

    void send(Throwable throwable, NoPiiString eventName);
}
