package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;

@zzlz
/* loaded from: classes.dex */
class zzx implements SensorEventListener {
    private final SensorManager zzOb;
    private final Display zzOd;
    private float[] zzOg;
    private Handler zzOh;
    private zza zzOi;
    private final float[] zzOe = new float[9];
    private final float[] zzOf = new float[9];
    private final Object zzOc = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface zza {
        void zzhS();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzx(Context context) {
        this.zzOb = (SensorManager) context.getSystemService("sensor");
        this.zzOd = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    private void zzj(int i, int i2) {
        float[] fArr = this.zzOf;
        float f = fArr[i];
        fArr[i] = fArr[i2];
        fArr[i2] = f;
    }

    int getRotation() {
        return this.zzOd.getRotation();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        zza(sensorEvent.values);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void start() {
        if (this.zzOh != null) {
            return;
        }
        Sensor defaultSensor = this.zzOb.getDefaultSensor(11);
        if (defaultSensor == null) {
            zzpf.e("No Sensor of TYPE_ROTATION_VECTOR");
            return;
        }
        HandlerThread handlerThread = new HandlerThread("OrientationMonitor");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.zzOh = handler;
        if (this.zzOb.registerListener(this, defaultSensor, 0, handler)) {
            return;
        }
        zzpf.e("SensorManager.registerListener failed.");
        stop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stop() {
        if (this.zzOh == null) {
            return;
        }
        this.zzOb.unregisterListener(this);
        this.zzOh.post(new Runnable(this) { // from class: com.google.android.gms.ads.internal.overlay.zzx.1
            @Override // java.lang.Runnable
            public void run() {
                Looper.myLooper().quit();
            }
        });
        this.zzOh = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(zza zzaVar) {
        this.zzOi = zzaVar;
    }

    void zza(float[] fArr) {
        if (fArr[0] == 0.0f && fArr[1] == 0.0f && fArr[2] == 0.0f) {
            return;
        }
        synchronized (this.zzOc) {
            if (this.zzOg == null) {
                this.zzOg = new float[9];
            }
        }
        SensorManager.getRotationMatrixFromVector(this.zzOe, fArr);
        int rotation = getRotation();
        if (rotation == 1) {
            SensorManager.remapCoordinateSystem(this.zzOe, 2, 129, this.zzOf);
        } else if (rotation == 2) {
            SensorManager.remapCoordinateSystem(this.zzOe, 129, 130, this.zzOf);
        } else if (rotation != 3) {
            System.arraycopy(this.zzOe, 0, this.zzOf, 0, 9);
        } else {
            SensorManager.remapCoordinateSystem(this.zzOe, 130, 1, this.zzOf);
        }
        zzj(1, 3);
        zzj(2, 6);
        zzj(5, 7);
        synchronized (this.zzOc) {
            System.arraycopy(this.zzOf, 0, this.zzOg, 0, 9);
        }
        zza zzaVar = this.zzOi;
        if (zzaVar != null) {
            zzaVar.zzhS();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean zzb(float[] fArr) {
        synchronized (this.zzOc) {
            if (this.zzOg == null) {
                return false;
            }
            System.arraycopy(this.zzOg, 0, fArr, 0, this.zzOg.length);
            return true;
        }
    }
}
