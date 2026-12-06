package com.google.android.music.art;

import android.graphics.Bitmap;
import com.google.android.music.art.ArtDescriptor;
import com.google.android.music.document.Document;

/* loaded from: classes.dex */
public class ArtDescriptorFactory {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.art.ArtDescriptorFactory$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$art$ArtType;

        static {
            int[] iArr = new int[ArtType.values().length];
            $SwitchMap$com$google$android$music$art$ArtType = iArr;
            try {
                iArr[ArtType.AVATAR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.ENTITY_SUGGEST_THUMBNAIL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.USER_QUIZ_GENRE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public ArtDescriptor<Document> createArtDescriptor(ArtType artType, ArtDescriptor.SizeHandling sizeHandling, int width, float aspectRatio, Document document, boolean useDefaultIfMissing) {
        Bitmap.Config config;
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$art$ArtType[artType.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = ArtResolverImpl.DEFAULT_CONFIG;
        }
        return new DocumentArtDescriptor(artType, sizeHandling, width, aspectRatio, document, useDefaultIfMissing, config);
    }

    public ArtDescriptor createArtDescriptor(ArtType artType, int width, float aspectRatio, Document document) {
        return createArtDescriptor(artType, ArtDescriptor.SizeHandling.SLOPPY, width, aspectRatio, document, true);
    }

    public ArtDescriptor createDefaultArtDescriptor(ArtType artType, int width, float aspectRatio) {
        return new DefaultArtDescriptor(artType, width, aspectRatio);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtDescriptor createUrlArtDescriptor(ArtDescriptor.SizeHandling sizeHandling, int width, float aspectRatio, String artUrl, Bitmap.Config config) {
        return new SingleUrlArtDescriptor(sizeHandling, width, aspectRatio, artUrl, config);
    }

    public ArtDescriptor createSignupOfferHeaderArtDescriptor(ArtType artType, ArtDescriptor.SizeHandling sizeHandling, int width, float aspectRatio, String imageUrl) {
        return new SignupOfferHeaderArtDescriptor(artType, sizeHandling, width, aspectRatio, imageUrl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StaticArtDescriptor createStaticArtDescriptor(int staticArtId, ArtDescriptor.SizeHandling sizeHandling, int width, float aspectRatio, Bitmap.Config config) {
        return new StaticArtDescriptor(staticArtId, sizeHandling, width, aspectRatio, config);
    }
}
