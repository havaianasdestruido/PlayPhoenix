package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.TextureView;
import com.google.android.gms.internal.zzdv;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpj;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzd extends zzj implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener {
    private static final Map<Integer, String> zzMx = new HashMap();
    private int zzMA;
    private int zzMB;
    private MediaPlayer zzMC;
    private Uri zzMD;
    private int zzME;
    private int zzMF;
    private int zzMG;
    private int zzMH;
    private int zzMI;
    private zzy zzMJ;
    private boolean zzMK;
    private int zzML;
    private zzi zzMM;
    private final zzz zzMy;
    private final boolean zzMz;

    static {
        if (Build.VERSION.SDK_INT >= 17) {
            zzMx.put(-1004, "MEDIA_ERROR_IO");
            zzMx.put(-1007, "MEDIA_ERROR_MALFORMED");
            zzMx.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
            zzMx.put(-110, "MEDIA_ERROR_TIMED_OUT");
            zzMx.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        }
        zzMx.put(100, "MEDIA_ERROR_SERVER_DIED");
        zzMx.put(1, "MEDIA_ERROR_UNKNOWN");
        zzMx.put(1, "MEDIA_INFO_UNKNOWN");
        zzMx.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        zzMx.put(701, "MEDIA_INFO_BUFFERING_START");
        zzMx.put(702, "MEDIA_INFO_BUFFERING_END");
        zzMx.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        zzMx.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        zzMx.put(802, "MEDIA_INFO_METADATA_UPDATE");
        if (Build.VERSION.SDK_INT >= 19) {
            zzMx.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
            zzMx.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
        }
    }

    public zzd(Context context, boolean z, boolean z2, zzz zzzVar) {
        super(context);
        this.zzMA = 0;
        this.zzMB = 0;
        setSurfaceTextureListener(this);
        this.zzMy = zzzVar;
        this.zzMK = z;
        this.zzMz = z2;
        zzzVar.zza((zzj) this);
    }

    private void zzO(int i) {
        if (i == 3) {
            this.zzMy.zziD();
            this.zzNF.zziD();
        } else if (this.zzMA == 3) {
            this.zzMy.zziE();
            this.zzNF.zziE();
        }
        this.zzMA = i;
    }

    private void zzP(int i) {
        this.zzMB = i;
    }

    private void zza(float f) {
        MediaPlayer mediaPlayer = this.zzMC;
        if (mediaPlayer == null) {
            zzpf.w("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
            return;
        }
        try {
            mediaPlayer.setVolume(f, f);
        } catch (IllegalStateException e) {
        }
    }

    private void zzhI() {
        zzpf.v("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (this.zzMD == null || surfaceTexture == null) {
            return;
        }
        zzy(false);
        try {
            MediaPlayer zziq = com.google.android.gms.ads.internal.zzw.zzdo().zziq();
            this.zzMC = zziq;
            zziq.setOnBufferingUpdateListener(this);
            this.zzMC.setOnCompletionListener(this);
            this.zzMC.setOnErrorListener(this);
            this.zzMC.setOnInfoListener(this);
            this.zzMC.setOnPreparedListener(this);
            this.zzMC.setOnVideoSizeChangedListener(this);
            this.zzMG = 0;
            if (this.zzMK) {
                zzy zzyVar = new zzy(getContext());
                this.zzMJ = zzyVar;
                zzyVar.zza(surfaceTexture, getWidth(), getHeight());
                this.zzMJ.start();
                SurfaceTexture zzis = this.zzMJ.zzis();
                if (zzis != null) {
                    surfaceTexture = zzis;
                } else {
                    this.zzMJ.zzir();
                    this.zzMJ = null;
                }
            }
            this.zzMC.setDataSource(getContext(), this.zzMD);
            this.zzMC.setSurface(com.google.android.gms.ads.internal.zzw.zzdp().zza(surfaceTexture));
            this.zzMC.setAudioStreamType(3);
            this.zzMC.setScreenOnWhilePlaying(true);
            this.zzMC.prepareAsync();
            zzO(1);
        } catch (IOException | IllegalArgumentException | IllegalStateException e) {
            String valueOf = String.valueOf(this.zzMD);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
            sb.append("Failed to initialize MediaPlayer at ");
            sb.append(valueOf);
            zzpf.w(sb.toString(), e);
            onError(this.zzMC, 1, 0);
        }
    }

    private void zzhJ() {
        if (this.zzMz && zzhK() && this.zzMC.getCurrentPosition() > 0 && this.zzMB != 3) {
            zzpf.v("AdMediaPlayerView nudging MediaPlayer");
            zza(0.0f);
            this.zzMC.start();
            int currentPosition = this.zzMC.getCurrentPosition();
            long currentTimeMillis = com.google.android.gms.ads.internal.zzw.zzdd().currentTimeMillis();
            while (zzhK() && this.zzMC.getCurrentPosition() == currentPosition && com.google.android.gms.ads.internal.zzw.zzdd().currentTimeMillis() - currentTimeMillis <= 250) {
            }
            this.zzMC.pause();
            zzhL();
        }
    }

    private boolean zzhK() {
        int i;
        return (this.zzMC == null || (i = this.zzMA) == -1 || i == 0 || i == 1) ? false : true;
    }

    private void zzy(boolean z) {
        zzpf.v("AdMediaPlayerView release");
        zzy zzyVar = this.zzMJ;
        if (zzyVar != null) {
            zzyVar.zzir();
            this.zzMJ = null;
        }
        MediaPlayer mediaPlayer = this.zzMC;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.zzMC.release();
            this.zzMC = null;
            zzO(0);
            if (z) {
                this.zzMB = 0;
                zzP(0);
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public int getCurrentPosition() {
        if (zzhK()) {
            return this.zzMC.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public int getDuration() {
        if (zzhK()) {
            return this.zzMC.getDuration();
        }
        return -1;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public int getVideoHeight() {
        MediaPlayer mediaPlayer = this.zzMC;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public int getVideoWidth() {
        MediaPlayer mediaPlayer = this.zzMC;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        this.zzMG = i;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        zzpf.v("AdMediaPlayerView completion");
        zzO(5);
        zzP(5);
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzd.2
            @Override // java.lang.Runnable
            public void run() {
                if (zzd.this.zzMM != null) {
                    zzd.this.zzMM.onCompleted();
                }
            }
        });
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        final String str = zzMx.get(Integer.valueOf(i));
        final String str2 = zzMx.get(Integer.valueOf(i2));
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length());
        sb.append("AdMediaPlayerView MediaPlayer error: ");
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        zzpf.w(sb.toString());
        zzO(-1);
        zzP(-1);
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzd.3
            @Override // java.lang.Runnable
            public void run() {
                if (zzd.this.zzMM != null) {
                    zzd.this.zzMM.zzl(str, str2);
                }
            }
        });
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        String str = zzMx.get(Integer.valueOf(i));
        String str2 = zzMx.get(Integer.valueOf(i2));
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 37 + String.valueOf(str2).length());
        sb.append("AdMediaPlayerView MediaPlayer info: ");
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        zzpf.v(sb.toString());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.zzME
            int r0 = getDefaultSize(r0, r6)
            int r1 = r5.zzMF
            int r1 = getDefaultSize(r1, r7)
            int r2 = r5.zzME
            if (r2 <= 0) goto L88
            int r2 = r5.zzMF
            if (r2 <= 0) goto L88
            com.google.android.gms.ads.internal.overlay.zzy r2 = r5.zzMJ
            if (r2 != 0) goto L88
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            int r6 = android.view.View.MeasureSpec.getSize(r6)
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            int r7 = android.view.View.MeasureSpec.getSize(r7)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 != r2) goto L48
            if (r1 != r2) goto L48
            int r0 = r5.zzME
            int r1 = r0 * r7
            int r2 = r5.zzMF
            int r3 = r6 * r2
            if (r1 >= r3) goto L3d
            int r0 = r0 * r7
            int r0 = r0 / r2
            r1 = r7
            goto L88
        L3d:
            int r1 = r0 * r7
            int r3 = r6 * r2
            if (r1 <= r3) goto L69
            int r2 = r2 * r6
            int r1 = r2 / r0
            goto L89
        L48:
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r2) goto L5a
            int r0 = r5.zzMF
            int r0 = r0 * r6
            int r2 = r5.zzME
            int r0 = r0 / r2
            if (r1 != r3) goto L58
            if (r0 <= r7) goto L58
            goto L67
        L58:
            r1 = r0
            goto L89
        L5a:
            if (r1 != r2) goto L6b
            int r1 = r5.zzME
            int r1 = r1 * r7
            int r2 = r5.zzMF
            int r1 = r1 / r2
            if (r0 != r3) goto L68
            if (r1 <= r6) goto L68
        L67:
            goto L69
        L68:
            r6 = r1
        L69:
            r1 = r7
            goto L89
        L6b:
            int r2 = r5.zzME
            int r4 = r5.zzMF
            if (r1 != r3) goto L78
            if (r4 <= r7) goto L78
            int r2 = r2 * r7
            int r2 = r2 / r4
            r1 = r7
            goto L79
        L78:
            r1 = r4
        L79:
            if (r0 != r3) goto L86
            if (r2 <= r6) goto L86
            int r7 = r5.zzMF
            int r7 = r7 * r6
            int r0 = r5.zzME
            int r1 = r7 / r0
            goto L89
        L86:
            r6 = r2
            goto L89
        L88:
            r6 = r0
        L89:
            r5.setMeasuredDimension(r6, r1)
            com.google.android.gms.ads.internal.overlay.zzy r7 = r5.zzMJ
            if (r7 == 0) goto L93
            r7.zzk(r6, r1)
        L93:
            int r7 = android.os.Build.VERSION.SDK_INT
            r0 = 16
            if (r7 != r0) goto Lac
            int r7 = r5.zzMH
            if (r7 <= 0) goto L9f
            if (r7 != r6) goto La5
        L9f:
            int r7 = r5.zzMI
            if (r7 <= 0) goto La8
            if (r7 == r1) goto La8
        La5:
            r5.zzhJ()
        La8:
            r5.zzMH = r6
            r5.zzMI = r1
        Lac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.overlay.zzd.onMeasure(int, int):void");
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        zzpf.v("AdMediaPlayerView prepared");
        zzO(2);
        this.zzMy.zzid();
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzd.1
            @Override // java.lang.Runnable
            public void run() {
                if (zzd.this.zzMM != null) {
                    zzd.this.zzMM.zzid();
                }
            }
        });
        this.zzME = mediaPlayer.getVideoWidth();
        this.zzMF = mediaPlayer.getVideoHeight();
        int i = this.zzML;
        if (i != 0) {
            seekTo(i);
        }
        zzhJ();
        int i2 = this.zzME;
        int i3 = this.zzMF;
        StringBuilder sb = new StringBuilder(62);
        sb.append("AdMediaPlayerView stream dimensions: ");
        sb.append(i2);
        sb.append(" x ");
        sb.append(i3);
        zzpf.i(sb.toString());
        if (this.zzMB == 3) {
            play();
        }
        zzhL();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        zzpf.v("AdMediaPlayerView surface created");
        zzhI();
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzd.4
            @Override // java.lang.Runnable
            public void run() {
                if (zzd.this.zzMM != null) {
                    zzd.this.zzMM.zzic();
                }
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        zzpf.v("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.zzMC;
        if (mediaPlayer != null && this.zzML == 0) {
            this.zzML = mediaPlayer.getCurrentPosition();
        }
        zzy zzyVar = this.zzMJ;
        if (zzyVar != null) {
            zzyVar.zzir();
        }
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzd.6
            @Override // java.lang.Runnable
            public void run() {
                if (zzd.this.zzMM != null) {
                    zzd.this.zzMM.onPaused();
                    zzd.this.zzMM.zzif();
                }
            }
        });
        zzy(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, final int i, final int i2) {
        zzpf.v("AdMediaPlayerView surface changed");
        boolean z = true;
        boolean z2 = this.zzMB == 3;
        z = (this.zzME == i && this.zzMF == i2) ? false : false;
        if (this.zzMC != null && z2 && z) {
            int i3 = this.zzML;
            if (i3 != 0) {
                seekTo(i3);
            }
            play();
        }
        zzy zzyVar = this.zzMJ;
        if (zzyVar != null) {
            zzyVar.zzk(i, i2);
        }
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzd.5
            @Override // java.lang.Runnable
            public void run() {
                if (zzd.this.zzMM != null) {
                    zzd.this.zzMM.zzh(i, i2);
                }
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.zzMy.zzb(this);
        this.zzNE.zza(surfaceTexture, this.zzMM);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        StringBuilder sb = new StringBuilder(57);
        sb.append("AdMediaPlayerView size changed: ");
        sb.append(i);
        sb.append(" x ");
        sb.append(i2);
        zzpf.v(sb.toString());
        this.zzME = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.zzMF = videoHeight;
        if (this.zzME == 0 || videoHeight == 0) {
            return;
        }
        requestLayout();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public void pause() {
        zzpf.v("AdMediaPlayerView pause");
        if (zzhK() && this.zzMC.isPlaying()) {
            this.zzMC.pause();
            zzO(4);
            zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzd.8
                @Override // java.lang.Runnable
                public void run() {
                    if (zzd.this.zzMM != null) {
                        zzd.this.zzMM.onPaused();
                    }
                }
            });
        }
        zzP(4);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public void play() {
        zzpf.v("AdMediaPlayerView play");
        if (zzhK()) {
            this.zzMC.start();
            zzO(3);
            this.zzNE.zzie();
            zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzd.7
                @Override // java.lang.Runnable
                public void run() {
                    if (zzd.this.zzMM != null) {
                        zzd.this.zzMM.zzie();
                    }
                }
            });
        }
        zzP(3);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public void seekTo(int i) {
        StringBuilder sb = new StringBuilder(34);
        sb.append("AdMediaPlayerView seek ");
        sb.append(i);
        zzpf.v(sb.toString());
        if (zzhK()) {
            this.zzMC.seekTo(i);
            i = 0;
        }
        this.zzML = i;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    public void setVideoURI(Uri uri) {
        zzdv zzd = zzdv.zzd(uri);
        if (zzd != null) {
            uri = Uri.parse(zzd.url);
        }
        this.zzMD = uri;
        this.zzML = 0;
        zzhI();
        requestLayout();
        invalidate();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public void stop() {
        zzpf.v("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.zzMC;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.zzMC.release();
            this.zzMC = null;
            zzO(0);
            zzP(0);
        }
        this.zzMy.onStop();
    }

    @Override // android.view.View
    public String toString() {
        String valueOf = String.valueOf(getClass().getName());
        String valueOf2 = String.valueOf(Integer.toHexString(hashCode()));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(valueOf2).length());
        sb.append(valueOf);
        sb.append("@");
        sb.append(valueOf2);
        return sb.toString();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public void zza(float f, float f2) {
        zzy zzyVar = this.zzMJ;
        if (zzyVar != null) {
            zzyVar.zzb(f, f2);
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public void zza(zzi zziVar) {
        this.zzMM = zziVar;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj
    public String zzhH() {
        String valueOf = String.valueOf(this.zzMK ? " spherical" : "");
        return valueOf.length() != 0 ? "MediaPlayer".concat(valueOf) : new String("MediaPlayer");
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzj, com.google.android.gms.ads.internal.overlay.zzab.zza
    public void zzhL() {
        zza(this.zzNF.zziG());
    }
}
