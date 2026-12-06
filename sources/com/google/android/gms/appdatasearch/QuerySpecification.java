package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class QuerySpecification extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<QuerySpecification> CREATOR = new zzv();
    public final boolean prefixMatch;
    public final boolean prefixMatchAllTokens;
    public final int queryTokenizer;
    public final int rankingStrategy;
    public final boolean semanticSectionNames;
    public final boolean wantUris;
    public final int[] wantedAnnotationTypes;
    public final List<Section> wantedSections;
    public final List<String> wantedTags;
    public final int zzagv;

    /* loaded from: classes.dex */
    public static final class Builder {
        private boolean zzagG;
        private boolean zzaha;
        private List<String> zzahb;
        private List<Section> zzahc;
        private int zzahd;
        private boolean zzahe;
        private int zzagA = 0;
        private int zzagB = 0;
        private boolean zzagH = true;
        private List<Integer> zzagJ = new ArrayList();

        private Builder zza(Section section) {
            if (this.zzahc == null) {
                this.zzahe = false;
                this.zzahc = new ArrayList();
            } else if (this.zzahe) {
                throw new IllegalArgumentException("Cannot mix literal and semantic sections");
            }
            this.zzahc.add(section);
            return this;
        }

        private Builder zzb(Section section) {
            if (this.zzahc == null) {
                this.zzahe = true;
                this.zzahc = new ArrayList();
            } else if (!this.zzahe) {
                throw new IllegalArgumentException("Cannot mix literal and semantic sections");
            }
            this.zzahc.add(section);
            return this;
        }

        public Builder addSection(Section section) {
            return Section.isSemanticName(section.name) ? zzb(section) : zza(section);
        }

        public QuerySpecification build() {
            return new QuerySpecification(this.zzaha, this.zzahb, this.zzahc, this.zzagG, this.zzahd, this.zzagA, this.zzahe, this.zzagB, this.zzagH, com.google.android.gms.common.util.zzb.zzh(this.zzagJ));
        }

        public Builder prefixMatch(boolean z) {
            this.zzagG = z;
            return this;
        }

        public Builder rankingStrategy(int i) {
            this.zzagA = i;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public QuerySpecification(boolean z, List<String> list, List<Section> list2, boolean z2, int i, int i2, boolean z3, int i3, boolean z4, int[] iArr) {
        this.wantUris = z;
        this.wantedTags = list;
        this.wantedSections = list2;
        this.prefixMatch = z2;
        this.zzagv = i;
        this.rankingStrategy = i2;
        this.semanticSectionNames = z3;
        this.queryTokenizer = i3;
        this.prefixMatchAllTokens = z4;
        this.wantedAnnotationTypes = iArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzv.zza(this, parcel, i);
    }
}
