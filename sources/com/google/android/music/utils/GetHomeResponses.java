package com.google.android.music.utils;

import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;

/* loaded from: classes2.dex */
public final class GetHomeResponses {

    /* renamed from: com.google.android.music.utils.GetHomeResponses$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$ImageReferenceV1Proto$AspectRatio;

        static {
            int[] iArr = new int[ImageReferenceV1Proto.AspectRatio.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$ImageReferenceV1Proto$AspectRatio = iArr;
            try {
                iArr[ImageReferenceV1Proto.AspectRatio.TWO_BY_ONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$ImageReferenceV1Proto$AspectRatio[ImageReferenceV1Proto.AspectRatio.THREE_BY_FOUR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$ImageReferenceV1Proto$AspectRatio[ImageReferenceV1Proto.AspectRatio.FOUR_BY_THREE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$ImageReferenceV1Proto$AspectRatio[ImageReferenceV1Proto.AspectRatio.THREE_BY_TWO.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$ImageReferenceV1Proto$AspectRatio[ImageReferenceV1Proto.AspectRatio.ONE_BY_ONE.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    public static float translateAspectRatio(ImageReferenceV1Proto.AspectRatio aspectRatio) {
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$visuals$ImageReferenceV1Proto$AspectRatio[aspectRatio.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return 0.67f;
                    }
                    return 1.0f;
                }
                return 0.75f;
            }
            return 1.33f;
        }
        return 0.5f;
    }

    public static long getExpirationMillisec(InnerJamApiV1Proto.GetHomeResponse response, long defaultMilliseconds) {
        if (response.getHomeContentPage().getExpirationPolicy().hasTtlDuration()) {
            return DurationUtils.getMillis(response.getHomeContentPage().getExpirationPolicy().getTtlDuration());
        }
        return defaultMilliseconds;
    }

    public static long getPollIntervalSeconds(InnerJamApiV1Proto.GetHomeResponse response) {
        if (response.getHomeContentPage().getExpirationPolicy().hasPollInterval()) {
            return response.getHomeContentPage().getExpirationPolicy().getPollInterval().getSeconds();
        }
        return -1L;
    }

    public static boolean previousResponseIsUpToDate(InnerJamApiV1Proto.GetHomeResponse response) {
        return response.getPreviousContentState().equals(InnerJamApiV1Proto.GetHomeResponse.PreviousContentState.ALL_CONTENT_UP_TO_DATE);
    }
}
