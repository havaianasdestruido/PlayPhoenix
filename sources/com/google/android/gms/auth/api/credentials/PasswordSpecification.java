package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class PasswordSpecification extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<PasswordSpecification> CREATOR = new zzf();
    public static final PasswordSpecification DEFAULT = new Builder().ofLength(12, 16).allow("abcdefghijkmnopqrstxyzABCDEFGHJKLMNPQRSTXY3456789").require("abcdefghijkmnopqrstxyz", 1).require("ABCDEFGHJKLMNPQRSTXY", 1).require("3456789", 1).build();
    public static final PasswordSpecification DEFAULT_FOR_VALIDATION = new Builder().ofLength(12, 16).allow("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890").require("abcdefghijklmnopqrstuvwxyz", 1).require("ABCDEFGHIJKLMNOPQRSTUVWXYZ", 1).require("1234567890", 1).build();
    final int mVersionCode;
    final String zzalR;
    final List<String> zzalS;
    final List<Integer> zzalT;
    final int zzalU;
    final int zzalV;
    private final int[] zzalW = zzqx();
    private final Random zzAp = new SecureRandom();

    /* loaded from: classes.dex */
    public static class Builder {
        private final TreeSet<Character> zzalX = new TreeSet<>();
        private final List<String> zzalS = new ArrayList();
        private final List<Integer> zzalT = new ArrayList();
        private int zzalU = 12;
        private int zzalV = 16;

        private TreeSet<Character> zzD(String str, String str2) {
            char[] charArray;
            if (TextUtils.isEmpty(str)) {
                throw new InvalidSpecificationError(String.valueOf(str2).concat(" cannot be null or empty"));
            }
            TreeSet<Character> treeSet = new TreeSet<>();
            for (char c : str.toCharArray()) {
                if (PasswordSpecification.zzc(c, 32, 126)) {
                    throw new InvalidSpecificationError(String.valueOf(str2).concat(" must only contain ASCII printable characters"));
                }
                treeSet.add(Character.valueOf(c));
            }
            return treeSet;
        }

        private void zzqy() {
            int i = 0;
            for (Integer num : this.zzalT) {
                i += num.intValue();
            }
            if (i > this.zzalV) {
                throw new InvalidSpecificationError("required character count cannot be greater than the max password size");
            }
        }

        private void zzqz() {
            char[] charArray;
            boolean[] zArr = new boolean[95];
            for (String str : this.zzalS) {
                for (char c : str.toCharArray()) {
                    int i = c - ' ';
                    if (zArr[i]) {
                        StringBuilder sb = new StringBuilder(58);
                        sb.append("character ");
                        sb.append(c);
                        sb.append(" occurs in more than one required character set");
                        throw new InvalidSpecificationError(sb.toString());
                    }
                    zArr[i] = true;
                }
            }
        }

        public Builder allow(String str) {
            this.zzalX.addAll(zzD(str, "allowedChars"));
            return this;
        }

        public PasswordSpecification build() {
            if (this.zzalX.isEmpty()) {
                throw new InvalidSpecificationError("no allowed characters specified");
            }
            zzqy();
            zzqz();
            return new PasswordSpecification(1, PasswordSpecification.zzb(this.zzalX), this.zzalS, this.zzalT, this.zzalU, this.zzalV);
        }

        public Builder ofLength(int i, int i2) {
            if (i >= 1) {
                if (i <= i2) {
                    this.zzalU = i;
                    this.zzalV = i2;
                    return this;
                }
                throw new InvalidSpecificationError("maximumSize must be greater than or equal to minimumSize");
            }
            throw new InvalidSpecificationError("minimumSize must be at least 1");
        }

        public Builder require(String str, int i) {
            if (i >= 1) {
                this.zzalS.add(PasswordSpecification.zzb(zzD(str, "requiredChars")));
                this.zzalT.add(Integer.valueOf(i));
                return this;
            }
            throw new InvalidSpecificationError("count must be at least 1");
        }
    }

    /* loaded from: classes.dex */
    public static class InvalidSpecificationError extends Error {
        public InvalidSpecificationError(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PasswordSpecification(int i, String str, List<String> list, List<Integer> list2, int i2, int i3) {
        this.mVersionCode = i;
        this.zzalR = str;
        this.zzalS = Collections.unmodifiableList(list);
        this.zzalT = Collections.unmodifiableList(list2);
        this.zzalU = i2;
        this.zzalV = i3;
    }

    private int zza(char c) {
        return c - ' ';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzb(Collection<Character> collection) {
        char[] cArr = new char[collection.size()];
        int i = 0;
        for (Character ch : collection) {
            cArr[i] = ch.charValue();
            i++;
        }
        return new String(cArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzc(int i, int i2, int i3) {
        return i < i2 || i > i3;
    }

    private int[] zzqx() {
        int[] iArr = new int[95];
        Arrays.fill(iArr, -1);
        int i = 0;
        for (String str : this.zzalS) {
            for (char c : str.toCharArray()) {
                iArr[zza(c)] = i;
            }
            i++;
        }
        return iArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }
}
