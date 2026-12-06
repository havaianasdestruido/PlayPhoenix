package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class GlobalSearchQuerySpecification extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<GlobalSearchQuerySpecification> CREATOR = new zzp();
    public final String context;
    public final byte[] experimentOverrideConfig;
    public final boolean prefixMatch;
    public final boolean prefixMatchAllTokens;
    public final int queryTokenizer;
    public final int rankingStrategy;
    public final boolean returnPerCorpusResults;
    public final int scoringVerbosityLevel;
    public final boolean useSectionRestricts;
    public final int[] wantedAnnotationTypes;
    final CorpusId[] zzagt;
    final CorpusScoringInfo[] zzagu;
    public final int zzagv;
    private final transient Map<String, Set<String>> zzagw;
    private final transient Map<CorpusId, CorpusScoringInfo> zzagx;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GlobalSearchQuerySpecification(CorpusId[] corpusIdArr, int i, CorpusScoringInfo[] corpusScoringInfoArr, int i2, int i3, int i4, String str, boolean z, byte[] bArr, boolean z2, boolean z3, boolean z4, int[] iArr) {
        this.zzagt = corpusIdArr;
        this.scoringVerbosityLevel = i;
        this.zzagv = i2;
        this.rankingStrategy = i3;
        this.queryTokenizer = i4;
        this.context = str;
        this.returnPerCorpusResults = z;
        this.experimentOverrideConfig = bArr;
        this.prefixMatch = z2;
        this.prefixMatchAllTokens = z3;
        this.useSectionRestricts = z4;
        this.wantedAnnotationTypes = iArr;
        this.zzagu = corpusScoringInfoArr;
        if (corpusIdArr == null || corpusIdArr.length == 0) {
            this.zzagw = null;
        } else {
            this.zzagw = new HashMap();
            for (int i5 = 0; i5 < corpusIdArr.length; i5++) {
                Set<String> set = this.zzagw.get(corpusIdArr[i5].packageName);
                if (set == null) {
                    set = new HashSet<>();
                    this.zzagw.put(corpusIdArr[i5].packageName, set);
                }
                if (corpusIdArr[i5].corpusName != null) {
                    set.add(corpusIdArr[i5].corpusName);
                }
            }
        }
        if (corpusScoringInfoArr == null || corpusScoringInfoArr.length == 0) {
            this.zzagx = null;
            return;
        }
        this.zzagx = new HashMap(corpusScoringInfoArr.length);
        for (int i6 = 0; i6 < corpusScoringInfoArr.length; i6++) {
            this.zzagx.put(corpusScoringInfoArr[i6].corpus, corpusScoringInfoArr[i6]);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof GlobalSearchQuerySpecification) {
            GlobalSearchQuerySpecification globalSearchQuerySpecification = (GlobalSearchQuerySpecification) obj;
            return com.google.android.gms.common.internal.zzaa.equal(Integer.valueOf(this.scoringVerbosityLevel), Integer.valueOf(globalSearchQuerySpecification.scoringVerbosityLevel)) && com.google.android.gms.common.internal.zzaa.equal(Integer.valueOf(this.zzagv), Integer.valueOf(globalSearchQuerySpecification.zzagv)) && com.google.android.gms.common.internal.zzaa.equal(Integer.valueOf(this.rankingStrategy), Integer.valueOf(globalSearchQuerySpecification.rankingStrategy)) && com.google.android.gms.common.internal.zzaa.equal(Integer.valueOf(this.queryTokenizer), Integer.valueOf(globalSearchQuerySpecification.queryTokenizer)) && com.google.android.gms.common.internal.zzaa.equal(this.context, globalSearchQuerySpecification.context) && com.google.android.gms.common.internal.zzaa.equal(Boolean.valueOf(this.returnPerCorpusResults), Boolean.valueOf(globalSearchQuerySpecification.returnPerCorpusResults)) && com.google.android.gms.common.internal.zzaa.equal(Boolean.valueOf(this.prefixMatch), Boolean.valueOf(globalSearchQuerySpecification.prefixMatch)) && com.google.android.gms.common.internal.zzaa.equal(Boolean.valueOf(this.prefixMatchAllTokens), Boolean.valueOf(globalSearchQuerySpecification.prefixMatchAllTokens)) && com.google.android.gms.common.internal.zzaa.equal(Boolean.valueOf(this.useSectionRestricts), Boolean.valueOf(globalSearchQuerySpecification.useSectionRestricts)) && com.google.android.gms.common.internal.zzaa.equal(this.zzagx, globalSearchQuerySpecification.zzagx) && Arrays.equals(this.zzagt, globalSearchQuerySpecification.zzagt) && Arrays.equals(this.experimentOverrideConfig, globalSearchQuerySpecification.experimentOverrideConfig) && Arrays.equals(this.zzagu, globalSearchQuerySpecification.zzagu) && Arrays.equals(this.wantedAnnotationTypes, globalSearchQuerySpecification.wantedAnnotationTypes);
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(Integer.valueOf(this.scoringVerbosityLevel), Integer.valueOf(this.zzagv), Integer.valueOf(this.rankingStrategy), Integer.valueOf(this.queryTokenizer), this.context, Boolean.valueOf(this.returnPerCorpusResults), Boolean.valueOf(this.prefixMatch), Boolean.valueOf(this.prefixMatchAllTokens), Boolean.valueOf(this.useSectionRestricts), this.zzagx, Integer.valueOf(Arrays.hashCode(this.zzagt)), Integer.valueOf(Arrays.hashCode(this.experimentOverrideConfig)), Integer.valueOf(Arrays.hashCode(this.zzagu)));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.zzagw != null) {
            sb.append("mFilter\n");
            for (String str : this.zzagw.keySet()) {
                String str2 = "";
                for (String str3 : this.zzagw.get(str)) {
                    String valueOf = String.valueOf(str2);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str3).length());
                    sb2.append(valueOf);
                    sb2.append(str3);
                    sb2.append(",");
                    str2 = sb2.toString();
                }
                sb.append("key:");
                sb.append(str);
                sb.append(", values:");
                sb.append(str2);
                sb.append("\n");
            }
        }
        if (this.zzagx != null) {
            sb.append("mCorpusScoringInfoMap\n");
            for (CorpusId corpusId : this.zzagx.keySet()) {
                sb.append(String.valueOf(corpusId.toString()).concat("\n"));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }
}
