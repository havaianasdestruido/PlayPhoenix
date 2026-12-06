package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.search.SearchAdRequest;

@zzlz
/* loaded from: classes.dex */
public final class zzfs extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzfs> CREATOR = new zzft();
    public final int backgroundColor;
    public final String query;
    public final int zzBa;
    public final int zzBb;
    public final int zzBc;
    public final int zzBd;
    public final int zzBe;
    public final int zzBf;
    public final int zzBg;
    public final String zzBh;
    public final int zzBi;
    public final String zzBj;
    public final int zzBk;
    public final int zzBl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfs(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, int i9, String str2, int i10, int i11, String str3) {
        this.zzBa = i;
        this.backgroundColor = i2;
        this.zzBb = i3;
        this.zzBc = i4;
        this.zzBd = i5;
        this.zzBe = i6;
        this.zzBf = i7;
        this.zzBg = i8;
        this.zzBh = str;
        this.zzBi = i9;
        this.zzBj = str2;
        this.zzBk = i10;
        this.zzBl = i11;
        this.query = str3;
    }

    public zzfs(SearchAdRequest searchAdRequest) {
        this.zzBa = searchAdRequest.getAnchorTextColor();
        this.backgroundColor = searchAdRequest.getBackgroundColor();
        this.zzBb = searchAdRequest.getBackgroundGradientBottom();
        this.zzBc = searchAdRequest.getBackgroundGradientTop();
        this.zzBd = searchAdRequest.getBorderColor();
        this.zzBe = searchAdRequest.getBorderThickness();
        this.zzBf = searchAdRequest.getBorderType();
        this.zzBg = searchAdRequest.getCallButtonColor();
        this.zzBh = searchAdRequest.getCustomChannels();
        this.zzBi = searchAdRequest.getDescriptionTextColor();
        this.zzBj = searchAdRequest.getFontFace();
        this.zzBk = searchAdRequest.getHeaderTextColor();
        this.zzBl = searchAdRequest.getHeaderTextSize();
        this.query = searchAdRequest.getQuery();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzft.zza(this, parcel, i);
    }
}
