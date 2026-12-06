package com.google.android.music.ui.common;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.keepon.models.KeepOnToggleResult;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.keepon.KeepOnPhoneUserInterfaceHelper;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class KeepOnView extends View implements View.OnClickListener {
    private static int sArcColor = -1;
    private static int sArcColorPaused = -1;
    private static SharedResources sMediumSharedResources;
    private static SharedResources sSmallSharedResources;
    private Paint mArcPaint;
    private RectF mArcRect;
    private KeepOnCallback mCallback;
    private NetworkPolicyMonitor.DownloadabilityChangeListener mDownloadabilityChangedListener;
    private boolean mInformationalOnly;
    private KeepOnManager.ItemState mItemState;
    private KeepOnManager.ItemStateChangedListener mItemStateChangedListener;
    private KeepOnManager mKeepOnManager;
    private KeepOnPhoneUserInterfaceHelper mKeepOnPhoneUserInterfaceHelper;
    private final NetworkPolicyMonitor mNetworkPolicyMonitor;
    private int mResourceSize;
    private SongList mSongList;
    private ValueAnimator mUnwindAnimator;

    /* loaded from: classes2.dex */
    public interface KeepOnCallback {
        void onKeepOnStatusChanged(KeepOnManager.ItemState itemState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class KeepOnUpdateViewAnimatorUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private KeepOnUpdateViewAnimatorUpdateListener() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animator) {
            KeepOnView.this.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class KeepOnViewAnimatorListener implements Animator.AnimatorListener {
        private KeepOnViewAnimatorListener() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            KeepOnView.this.mUnwindAnimator = null;
            KeepOnView.this.invalidate();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            KeepOnView.this.mUnwindAnimator = null;
            KeepOnView.this.invalidate();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class KeepOnViewQueryItemStateCallback implements KeepOnManager.QueryItemStateCallback {
        private KeepOnViewQueryItemStateCallback() {
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.QueryItemStateCallback
        public void onSuccess(SongList songList, KeepOnManager.ItemState itemState) {
            if (songList == KeepOnView.this.mSongList) {
                KeepOnView.this.setItemState(itemState);
            } else {
                Log.w("KeepOnView", String.format("Ignoring KeepOnViewQueryItemStateCallback ItemState change for %s. Event was associated with a previously bound SongList", songList));
            }
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.QueryItemStateCallback
        public void onError(Throwable throwable) {
        }
    }

    /* loaded from: classes2.dex */
    private class KeepOnViewToggleCallback implements KeepOnManager.ToggleCallback {
        private KeepOnViewToggleCallback() {
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ToggleCallback
        public void onSuccess(KeepOnToggleResult.Success successDetails) {
            if (successDetails.songList() != KeepOnView.this.mSongList) {
                Log.w("KeepOnView", String.format("Ignoring KeepOnToggleCallback ItemState change for %s. Event was associated with a previously bound SongList", successDetails.item()));
                return;
            }
            if (successDetails.replacementSongList() != null) {
                KeepOnView.this.setSongList(successDetails.replacementSongList());
            }
            KeepOnView.this.setItemState(successDetails.itemState());
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.ToggleCallback
        public void onError(KeepOnToggleResult.Error errorDetails) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class SharedResources {
        private final Bitmap mGreyCircleBackground;
        private final Bitmap mPinnedCompletedOverlay;
        private final Bitmap mPinnedInProgressOverlay;
        private final int mProgressArcPadding;
        private final Bitmap mUnpinnedOverlay;

        protected SharedResources(Bitmap unpinnedOverlay, Bitmap pinnedOverlay, Bitmap pinnedCompletedOverlay, Bitmap greyCircleBackground, int progressArcPadding) {
            Preconditions.checkNotNull(unpinnedOverlay, "unpinnedOverlay must not be null");
            Preconditions.checkNotNull(pinnedOverlay, "pinnedOverlay must not be null");
            Preconditions.checkNotNull(pinnedCompletedOverlay, "pinnedCompletedOverlay must not be null");
            Preconditions.checkNotNull(greyCircleBackground, "greyCircleBackground must not be null");
            this.mUnpinnedOverlay = unpinnedOverlay;
            this.mPinnedInProgressOverlay = pinnedOverlay;
            this.mPinnedCompletedOverlay = pinnedCompletedOverlay;
            this.mGreyCircleBackground = greyCircleBackground;
            this.mProgressArcPadding = progressArcPadding;
        }
    }

    public KeepOnView(Context context, AttributeSet attrs, int defStyle) {
        this(context, attrs, defStyle, KeepOnManager.getInstance(context), UIStateManager.getInstance(context).getPrefs(), Factory.getNetworkPolicyMonitor(context));
    }

    KeepOnView(Context context, AttributeSet attrs, int defStyle, KeepOnManager keepOnManager, MusicPreferences musicPreferences, NetworkPolicyMonitor networkPolicyMonitor) {
        super(context, attrs, defStyle);
        this.mNetworkPolicyMonitor = networkPolicyMonitor;
        this.mKeepOnManager = keepOnManager;
        this.mKeepOnPhoneUserInterfaceHelper = new KeepOnPhoneUserInterfaceHelper(this.mKeepOnManager, musicPreferences, networkPolicyMonitor);
        initResourceIds(context);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.KeepOnView, defStyle, 0);
        try {
            this.mResourceSize = obtainStyledAttributes.getInt(R.styleable.KeepOnView_uiResourceSize, 1);
            setInformationalOnly(obtainStyledAttributes.getBoolean(R.styleable.KeepOnView_informationalOnly, false));
            obtainStyledAttributes.recycle();
            this.mArcRect = new RectF();
            this.mArcPaint = new Paint();
            syncArtPaintColor();
            this.mArcPaint.setAntiAlias(true);
            setEnabled(false);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public KeepOnView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void registerCallback(KeepOnCallback callback) {
        this.mCallback = callback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncArtPaintColor() {
        KeepOnManager.ItemState itemState = this.mItemState;
        if (itemState != null && itemState.isFullyDownloaded()) {
            this.mArcPaint.setColor(sArcColor);
        } else if (isInEditMode() || !this.mNetworkPolicyMonitor.isDownloadingAvailable() || this.mKeepOnManager.isDownloadingPaused()) {
            this.mArcPaint.setColor(sArcColorPaused);
        } else {
            this.mArcPaint.setColor(sArcColor);
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        if (this.mDownloadabilityChangedListener == null) {
            NetworkPolicyMonitor.DownloadabilityChangeListener downloadabilityChangeListener = new NetworkPolicyMonitor.DownloadabilityChangeListener() { // from class: com.google.android.music.ui.common.KeepOnView.1
                @Override // com.google.android.music.net.NetworkPolicyMonitor.DownloadabilityChangeListener
                public void onDownloadabilityChanged(boolean isDownloadable) {
                    KeepOnView.this.getHandler().post(new Runnable() { // from class: com.google.android.music.ui.common.KeepOnView.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            KeepOnView.this.syncArtPaintColor();
                        }
                    });
                }
            };
            this.mDownloadabilityChangedListener = downloadabilityChangeListener;
            this.mNetworkPolicyMonitor.registerDownloadabilityChangeListener(downloadabilityChangeListener);
        }
        if (this.mItemStateChangedListener == null) {
            KeepOnManager.ItemStateChangedListener itemStateChangedListener = new KeepOnManager.ItemStateChangedListener() { // from class: com.google.android.music.ui.common.KeepOnView.2
                @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemStateChangedListener
                public void allItemStateInvalidated() {
                    KeepOnView.this.updateItemState();
                }
            };
            this.mItemStateChangedListener = itemStateChangedListener;
            this.mKeepOnManager.registerItemStateChangedListener(itemStateChangedListener);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NetworkPolicyMonitor.DownloadabilityChangeListener downloadabilityChangeListener = this.mDownloadabilityChangedListener;
        if (downloadabilityChangeListener != null) {
            this.mNetworkPolicyMonitor.unregisterDownloadabilityChangeListener(downloadabilityChangeListener);
            this.mDownloadabilityChangedListener = null;
        }
        KeepOnManager.ItemStateChangedListener itemStateChangedListener = this.mItemStateChangedListener;
        if (itemStateChangedListener != null) {
            this.mKeepOnManager.unregisterItemStateChangedListener(itemStateChangedListener);
            this.mItemStateChangedListener = null;
        }
    }

    protected void initResourceIds(Context context) {
        Resources resources = context.getResources();
        if (sArcColor == -1) {
            sArcColor = resources.getColor(R.color.download_arc_color);
        }
        if (sArcColorPaused == -1) {
            sArcColorPaused = resources.getColor(R.color.download_arc_color_paused);
        }
    }

    private SharedResources getKeepOnResources() {
        return this.mResourceSize == 1 ? getMediumSharedResources() : getSmallSharedResources();
    }

    private SharedResources getSmallSharedResources() {
        if (sSmallSharedResources == null) {
            Resources resources = getContext().getResources();
            sSmallSharedResources = new SharedResources(BitmapFactory.decodeResource(resources, R.drawable.ic_offline_normal_small), BitmapFactory.decodeResource(resources, R.drawable.ic_offline_progress_small), BitmapFactory.decodeResource(resources, R.drawable.ic_offline_completed_small), BitmapFactory.decodeResource(resources, R.drawable.btn_download_circle_small), resources.getDimensionPixelSize(R.dimen.download_button_asset_padding_small));
        }
        return sSmallSharedResources;
    }

    private SharedResources getMediumSharedResources() {
        if (sMediumSharedResources == null) {
            Resources resources = getContext().getResources();
            sMediumSharedResources = new SharedResources(BitmapFactory.decodeResource(resources, R.drawable.ic_offline_normal), BitmapFactory.decodeResource(resources, R.drawable.ic_offline_progress), BitmapFactory.decodeResource(resources, R.drawable.ic_offline_completed), BitmapFactory.decodeResource(resources, R.drawable.btn_download_circle), resources.getDimensionPixelSize(R.dimen.download_button_asset_padding_medium));
        }
        return sMediumSharedResources;
    }

    public void setInformationalOnly(boolean informationalOnly) {
        if (informationalOnly) {
            setOnClickListener(null);
            setClickable(false);
        } else {
            setClickable(true);
            setOnClickListener(this);
        }
        this.mInformationalOnly = informationalOnly;
    }

    public boolean isInformationalOnly() {
        return this.mInformationalOnly;
    }

    public void setSongList(SongList songList) {
        if (songList == this.mSongList) {
            return;
        }
        this.mSongList = songList;
        setItemState(null);
        cancelUnwindAnimation();
        updateItemState();
    }

    public SongList getSongList() {
        return this.mSongList;
    }

    private void startUnwindAnimation(float previousDownloadFraction) {
        Preconditions.checkState(this.mUnwindAnimator == null);
        ValueAnimator duration = ValueAnimator.ofFloat(previousDownloadFraction, 0.0f).setDuration((int) (previousDownloadFraction * 1500.0f));
        this.mUnwindAnimator = duration;
        duration.addListener(new KeepOnViewAnimatorListener());
        this.mUnwindAnimator.addUpdateListener(new KeepOnUpdateViewAnimatorUpdateListener());
        this.mUnwindAnimator.start();
    }

    private void cancelUnwindAnimation() {
        ValueAnimator valueAnimator = this.mUnwindAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mUnwindAnimator = null;
        }
    }

    private void maybeToggleUnwindAnimation(KeepOnManager.ItemState oldItemState, KeepOnManager.ItemState newItemState) {
        if (oldItemState == null || newItemState == null || oldItemState.getIsPinned() == newItemState.getIsPinned()) {
            return;
        }
        if (newItemState.getIsPinned()) {
            cancelUnwindAnimation();
        } else {
            startUnwindAnimation(oldItemState.getDownloadFraction());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setItemState(KeepOnManager.ItemState itemState) {
        KeepOnCallback keepOnCallback;
        maybeToggleUnwindAnimation(this.mItemState, itemState);
        this.mItemState = itemState;
        if (itemState != null && (keepOnCallback = this.mCallback) != null) {
            keepOnCallback.onKeepOnStatusChanged(itemState);
        }
        syncAccessibility();
        invalidate();
    }

    private void syncAccessibility() {
        String string;
        if (this.mItemState == null) {
            setContentDescription("");
            setEnabled(false);
            return;
        }
        setEnabled(isDownloadEnabledAndSupported());
        if (this.mInformationalOnly) {
            if (this.mItemState.isFullyDownloaded()) {
                setContentDescription(getContext().getString(R.string.accessibility_downloaded));
                setImportantForAccessibility(1);
                return;
            } else if (this.mItemState.getIsPinned()) {
                Context context = getContext();
                int i = R.string.accessibility_download_progress;
                double downloadFraction = this.mItemState.getDownloadFraction();
                Double.isNaN(downloadFraction);
                setContentDescription(context.getString(i, Integer.valueOf((int) (downloadFraction * 100.0d))));
                setImportantForAccessibility(1);
                return;
            } else {
                setContentDescription("");
                setImportantForAccessibility(2);
                return;
            }
        }
        if (this.mItemState.getIsPinned()) {
            string = getContext().getString(R.string.menu_remove_download);
        } else {
            string = getContext().getString(R.string.menu_download);
        }
        setContentDescription(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateItemState() {
        if (isDownloadEnabledAndSupported()) {
            this.mKeepOnManager.queryItemStateForSongList(this.mSongList, new KeepOnViewQueryItemStateCallback());
        }
    }

    private boolean isDownloadEnabledAndSupported() {
        SongList songList;
        return Feature.get().isDownloadForOfflineUseAvailable(getContext()) && (songList = this.mSongList) != null && songList.supportsOfflineCaching(getContext());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mItemState != null) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            syncArtPaintColor();
            drawKeepOn(canvas, paddingLeft, paddingTop, this.mArcPaint, this.mArcRect);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthSpec, int heightSpec) {
        SharedResources keepOnResources = getKeepOnResources();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = keepOnResources.mUnpinnedOverlay.getWidth();
        int height = keepOnResources.mUnpinnedOverlay.getHeight();
        int i = keepOnResources.mProgressArcPadding;
        float f = paddingLeft + i;
        float f2 = paddingTop + i;
        int i2 = i * 2;
        this.mArcRect.set(f, f2, (width - i2) + f, (height - i2) + f2);
        setMeasuredDimension(width + (paddingLeft * 2), height + (paddingTop * 2));
    }

    private void drawKeepOn(Canvas canvas, int paddingLeft, int paddingTop, Paint arcPaint, RectF arcRect) {
        Bitmap bitmap;
        float f;
        Preconditions.checkState(this.mSongList != null);
        Preconditions.checkState(this.mItemState != null);
        if (!isDownloadEnabledAndSupported()) {
            return;
        }
        float downloadFraction = this.mItemState.getDownloadFraction();
        ValueAnimator valueAnimator = this.mUnwindAnimator;
        if (valueAnimator != null && valueAnimator.getAnimatedValue() != null) {
            downloadFraction = ((Float) this.mUnwindAnimator.getAnimatedValue()).floatValue();
        }
        SharedResources keepOnResources = getKeepOnResources();
        if (1.0f - downloadFraction <= 0.001d) {
            bitmap = keepOnResources.mPinnedCompletedOverlay;
        } else {
            bitmap = (this.mItemState.getIsPinned() || this.mUnwindAnimator != null) ? keepOnResources.mPinnedInProgressOverlay : keepOnResources.mUnpinnedOverlay;
        }
        float f2 = paddingLeft;
        float f3 = paddingTop;
        canvas.drawBitmap(keepOnResources.mGreyCircleBackground, f2, f3, (Paint) null);
        if (this.mItemState.getIsPinned()) {
            f = Math.max(10.0f, downloadFraction * 360.0f);
        } else {
            f = downloadFraction * 360.0f;
        }
        canvas.drawArc(arcRect, 270.0f, f, true, arcPaint);
        canvas.drawBitmap(bitmap, f2, f3, (Paint) null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        this.mKeepOnPhoneUserInterfaceHelper.toggleForSongList(getContext(), this.mSongList, true, new KeepOnViewToggleCallback());
    }
}
