package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.IOUtils;
import java.io.DataInputStream;
import java.io.IOException;

@zzlz
/* loaded from: classes.dex */
public final class zzmq extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzmq> CREATOR = new zzmr();
    ParcelFileDescriptor zzSC;
    private Parcelable zzSD;
    private boolean zzSE;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzmq(ParcelFileDescriptor parcelFileDescriptor) {
        this.zzSC = parcelFileDescriptor;
        this.zzSD = null;
        this.zzSE = true;
    }

    public zzmq(SafeParcelable safeParcelable) {
        this.zzSC = null;
        this.zzSD = safeParcelable;
        this.zzSE = false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.zzSC == null) {
            Parcel obtain = Parcel.obtain();
            try {
                this.zzSD.writeToParcel(obtain, 0);
                byte[] marshall = obtain.marshall();
                obtain.recycle();
                this.zzSC = zzj(marshall);
            } catch (Throwable th) {
                obtain.recycle();
                throw th;
            }
        }
        zzmr.zza(this, parcel, i);
    }

    public <T extends SafeParcelable> T zza(Parcelable.Creator<T> creator) {
        if (this.zzSE) {
            if (this.zzSC == null) {
                zzpf.e("File descriptor is empty, returning null.");
                return null;
            }
            DataInputStream dataInputStream = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream(this.zzSC));
            try {
                try {
                    int readInt = dataInputStream.readInt();
                    byte[] bArr = new byte[readInt];
                    dataInputStream.readFully(bArr, 0, readInt);
                    IOUtils.closeQuietly(dataInputStream);
                    Parcel obtain = Parcel.obtain();
                    try {
                        obtain.unmarshall(bArr, 0, readInt);
                        obtain.setDataPosition(0);
                        this.zzSD = creator.createFromParcel(obtain);
                        obtain.recycle();
                        this.zzSE = false;
                    } catch (Throwable th) {
                        obtain.recycle();
                        throw th;
                    }
                } catch (IOException e) {
                    throw new IllegalStateException("Could not read from parcel file descriptor", e);
                }
            } catch (Throwable th2) {
                IOUtils.closeQuietly(dataInputStream);
                throw th2;
            }
        }
        return (T) this.zzSD;
    }

    protected <T> ParcelFileDescriptor zzj(final byte[] bArr) {
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        try {
            ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
            autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(createPipe[1]);
            try {
                if (false) { throw (IOException) null; }
                new Thread(new Runnable() { // from class: com.google.android.gms.internal.zzmq.1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
                    /* JADX WARN: Type inference failed for: r1v1 */
                    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.DataOutputStream] */
                    /* JADX WARN: Type inference failed for: r1v3 */
                    /* JADX WARN: Type inference failed for: r1v4 */
                    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
                    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.OutputStream] */
                    /* JADX WARN: Type inference failed for: r1v7 */
                    /* JADX WARN: Type inference failed for: r1v8 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void run() {
                        /*
                            r5 = this;
                            r0 = 0
                            java.io.DataOutputStream r1 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L1b
                            java.io.OutputStream r2 = r2     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L1b
                            r1.<init>(r2)     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L1b
                            byte[] r0 = r3     // Catch: java.io.IOException -> L14 java.lang.Throwable -> L39
                            int r0 = r0.length     // Catch: java.io.IOException -> L14 java.lang.Throwable -> L39
                            r1.writeInt(r0)     // Catch: java.io.IOException -> L14 java.lang.Throwable -> L39
                            byte[] r0 = r3     // Catch: java.io.IOException -> L14 java.lang.Throwable -> L39
                            r1.write(r0)     // Catch: java.io.IOException -> L14 java.lang.Throwable -> L39
                            goto L35
                        L14:
                            r0 = move-exception
                            goto L1f
                        L16:
                            r1 = move-exception
                            r4 = r1
                            r1 = r0
                            r0 = r4
                            goto L3a
                        L1b:
                            r1 = move-exception
                            r4 = r1
                            r1 = r0
                            r0 = r4
                        L1f:
                            java.lang.String r2 = "Error transporting the ad response"
                            com.google.android.gms.internal.zzpf.e(r2, r0)     // Catch: java.lang.Throwable -> L39
                            com.google.android.gms.internal.zzoz r2 = com.google.android.gms.ads.internal.zzw.zzdb()     // Catch: java.lang.Throwable -> L39
                            java.lang.String r3 = "LargeParcelTeleporter.pipeData.1"
                            r2.zza(r0, r3)     // Catch: java.lang.Throwable -> L39
                            if (r1 != 0) goto L35
                            java.io.OutputStream r0 = r2
                            com.google.android.gms.common.util.IOUtils.closeQuietly(r0)
                            goto L38
                        L35:
                            com.google.android.gms.common.util.IOUtils.closeQuietly(r1)
                        L38:
                            return
                        L39:
                            r0 = move-exception
                        L3a:
                            if (r1 != 0) goto L3e
                            java.io.OutputStream r1 = r2
                        L3e:
                            com.google.android.gms.common.util.IOUtils.closeQuietly(r1)
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzmq.AnonymousClass1.run():void");
                    }
                }).start();
                return createPipe[0];
            } catch (IOException e) {
                e = e;
                zzpf.e("Error transporting the ad response", e);
                com.google.android.gms.ads.internal.zzw.zzdb().zza(e, "LargeParcelTeleporter.pipeData.2");
                IOUtils.closeQuietly(autoCloseOutputStream);
                return null;
            }
        } catch (IOException e) {
            autoCloseOutputStream = null;
        }
        throw new AssertionError("Unreachable");
    }
}
