package com.google.android.gms.analytics.internal;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* loaded from: classes.dex */
public class zza extends zzd {
    public static boolean zzadj;
    private AdvertisingIdClient.Info zzadk;
    private final zzal zzadl;
    private String zzadm;
    private boolean zzadn;
    private Object zzado;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zza(zzf zzfVar) {
        super(zzfVar);
        this.zzadn = false;
        this.zzado = new Object();
        this.zzadl = new zzal(zzfVar.zznq());
    }

    private boolean zza(AdvertisingIdClient.Info info, AdvertisingIdClient.Info info2) {
        String str = null;
        String id = info2 == null ? null : info2.getId();
        if (TextUtils.isEmpty(id)) {
            return true;
        }
        String zzop = zznw().zzop();
        synchronized (this.zzado) {
            if (!this.zzadn) {
                this.zzadm = zzni();
                this.zzadn = true;
            } else if (TextUtils.isEmpty(this.zzadm)) {
                if (info != null) {
                    str = info.getId();
                }
                if (str == null) {
                    String valueOf = String.valueOf(id);
                    String valueOf2 = String.valueOf(zzop);
                    return zzbq(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
                }
                String valueOf3 = String.valueOf(str);
                String valueOf4 = String.valueOf(zzop);
                this.zzadm = zzbp(valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3));
            }
            String valueOf5 = String.valueOf(id);
            String valueOf6 = String.valueOf(zzop);
            String zzbp = zzbp(valueOf6.length() != 0 ? valueOf5.concat(valueOf6) : new String(valueOf5));
            if (TextUtils.isEmpty(zzbp)) {
                return false;
            }
            if (zzbp.equals(this.zzadm)) {
                return true;
            }
            if (!TextUtils.isEmpty(this.zzadm)) {
                zzbr("Resetting the client id because Advertising Id changed.");
                zzop = zznw().zzoq();
                zza("New client Id", zzop);
            }
            String valueOf7 = String.valueOf(id);
            String valueOf8 = String.valueOf(zzop);
            return zzbq(valueOf8.length() != 0 ? valueOf7.concat(valueOf8) : new String(valueOf7));
        }
    }

    private static String zzbp(String str) {
        MessageDigest zzbJ = zzao.zzbJ("MD5");
        if (zzbJ == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, zzbJ.digest(str.getBytes())));
    }

    private boolean zzbq(String str) {
        try {
            String zzbp = zzbp(str);
            zzbr("Storing hashed adid.");
            FileOutputStream openFileOutput = getContext().openFileOutput("gaClientIdData", 0);
            openFileOutput.write(zzbp.getBytes());
            openFileOutput.close();
            this.zzadm = zzbp;
            return true;
        } catch (IOException e) {
            zze("Error creating hash file", e);
            return false;
        }
    }

    private synchronized AdvertisingIdClient.Info zzng() {
        if (this.zzadl.zzE(1000L)) {
            this.zzadl.start();
            AdvertisingIdClient.Info zznh = zznh();
            if (!zza(this.zzadk, zznh)) {
                zzbv("Failed to reset client id on adid change. Not using adid");
                zznh = new AdvertisingIdClient.Info("", false);
            }
            this.zzadk = zznh;
        }
        return this.zzadk;
    }

    public boolean isAdTargetingEnabled() {
        zznA();
        AdvertisingIdClient.Info zzng = zzng();
        if (zzng != null) {
            return !zzng.isLimitAdTrackingEnabled();
        }
        return false;
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
    }

    public String zznf() {
        zznA();
        AdvertisingIdClient.Info zzng = zzng();
        String id = zzng != null ? zzng.getId() : null;
        if (TextUtils.isEmpty(id)) {
            return null;
        }
        return id;
    }

    protected AdvertisingIdClient.Info zznh() {
        try {
            return AdvertisingIdClient.getAdvertisingIdInfo(getContext());
        } catch (IllegalStateException e) {
            zzbu("IllegalStateException getting Ad Id Info. If you would like to see Audience reports, please ensure that you have added '<meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />' to your application manifest file. See http://goo.gl/naFqQk for details.");
            return null;
        } catch (Throwable th) {
            if (!zzadj) {
                zzadj = true;
                zzd("Error getting advertiser id", th);
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.FileNotFoundException] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    protected String zzni() {
        String e = "gaClientIdData";
        String str = null;
        try {
            FileInputStream openFileInput = getContext().openFileInput("gaClientIdData");
            byte[] bArr = new byte[128];
            int read = openFileInput.read(bArr, 0, 128);
            if (openFileInput.available() > 0) {
                zzbu("Hash file seems corrupted, deleting it.");
                openFileInput.close();
                getContext().deleteFile("gaClientIdData");
                e = e;
            } else if (read <= 0) {
                zzbr("Hash file is empty.");
                openFileInput.close();
                e = e;
            } else {
                String str2 = new String(bArr, 0, read);
                try {
                    openFileInput.close();
                } catch (FileNotFoundException e_c3) {
                } catch (IOException e_c2) {
                    str = str2;
                    zzd("Error reading Hash file, deleting it", e_c2);
                    getContext().deleteFile(e_c2);
                    return str;
                }
                str = str2;
                e = e;
            }
        } catch (FileNotFoundException e4) {
        } catch (IOException e_c) {
        }
        return str;
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzc extends ExtendableMessageNano<zzc> {
        public zzc clear() {
            return this;
        }

        @Override
        public zzc mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class C0019zza extends ExtendableMessageNano<C0019zza> {
        public C0019zza clear() {
            return this;
        }

        @Override
        public C0019zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
