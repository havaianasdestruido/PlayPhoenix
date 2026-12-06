package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfx {
    private int FX;
    private int FY;
    private int FZ;
    private int Ga;
    private int Gb;
    private int Gd;
    private final byte[] buffer;
    private int Gc = Integer.MAX_VALUE;
    private int Ge = 64;
    private int Gf = 67108864;

    private zzcfx(byte[] bArr, int i, int i2) {
        this.buffer = bArr;
        this.FX = i;
        this.FY = i2 + i;
        this.Ga = i;
    }

    public static int zzBv(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    private void zzamW() {
        int i = this.FY + this.FZ;
        this.FY = i;
        int i2 = this.Gc;
        if (i <= i2) {
            this.FZ = 0;
            return;
        }
        int i3 = i - i2;
        this.FZ = i3;
        this.FY = i - i3;
    }

    public static zzcfx zzar(byte[] bArr) {
        return zzc(bArr, 0, bArr.length);
    }

    public static long zzbq(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static zzcfx zzc(byte[] bArr, int i, int i2) {
        return new zzcfx(bArr, i, i2);
    }

    public int getPosition() {
        return this.Ga - this.FX;
    }

    public byte[] readBytes() throws IOException {
        int zzamS = zzamS();
        if (zzamS >= 0) {
            if (zzamS == 0) {
                return zzcgj.GC;
            }
            int i = this.FY;
            int i2 = this.Ga;
            if (zzamS <= i - i2) {
                byte[] bArr = new byte[zzamS];
                System.arraycopy(this.buffer, i2, bArr, 0, zzamS);
                this.Ga += zzamS;
                return bArr;
            }
            throw zzcgf.zzang();
        }
        throw zzcgf.zzanh();
    }

    public double readDouble() throws IOException {
        return Double.longBitsToDouble(zzamV());
    }

    public float readFloat() throws IOException {
        return Float.intBitsToFloat(zzamU());
    }

    public String readString() throws IOException {
        int zzamS = zzamS();
        if (zzamS >= 0) {
            if (zzamS <= this.FY - this.Ga) {
                String str = new String(this.buffer, this.Ga, zzamS, zzcge.UTF_8);
                this.Ga += zzamS;
                return str;
            }
            throw zzcgf.zzang();
        }
        throw zzcgf.zzanh();
    }

    public void zzBt(int i) throws zzcgf {
        if (this.Gb != i) {
            throw zzcgf.zzank();
        }
    }

    public boolean zzBu(int i) throws IOException {
        int zzBO = zzcgj.zzBO(i);
        if (zzBO == 0) {
            zzamN();
            return true;
        } else if (zzBO == 1) {
            zzamV();
            return true;
        } else if (zzBO == 2) {
            zzBz(zzamS());
            return true;
        } else if (zzBO == 3) {
            zzamK();
            zzBt(zzcgj.zzaf(zzcgj.zzBP(i), 4));
            return true;
        } else if (zzBO != 4) {
            if (zzBO == 5) {
                zzamU();
                return true;
            }
            throw zzcgf.zzanl();
        } else {
            return false;
        }
    }

    public int zzBw(int i) throws zzcgf {
        if (i >= 0) {
            int i2 = i + this.Ga;
            int i3 = this.Gc;
            if (i2 <= i3) {
                this.Gc = i2;
                zzamW();
                return i3;
            }
            throw zzcgf.zzang();
        }
        throw zzcgf.zzanh();
    }

    public void zzBx(int i) {
        this.Gc = i;
        zzamW();
    }

    public void zzBy(int i) {
        int i2 = this.Ga;
        int i3 = this.FX;
        if (i > i2 - i3) {
            StringBuilder sb = new StringBuilder(50);
            sb.append("Position ");
            sb.append(i);
            sb.append(" is beyond current ");
            sb.append(this.Ga - this.FX);
            throw new IllegalArgumentException(sb.toString());
        } else if (i >= 0) {
            this.Ga = i3 + i;
        } else {
            StringBuilder sb2 = new StringBuilder(24);
            sb2.append("Bad position ");
            sb2.append(i);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public void zzBz(int i) throws IOException {
        if (i < 0) {
            throw zzcgf.zzanh();
        }
        int i2 = this.Ga;
        int i3 = i2 + i;
        int i4 = this.Gc;
        if (i3 > i4) {
            zzBz(i4 - i2);
            throw zzcgf.zzang();
        } else if (i > this.FY - i2) {
            throw zzcgf.zzang();
        } else {
            this.Ga = i2 + i;
        }
    }

    public byte[] zzZ(int i, int i2) {
        if (i2 == 0) {
            return zzcgj.GC;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.buffer, this.FX + i, bArr, 0, i2);
        return bArr;
    }

    public void zza(zzcgg zzcggVar) throws IOException {
        int zzamS = zzamS();
        if (this.Gd >= this.Ge) {
            throw zzcgf.zzanm();
        }
        int zzBw = zzBw(zzamS);
        this.Gd++;
        zzcggVar.mergeFrom(this);
        zzBt(0);
        this.Gd--;
        zzBx(zzBw);
    }

    public void zza(zzcgg zzcggVar, int i) throws IOException {
        int i2 = this.Gd;
        if (i2 >= this.Ge) {
            throw zzcgf.zzanm();
        }
        this.Gd = i2 + 1;
        zzcggVar.mergeFrom(this);
        zzBt(zzcgj.zzaf(i, 4));
        this.Gd--;
    }

    public int zzamJ() throws IOException {
        if (zzamY()) {
            this.Gb = 0;
            return 0;
        }
        int zzamS = zzamS();
        this.Gb = zzamS;
        if (zzamS != 0) {
            return zzamS;
        }
        throw zzcgf.zzanj();
    }

    public void zzamK() throws IOException {
        int zzamJ;
        do {
            zzamJ = zzamJ();
            if (zzamJ == 0) {
                return;
            }
        } while (zzBu(zzamJ));
    }

    public long zzamL() throws IOException {
        return zzamT();
    }

    public long zzamM() throws IOException {
        return zzamT();
    }

    public int zzamN() throws IOException {
        return zzamS();
    }

    public boolean zzamP() throws IOException {
        return zzamS() != 0;
    }

    public int zzamQ() throws IOException {
        return zzBv(zzamS());
    }

    public long zzamR() throws IOException {
        return zzbq(zzamT());
    }

    public int zzamS() throws IOException {
        int i;
        byte zzamZ = zzamZ();
        if (zzamZ >= 0) {
            return zzamZ;
        }
        int i2 = zzamZ & Byte.MAX_VALUE;
        byte zzamZ2 = zzamZ();
        if (zzamZ2 >= 0) {
            i = zzamZ2 << 7;
        } else {
            i2 |= (zzamZ2 & Byte.MAX_VALUE) << 7;
            byte zzamZ3 = zzamZ();
            if (zzamZ3 >= 0) {
                i = zzamZ3 << 14;
            } else {
                i2 |= (zzamZ3 & Byte.MAX_VALUE) << 14;
                byte zzamZ4 = zzamZ();
                if (zzamZ4 < 0) {
                    int i3 = i2 | ((zzamZ4 & Byte.MAX_VALUE) << 21);
                    byte zzamZ5 = zzamZ();
                    int i4 = i3 | (zzamZ5 << 28);
                    if (zzamZ5 < 0) {
                        for (int i5 = 0; i5 < 5; i5++) {
                            if (zzamZ() >= 0) {
                                return i4;
                            }
                        }
                        throw zzcgf.zzani();
                    }
                    return i4;
                }
                i = zzamZ4 << 21;
            }
        }
        return i2 | i;
    }

    public long zzamT() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte zzamZ = zzamZ();
            j |= (zzamZ & Byte.MAX_VALUE) << i;
            if ((zzamZ & 128) == 0) {
                return j;
            }
        }
        throw zzcgf.zzani();
    }

    public int zzamU() throws IOException {
        return (zzamZ() & 255) | ((zzamZ() & 255) << 8) | ((zzamZ() & 255) << 16) | ((zzamZ() & 255) << 24);
    }

    public long zzamV() throws IOException {
        byte zzamZ = zzamZ();
        byte zzamZ2 = zzamZ();
        return ((zzamZ2 & 255) << 8) | (zzamZ & 255) | ((zzamZ() & 255) << 16) | ((zzamZ() & 255) << 24) | ((zzamZ() & 255) << 32) | ((zzamZ() & 255) << 40) | ((zzamZ() & 255) << 48) | ((zzamZ() & 255) << 56);
    }

    public int zzamX() {
        int i = this.Gc;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.Ga;
    }

    public boolean zzamY() {
        return this.Ga == this.FY;
    }

    public byte zzamZ() throws IOException {
        int i = this.Ga;
        if (i != this.FY) {
            byte[] bArr = this.buffer;
            this.Ga = i + 1;
            return bArr[i];
        }
        throw zzcgf.zzang();
    }
}
