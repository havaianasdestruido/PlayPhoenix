package com.google.android.play.image;

/* loaded from: classes2.dex */
public class ImageExperiments {
    private static ImageExperiments sInstance;
    private DpiScaleFactorExperiment mDpiScaleFactorExperiment;
    private ImageCachingExperiment mImageCachingExperiment;
    private QualityBucketExperiment mQualityBucketExperiment;
    private TtlExperiment ttlExperiment;

    /* loaded from: classes2.dex */
    public interface DpiScaleFactorExperiment {
        float getDpiScaleFactor();
    }

    /* loaded from: classes2.dex */
    public interface ImageCachingExperiment {
        boolean alwaysReuseCachedImage();
    }

    /* loaded from: classes2.dex */
    public interface QualityBucketExperiment {
        int getQualityBucket();
    }

    /* loaded from: classes2.dex */
    public interface TtlExperiment {
        long getTtlInDays();
    }

    public static ImageExperiments get() {
        if (sInstance == null) {
            sInstance = new ImageExperiments();
        }
        return sInstance;
    }

    private ImageExperiments() {
    }

    public QualityBucketExperiment getQualityBucketExperiment() {
        return this.mQualityBucketExperiment;
    }

    public TtlExperiment getTtlExperiment() {
        return this.ttlExperiment;
    }

    public ImageCachingExperiment getImageCachingExperiment() {
        return this.mImageCachingExperiment;
    }

    public DpiScaleFactorExperiment getDpiScaleFactorExperiment() {
        return this.mDpiScaleFactorExperiment;
    }
}
