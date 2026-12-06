package com.google.android.gms.feedback;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class FileTeleporter extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<FileTeleporter> CREATOR = new zzc();
    final String mMimeType;
    ParcelFileDescriptor zzSC;
    private File zzaPD;
    final String zzbiS;
    byte[] zzbiT;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileTeleporter(ParcelFileDescriptor parcelFileDescriptor, String str, String str2) {
        this.zzSC = parcelFileDescriptor;
        this.mMimeType = str;
        this.zzbiS = str2;
    }

    public FileTeleporter(byte[] bArr, String str, String str2) {
        this((ParcelFileDescriptor) null, str, str2);
        this.zzbiT = bArr;
    }

    File createTempFile(String str, String str2, File file) throws IOException {
        return File.createTempFile(str, str2, file);
    }

    public void setTempDir(File file) {
        if (file == null) {
            throw new NullPointerException("Cannot set null temp directory");
        }
        this.zzaPD = file;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.zzSC == null) {
            DataOutputStream zza = zza(zzza());
            try {
                try {
                    zza(zza, this.zzbiT.length);
                    zza(zza, this.mMimeType);
                    zza(zza, this.zzbiS);
                    zza(zza, this.zzbiT);
                } catch (IOException e) {
                    throw new IllegalStateException("Could not write into unlinked file", e);
                }
            } finally {
                zza(zza);
            }
        }
        zzM(parcel, i);
    }

    void zzM(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }

    DataOutputStream zza(FileOutputStream fileOutputStream) {
        return new DataOutputStream(fileOutputStream);
    }

    void zza(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("FileTeleporter", "Could not close stream", e);
        }
    }

    void zza(DataOutputStream dataOutputStream, int i) throws IOException {
        dataOutputStream.writeInt(i);
    }

    void zza(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeUTF(str);
    }

    void zza(DataOutputStream dataOutputStream, byte[] bArr) throws IOException {
        dataOutputStream.write(bArr);
    }

    ParcelFileDescriptor zzf(File file) throws FileNotFoundException {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    FileOutputStream zzg(File file) throws FileNotFoundException {
        return new FileOutputStream(file);
    }

    FileOutputStream zzza() {
        File file = this.zzaPD;
        if (file != null) {
            try {
                File createTempFile = createTempFile("teleporter", ".tmp", file);
                try {
                    FileOutputStream zzg = zzg(createTempFile);
                    this.zzSC = zzf(createTempFile);
                    createTempFile.delete();
                    return zzg;
                } catch (FileNotFoundException e) {
                    throw new IllegalStateException("Temporary file is somehow already deleted.");
                }
            } catch (IOException e2) {
                throw new IllegalStateException("Could not create temporary file:", e2);
            }
        }
        throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel.");
    }
}
