package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzabd;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class zza {
    C0019zza zzaQA = null;
    protected int zzaQC;

    /* renamed from: com.google.android.gms.common.images.zza$zza  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0019zza {
        public final Uri uri;

        public C0019zza(Uri uri) {
            this.uri = uri;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C0019zza) {
                if (this == obj) {
                    return true;
                }
                return zzaa.equal(((C0019zza) obj).uri, this.uri);
            }
            return false;
        }

        public int hashCode() {
            return zzaa.hashCode(this.uri);
        }
    }

    /* loaded from: classes.dex */
    public static final class zzc extends zza {
        private WeakReference<ImageManager.OnImageLoadedListener> zzaQI;

        public boolean equals(Object obj) {
            if (obj instanceof zzc) {
                if (this == obj) {
                    return true;
                }
                zzc zzcVar = (zzc) obj;
                ImageManager.OnImageLoadedListener onImageLoadedListener = this.zzaQI.get();
                ImageManager.OnImageLoadedListener onImageLoadedListener2 = zzcVar.zzaQI.get();
                return onImageLoadedListener2 != null && onImageLoadedListener != null && zzaa.equal(onImageLoadedListener2, onImageLoadedListener) && zzaa.equal(zzcVar.zzaQA, this.zzaQA);
            }
            return false;
        }

        public int hashCode() {
            return zzaa.hashCode(this.zzaQA);
        }

        @Override // com.google.android.gms.common.images.zza
        protected void zza(Drawable drawable, boolean z, boolean z2, boolean z3) {
            ImageManager.OnImageLoadedListener onImageLoadedListener;
            if (z2 || (onImageLoadedListener = this.zzaQI.get()) == null) {
                return;
            }
            onImageLoadedListener.onImageLoaded(this.zzaQA.uri, drawable, z3);
        }
    }

    private Drawable zza(Context context, zzabd zzabdVar, int i) {
        return context.getResources().getDrawable(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(Context context, Bitmap bitmap, boolean z) {
        com.google.android.gms.common.internal.zzc.zzz(bitmap);
        zza(new BitmapDrawable(context.getResources(), bitmap), z, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(Context context, zzabd zzabdVar, boolean z) {
        int i = this.zzaQC;
        zza(i != 0 ? zza(context, zzabdVar, i) : null, z, false, false);
    }

    protected abstract void zza(Drawable drawable, boolean z, boolean z2, boolean z3);
}
