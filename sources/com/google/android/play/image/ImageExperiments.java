package com.google.android.play.image;

/* loaded from: classes.dex */
public class ImageExperiments {
    private static ImageExperiments sInstance;
    private DpiScaleFactorExperiment mDpiScaleFactorExperiment;
    private QualityBucketExperiment mQualityBucketExperiment;

    /* loaded from: classes.dex */
    public interface DpiScaleFactorExperiment {
        float getDpiScaleFactor();
    }

    /* loaded from: classes.dex */
    public interface QualityBucketExperiment {
    }

    private ImageExperiments() {
    }

    public static ImageExperiments get() {
        if (sInstance == null) {
            sInstance = new ImageExperiments();
        }
        return sInstance;
    }

    public DpiScaleFactorExperiment getDpiScaleFactorExperiment() {
        return this.mDpiScaleFactorExperiment;
    }

    public QualityBucketExperiment getQualityBucketExperiment() {
        return this.mQualityBucketExperiment;
    }
}
