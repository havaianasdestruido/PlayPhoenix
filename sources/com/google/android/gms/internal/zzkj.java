package com.google.android.gms.internal;

import com.google.ads.AdRequest;
import com.google.ads.AdSize;
import com.google.ads.mediation.MediationAdRequest;
import java.util.Date;
import java.util.HashSet;

@zzlz
/* loaded from: classes.dex */
public final class zzkj {

    /* renamed from: com.google.android.gms.internal.zzkj$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] zzLB;
        static final /* synthetic */ int[] zzLC;

        static {
            int[] iArr = new int[AdRequest.ErrorCode.values().length];
            zzLC = iArr;
            try {
                iArr[AdRequest.ErrorCode.INTERNAL_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                zzLC[AdRequest.ErrorCode.INVALID_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                zzLC[AdRequest.ErrorCode.NETWORK_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                zzLC[AdRequest.ErrorCode.NO_FILL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            int[] iArr2 = new int[AdRequest.Gender.values().length];
            zzLB = iArr2;
            try {
                iArr2[AdRequest.Gender.FEMALE.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                zzLB[AdRequest.Gender.MALE.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                zzLB[AdRequest.Gender.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    public static AdRequest.Gender zzM(int i) {
        return i != 1 ? i != 2 ? AdRequest.Gender.UNKNOWN : AdRequest.Gender.FEMALE : AdRequest.Gender.MALE;
    }

    public static int zza(AdRequest.ErrorCode errorCode) {
        int i = AnonymousClass1.zzLC[errorCode.ordinal()];
        if (i != 2) {
            if (i != 3) {
                return i != 4 ? 0 : 3;
            }
            return 2;
        }
        return 1;
    }

    public static AdSize zzc(zzej zzejVar) {
        AdSize[] adSizeArr = {AdSize.SMART_BANNER, AdSize.BANNER, AdSize.IAB_MRECT, AdSize.IAB_BANNER, AdSize.IAB_LEADERBOARD, AdSize.IAB_WIDE_SKYSCRAPER};
        for (int i = 0; i < 6; i++) {
            if (adSizeArr[i].getWidth() == zzejVar.width && adSizeArr[i].getHeight() == zzejVar.height) {
                return adSizeArr[i];
            }
        }
        return new AdSize(com.google.android.gms.ads.zza.zza(zzejVar.width, zzejVar.height, zzejVar.zzzR));
    }

    public static MediationAdRequest zzr(zzef zzefVar) {
        return new MediationAdRequest(new Date(zzefVar.zzzm), zzM(zzefVar.zzzn), zzefVar.zzzo != null ? new HashSet(zzefVar.zzzo) : null, zzefVar.zzzp, zzefVar.zzzu);
    }
}
