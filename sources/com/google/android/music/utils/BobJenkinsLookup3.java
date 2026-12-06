package com.google.android.music.utils;

/* loaded from: classes2.dex */
public class BobJenkinsLookup3 {

    /* renamed from: a  reason: collision with root package name */
    private long f176a;
    private long b;
    private long c;

    private static long rot(long x, int k) {
        return (x >>> (32 - k)) | ((x << k) & 4294967295L);
    }

    private void mix() {
        long j = this.f176a;
        long j2 = this.c;
        long j3 = (j - j2) & 4294967295L;
        this.f176a = j3;
        long rot = (j3 ^ rot(j2, 4)) & 4294967295L;
        this.f176a = rot;
        long j4 = this.c;
        long j5 = this.b;
        this.c = (j4 + j5) & 4294967295L;
        long j6 = (j5 - rot) & 4294967295L;
        this.b = j6;
        long rot2 = (rot(rot, 6) ^ j6) & 4294967295L;
        this.b = rot2;
        long j7 = this.f176a;
        long j8 = this.c;
        this.f176a = (j7 + j8) & 4294967295L;
        long j9 = (j8 - rot2) & 4294967295L;
        this.c = j9;
        long rot3 = (rot(rot2, 8) ^ j9) & 4294967295L;
        this.c = rot3;
        long j10 = this.b;
        long j11 = this.f176a;
        this.b = (j10 + j11) & 4294967295L;
        long j12 = (j11 - rot3) & 4294967295L;
        this.f176a = j12;
        long rot4 = (rot(rot3, 16) ^ j12) & 4294967295L;
        this.f176a = rot4;
        long j13 = this.c;
        long j14 = this.b;
        this.c = (j13 + j14) & 4294967295L;
        long j15 = (j14 - rot4) & 4294967295L;
        this.b = j15;
        long rot5 = (rot(rot4, 19) ^ j15) & 4294967295L;
        this.b = rot5;
        long j16 = this.f176a;
        long j17 = this.c;
        this.f176a = (j16 + j17) & 4294967295L;
        long j18 = (j17 - rot5) & 4294967295L;
        this.c = j18;
        this.c = (rot(rot5, 4) ^ j18) & 4294967295L;
        this.b = (this.b + this.f176a) & 4294967295L;
    }

    private void finalMix() {
        long j = this.c;
        long j2 = this.b;
        long j3 = (j ^ j2) & 4294967295L;
        this.c = j3;
        long rot = (j3 - rot(j2, 14)) & 4294967295L;
        this.c = rot;
        long j4 = (this.f176a ^ rot) & 4294967295L;
        this.f176a = j4;
        long rot2 = (j4 - rot(rot, 11)) & 4294967295L;
        this.f176a = rot2;
        long j5 = (this.b ^ rot2) & 4294967295L;
        this.b = j5;
        long rot3 = (j5 - rot(rot2, 25)) & 4294967295L;
        this.b = rot3;
        long j6 = (this.c ^ rot3) & 4294967295L;
        this.c = j6;
        long rot4 = (j6 - rot(rot3, 16)) & 4294967295L;
        this.c = rot4;
        long j7 = (this.f176a ^ rot4) & 4294967295L;
        this.f176a = j7;
        long rot5 = (j7 - rot(rot4, 4)) & 4294967295L;
        this.f176a = rot5;
        long j8 = (this.b ^ rot5) & 4294967295L;
        this.b = j8;
        long rot6 = (j8 - rot(rot5, 14)) & 4294967295L;
        this.b = rot6;
        long j9 = (this.c ^ rot6) & 4294967295L;
        this.c = j9;
        this.c = (j9 - rot(rot6, 24)) & 4294967295L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public long hashbig(byte[] key, long initval) {
        long length = (key.length + 3735928559L + initval) & 4294967295L;
        this.c = length;
        this.b = length;
        this.f176a = length;
        int length2 = key.length;
        int i = 0;
        while (length2 > 12) {
            long j = (this.f176a + ((key[i] & 255) << 24)) & 4294967295L;
            this.f176a = j;
            long j2 = (j + ((key[i + 1] & 255) << 16)) & 4294967295L;
            this.f176a = j2;
            long j3 = (j2 + ((key[i + 2] & 255) << 8)) & 4294967295L;
            this.f176a = j3;
            this.f176a = (j3 + (key[i + 3] & 255)) & 4294967295L;
            long j4 = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
            this.b = j4;
            long j5 = (j4 + ((key[i + 5] & 255) << 16)) & 4294967295L;
            this.b = j5;
            long j6 = (j5 + ((key[i + 6] & 255) << 8)) & 4294967295L;
            this.b = j6;
            this.b = (j6 + (key[i + 7] & 255)) & 4294967295L;
            long j7 = (this.c + ((255 & key[i + 8]) << 24)) & 4294967295L;
            this.c = j7;
            long j8 = (j7 + ((key[i + 9] & 255) << 16)) & 4294967295L;
            this.c = j8;
            long j9 = (j8 + ((key[i + 10] & 255) << 8)) & 4294967295L;
            this.c = j9;
            this.c = (j9 + (key[i + 11] & 255)) & 4294967295L;
            mix();
            i += 12;
            length2 -= 12;
        }
        switch (length2) {
            case 0:
                return this.c;
            case 1:
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 2:
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 3:
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 4:
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 5:
                this.b = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 6:
                this.b = (this.b + ((key[i + 5] & 255) << 16)) & 4294967295L;
                this.b = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 7:
                this.b = (this.b + ((key[i + 6] & 255) << 8)) & 4294967295L;
                this.b = (this.b + ((key[i + 5] & 255) << 16)) & 4294967295L;
                this.b = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 8:
                this.b = (this.b + (key[i + 7] & 255)) & 4294967295L;
                this.b = (this.b + ((key[i + 6] & 255) << 8)) & 4294967295L;
                this.b = (this.b + ((key[i + 5] & 255) << 16)) & 4294967295L;
                this.b = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 9:
                this.c = (this.c + ((key[i + 8] & 255) << 24)) & 4294967295L;
                this.b = (this.b + (key[i + 7] & 255)) & 4294967295L;
                this.b = (this.b + ((key[i + 6] & 255) << 8)) & 4294967295L;
                this.b = (this.b + ((key[i + 5] & 255) << 16)) & 4294967295L;
                this.b = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 10:
                this.c = (this.c + ((key[i + 9] & 255) << 16)) & 4294967295L;
                this.c = (this.c + ((key[i + 8] & 255) << 24)) & 4294967295L;
                this.b = (this.b + (key[i + 7] & 255)) & 4294967295L;
                this.b = (this.b + ((key[i + 6] & 255) << 8)) & 4294967295L;
                this.b = (this.b + ((key[i + 5] & 255) << 16)) & 4294967295L;
                this.b = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 11:
                this.c = (this.c + ((key[i + 10] & 255) << 8)) & 4294967295L;
                this.c = (this.c + ((key[i + 9] & 255) << 16)) & 4294967295L;
                this.c = (this.c + ((key[i + 8] & 255) << 24)) & 4294967295L;
                this.b = (this.b + (key[i + 7] & 255)) & 4294967295L;
                this.b = (this.b + ((key[i + 6] & 255) << 8)) & 4294967295L;
                this.b = (this.b + ((key[i + 5] & 255) << 16)) & 4294967295L;
                this.b = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
            case 12:
                this.c = (this.c + (key[i + 11] & 255)) & 4294967295L;
                this.c = (this.c + ((key[i + 10] & 255) << 8)) & 4294967295L;
                this.c = (this.c + ((key[i + 9] & 255) << 16)) & 4294967295L;
                this.c = (this.c + ((key[i + 8] & 255) << 24)) & 4294967295L;
                this.b = (this.b + (key[i + 7] & 255)) & 4294967295L;
                this.b = (this.b + ((key[i + 6] & 255) << 8)) & 4294967295L;
                this.b = (this.b + ((key[i + 5] & 255) << 16)) & 4294967295L;
                this.b = (this.b + ((key[i + 4] & 255) << 24)) & 4294967295L;
                this.f176a = (this.f176a + (key[i + 3] & 255)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 2] & 255) << 8)) & 4294967295L;
                this.f176a = (this.f176a + ((key[i + 1] & 255) << 16)) & 4294967295L;
                this.f176a = 4294967295L & (this.f176a + ((key[i] & 255) << 24));
                break;
        }
        finalMix();
        return this.c;
    }

    public long hashbig(byte[] key) {
        return hashbig(key, 0L);
    }
}
