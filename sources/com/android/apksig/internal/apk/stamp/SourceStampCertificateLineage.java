package com.android.apksig.internal.apk.stamp;

import com.android.apksig.apk.ApkFormatException;
import com.android.apksig.internal.apk.ApkSigningBlockUtilsLite;
import com.android.apksig.internal.apk.SignatureAlgorithm;
import com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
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
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public class SourceStampCertificateLineage {

    /* loaded from: classes.dex */
    public class SigningCertificateNode {
        public int flags;
        public final SignatureAlgorithm parentSigAlgorithm;
        public SignatureAlgorithm sigAlgorithm;
        public final byte[] signature;
        public final X509Certificate signingCert;

        public SigningCertificateNode(X509Certificate x509Certificate, SignatureAlgorithm signatureAlgorithm, SignatureAlgorithm signatureAlgorithm2, byte[] bArr, int i) {
            this.signingCert = x509Certificate;
            this.parentSigAlgorithm = signatureAlgorithm;
            this.sigAlgorithm = signatureAlgorithm2;
            this.signature = bArr;
            this.flags = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SigningCertificateNode) {
                SigningCertificateNode signingCertificateNode = (SigningCertificateNode) obj;
                return this.signingCert.equals(signingCertificateNode.signingCert) && this.parentSigAlgorithm == signingCertificateNode.parentSigAlgorithm && this.sigAlgorithm == signingCertificateNode.sigAlgorithm && Arrays.equals(this.signature, signingCertificateNode.signature) && this.flags == signingCertificateNode.flags;
            }
            return false;
        }

        public int hashCode() {
            X509Certificate x509Certificate = this.signingCert;
            int hashCode = ((x509Certificate == null ? 0 : x509Certificate.hashCode()) + 31) * 31;
            SignatureAlgorithm signatureAlgorithm = this.parentSigAlgorithm;
            int hashCode2 = (hashCode + (signatureAlgorithm == null ? 0 : signatureAlgorithm.hashCode())) * 31;
            SignatureAlgorithm signatureAlgorithm2 = this.sigAlgorithm;
            return ((((hashCode2 + (signatureAlgorithm2 != null ? signatureAlgorithm2.hashCode() : 0)) * 31) + Arrays.hashCode(this.signature)) * 31) + this.flags;
        }
    }

    public static List<SigningCertificateNode> readSigningCertificateLineage(ByteBuffer byteBuffer) {
        String str;
        Throwable th;
        String str2;
        String str3;
        String str4 = " when parsing SourceStampCertificateLineage object";
        ArrayList arrayList = new ArrayList();
        GuaranteedEncodedFormX509Certificate guaranteedEncodedFormX509Certificate = null;
        if (byteBuffer == null || !byteBuffer.hasRemaining()) {
            return null;
        }
        ApkSigningBlockUtilsLite.checkByteOrderLittleEndian(byteBuffer);
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            int i = 0;
            try {
                try {
                    try {
                        try {
                            if (byteBuffer.getInt() == 1) {
                                HashSet hashSet = new HashSet();
                                int i2 = 0;
                                while (byteBuffer.hasRemaining()) {
                                    try {
                                        i++;
                                        try {
                                            ByteBuffer lengthPrefixedSlice = ApkSigningBlockUtilsLite.getLengthPrefixedSlice(byteBuffer);
                                            ByteBuffer lengthPrefixedSlice2 = ApkSigningBlockUtilsLite.getLengthPrefixedSlice(lengthPrefixedSlice);
                                            int i3 = lengthPrefixedSlice.getInt();
                                            int i4 = lengthPrefixedSlice.getInt();
                                            SignatureAlgorithm findById = SignatureAlgorithm.findById(i2);
                                            byte[] readLengthPrefixedByteArray = ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(lengthPrefixedSlice);
                                            if (guaranteedEncodedFormX509Certificate != null) {
                                                String first = findById.getJcaSignatureAlgorithmAndParams().getFirst();
                                                AlgorithmParameterSpec second = findById.getJcaSignatureAlgorithmAndParams().getSecond();
                                                PublicKey publicKey = guaranteedEncodedFormX509Certificate.getPublicKey();
                                                str3 = str4;
                                                try {
                                                    Signature signature = Signature.getInstance(first);
                                                    signature.initVerify(publicKey);
                                                    if (second != null) {
                                                        signature.setParameter(second);
                                                    }
                                                    signature.update(lengthPrefixedSlice2);
                                                    if (!signature.verify(readLengthPrefixedByteArray)) {
                                                        throw new SecurityException(new StringBuilder(String.valueOf(first).length() + 113).append("Unable to verify signature of certificate #").append(i).append(" using ").append(first).append(" when verifying SourceStampCertificateLineage object").toString());
                                                    }
                                                } catch (InvalidAlgorithmParameterException e) {
                                                    e = e;
                                                } catch (InvalidKeyException e2) {
                                                    e = e2;
                                                } catch (NoSuchAlgorithmException e3) {
                                                    e = e3;
                                                } catch (SignatureException e4) {
                                                    e = e4;
                                                }
                                            } else {
                                                str3 = str4;
                                            }
                                            lengthPrefixedSlice2.rewind();
                                            byte[] readLengthPrefixedByteArray2 = ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(lengthPrefixedSlice2);
                                            int i5 = lengthPrefixedSlice2.getInt();
                                            if (guaranteedEncodedFormX509Certificate != null && i2 != i5) {
                                                String valueOf = String.valueOf(lengthPrefixedSlice);
                                                throw new SecurityException(new StringBuilder(String.valueOf(valueOf).length() + 99).append("Signing algorithm ID mismatch for certificate #").append(valueOf).append(" when verifying SourceStampCertificateLineage object").toString());
                                            }
                                            GuaranteedEncodedFormX509Certificate guaranteedEncodedFormX509Certificate2 = new GuaranteedEncodedFormX509Certificate((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(readLengthPrefixedByteArray2)), readLengthPrefixedByteArray2);
                                            if (hashSet.contains(guaranteedEncodedFormX509Certificate2)) {
                                                throw new SecurityException(new StringBuilder(130).append("Encountered duplicate entries in SigningCertificateLineage at certificate #").append(i).append(".  All signing certificates should be unique").toString());
                                            }
                                            hashSet.add(guaranteedEncodedFormX509Certificate2);
                                            arrayList.add(new SigningCertificateNode(guaranteedEncodedFormX509Certificate2, SignatureAlgorithm.findById(i5), SignatureAlgorithm.findById(i4), readLengthPrefixedByteArray, i3));
                                            guaranteedEncodedFormX509Certificate = guaranteedEncodedFormX509Certificate2;
                                            i2 = i4;
                                            str4 = str3;
                                        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e5) {
                                            e = e5;
                                            str3 = str4;
                                        }
                                    } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e6) {
                                        e = e6;
                                        str3 = str4;
                                    }
                                }
                                return arrayList;
                            }
                            str3 = " when parsing SourceStampCertificateLineage object";
                            try {
                                throw new IllegalArgumentException("Encoded SigningCertificateLineage has a version different than any of which we are aware");
                            } catch (InvalidAlgorithmParameterException e7) {
                                e = e7;
                            } catch (InvalidKeyException e8) {
                                e = e8;
                            } catch (NoSuchAlgorithmException e9) {
                                e = e9;
                            } catch (SignatureException e10) {
                                e = e10;
                            }
                            th = e;
                            str = str3;
                        } catch (CertificateException e11) {
                            e = e11;
                            throw new SecurityException(new StringBuilder(91).append("Failed to decode certificate #").append(i).append(str2).toString(), e);
                        }
                    } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException e12) {
                        str = " when parsing SourceStampCertificateLineage object";
                        th = e12;
                    }
                    throw new SecurityException(new StringBuilder(122).append("Failed to verify signature over signed data for certificate #").append(i).append(str).toString(), th);
                } catch (ApkFormatException | BufferUnderflowException e13) {
                    throw new IOException("Failed to parse SourceStampCertificateLineage object", e13);
                }
            } catch (CertificateException e14) {
                e = e14;
                str2 = str4;
            }
        } catch (CertificateException e15) {
            throw new IllegalStateException("Failed to obtain X.509 CertificateFactory", e15);
        }
    }
}
