package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import com.google.android.gms.ads.internal.config.Flag;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.ads.internal.overlay.zzx;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

@zzlz
/* loaded from: classes.dex */
public class zzy extends Thread implements SurfaceTexture.OnFrameAvailableListener, zzx.zza {
    private static final float[] zzOj = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};
    private final CountDownLatch zzOA;
    private final Object zzOB;
    private EGL10 zzOC;
    private EGLDisplay zzOD;
    private EGLContext zzOE;
    private EGLSurface zzOF;
    private volatile boolean zzOG;
    private volatile boolean zzOH;
    private final float[] zzOg;
    private final zzx zzOk;
    private final float[] zzOl;
    private final float[] zzOm;
    private final float[] zzOn;
    private final float[] zzOo;
    private final float[] zzOp;
    private final float[] zzOq;
    private float zzOr;
    private float zzOs;
    private float zzOt;
    private SurfaceTexture zzOu;
    private SurfaceTexture zzOv;
    private int zzOw;
    private int zzOx;
    private int zzOy;
    private FloatBuffer zzOz;
    private int zzrN;
    private int zzrO;

    public zzy(Context context) {
        super("SphericalVideoProcessor");
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(zzOj.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.zzOz = asFloatBuffer;
        asFloatBuffer.put(zzOj).position(0);
        this.zzOg = new float[9];
        this.zzOl = new float[9];
        this.zzOm = new float[9];
        this.zzOn = new float[9];
        this.zzOo = new float[9];
        this.zzOp = new float[9];
        this.zzOq = new float[9];
        this.zzOr = Float.NaN;
        zzx zzxVar = new zzx(context);
        this.zzOk = zzxVar;
        zzxVar.zza(this);
        this.zzOA = new CountDownLatch(1);
        this.zzOB = new Object();
    }

    private void zza(float[] fArr, float f) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d = f;
        fArr[4] = (float) Math.cos(d);
        fArr[5] = (float) (-Math.sin(d));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d);
        fArr[8] = (float) Math.cos(d);
    }

    private void zza(float[] fArr, float[] fArr2, float[] fArr3) {
        fArr[0] = (fArr2[0] * fArr3[0]) + (fArr2[1] * fArr3[3]) + (fArr2[2] * fArr3[6]);
        fArr[1] = (fArr2[0] * fArr3[1]) + (fArr2[1] * fArr3[4]) + (fArr2[2] * fArr3[7]);
        fArr[2] = (fArr2[0] * fArr3[2]) + (fArr2[1] * fArr3[5]) + (fArr2[2] * fArr3[8]);
        fArr[3] = (fArr2[3] * fArr3[0]) + (fArr2[4] * fArr3[3]) + (fArr2[5] * fArr3[6]);
        fArr[4] = (fArr2[3] * fArr3[1]) + (fArr2[4] * fArr3[4]) + (fArr2[5] * fArr3[7]);
        fArr[5] = (fArr2[3] * fArr3[2]) + (fArr2[4] * fArr3[5]) + (fArr2[5] * fArr3[8]);
        fArr[6] = (fArr2[6] * fArr3[0]) + (fArr2[7] * fArr3[3]) + (fArr2[8] * fArr3[6]);
        fArr[7] = (fArr2[6] * fArr3[1]) + (fArr2[7] * fArr3[4]) + (fArr2[8] * fArr3[7]);
        fArr[8] = (fArr2[6] * fArr3[2]) + (fArr2[7] * fArr3[5]) + (fArr2[8] * fArr3[8]);
    }

    private float[] zza(float[] fArr, float[] fArr2) {
        return new float[]{(fArr[0] * fArr2[0]) + (fArr[1] * fArr2[1]) + (fArr[2] * fArr2[2]), (fArr[3] * fArr2[0]) + (fArr[4] * fArr2[1]) + (fArr[5] * fArr2[2]), (fArr[6] * fArr2[0]) + (fArr[7] * fArr2[1]) + (fArr[8] * fArr2[2])};
    }

    private void zzaC(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError != 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
            sb.append(str);
            sb.append(": glError ");
            sb.append(glGetError);
            Log.e("SphericalVideoRenderer", sb.toString());
        }
    }

    private void zzb(float[] fArr, float f) {
        double d = f;
        fArr[0] = (float) Math.cos(d);
        fArr[1] = (float) (-Math.sin(d));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d);
        fArr[4] = (float) Math.cos(d);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    private float zzc(float[] fArr) {
        float[] zza = zza(fArr, new float[]{0.0f, 1.0f, 0.0f});
        return ((float) Math.atan2(zza[1], zza[0])) - 1.5707964f;
    }

    private int zzc(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        zzaC("createShader");
        if (glCreateShader != 0) {
            GLES20.glShaderSource(glCreateShader, str);
            zzaC("shaderSource");
            GLES20.glCompileShader(glCreateShader);
            zzaC("compileShader");
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
            zzaC("getShaderiv");
            if (iArr[0] == 0) {
                StringBuilder sb = new StringBuilder(37);
                sb.append("Could not compile shader ");
                sb.append(i);
                sb.append(":");
                Log.e("SphericalVideoRenderer", sb.toString());
                Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(glCreateShader));
                GLES20.glDeleteShader(glCreateShader);
                zzaC("deleteShader");
                return 0;
            }
            return glCreateShader;
        }
        return glCreateShader;
    }

    private String zziA() {
        Flag<String> flag = Flags.zzDA;
        return !flag.get().equals(flag.getDefault()) ? flag.get() : "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}";
    }

    private void zziu() {
        GLES20.glViewport(0, 0, this.zzrN, this.zzrO);
        zzaC("viewport");
        int glGetUniformLocation = GLES20.glGetUniformLocation(this.zzOw, "uFOVx");
        int glGetUniformLocation2 = GLES20.glGetUniformLocation(this.zzOw, "uFOVy");
        int i = this.zzrN;
        int i2 = this.zzrO;
        if (i > i2) {
            GLES20.glUniform1f(glGetUniformLocation, 0.87266463f);
            GLES20.glUniform1f(glGetUniformLocation2, (this.zzrO * 0.87266463f) / this.zzrN);
            return;
        }
        GLES20.glUniform1f(glGetUniformLocation, (i * 0.87266463f) / i2);
        GLES20.glUniform1f(glGetUniformLocation2, 0.87266463f);
    }

    private int zziw() {
        int zzc;
        int zzc2 = zzc(35633, zziz());
        if (zzc2 == 0 || (zzc = zzc(35632, zziA())) == 0) {
            return 0;
        }
        int glCreateProgram = GLES20.glCreateProgram();
        zzaC("createProgram");
        if (glCreateProgram != 0) {
            GLES20.glAttachShader(glCreateProgram, zzc2);
            zzaC("attachShader");
            GLES20.glAttachShader(glCreateProgram, zzc);
            zzaC("attachShader");
            GLES20.glLinkProgram(glCreateProgram);
            zzaC("linkProgram");
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
            zzaC("getProgramiv");
            if (iArr[0] != 1) {
                Log.e("SphericalVideoRenderer", "Could not link program: ");
                Log.e("SphericalVideoRenderer", GLES20.glGetProgramInfoLog(glCreateProgram));
                GLES20.glDeleteProgram(glCreateProgram);
                zzaC("deleteProgram");
                return 0;
            }
            GLES20.glValidateProgram(glCreateProgram);
            zzaC("validateProgram");
        }
        return glCreateProgram;
    }

    private EGLConfig zziy() {
        int[] iArr = new int[1];
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (this.zzOC.eglChooseConfig(this.zzOD, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344}, eGLConfigArr, 1, iArr) && iArr[0] > 0) {
            return eGLConfigArr[0];
        }
        return null;
    }

    private String zziz() {
        Flag<String> flag = Flags.zzDz;
        return !flag.get().equals(flag.getDefault()) ? flag.get() : "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}";
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.zzOy++;
        synchronized (this.zzOB) {
            this.zzOB.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (this.zzOv == null) {
            zzpf.e("SphericalVideoProcessor started with no output texture.");
        } else {
            boolean zzix = zzix();
            int zziv = zziv();
            boolean z = this.zzOw != 0;
            if (zzix && z) {
                SurfaceTexture surfaceTexture = new SurfaceTexture(zziv);
                this.zzOu = surfaceTexture;
                surfaceTexture.setOnFrameAvailableListener(this);
                this.zzOA.countDown();
                this.zzOk.start();
                try {
                    try {
                        this.zzOG = true;
                        while (!this.zzOH) {
                            zzit();
                            if (this.zzOG) {
                                zziu();
                                this.zzOG = false;
                            }
                            try {
                                synchronized (this.zzOB) {
                                    if (!this.zzOH && !this.zzOG && this.zzOy == 0) {
                                        this.zzOB.wait();
                                    }
                                }
                            } catch (InterruptedException e) {
                            }
                        }
                    }
                } catch (IllegalStateException e2) {
                    zzpf.w("SphericalVideoProcessor halted unexpectedly.");
                }
                this.zzOk.stop();
                this.zzOu.setOnFrameAvailableListener(null);
                this.zzOu = null;
                zziB();
                return;
            }
            String valueOf = String.valueOf(GLUtils.getEGLErrorString(this.zzOC.eglGetError()));
            String concat = valueOf.length() != 0 ? "EGL initialization failed: ".concat(valueOf) : new String("EGL initialization failed: ");
            zzpf.e(concat);
            com.google.android.gms.ads.internal.zzw.zzdb().zza(new Throwable(concat), "SphericalVideoProcessor.run.1");
            zziB();
        }
        this.zzOA.countDown();
    }

    public void zza(SurfaceTexture surfaceTexture, int i, int i2) {
        this.zzrN = i;
        this.zzrO = i2;
        this.zzOv = surfaceTexture;
    }

    public void zzb(float f, float f2) {
        float f3;
        float f4;
        float f5;
        int i = this.zzrN;
        int i2 = this.zzrO;
        float f6 = f * 1.7453293f;
        if (i > i2) {
            f3 = f6 / i;
            f4 = f2 * 1.7453293f;
            f5 = i;
        } else {
            f3 = f6 / i2;
            f4 = f2 * 1.7453293f;
            f5 = i2;
        }
        this.zzOs -= f3;
        float f7 = this.zzOt - (f4 / f5);
        this.zzOt = f7;
        if (f7 < -1.5707964f) {
            this.zzOt = -1.5707964f;
        }
        if (this.zzOt > 1.5707964f) {
            this.zzOt = 1.5707964f;
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzx.zza
    public void zzhS() {
        synchronized (this.zzOB) {
            this.zzOB.notifyAll();
        }
    }

    boolean zziB() {
        EGLSurface eGLSurface = this.zzOF;
        boolean z = false;
        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
            z = this.zzOC.eglDestroySurface(this.zzOD, this.zzOF) | this.zzOC.eglMakeCurrent(this.zzOD, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT) | false;
            this.zzOF = null;
        }
        EGLContext eGLContext = this.zzOE;
        if (eGLContext != null) {
            z |= this.zzOC.eglDestroyContext(this.zzOD, eGLContext);
            this.zzOE = null;
        }
        EGLDisplay eGLDisplay = this.zzOD;
        if (eGLDisplay != null) {
            boolean eglTerminate = z | this.zzOC.eglTerminate(eGLDisplay);
            this.zzOD = null;
            return eglTerminate;
        }
        return z;
    }

    public void zzir() {
        synchronized (this.zzOB) {
            this.zzOH = true;
            this.zzOv = null;
            this.zzOB.notifyAll();
        }
    }

    public SurfaceTexture zzis() {
        if (this.zzOv == null) {
            return null;
        }
        try {
            this.zzOA.await();
        } catch (InterruptedException e) {
        }
        return this.zzOu;
    }

    void zzit() {
        while (this.zzOy > 0) {
            this.zzOu.updateTexImage();
            this.zzOy--;
        }
        if (this.zzOk.zzb(this.zzOg)) {
            if (Float.isNaN(this.zzOr)) {
                this.zzOr = -zzc(this.zzOg);
            }
            zzb(this.zzOp, this.zzOr + this.zzOs);
        } else {
            zza(this.zzOg, -1.5707964f);
            zzb(this.zzOp, this.zzOs);
        }
        zza(this.zzOl, 1.5707964f);
        zza(this.zzOm, this.zzOp, this.zzOl);
        zza(this.zzOn, this.zzOg, this.zzOm);
        zza(this.zzOo, this.zzOt);
        zza(this.zzOq, this.zzOo, this.zzOn);
        GLES20.glUniformMatrix3fv(this.zzOx, 1, false, this.zzOq, 0);
        GLES20.glDrawArrays(5, 0, 4);
        zzaC("drawArrays");
        GLES20.glFinish();
        this.zzOC.eglSwapBuffers(this.zzOD, this.zzOF);
    }

    int zziv() {
        int zziw = zziw();
        this.zzOw = zziw;
        GLES20.glUseProgram(zziw);
        zzaC("useProgram");
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.zzOw, "aPosition");
        GLES20.glVertexAttribPointer(glGetAttribLocation, 3, 5126, false, 12, (Buffer) this.zzOz);
        zzaC("vertexAttribPointer");
        GLES20.glEnableVertexAttribArray(glGetAttribLocation);
        zzaC("enableVertexAttribArray");
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        zzaC("genTextures");
        int i = iArr[0];
        GLES20.glBindTexture(36197, i);
        zzaC("bindTextures");
        GLES20.glTexParameteri(36197, 10240, 9729);
        zzaC("texParameteri");
        GLES20.glTexParameteri(36197, 10241, 9729);
        zzaC("texParameteri");
        GLES20.glTexParameteri(36197, 10242, 33071);
        zzaC("texParameteri");
        GLES20.glTexParameteri(36197, 10243, 33071);
        zzaC("texParameteri");
        int glGetUniformLocation = GLES20.glGetUniformLocation(this.zzOw, "uVMat");
        this.zzOx = glGetUniformLocation;
        GLES20.glUniformMatrix3fv(glGetUniformLocation, 1, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}, 0);
        return i;
    }

    boolean zzix() {
        EGLConfig zziy;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.zzOC = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.zzOD = eglGetDisplay;
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            return false;
        }
        if (this.zzOC.eglInitialize(this.zzOD, new int[2]) && (zziy = zziy()) != null) {
            EGLContext eglCreateContext = this.zzOC.eglCreateContext(this.zzOD, zziy, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
            this.zzOE = eglCreateContext;
            if (eglCreateContext != null && eglCreateContext != EGL10.EGL_NO_CONTEXT) {
                EGLSurface eglCreateWindowSurface = this.zzOC.eglCreateWindowSurface(this.zzOD, zziy, this.zzOv, null);
                this.zzOF = eglCreateWindowSurface;
                if (eglCreateWindowSurface != null && eglCreateWindowSurface != EGL10.EGL_NO_SURFACE) {
                    EGL10 egl102 = this.zzOC;
                    EGLDisplay eGLDisplay = this.zzOD;
                    EGLSurface eGLSurface = this.zzOF;
                    return egl102.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.zzOE);
                }
            }
            return false;
        }
        return false;
    }

    public void zzk(int i, int i2) {
        synchronized (this.zzOB) {
            this.zzrN = i;
            this.zzrO = i2;
            this.zzOG = true;
            this.zzOB.notifyAll();
        }
    }
}
