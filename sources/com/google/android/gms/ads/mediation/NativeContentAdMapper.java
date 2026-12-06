package com.google.android.gms.ads.mediation;

import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import java.util.List;

/* loaded from: classes.dex */
public abstract class NativeContentAdMapper extends NativeAdMapper {
    private VideoController zzAE;
    private String zzGe;
    private List<NativeAd.Image> zzGf;
    private String zzGg;
    private String zzGi;
    private String zzGr;
    private NativeAd.Image zzaaB;

    public final String getAdvertiser() {
        return this.zzGr;
    }

    public final String getBody() {
        return this.zzGg;
    }

    public final String getCallToAction() {
        return this.zzGi;
    }

    public final String getHeadline() {
        return this.zzGe;
    }

    public final List<NativeAd.Image> getImages() {
        return this.zzGf;
    }

    public final NativeAd.Image getLogo() {
        return this.zzaaB;
    }

    public final VideoController getVideoController() {
        return this.zzAE;
    }

    public final void setAdvertiser(String str) {
        this.zzGr = str;
    }

    public final void setBody(String str) {
        this.zzGg = str;
    }

    public final void setCallToAction(String str) {
        this.zzGi = str;
    }

    public final void setHeadline(String str) {
        this.zzGe = str;
    }

    public final void setImages(List<NativeAd.Image> list) {
        this.zzGf = list;
    }

    public final void setLogo(NativeAd.Image image) {
        this.zzaaB = image;
    }

    public final void zza(VideoController videoController) {
        this.zzAE = videoController;
    }
}
