package com.google.android.music.art;

import android.graphics.Bitmap;
import android.os.Handler;
import android.support.v4.util.Pair;
import android.support.v4.util.SimpleArrayMap;
import android.util.Log;
import androidx.palette.graphics.Palette;
import com.google.android.music.art.ArtResolver;
import com.google.android.music.art.ManagedBitmapCache;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class ArtRequest {
    private static final Map<Integer, String> FIELD_NAMES;
    private static final boolean LOGV = ArtResolverFactory.LOGV;
    private static final Thread sCleanupThread;
    private static final AtomicInteger sInstanceCount;
    private static final SimpleArrayMap<Reference<? extends ArtRequest>, ManagedBitmapCache.ManagedBitmap> sRefToBitmapMap;
    private static final SimpleArrayMap<Reference<? extends ArtRequest>, List<Pair<String, Throwable>>> sRefToHistoryMap;
    private static final SimpleArrayMap<Reference<? extends ArtRequest>, Throwable> sRefToTraceMap;
    private static final ReferenceQueue<ArtRequest> sReferenceQueue;
    private StaticArtDescriptor mDefaultArtDescriptor;
    private final ArtDescriptor mDescriptor;
    private ArtResolver.RequestListener mListener;
    private Handler mOriginatingHandler;
    private final ArtPostProcessor mPostProcessor;
    private ManagedBitmapCache.ManagedBitmap mResultBitmap;
    private final Object mStateChangeLock = new Object();
    private volatile int mState = -1;
    private final Object mItemsLock = new Object();
    private final LinkedHashMap<ArtDescriptor, Boolean> mItems = Maps.newLinkedHashMap();
    private final SimpleArrayMap<ArtDescriptor, ItemType> mDescriptorToTypeMap = new SimpleArrayMap<>();
    private final AtomicInteger mReferences = new AtomicInteger(0);
    private final StateTransitionTracker mTransitionTracker = null;
    private int mObtainedItemCount = 0;
    private final PhantomReference<ArtRequest> mSelfRef = new PhantomReference<>(this, sReferenceQueue);
    private final Throwable mTrace = null;
    private final List<Pair<String, Throwable>> mHistory = null;

    /* loaded from: classes.dex */
    enum ItemType {
        URL,
        STATIC_ART
    }

    /* loaded from: classes.dex */
    private static final class StateTransitionTracker {
    }

    static {
        HashMap newHashMap = Maps.newHashMap();
        newHashMap.put(0, "NONE");
        newHashMap.put(11, "LOADING (TypeHandler start)");
        newHashMap.put(12, "LOADING, (Resolve start)");
        newHashMap.put(13, "LOADING (Finished)");
        newHashMap.put(20, "RENDERING (Load Task Created)");
        newHashMap.put(21, "RENDERING (Load Task Start)");
        newHashMap.put(22, "RENDERING (Rendering start)");
        newHashMap.put(30, "FINISHED");
        newHashMap.put(40, "ERROR_GENERIC");
        newHashMap.put(41, "ERROR_LOADING");
        newHashMap.put(42, "ERROR_RENDERING");
        newHashMap.put(60, "CANCELLED");
        newHashMap.put(70, "RELEASED");
        FIELD_NAMES = ImmutableMap.copyOf((Map) newHashMap);
        sInstanceCount = null;
        sRefToTraceMap = null;
        sRefToHistoryMap = null;
        BitmapCleanupThread bitmapCleanupThread = new BitmapCleanupThread();
        sCleanupThread = bitmapCleanupThread;
        bitmapCleanupThread.start();
        sReferenceQueue = new ReferenceQueue<>();
        sRefToBitmapMap = new SimpleArrayMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtRequest(ArtPostProcessor postProcessor, ArtDescriptor descriptor) {
        this.mPostProcessor = postProcessor;
        this.mDescriptor = descriptor;
        changeState(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean externalChangeState(int newState) {
        if (newState != 11 && newState != 12 && newState != 40 && newState != 41) {
            switch (newState) {
                case 20:
                case 21:
                case 22:
                    break;
                default:
                    throw new IllegalArgumentException("externalChangeState can only be used to change to certain substates of RENDERING, LOADING, or ERROR");
            }
        }
        return changeState(newState);
    }

    private boolean changeState(int newState) {
        synchronized (this.mStateChangeLock) {
            if (newState == this.mState) {
                return false;
            }
            if (newState < this.mState) {
                return false;
            }
            this.mState = newState;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Handler getOriginatingHandler() {
        return this.mOriginatingHandler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean finishedLoading() {
        return this.mState >= 13;
    }

    public boolean isInErrorState() {
        int i = this.mState;
        return i >= 40 && i <= 60;
    }

    public boolean isCancelled() {
        return this.mState == 60;
    }

    public void cancelRequest() {
        changeState(60);
        this.mListener = null;
    }

    public boolean isInFinalState() {
        return this.mState >= 30;
    }

    public boolean didRenderSuccessfully() {
        int i = this.mState;
        return i >= 30 && i < 40;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addRequiredDescriptor(ArtDescriptor descriptor, ItemType type) {
        Preconditions.checkState(this.mState >= 11, "Type handler should have started before adding items");
        Preconditions.checkNotNull(descriptor, "descriptor must not be null");
        synchronized (this.mItemsLock) {
            if (isCancelled()) {
                return;
            }
            this.mItems.put(descriptor, Boolean.FALSE);
            this.mDescriptorToTypeMap.put(descriptor, type);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyItemAvailable(ArtDescriptor descriptor) {
        int i = this.mState;
        if (i < 12 || i >= 13) {
            if (LOGV) {
                int i2 = this.mState;
                StringBuilder sb = new StringBuilder(97);
                sb.append("notifyItemAvailable called out of expected state. Current state=");
                sb.append(i2);
                sb.append(". Item change rejected");
                Log.v("ArtRequest", sb.toString());
                return;
            }
            return;
        }
        synchronized (this.mItemsLock) {
            if (this.mItems.get(descriptor) == Boolean.FALSE) {
                this.mItems.put(descriptor, Boolean.TRUE);
                this.mObtainedItemCount++;
                if (shouldStopLoadingLocked()) {
                    changeState(13);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyItemUnavailable(ArtDescriptor descriptor) {
        int i = this.mState;
        if ((i < 12 || i >= 13) && LOGV) {
            int i2 = this.mState;
            StringBuilder sb = new StringBuilder(99);
            sb.append("notifyItemUnavailable called out of expected state. Current state=");
            sb.append(i2);
            sb.append(". Item change rejected");
            Log.w("ArtRequest", sb.toString());
            return;
        }
        synchronized (this.mItemsLock) {
            this.mItems.remove(descriptor);
            this.mDescriptorToTypeMap.remove(descriptor);
            if (this.mObtainedItemCount == this.mItems.size()) {
                if (this.mItems.size() < this.mPostProcessor.getMinNeededImageCount(this.mDescriptor) && !this.mDescriptor.useDefaultIfMissing) {
                    changeState(41);
                } else {
                    changeState(13);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Pair<ArtDescriptor, ItemType>> getNeededItems() {
        ArrayList arrayList;
        synchronized (this.mItemsLock) {
            arrayList = new ArrayList();
            for (ArtDescriptor artDescriptor : this.mItems.keySet()) {
                arrayList.add(new Pair(artDescriptor, this.mDescriptorToTypeMap.get(artDescriptor)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Pair<ArtDescriptor, ItemType>> getAvailableItems() {
        ArrayList newArrayList = Lists.newArrayList();
        synchronized (this.mItemsLock) {
            for (Map.Entry<ArtDescriptor, Boolean> entry : this.mItems.entrySet()) {
                if (entry.getValue().booleanValue()) {
                    newArrayList.add(new Pair(entry.getKey(), this.mDescriptorToTypeMap.get(entry.getKey())));
                }
            }
        }
        return newArrayList;
    }

    public int getMinimumNeededItemCount() {
        return this.mPostProcessor.getMinNeededImageCount(this.mDescriptor);
    }

    public Palette getPalette() {
        ManagedBitmapCache.ManagedBitmap managedBitmap = this.mResultBitmap;
        if (managedBitmap == null) {
            return null;
        }
        return managedBitmap.getPalette();
    }

    private boolean shouldStopLoadingLocked() {
        int i = this.mState;
        boolean z = i == 20;
        boolean z2 = i == 60;
        if (z || z2) {
            return true;
        }
        int size = this.mItems.size();
        int i2 = this.mObtainedItemCount;
        return size == i2 || i2 >= this.mPostProcessor.getMaxNeededImageCount(this.mDescriptor);
    }

    public ArtDescriptor getDescriptor() {
        return this.mDescriptor;
    }

    public Bitmap getResultBitmap() {
        synchronized (this.mStateChangeLock) {
            if (didRenderSuccessfully()) {
                return this.mResultBitmap.getBitmap();
            }
            Log.e("ArtRequest", "getResultBitmap(): Asked for art before it was rendered.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtResolver.RequestListener getListener() {
        return this.mListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setListener(ArtResolver.RequestListener listener) {
        Preconditions.checkNotNull(listener, "listener must be non-null");
        Preconditions.checkState(this.mListener == null, "setListener() already called");
        boolean z = this.mState == 0;
        int i = this.mState;
        StringBuilder sb = new StringBuilder(40);
        sb.append("setListener called too late: ");
        sb.append(i);
        Preconditions.checkArgument(z, sb.toString());
        this.mListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCallbackHandler(Handler handler) {
        Preconditions.checkNotNull(handler, "handler must be non-null");
        Preconditions.checkNotNull(this.mListener, "setListener() must have been called");
        Preconditions.checkState(this.mOriginatingHandler == null, "setCallbackHandler() already called");
        boolean z = this.mState == 0;
        int i = this.mState;
        StringBuilder sb = new StringBuilder(49);
        sb.append("setCallbackHandler() called too late: ");
        sb.append(i);
        Preconditions.checkArgument(z, sb.toString());
        this.mOriginatingHandler = handler;
    }

    public int retain() {
        return retain(1);
    }

    public int retain(int count) {
        boolean z = count > 0;
        StringBuilder sb = new StringBuilder(39);
        sb.append("count must be positive, got ");
        sb.append(count);
        Preconditions.checkArgument(z, sb.toString());
        Preconditions.checkArgument(this.mState < 70, "ArtRequest already released");
        int addAndGet = this.mReferences.addAndGet(count);
        if (LOGV) {
            String valueOf = String.valueOf(this);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb2.append("retain count=");
            sb2.append(addAndGet);
            sb2.append(" ");
            sb2.append(valueOf);
            Log.v("ArtRequest", sb2.toString());
        }
        return addAndGet;
    }

    public int release() {
        return release(1);
    }

    public int release(int count) {
        int addAndGet = this.mReferences.addAndGet(-count);
        if (LOGV) {
            String valueOf = String.valueOf(this);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 35);
            sb.append("release countRemaining=");
            sb.append(addAndGet);
            sb.append(" ");
            sb.append(valueOf);
            Log.v("ArtRequest", sb.toString());
        }
        if (addAndGet == 0) {
            if (LOGV) {
                String valueOf2 = String.valueOf(this);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 18);
                sb2.append("Recycling request ");
                sb2.append(valueOf2);
                Log.v("ArtRequest", sb2.toString());
            }
            cleanupManagedBitmap(this.mSelfRef);
            this.mResultBitmap = null;
            this.mSelfRef.clear();
            changeState(70);
        }
        if (addAndGet < 0) {
            printHistory(this.mSelfRef);
            Log.wtf("ArtRequest", "ArtRequest now has negative reference count", new Throwable());
        }
        return addAndGet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cleanupManagedBitmap(Reference<? extends ArtRequest> ref) {
        ManagedBitmapCache.ManagedBitmap remove;
        synchronized (sRefToBitmapMap) {
            remove = sRefToBitmapMap.remove(ref);
        }
        if (remove != null) {
            remove.release();
        }
    }

    public String toString() {
        String sb;
        synchronized (this.mItemsLock) {
            int i = this.mState;
            String valueOf = String.valueOf(this.mDescriptor);
            String valueOf2 = String.valueOf(this.mItems);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 53 + String.valueOf(valueOf2).length());
            sb2.append("ArtRequest{mState=");
            sb2.append(i);
            sb2.append(", mDescriptor=");
            sb2.append(valueOf);
            sb2.append(", mItems=");
            sb2.append(valueOf2);
            sb2.append('}');
            sb = sb2.toString();
        }
        return sb;
    }

    protected void finalize() throws Throwable {
    }

    private static void printHistory(Reference<? extends ArtRequest> ref) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtPostProcessor getPostProcessor() {
        return this.mPostProcessor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StaticArtDescriptor getDefaultArtDescriptor() {
        return this.mDefaultArtDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDefaultArtDescriptor(StaticArtDescriptor descriptor) {
        this.mDefaultArtDescriptor = descriptor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtDescriptor findMatchingRequiredDescriptor(String url) {
        synchronized (this.mItemsLock) {
            int size = this.mDescriptorToTypeMap.size();
            for (int i = 0; i < size; i++) {
                ArtDescriptor keyAt = this.mDescriptorToTypeMap.keyAt(i);
                if (this.mDescriptorToTypeMap.get(keyAt) == ItemType.URL && keyAt.identifier.equals(url)) {
                    return keyAt;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setResultBitmap(ManagedBitmapCache.ManagedBitmap result) {
        synchronized (this.mStateChangeLock) {
            if (changeState(result != null ? 30 : 42)) {
                if (result != null) {
                    synchronized (sRefToBitmapMap) {
                        sRefToBitmapMap.put(this.mSelfRef, result);
                    }
                }
                this.mResultBitmap = result;
            } else if (result != null) {
                result.release();
            }
        }
    }

    /* loaded from: classes.dex */
    private static class BitmapCleanupThread extends Thread {
        private BitmapCleanupThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ArtRequest.cleanupManagedBitmap(ArtRequest.sReferenceQueue.remove());
                    Log.wtf("ArtRequest", "Leaked ArtRequest bitmap!");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
