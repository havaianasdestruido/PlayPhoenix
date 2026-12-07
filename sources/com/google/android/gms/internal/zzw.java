package com.google.android.gms.internal;

import android.os.SystemClock;
import com.google.android.gms.internal.zzb;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class zzw implements com.google.android.gms.internal.zzb {
    private final Map<String, zza> zzav;
    private long zzaw;
    private final File zzax;
    private final int zzay;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class zza {
        public String zza;
        public String zzaA;
        public long zzaz;
        public long zzb;
        public long zzc;
        public long zzd;
        public long zze;
        public Map<String, String> zzf;

        private zza() {
        }

        public zza(String str, com.google.android.gms.common.internal.safeparcel.zzb.zza zzaVar) {
            this.zzaA = str;
            this.zzaz = zzaVar.data.length;
            this.zza = zzaVar.zza;
            this.zzb = zzaVar.zzb;
            this.zzc = zzaVar.zzc;
            this.zzd = zzaVar.zzd;
            this.zze = zzaVar.zze;
            this.zzf = zzaVar.zzf;
        }

        public static zza zzf(InputStream inputStream) throws IOException {
            zza zzaVar = new zza();
            if (zzw.zzb(inputStream) == 538247942) {
                zzaVar.zzaA = zzw.zzd(inputStream);
                String zzd = zzw.zzd(inputStream);
                zzaVar.zza = zzd;
                if (zzd.equals("")) {
                    zzaVar.zza = null;
                }
                zzaVar.zzb = zzw.zzc(inputStream);
                zzaVar.zzc = zzw.zzc(inputStream);
                zzaVar.zzd = zzw.zzc(inputStream);
                zzaVar.zze = zzw.zzc(inputStream);
                zzaVar.zzf = zzw.zze(inputStream);
                return zzaVar;
            }
            throw new IOException();
        }

        public boolean zza(OutputStream outputStream) {
            try {
                zzw.zza(outputStream, 538247942);
                zzw.zza(outputStream, this.zzaA);
                zzw.zza(outputStream, this.zza == null ? "" : this.zza);
                zzw.zza(outputStream, this.zzb);
                zzw.zza(outputStream, this.zzc);
                zzw.zza(outputStream, this.zzd);
                zzw.zza(outputStream, this.zze);
                zzw.zza(this.zzf, outputStream);
                outputStream.flush();
                return true;
            } catch (IOException e) {
                zzt.zzb("%s", e.toString());
                return false;
            }
        }

        public com.google.android.gms.common.internal.safeparcel.zzb.zza zzb(byte[] bArr) {
            com.google.android.gms.common.internal.safeparcel.zzb.zza zzaVar = new com.google.android.gms.common.internal.safeparcel.zzb.zza();
            zzaVar.data = bArr;
            zzaVar.zza = this.zza;
            zzaVar.zzb = this.zzb;
            zzaVar.zzc = this.zzc;
            zzaVar.zzd = this.zzd;
            zzaVar.zze = this.zze;
            zzaVar.zzf = this.zzf;
            return zzaVar;
        }
    }

    /* loaded from: classes.dex */
    private static class zzb extends FilterInputStream {
        private int zzaB;

        private zzb(InputStream inputStream) {
            super(inputStream);
            this.zzaB = 0;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int read = super.read();
            if (read != -1) {
                this.zzaB++;
            }
            return read;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int read = super.read(bArr, i, i2);
            if (read != -1) {
                this.zzaB += read;
            }
            return read;
        }
    }

    public zzw(File file) {
        this(file, 5242880);
    }

    public zzw(File file, int i) {
        this.zzav = new LinkedHashMap(16, 0.75f, true);
        this.zzaw = 0L;
        this.zzax = file;
        this.zzay = i;
    }

    private void removeEntry(String str) {
        zza zzaVar = this.zzav.get(str);
        if (zzaVar != null) {
            this.zzaw -= zzaVar.zzaz;
            this.zzav.remove(str);
        }
    }

    private static int zza(InputStream inputStream) throws IOException {
        int read = inputStream.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    static void zza(OutputStream outputStream, int i) throws IOException {
        outputStream.write((i >> 0) & 255);
        outputStream.write((i >> 8) & 255);
        outputStream.write((i >> 16) & 255);
        outputStream.write((i >> 24) & 255);
    }

    static void zza(OutputStream outputStream, long j) throws IOException {
        outputStream.write((byte) (j >>> 0));
        outputStream.write((byte) (j >>> 8));
        outputStream.write((byte) (j >>> 16));
        outputStream.write((byte) (j >>> 24));
        outputStream.write((byte) (j >>> 32));
        outputStream.write((byte) (j >>> 40));
        outputStream.write((byte) (j >>> 48));
        outputStream.write((byte) (j >>> 56));
    }

    static void zza(OutputStream outputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        zza(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    private void zza(String str, zza zzaVar) {
        if (this.zzav.containsKey(str)) {
            this.zzaw += zzaVar.zzaz - this.zzav.get(str).zzaz;
        } else {
            this.zzaw += zzaVar.zzaz;
        }
        this.zzav.put(str, zzaVar);
    }

    static void zza(Map<String, String> map, OutputStream outputStream) throws IOException {
        if (map == null) {
            zza(outputStream, 0);
            return;
        }
        zza(outputStream, map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            zza(outputStream, entry.getKey());
            zza(outputStream, entry.getValue());
        }
    }

    private static byte[] zza(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read == -1) {
                break;
            }
            i2 += read;
        }
        if (i2 == i) {
            return bArr;
        }
        throw new IOException("Expected " + i + " bytes, read " + i2 + " bytes");
    }

    static int zzb(InputStream inputStream) throws IOException {
        return (zza(inputStream) << 24) | (zza(inputStream) << 0) | 0 | (zza(inputStream) << 8) | (zza(inputStream) << 16);
    }

    static long zzc(InputStream inputStream) throws IOException {
        return ((zza(inputStream) & 255) << 0) | 0 | ((zza(inputStream) & 255) << 8) | ((zza(inputStream) & 255) << 16) | ((zza(inputStream) & 255) << 24) | ((zza(inputStream) & 255) << 32) | ((zza(inputStream) & 255) << 40) | ((zza(inputStream) & 255) << 48) | ((255 & zza(inputStream)) << 56);
    }

    private void zzc(int i) {
        long j;
        long j2 = i;
        if (this.zzaw + j2 < this.zzay) {
            return;
        }
        if (zzt.DEBUG) {
            zzt.zza("Pruning old cache entries.", new Object[0]);
        }
        long j3 = this.zzaw;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Iterator<Map.Entry<String, zza>> it = this.zzav.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            zza value = it.next().getValue();
            if (zzf(value.zzaA).delete()) {
                j = j2;
                this.zzaw -= value.zzaz;
            } else {
                j = j2;
                zzt.zzb("Could not delete cache entry for key=%s, filename=%s", value.zzaA, zze(value.zzaA));
            }
            it.remove();
            i2++;
            if (((float) (this.zzaw + j)) < this.zzay * 0.9f) {
                break;
            }
            j2 = j;
        }
        if (zzt.DEBUG) {
            zzt.zza("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.zzaw - j3), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        }
    }

    static String zzd(InputStream inputStream) throws IOException {
        return new String(zza(inputStream, (int) zzc(inputStream)), "UTF-8");
    }

    private String zze(String str) {
        int length = str.length() / 2;
        String valueOf = String.valueOf(str.substring(0, length).hashCode());
        return valueOf + String.valueOf(str.substring(length).hashCode());
    }

    static Map<String, String> zze(InputStream inputStream) throws IOException {
        int zzb2 = zzb(inputStream);
        Map<String, String> emptyMap = zzb2 == 0 ? Collections.emptyMap() : new HashMap<>(zzb2);
        for (int i = 0; i < zzb2; i++) {
            emptyMap.put(zzd(inputStream).intern(), zzd(inputStream).intern());
        }
        return emptyMap;
    }

    @Override // com.google.android.gms.internal.zzb
    public synchronized void initialize() {
        if (!this.zzax.exists()) {
            if (!this.zzax.mkdirs()) {
                zzt.zzc("Unable to create cache dir %s", this.zzax.getAbsolutePath());
            }
            return;
        }
        File[] listFiles = this.zzax.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file : listFiles) {
            BufferedInputStream bufferedInputStream = null;
            try {
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                    try {
                        zza zzf = zza.zzf(bufferedInputStream2);
                        zzf.zzaz = file.length();
                        zza(zzf.zzaA, zzf);
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e) {
                        }
                    } catch (IOException e2) {
                        bufferedInputStream = bufferedInputStream2;
                        if (file != null) {
                            file.delete();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e3) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException e4) {
                }
            } catch (Throwable th2) {
            }
        }
    }

    public synchronized void remove(String str) {
        boolean delete = zzf(str).delete();
        removeEntry(str);
        if (!delete) {
            zzt.zzb("Could not delete cache entry for key=%s, filename=%s", str, zze(str));
        }
    }

    @Override // com.google.android.gms.internal.zzb
    public synchronized com.google.android.gms.common.internal.safeparcel.zzb.zza zza(String str) {
        zzb zzbVar;
        zza zzaVar = this.zzav.get(str);
        zzb zzbVar2 = null;
        if (zzaVar == null) {
            return null;
        }
        try {
            File zzf = zzf(str);
            try {
                zzbVar = new zzb(new BufferedInputStream(new FileInputStream(zzf)));
            } catch (IOException e) {
                e = e;
                zzbVar = null;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        zzbVar2.close();
                    } catch (IOException e2) {
                        return null;
                    }
                }
                throw th;
            }
            try {
                zza.zzf(zzbVar);
                com.google.android.gms.common.internal.safeparcel.zzb.zza zzb2 = zzaVar.zzb(zza(zzbVar, (int) (zzf.length() - zzbVar.zzaB)));
                try {
                    zzbVar.close();
                    return zzb2;
                } catch (IOException e3) {
                    return null;
                }
            } catch (IOException e4) {
                zzt.zzb("%s: %s", zzf.getAbsolutePath(), e.toString());
                remove(str);
                if (zzbVar != null) {
                    try {
                        zzbVar.close();
                    } catch (IOException e5) {
                        return null;
                    }
                }
                return null;
            }
        } catch (Throwable th2) {
        }
    }

    @Override // com.google.android.gms.internal.zzb
    public synchronized void zza(String str, com.google.android.gms.common.internal.safeparcel.zzb.zza zzaVar) {
        zzc(zzaVar.data.length);
        File zzf = zzf(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(zzf));
            zza zzaVar2 = new zza(str, zzaVar);
            if (!zzaVar2.zza(bufferedOutputStream)) {
                bufferedOutputStream.close();
                zzt.zzb("Failed to write header for %s", zzf.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(zzaVar.data);
            bufferedOutputStream.close();
            zza(str, zzaVar2);
        } catch (IOException e) {
            if (zzf.delete()) {
                return;
            }
            zzt.zzb("Could not clean up file %s", zzf.getAbsolutePath());
        }
    }

    public File zzf(String str) {
        return new File(this.zzax, zze(str));
    }
}
