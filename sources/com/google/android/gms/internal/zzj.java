package com.google.android.gms.internal;

import java.util.Map;

/* loaded from: classes.dex */
public class zzj {
    public final byte[] data;
    public final Map<String, String> headers;
    public final int statusCode;
    public final long zzA;
    public final boolean zzz;

    public zzj(int i, byte[] bArr, Map<String, String> map, boolean z, long j) {
        this.statusCode = i;
        this.data = bArr;
        this.headers = map;
        this.zzz = z;
        this.zzA = j;
    }

    public zzj(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }
}
