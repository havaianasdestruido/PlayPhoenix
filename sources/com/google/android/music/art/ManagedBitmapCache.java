package com.google.android.music.art;

import android.graphics.Bitmap;
import android.support.v4.util.Pair;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ArtDescriptor;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ManagedBitmapCache implements InternalBitmapProvider {
    static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_RESOLVER);
    private final int mMaxSizeBytes;
    private final ReferenceQueueThread mQueueThread;
    private int mUncachedBitmapBytes;
    private final ReferenceQueue<Bitmap> mUncachedBitmapQueue;
    private final Set<WeakReference<Bitmap>> mUncachedBitmaps;
    private final ActiveArtMap mActiveArt = new ActiveArtMap();
    private boolean mPoolUnusedBitmaps = true;
    private final Map<ArtDescriptor, ArtDescriptor> mDescriptorAliases = new HashMap();
    private final UnusedArtCache mUnusedArt = new UnusedArtCache();

    public static ManagedBitmapCache createInstance(int maxSizeBytes) {
        ManagedBitmapCache managedBitmapCache = new ManagedBitmapCache(maxSizeBytes);
        ReferenceQueueThread referenceQueueThread = managedBitmapCache.mQueueThread;
        if (referenceQueueThread != null) {
            referenceQueueThread.start();
        }
        return managedBitmapCache;
    }

    private ManagedBitmapCache(int maxSizeBytes) {
        this.mMaxSizeBytes = maxSizeBytes;
        resizeUnusedArt();
        this.mUncachedBitmaps = null;
        this.mUncachedBitmapQueue = null;
        this.mQueueThread = null;
    }

    public synchronized ManagedBitmap getManagedBitmapAndRetain(ArtDescriptor descriptor) {
        ArtDescriptor resolveAlias;
        resolveAlias = resolveAlias(descriptor);
        return getManagedBitmapAndRetain(resolveAlias.artType, resolveAlias.identifier, resolveAlias.aspectRatio, resolveAlias.width, resolveAlias.sizeHandling);
    }

    private ArtDescriptor resolveAlias(ArtDescriptor descriptor) {
        ArtDescriptor artDescriptor = this.mDescriptorAliases.get(descriptor);
        return artDescriptor == null ? descriptor : artDescriptor;
    }

    private ManagedBitmap getManagedBitmapAndRetain(ArtType artType, Object identifier, float aspectRatio, int width, ArtDescriptor.SizeHandling sizeHandling) {
        Set<ManagedBitmap> set;
        if (LOGV) {
            String valueOf = String.valueOf(identifier);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("getManagedBitmapAndRetain: ");
            sb.append(valueOf);
            Log.v("ManagedBitmapCache", sb.toString());
        }
        ManagedBitmapKey managedBitmapKey = new ManagedBitmapKey(artType, aspectRatio, identifier);
        ManagedBitmap managedBitmap = null;
        boolean z = false;
        int round = Math.round(aspectRatio * width);
        Set<ManagedBitmap> set2 = this.mActiveArt.get(managedBitmapKey);
        if (set2 != null) {
            managedBitmap = findCandidate(width, round, sizeHandling, set2);
        }
        if (managedBitmap == null && (set = this.mUnusedArt.get(managedBitmapKey)) != null && (managedBitmap = findCandidate(width, round, sizeHandling, set)) != null) {
            z = true;
        }
        if (managedBitmap == null) {
            if (LOGV) {
                Log.v("ManagedBitmapCache", "Cached art not suitable");
            }
        } else {
            managedBitmap.retain();
            if (z) {
                moveUnusedToUncached(managedBitmap);
                moveUncachedToActive(managedBitmapKey, managedBitmap);
                resizeUnusedArt();
            }
        }
        return managedBitmap;
    }

    private static ManagedBitmap findCandidate(int width, int height, ArtDescriptor.SizeHandling sizeHandling, Set<ManagedBitmap> candidates) {
        for (ManagedBitmap managedBitmap : candidates) {
            float f = width;
            boolean z = sizeHandling.checkSizeAcceptable(f, (float) managedBitmap.mBitmap.getWidth()) && sizeHandling.checkSizeAcceptable((float) height, (float) managedBitmap.mBitmap.getHeight());
            if (!z) {
                if (sizeHandling.checkSizeAcceptable(f, managedBitmap.requestedWidth) && sizeHandling.checkSizeAcceptable(height, managedBitmap.requestedHeight)) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
            }
            if (z) {
                if (LOGV) {
                    Log.v("ManagedBitmapCache", String.format("Found suitable cached art!  Requested %dx%d, obtained %dx%d", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(managedBitmap.mBitmap.getWidth()), Integer.valueOf(managedBitmap.mBitmap.getHeight())));
                    return managedBitmap;
                }
                return managedBitmap;
            }
        }
        return null;
    }

    private void moveUnusedToUncached(ManagedBitmap managedBitmap) {
        this.mUnusedArt.remove(managedBitmap);
        this.mUncachedBitmapBytes += ManagedBitmapUtils.getManagedBitmapByteCount(managedBitmap);
        resizeUnusedArt();
    }

    private void moveUncachedToActive(ManagedBitmapKey key, ManagedBitmap managedBitmap) {
        this.mActiveArt.putManagedBitmap(key, managedBitmap);
        this.mUncachedBitmapBytes -= ManagedBitmapUtils.getManagedBitmapByteCount(managedBitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveActiveToUncached(ManagedBitmap managedBitmap) {
        ManagedBitmapKey managedBitmapKey = new ManagedBitmapKey(managedBitmap.mDescriptor);
        if (LOGV) {
            String valueOf = String.valueOf(managedBitmap);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb.append("moveActiveBitmapToUnused: ");
            sb.append(valueOf);
            Log.v("ManagedBitmapCache", sb.toString());
        }
        this.mActiveArt.removeManagedBitmap(managedBitmapKey, managedBitmap);
        this.mUncachedBitmapBytes += ManagedBitmapUtils.getManagedBitmapByteCount(managedBitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveUncachedToUnused(ManagedBitmapKey key, ManagedBitmap managedBitmap) {
        this.mUncachedBitmapBytes -= ManagedBitmapUtils.getManagedBitmapByteCount(managedBitmap);
        resizeUnusedArt();
        if (this.mPoolUnusedBitmaps) {
            this.mUnusedArt.put(key, managedBitmap);
        }
    }

    public synchronized int getSizeBytes() {
        return this.mUncachedBitmapBytes + this.mActiveArt.getSizeBytes() + this.mUnusedArt.getSizeBytes();
    }

    public synchronized ManagedBitmap cacheAndRetainBitmap(ArtDescriptor descriptor, Bitmap bitmap, Palette palette) {
        ManagedBitmap managedBitmap;
        ArtDescriptor resolveAlias = resolveAlias(descriptor);
        managedBitmap = new ManagedBitmap(this, bitmap, resolveAlias, resolveAlias.width, resolveAlias.height, palette, null);
        managedBitmap.retain();
        moveUncachedToActive(new ManagedBitmapKey(resolveAlias), managedBitmap);
        return managedBitmap;
    }

    public synchronized Bitmap obtainBitmap(ArtDescriptor descriptor, Bitmap.Config config) {
        return obtainBitmap(descriptor.width, descriptor.height, config);
    }

    @Override // com.google.android.music.art.InternalBitmapProvider
    public synchronized Bitmap obtainBitmap(int width, int height, Bitmap.Config config) {
        Bitmap createBitmap;
        if (width <= 0 || height <= 0) {
            StringBuilder sb = new StringBuilder(57);
            sb.append("width and height must be > 0, got ");
            sb.append(width);
            sb.append("x");
            sb.append(height);
            ManagedBitmapUtils.throwRuntimeException(sb.toString());
        }
        int bytesPerPixel = width * height * bytesPerPixel(config);
        if (getFreeSpace() >= bytesPerPixel) {
            if (LOGV) {
                Log.v("ManagedBitmapCache", "obtainBitmap: enough space free, creating new bitmap");
            }
            createBitmap = Bitmap.createBitmap(width, height, config);
        } else {
            ManagedBitmap unusedBitmap = this.mUnusedArt.getUnusedBitmap(width, height, config);
            if (unusedBitmap != null) {
                if (LOGV) {
                    String valueOf = String.valueOf(unusedBitmap);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 27);
                    sb2.append("obtainBitmap: found unused ");
                    sb2.append(valueOf);
                    Log.v("ManagedBitmapCache", sb2.toString());
                }
                createBitmap = unusedBitmap.mBitmap;
            } else {
                this.mUnusedArt.makeRoomFor(bytesPerPixel - getFreeSpace());
                if (getFreeSpace() >= bytesPerPixel) {
                    if (LOGV) {
                        Log.v("ManagedBitmapCache", "obtainBitmap: enough space free after evicting, creating new bitmap");
                    }
                    createBitmap = Bitmap.createBitmap(width, height, config);
                } else {
                    createBitmap = Bitmap.createBitmap(width, height, config);
                }
            }
        }
        if (createBitmap != null) {
            this.mUncachedBitmapBytes += ManagedBitmapUtils.getBitmapByteCount(createBitmap);
        }
        return createBitmap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.art.ManagedBitmapCache$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$Config;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            $SwitchMap$android$graphics$Bitmap$Config = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_4444.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_8888.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGB_565.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    private static int bytesPerPixel(Bitmap.Config config) {
        int i = AnonymousClass1.$SwitchMap$android$graphics$Bitmap$Config[config.ordinal()];
        if (i != 1) {
            return (i == 2 || i == 4) ? 2 : 4;
        }
        return 1;
    }

    private int getFreeSpace() {
        return this.mMaxSizeBytes - getSizeBytes();
    }

    public synchronized void setPoolUnusedBitmaps(boolean enabled) {
        if (this.mPoolUnusedBitmaps == enabled) {
            return;
        }
        this.mPoolUnusedBitmaps = enabled;
        resizeUnusedArt();
        this.mDescriptorAliases.clear();
    }

    @Override // com.google.android.music.art.InternalBitmapProvider
    public synchronized void returnBitmap(Bitmap bitmap) {
        DummyArtDescriptor dummyArtDescriptor = new DummyArtDescriptor();
        moveUncachedToUnused(new ManagedBitmapKey(dummyArtDescriptor), new ManagedBitmap(this, bitmap, dummyArtDescriptor, bitmap.getWidth(), bitmap.getHeight(), null, null));
    }

    public synchronized void trackExternalBitmap(Bitmap bitmap) {
        int bitmapByteCount = ManagedBitmapUtils.getBitmapByteCount(bitmap);
        if (bitmapByteCount > getFreeSpace()) {
            this.mUnusedArt.makeRoomFor(bitmapByteCount - getFreeSpace());
        }
        this.mUncachedBitmapBytes += bitmapByteCount;
    }

    /* loaded from: classes.dex */
    private static class DummyArtDescriptor extends ArtDescriptor<Object> {
        public DummyArtDescriptor() {
            super(ArtType.RAW_URL, ArtDescriptor.SizeHandling.SLOPPY, 0, 1.0f, new Object(), false);
        }

        @Override // com.google.android.music.art.ArtDescriptor
        public boolean equals(Object o) {
            return this == o;
        }

        @Override // com.google.android.music.art.ArtDescriptor
        public int hashCode() {
            return this.identifier.hashCode();
        }
    }

    public synchronized void aliasArtDescriptor(ArtDescriptor original, ArtDescriptor alias) {
        if (original.equals(alias)) {
            if (LOGV) {
                String valueOf = String.valueOf(original);
                String valueOf2 = String.valueOf(alias);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 63 + String.valueOf(valueOf2).length());
                sb.append("Tried to alias descriptor with its equivalent, original=");
                sb.append(valueOf);
                sb.append(" alias=");
                sb.append(valueOf2);
                Log.e("ManagedBitmapCache", sb.toString());
            }
        } else {
            this.mDescriptorAliases.put(alias, original);
        }
    }

    private void resizeUnusedArt() {
        if (this.mPoolUnusedBitmaps) {
            int sizeBytes = (this.mMaxSizeBytes - this.mActiveArt.getSizeBytes()) - this.mUncachedBitmapBytes;
            if (sizeBytes < 0) {
                sizeBytes = 0;
            }
            this.mUnusedArt.setMaxSize(sizeBytes);
            return;
        }
        this.mUnusedArt.setMaxSize(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class ManagedBitmap {
        private Bitmap mBitmap;
        private final Throwable mCreatedAt;
        private ArtDescriptor mDescriptor;
        private final List<Pair<String, Throwable>> mHistory;
        private Palette mPalette;
        private final AtomicInteger mReferenceCount;
        public final int requestedHeight;
        public final int requestedWidth;

        /* synthetic */ ManagedBitmap(ManagedBitmapCache managedBitmapCache, Bitmap bitmap, ArtDescriptor artDescriptor, int i, int i2, Palette palette, AnonymousClass1 anonymousClass1) {
            this(bitmap, artDescriptor, i, i2, palette);
        }

        private ManagedBitmap(Bitmap bitmap, ArtDescriptor descriptor, int requestedWidth, int requestedHeight, Palette palette) {
            this.mReferenceCount = new AtomicInteger(0);
            this.mBitmap = bitmap;
            this.mDescriptor = descriptor;
            this.requestedWidth = requestedWidth;
            this.requestedHeight = requestedHeight;
            this.mPalette = palette;
            this.mCreatedAt = null;
            this.mHistory = null;
        }

        public void retain() {
            retain(1);
        }

        public void retain(int count) {
            this.mReferenceCount.addAndGet(count);
        }

        public boolean release() {
            boolean z;
            synchronized (ManagedBitmapCache.this) {
                int decrementAndGet = this.mReferenceCount.decrementAndGet();
                if (decrementAndGet < 0) {
                    ManagedBitmapUtils.throwRuntimeException("Negative reference count in ManagedBitmap");
                } else if (decrementAndGet == 0) {
                    ManagedBitmapCache.this.moveActiveToUncached(this);
                    ManagedBitmapCache.this.moveUncachedToUnused(new ManagedBitmapKey(this.mDescriptor), this);
                }
                z = decrementAndGet == 0;
            }
            return z;
        }

        public ArtDescriptor getDescriptor() {
            return this.mDescriptor;
        }

        public Bitmap getBitmap() {
            return this.mBitmap;
        }

        public Palette getPalette() {
            return this.mPalette;
        }

        protected void finalize() throws Throwable {
        }

        public void dispose() {
            this.mBitmap = null;
            this.mDescriptor = null;
            this.mPalette = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ReferenceQueueThread extends Thread {
        /* synthetic */ ManagedBitmapCache this$0 = null;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.this$0.mUncachedBitmapQueue.remove();
                ManagedBitmapUtils.throwRuntimeException("Leaked Bitmap!");
            } catch (InterruptedException e) {
            }
        }
    }
}
