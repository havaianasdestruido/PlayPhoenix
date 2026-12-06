package com.google.android.libraries.performance.primes.persistent;

import android.content.SharedPreferences;
import android.util.Base64;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class PersistentStorage {
    private final SharedPreferences sharedPreferences;

    public PersistentStorage(SharedPreferences sharedPreferences) {
        this.sharedPreferences = sharedPreferences;
    }

    private byte[] read(String key) {
        return Base64.decode(this.sharedPreferences.getString(key, ""), 0);
    }

    private boolean write(String key, byte header, byte[] data) {
        byte[] bArr = new byte[data.length + 1];
        bArr[0] = header;
        System.arraycopy(data, 0, bArr, 1, data.length);
        return this.sharedPreferences.edit().putString(key, Base64.encodeToString(bArr, 0)).commit();
    }

    public <T extends MessageLite> T readProto(String key, Parser<T> parser) {
        byte[] read = read(key);
        if (read == null || read.length == 0) {
            PrimesLog.w("PersistStorage", "unknown key", new Object[0]);
            return null;
        }
        if (read[0] == 1) {
            try {
                return parser.parseFrom(read, 1, read.length - 1);
            } catch (InvalidProtocolBufferException e) {
                PrimesLog.w("PersistStorage", "failure reading proto", e, new Object[0]);
            }
        } else {
            PrimesLog.w("PersistStorage", "wrong header", new Object[0]);
        }
        return null;
    }

    public <T extends MessageLite> boolean writeProto(String key, T val) {
        return write(key, (byte) 1, ((MessageLite) Preconditions.checkNotNull(val)).toByteArray());
    }

    public boolean remove(String key) {
        return this.sharedPreferences.edit().remove(key).commit();
    }
}
