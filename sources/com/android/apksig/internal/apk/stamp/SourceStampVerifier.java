package com.android.apksig.internal.apk.stamp;

import com.android.apksig.apk.ApkFormatException;
import com.android.apksig.internal.apk.ApkSignerInfo;
import com.android.apksig.internal.apk.ApkSigningBlockUtilsLite;
import com.android.apksig.internal.apk.ApkSupportedSignature;
import com.android.apksig.internal.apk.NoApkSupportedSignaturesException;
import com.android.apksig.internal.apk.SignatureAlgorithm;
import com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage;
import com.android.apksig.internal.util.ByteBufferUtils;
import com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate;
import java.io.ByteArrayInputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
class SourceStampVerifier {
    private static void parseStampAttributes(ByteBuffer byteBuffer, X509Certificate x509Certificate, ApkSignerInfo apkSignerInfo) {
        ByteBuffer lengthPrefixedSlice = ApkSigningBlockUtilsLite.getLengthPrefixedSlice(byteBuffer);
        int i = 0;
        while (lengthPrefixedSlice.hasRemaining()) {
            i++;
            try {
                ByteBuffer lengthPrefixedSlice2 = ApkSigningBlockUtilsLite.getLengthPrefixedSlice(lengthPrefixedSlice);
                int i2 = lengthPrefixedSlice2.getInt();
                byte[] byteArray = ByteBufferUtils.toByteArray(lengthPrefixedSlice2);
                if (i2 == -1654455305) {
                    readStampCertificateLineage(byteArray, x509Certificate, apkSignerInfo);
                } else {
                    apkSignerInfo.addWarning(32, Integer.valueOf(i2));
                }
            } catch (ApkFormatException | BufferUnderflowException e) {
                apkSignerInfo.addWarning(31, Integer.valueOf(i));
                return;
            }
        }
    }

    private static void readStampCertificateLineage(byte[] bArr, X509Certificate x509Certificate, ApkSignerInfo apkSignerInfo) {
        try {
            List<SourceStampCertificateLineage.SigningCertificateNode> readSigningCertificateLineage = SourceStampCertificateLineage.readSigningCertificateLineage(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN));
            for (int i = 0; i < readSigningCertificateLineage.size(); i++) {
                apkSignerInfo.certificateLineage.add(readSigningCertificateLineage.get(i).signingCert);
            }
            if (x509Certificate.equals(apkSignerInfo.certificateLineage.get(apkSignerInfo.certificateLineage.size() - 1))) {
                return;
            }
            apkSignerInfo.addWarning(34, new Object[0]);
        } catch (IllegalArgumentException e) {
            apkSignerInfo.addWarning(34, new Object[0]);
        } catch (SecurityException e2) {
            apkSignerInfo.addWarning(35, new Object[0]);
        } catch (Exception e3) {
            apkSignerInfo.addWarning(33, new Object[0]);
        }
    }

    private static X509Certificate verifySourceStampCertificate(ByteBuffer byteBuffer, CertificateFactory certificateFactory, byte[] bArr, ApkSignerInfo apkSignerInfo) {
        byte[] readLengthPrefixedByteArray = ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(byteBuffer);
        try {
            GuaranteedEncodedFormX509Certificate guaranteedEncodedFormX509Certificate = new GuaranteedEncodedFormX509Certificate((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(readLengthPrefixedByteArray)), readLengthPrefixedByteArray);
            apkSignerInfo.certs.add(guaranteedEncodedFormX509Certificate);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(readLengthPrefixedByteArray);
            byte[] digest = messageDigest.digest();
            if (Arrays.equals(bArr, digest)) {
                return guaranteedEncodedFormX509Certificate;
            }
            apkSignerInfo.addWarning(27, ApkSigningBlockUtilsLite.toHex(digest), ApkSigningBlockUtilsLite.toHex(bArr));
            return null;
        } catch (CertificateException e) {
            apkSignerInfo.addWarning(18, e);
            return null;
        }
    }

    private static void verifySourceStampSignature(byte[] bArr, int i, int i2, X509Certificate x509Certificate, ByteBuffer byteBuffer, ApkSignerInfo apkSignerInfo) {
        ArrayList arrayList = new ArrayList(1);
        int i3 = 0;
        while (byteBuffer.hasRemaining()) {
            i3++;
            try {
                ByteBuffer lengthPrefixedSlice = ApkSigningBlockUtilsLite.getLengthPrefixedSlice(byteBuffer);
                int i4 = lengthPrefixedSlice.getInt();
                byte[] readLengthPrefixedByteArray = ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(lengthPrefixedSlice);
                SignatureAlgorithm findById = SignatureAlgorithm.findById(i4);
                if (findById == null) {
                    apkSignerInfo.addWarning(19, Integer.valueOf(i4));
                } else {
                    arrayList.add(new ApkSupportedSignature(findById, readLengthPrefixedByteArray));
                }
            } catch (ApkFormatException | BufferUnderflowException e) {
                apkSignerInfo.addWarning(20, Integer.valueOf(i3));
                return;
            }
        }
        if (arrayList.isEmpty()) {
            apkSignerInfo.addWarning(17, new Object[0]);
            return;
        }
        try {
            for (ApkSupportedSignature apkSupportedSignature : ApkSigningBlockUtilsLite.getSignaturesToVerify(arrayList, i, i2, true)) {
                SignatureAlgorithm signatureAlgorithm = apkSupportedSignature.algorithm;
                String first = signatureAlgorithm.getJcaSignatureAlgorithmAndParams().getFirst();
                AlgorithmParameterSpec second = signatureAlgorithm.getJcaSignatureAlgorithmAndParams().getSecond();
                PublicKey publicKey = x509Certificate.getPublicKey();
                try {
                    Signature signature = Signature.getInstance(first);
                    signature.initVerify(publicKey);
                    if (second != null) {
                        signature.setParameter(second);
                    }
                    signature.update(bArr);
                    if (!signature.verify(apkSupportedSignature.signature)) {
                        apkSignerInfo.addWarning(21, signatureAlgorithm);
                        return;
                    }
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e2) {
                    apkSignerInfo.addWarning(22, signatureAlgorithm, e2);
                    return;
                }
            }
        } catch (NoApkSupportedSignaturesException e3) {
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ApkSupportedSignature apkSupportedSignature2 = (ApkSupportedSignature) arrayList.get(i5);
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(apkSupportedSignature2.algorithm);
            }
            apkSignerInfo.addWarning(26, sb.toString(), e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void verifyV2SourceStamp(java.nio.ByteBuffer r7, java.security.cert.CertificateFactory r8, com.android.apksig.internal.apk.ApkSignerInfo r9, java.util.Map<java.lang.Integer, byte[]> r10, byte[] r11, int r12, int r13) {
        /*
            java.security.cert.X509Certificate r8 = verifySourceStampCertificate(r7, r8, r11, r9)
            boolean r11 = r9.containsWarnings()
            if (r11 != 0) goto Lb2
            boolean r11 = r9.containsErrors()
            if (r11 == 0) goto L12
            goto Lb2
        L12:
            java.nio.ByteBuffer r11 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r7)
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
        L1b:
            boolean r0 = r11.hasRemaining()
            if (r0 == 0) goto L35
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r11)
            int r1 = r0.getInt()
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.put(r1, r0)
            goto L1b
        L35:
            java.util.Set r10 = r10.entrySet()
            java.util.Iterator r10 = r10.iterator()
        L3d:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L81
            java.lang.Object r11 = r10.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r0 = r11.getKey()
            boolean r0 = r6.containsKey(r0)
            if (r0 != 0) goto L5c
            r7 = 17
            r8 = 0
            java.lang.Object[] r8 = new java.lang.Object[r8]
            r9.addWarning(r7, r8)
            return
        L5c:
            java.lang.Object r0 = r11.getValue()
            byte[] r0 = (byte[]) r0
            java.lang.Object r11 = r11.getKey()
            java.lang.Object r11 = r6.get(r11)
            r4 = r11
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            r1 = r12
            r2 = r13
            r3 = r8
            r5 = r9
            verifySourceStampSignature(r0, r1, r2, r3, r4, r5)
            boolean r11 = r9.containsWarnings()
            if (r11 != 0) goto L80
            boolean r11 = r9.containsErrors()
            if (r11 == 0) goto L3d
        L80:
            return
        L81:
            boolean r10 = r7.hasRemaining()
            if (r10 == 0) goto Lb2
            java.nio.ByteBuffer r10 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r7)
            java.nio.ByteBuffer r4 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r7)
            int r7 = r10.remaining()
            byte[] r0 = new byte[r7]
            r10.get(r0)
            r10.flip()
            r1 = r12
            r2 = r13
            r3 = r8
            r5 = r9
            verifySourceStampSignature(r0, r1, r2, r3, r4, r5)
            boolean r7 = r9.containsErrors()
            if (r7 != 0) goto Lb2
            boolean r7 = r9.containsWarnings()
            if (r7 == 0) goto Laf
            goto Lb2
        Laf:
            parseStampAttributes(r10, r8, r9)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.apksig.internal.apk.stamp.SourceStampVerifier.verifyV2SourceStamp(java.nio.ByteBuffer, java.security.cert.CertificateFactory, com.android.apksig.internal.apk.ApkSignerInfo, java.util.Map, byte[], int, int):void");
    }
}
