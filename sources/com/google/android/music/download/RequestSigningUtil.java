package com.google.android.music.download;

import android.util.Base64;
import android.util.Log;
import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.http.util.EncodingUtils;

/* loaded from: classes.dex */
public class RequestSigningUtil {
    private static final byte[] s1 = Base64.decode("VzeC4H4h+T2f0VI180nVX8x+Mb5HiTtGnKgH52Otj8ZCGDz9jRWyHb6QXK0JskSiOgzQfwTY5xgLLSdUSreaLVMsVVWfxfa8Rw==", 0);
    private static final byte[] s2 = Base64.decode("ZAPnhUkYwQ6y5DdQxWThbvhJHN8msQ1rqJw0ggKdufQjelrKuiGGJI30aswkgCWTDyHkTGK9ynlqTkJ5L4CiGGUabGeo8M6JTQ==", 0);

    public static void appendMplayUrlSignatureParams(String songId, StringBuilder url) {
        try {
            byte[] bArr = new byte[s1.length];
            for (int i = 0; i < s1.length; i++) {
                bArr[i] = (byte) (s1[i] ^ s2[i]);
            }
            String valueOf = String.valueOf(System.currentTimeMillis());
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(bArr, mac.getAlgorithm()));
            mac.update(EncodingUtils.getAsciiBytes(songId));
            String encodeToString = Base64.encodeToString(mac.doFinal(EncodingUtils.getAsciiBytes(valueOf)), 11);
            url.append("&slt=");
            url.append(valueOf);
            url.append("&sig=");
            url.append(encodeToString);
        } catch (GeneralSecurityException e) {
            Log.e("RequestSigningUtil", "Url signing failed", e);
            throw new RuntimeException("Url signing failed", e);
        }
    }
}
