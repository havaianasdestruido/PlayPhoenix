package com.google.android.music.art;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.support.v4.util.Pair;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.android.music.utils.IOUtils;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SourceBitmapCreator {
    private static final boolean LOGV = ArtResolverImpl.LOGV;
    private final ManagedBitmapCache mBitmapCache;
    private final Context mContext;
    private final ArtRequestItemLoader mFileDescriptorLoader;
    private final Paint mRemoveAlphaPaint;
    private final float mShrinkBitmapMemorySavingsThreshold;
    private final boolean mShrinkBitmaps;
    private final ThreadLocal<byte[]> mBitmapDecodingStorage = new ThreadLocal<byte[]>(this) { // from class: com.google.android.music.art.SourceBitmapCreator.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public byte[] initialValue() {
            return new byte[16384];
        }
    };
    private final Paint mShrinkBitmapPaint = new Paint(2);

    public SourceBitmapCreator(Context context, ManagedBitmapCache bitmapCache, ArtRequestItemLoader artRequestItemLoader) {
        float f;
        this.mContext = context;
        this.mBitmapCache = bitmapCache;
        Paint paint = new Paint();
        this.mRemoveAlphaPaint = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.mFileDescriptorLoader = artRequestItemLoader;
        boolean z = Gservices.getBoolean(context.getContentResolver(), "music_shrink_bitmaps_when_possible", true);
        this.mShrinkBitmaps = z;
        if (z) {
            f = Gservices.getFloat(context.getContentResolver(), "music_shrink_bitmap_memory_savings_threshold", 0.9f);
            if (f < 0.0f || f > 1.0f) {
                Log.e("SourceBitmapCreator", "Got invalid value for music_shrink_bitmap_memory_savings_threshold from GServices.  Using default");
                f = 0.9f;
            }
        } else {
            f = 0.0f;
        }
        this.mShrinkBitmapMemorySavingsThreshold = f;
    }

    public List<ManagedBitmapCache.ManagedBitmap> getBitmaps(ArtRequest request) {
        if (!request.finishedLoading()) {
            String valueOf = String.valueOf(request);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
            sb.append("ArtRequest not finished loading yet: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        } else if (request.isInFinalState()) {
            return Collections.emptyList();
        } else {
            List<ManagedBitmapCache.ManagedBitmap> sourceBitmapsHelper = getSourceBitmapsHelper(request);
            try {
                int minimumNeededItemCount = request.getMinimumNeededItemCount();
                if (sourceBitmapsHelper.size() < minimumNeededItemCount) {
                    if (request.getDescriptor().useDefaultIfMissing) {
                        ManagedBitmapCache.ManagedBitmap staticManagedBitmapAndRetain = getStaticManagedBitmapAndRetain(request);
                        if (staticManagedBitmapAndRetain == null) {
                            request.externalChangeState(41);
                        } else {
                            ArrayList arrayList = new ArrayList(sourceBitmapsHelper);
                            while (arrayList.size() < minimumNeededItemCount) {
                                arrayList.add(staticManagedBitmapAndRetain);
                                staticManagedBitmapAndRetain.retain();
                            }
                            staticManagedBitmapAndRetain.release();
                            return arrayList;
                        }
                    } else {
                        request.externalChangeState(41);
                    }
                    List<ManagedBitmapCache.ManagedBitmap> emptyList = Collections.emptyList();
                    releaseBitmaps(sourceBitmapsHelper);
                    return emptyList;
                }
                return sourceBitmapsHelper;
            } catch (Throwable th) {
                if (0 == 0) {
                    releaseBitmaps(sourceBitmapsHelper);
                }
                throw th;
            }
        }
    }

    private ManagedBitmapCache.ManagedBitmap getStaticManagedBitmapAndRetain(ArtRequest request) {
        StaticArtDescriptor defaultArtDescriptor = request.getDefaultArtDescriptor();
        Bitmap bitmap = null;
        if (defaultArtDescriptor == null || ((Integer) defaultArtDescriptor.identifier).intValue() == -1) {
            return null;
        }
        ManagedBitmapCache.ManagedBitmap managedBitmapAndRetain = this.mBitmapCache.getManagedBitmapAndRetain(defaultArtDescriptor);
        if (managedBitmapAndRetain == null) {
            try {
                bitmap = loadBitmap(Integer.valueOf(StaticArt.getResourceId(((Integer) defaultArtDescriptor.identifier).intValue())), defaultArtDescriptor.width, defaultArtDescriptor.height, defaultArtDescriptor.config);
            } catch (IOException e) {
                Log.e("SourceBitmapCreator", "Error loading static art");
            }
            if (bitmap != null) {
                return this.mBitmapCache.cacheAndRetainBitmap(defaultArtDescriptor, bitmap, PaletteUtil.generatePaletteFromBitmap(bitmap));
            }
            return managedBitmapAndRetain;
        }
        return managedBitmapAndRetain;
    }

    private List<ManagedBitmapCache.ManagedBitmap> getSourceBitmapsHelper(ArtRequest request) {
        List<Pair<ArtDescriptor, ArtRequest.ItemType>> availableItems = request.getAvailableItems();
        ArrayList arrayList = new ArrayList(availableItems.size());
        ArtDescriptor descriptor = request.getDescriptor();
        int i = descriptor.width;
        int i2 = descriptor.height;
        try {
        } catch (Throwable th) {
            releaseBitmaps(arrayList);
            return Collections.emptyList();
        }
        for (Pair<ArtDescriptor, ArtRequest.ItemType> pair : availableItems) {
            if (request.isInFinalState()) {
                break;
            }
            ArtDescriptor artDescriptor = pair.first;
            ArtRequest.ItemType itemType = pair.second;
            ManagedBitmapCache.ManagedBitmap managedBitmapAndRetain = this.mBitmapCache.getManagedBitmapAndRetain(artDescriptor);
            if (managedBitmapAndRetain != null) {
                arrayList.add(managedBitmapAndRetain);
            } else {
                Bitmap bitmap = null;
                int i3 = AnonymousClass2.$SwitchMap$com$google$android$music$art$ArtRequest$ItemType[itemType.ordinal()];
                if (i3 == 1) {
                    String str = (String) artDescriptor.identifier;
                    ParcelFileDescriptor fileDescriptorForUrl = this.mFileDescriptorLoader.getFileDescriptorForUrl(str, i);
                    if (fileDescriptorForUrl != null) {
                        bitmap = getBitmapForFileDescriptor(fileDescriptorForUrl, i, i2, str, artDescriptor.config);
                    }
                } else {
                    if (i3 == 2) {
                        int intValue = ((Integer) artDescriptor.identifier).intValue();
                        try {
                            bitmap = loadBitmap(Integer.valueOf(StaticArt.getResourceId(intValue)), i, i2, artDescriptor.config);
                        } catch (IOException e) {
                            StringBuilder sb = new StringBuilder(47);
                            sb.append("Could not get bitmap for static art=");
                            sb.append(intValue);
                            Log.e("SourceBitmapCreator", sb.toString());
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                    releaseBitmaps(arrayList);
                    return Collections.emptyList();
                }
                if (bitmap != null) {
                    ManagedBitmapCache.ManagedBitmap cacheAndRetainBitmap = this.mBitmapCache.cacheAndRetainBitmap(artDescriptor, bitmap, PaletteUtil.generatePaletteFromBitmap(bitmap));
                    if (cacheAndRetainBitmap == null) {
                        String valueOf = String.valueOf(descriptor);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 37);
                        sb2.append("Error caching bitmap! ArtDescriptor: ");
                        sb2.append(valueOf);
                        Log.wtf("SourceBitmapCreator", sb2.toString());
                    } else {
                        arrayList.add(cacheAndRetainBitmap);
                    }
                } else {
                    String valueOf2 = String.valueOf(artDescriptor);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 37);
                    sb3.append("Error loading bitmap from file! item=");
                    sb3.append(valueOf2);
                    Log.e("SourceBitmapCreator", sb3.toString());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.art.SourceBitmapCreator$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$art$ArtRequest$ItemType;

        static {
            int[] iArr = new int[ArtRequest.ItemType.values().length];
            $SwitchMap$com$google$android$music$art$ArtRequest$ItemType = iArr;
            try {
                iArr[ArtRequest.ItemType.URL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtRequest$ItemType[ArtRequest.ItemType.STATIC_ART.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private static void releaseBitmaps(List<ManagedBitmapCache.ManagedBitmap> bitmaps) {
        for (ManagedBitmapCache.ManagedBitmap managedBitmap : bitmaps) {
            managedBitmap.release();
        }
        bitmaps.clear();
    }

    private Bitmap loadBitmap(Object identifier, int w, int h, Bitmap.Config config) throws IOException {
        Bitmap loadAlphaBitmap;
        long currentTimeMillis = System.currentTimeMillis();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = config;
        int i = 1;
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        options.inTempStorage = this.mBitmapDecodingStorage.get();
        try {
            try {
                decodeIdentifier(identifier, options);
                if (options.outWidth > 0 && options.outHeight > 0) {
                    if (Gservices.getBoolean(this.mContext.getContentResolver(), "music_skip_wbmp_images_before_lmp_mr1", true) && Build.VERSION.SDK_INT < 22 && "image/vnd.wap.wbmp".equals(options.outMimeType)) {
                        if (options.inBitmap != null) {
                            this.mBitmapCache.returnBitmap(options.inBitmap);
                        }
                        return null;
                    }
                    options.inJustDecodeBounds = false;
                    options.inMutable = true;
                    if (Build.VERSION.SDK_INT >= 19) {
                        int i2 = options.outWidth >> 1;
                        for (int i3 = options.outHeight >> 1; i2 > w && i3 > h; i3 >>= 1) {
                            i <<= 1;
                            i2 >>= 1;
                        }
                    }
                    options.inSampleSize = i;
                    float f = i;
                    options.inBitmap = this.mBitmapCache.obtainBitmap((int) Math.ceil(options.outWidth / f), (int) Math.ceil(options.outHeight / f), config);
                    if (options.inBitmap == null) {
                        Log.wtf("SourceBitmapCreator", "Failed to get bitmap from obtainBitmap()", new Throwable());
                        if (options.inBitmap != null) {
                            this.mBitmapCache.returnBitmap(options.inBitmap);
                        }
                        return null;
                    }
                    try {
                        loadAlphaBitmap = decodeIdentifier(identifier, options);
                    } catch (IllegalArgumentException e) {
                        loadAlphaBitmap = loadAlphaBitmap(identifier, options, config);
                    }
                    if (LOGV) {
                        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                        StringBuilder sb = new StringBuilder(51);
                        sb.append("Took ");
                        sb.append(currentTimeMillis2);
                        sb.append("ms to load original bitmap");
                        Log.v("SourceBitmapCreator", sb.toString());
                    }
                    if (loadAlphaBitmap != null && this.mShrinkBitmaps) {
                        loadAlphaBitmap = tryShrinkingBitmap(loadAlphaBitmap, w, h, config);
                    }
                    if (loadAlphaBitmap == null && options.inBitmap != null) {
                        this.mBitmapCache.returnBitmap(options.inBitmap);
                    }
                    return loadAlphaBitmap;
                }
                if (options.inBitmap != null) {
                    this.mBitmapCache.returnBitmap(options.inBitmap);
                }
                return null;
            } catch (Exception e2) {
                if (e2 instanceof IOException) {
                    throw e2;
                }
                throw new RuntimeException(e2);
            }
        } catch (Throwable th) {
            if (0 == 0 && options.inBitmap != null) {
                this.mBitmapCache.returnBitmap(options.inBitmap);
            }
            throw th;
        }
    }

    private Bitmap tryShrinkingBitmap(Bitmap bitmap, int requestedWidth, int requestedHeight, Bitmap.Config requestedConfig) {
        int i;
        int i2;
        long j;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= requestedWidth || height <= requestedHeight) {
            if (LOGV) {
                Log.v("SourceBitmapCreator", String.format("Not shrinking bitmap %dx%d, requested=%dx%d", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(requestedWidth), Integer.valueOf(requestedHeight)));
            }
            return bitmap;
        }
        if (requestedHeight * width >= requestedWidth * height) {
            i2 = (width * requestedHeight) / height;
            i = requestedHeight;
        } else {
            i = (height * requestedWidth) / width;
            i2 = requestedWidth;
        }
        if ((i2 * i) / (width * height) > this.mShrinkBitmapMemorySavingsThreshold) {
            if (LOGV) {
                Log.v("SourceBitmapCreator", String.format("Not shrinking bitmap %dx%d, requested=%dx%d", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(requestedWidth), Integer.valueOf(requestedHeight)));
            }
            return bitmap;
        } else if (i2 == 0 || i == 0) {
            return bitmap;
        } else {
            if (LOGV) {
                j = System.currentTimeMillis();
            } else {
                j = 0;
            }
            if (LOGV) {
                StringBuilder sb = new StringBuilder(72);
                sb.append("Shrinking bitmap from ");
                sb.append(width);
                sb.append("x");
                sb.append(height);
                sb.append(" to ");
                sb.append(i2);
                sb.append("x");
                sb.append(i);
                Log.v("SourceBitmapCreator", sb.toString());
            }
            Bitmap obtainBitmap = this.mBitmapCache.obtainBitmap(i2, i, requestedConfig);
            if (obtainBitmap == null) {
                return bitmap;
            }
            new Canvas(obtainBitmap).drawBitmap(bitmap, new Rect(0, 0, width, height), new Rect(0, 0, i2, i), this.mShrinkBitmapPaint);
            this.mBitmapCache.returnBitmap(bitmap);
            if (LOGV) {
                long currentTimeMillis = System.currentTimeMillis() - j;
                StringBuilder sb2 = new StringBuilder(44);
                sb2.append("Took ");
                sb2.append(currentTimeMillis);
                sb2.append("ms to shrink bitmap");
                Log.v("SourceBitmapCreator", sb2.toString());
            }
            return obtainBitmap;
        }
    }

    private Bitmap decodeIdentifier(Object identifier, BitmapFactory.Options options) {
        if (identifier instanceof FileDescriptor) {
            return BitmapFactory.decodeFileDescriptor((FileDescriptor) identifier, null, options);
        }
        if (identifier instanceof Integer) {
            return BitmapFactory.decodeResource(this.mContext.getResources(), ((Integer) identifier).intValue(), options);
        }
        throw new IllegalArgumentException();
    }

    private Bitmap getBitmapForFileDescriptor(ParcelFileDescriptor fd, int width, int height, String url, Bitmap.Config config) {
        try {
            return loadBitmap(fd.getFileDescriptor(), width, height, config);
        } catch (IOException e) {
            ParcelFileDescriptor fileDescriptorForUrl = this.mFileDescriptorLoader.getFileDescriptorForUrl(url, width);
            if (!IOUtils.isParcelFileDescriptorValid(fileDescriptorForUrl)) {
                if (LOGV) {
                    String valueOf = String.valueOf(url);
                    Log.w("SourceBitmapCreator", valueOf.length() != 0 ? "Failed to synchronously obtain file descriptor for ".concat(valueOf) : new String("Failed to synchronously obtain file descriptor for "));
                }
                return null;
            }
            try {
                return loadBitmap(fileDescriptorForUrl.getFileDescriptor(), width, height, config);
            } catch (IOException e2) {
                String valueOf2 = String.valueOf(url);
                Log.e("SourceBitmapCreator", valueOf2.length() != 0 ? "Could not get bitmap from loadBitmap.  url=".concat(valueOf2) : new String("Could not get bitmap from loadBitmap.  url="));
                return null;
            }
        }
    }

    private Bitmap loadAlphaBitmap(Object identifier, BitmapFactory.Options options, Bitmap.Config config) {
        Bitmap bitmap = options.inBitmap;
        options.inBitmap = null;
        try {
            Bitmap decodeIdentifier = decodeIdentifier(identifier, options);
            if (decodeIdentifier == null) {
                decodeIdentifier = null;
            } else {
                this.mBitmapCache.trackExternalBitmap(decodeIdentifier);
                if (decodeIdentifier.getConfig() == config) {
                    this.mBitmapCache.returnBitmap(bitmap);
                } else {
                    Canvas canvas = new Canvas(bitmap);
                    canvas.drawColor(-1);
                    canvas.drawBitmap(decodeIdentifier, 0.0f, 0.0f, this.mRemoveAlphaPaint);
                    this.mBitmapCache.returnBitmap(decodeIdentifier);
                    decodeIdentifier = bitmap;
                }
            }
            if (decodeIdentifier == null) {
            }
            return decodeIdentifier;
        } finally {
            this.mBitmapCache.returnBitmap(bitmap);
        }
    }

    public void clearCache() {
        StaticArt.clearCache();
    }
}
