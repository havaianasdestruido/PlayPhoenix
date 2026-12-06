package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.TextureView;
import com.google.android.gms.ads.internal.overlay.zzab;
import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public abstract class zzj extends TextureView implements zzab.zza {
    protected final zzw zzNE;
    protected final zzab zzNF;

    public zzj(Context context) {
        super(context);
        this.zzNE = new zzw();
        this.zzNF = new zzab(context, this);
    }

    public abstract int getCurrentPosition();

    public abstract int getDuration();

    public abstract int getVideoHeight();

    public abstract int getVideoWidth();

    public void mute() {
        this.zzNF.setMuted(true);
        zzhL();
    }

    public abstract void pause();

    public abstract void play();

    public abstract void seekTo(int i);

    public abstract void setVideoPath(String str);

    public abstract void stop();

    public void unmute() {
        this.zzNF.setMuted(false);
        zzhL();
    }

    public abstract void zza(float f, float f2);

    public abstract void zza(zzi zziVar);

    public void zzb(float f) {
        this.zzNF.zzb(f);
        zzhL();
    }

    public abstract String zzhH();

    public abstract void zzhL();
}
