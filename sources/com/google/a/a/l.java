package com.google.a.a;

import java.io.IOException;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
class l implements j {

    /* renamed from: a  reason: collision with root package name */
    private com.google.e.a.a f28a;
    private byte[] b;
    private final int c;

    public l(int i) {
        this.c = i;
        a();
    }

    @Override // com.google.a.a.j
    public void a() {
        byte[] bArr = new byte[this.c];
        this.b = bArr;
        this.f28a = com.google.e.a.a.a(bArr);
    }

    @Override // com.google.a.a.j
    public void a(int i, long j) throws IOException {
        this.f28a.a(i, j);
    }

    @Override // com.google.a.a.j
    public void a(int i, String str) throws IOException {
        this.f28a.a(i, str);
    }

    @Override // com.google.a.a.j
    public byte[] b() throws IOException {
        int a2 = this.f28a.a();
        if (a2 < 0) {
            throw new IOException();
        }
        if (a2 == 0) {
            return this.b;
        }
        byte[] bArr = this.b;
        int length = bArr.length - a2;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }
}
