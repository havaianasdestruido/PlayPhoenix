package com.google.android.play.image;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.google.android.music.R;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.image.BitmapTransformation;

/* loaded from: classes2.dex */
public class FifeImageView extends ImageView implements BitmapLoader.BitmapLoadedHandler {
    private static boolean IS_HC_OR_ABOVE;
    private static boolean IS_ICS_OR_ABOVE;
    private AsyncTask<Bitmap, Void, Bitmap> mBitmapAsyncTask;
    BitmapLoader mBitmapLoader;
    private BitmapTransformation mBitmapTransformation;
    private boolean mBlockLayout;
    private Drawable mDefaultDrawable;
    private float mDefaultZoom;
    private int mDesiredHeight;
    private int mDesiredWidth;
    private final float mDpiScaleFactor;
    private Animation mFadeInAnimation;
    private Animation.AnimationListener mFadeInAnimationListener;
    protected Animator.AnimatorListener mFadeInAnimatorListener;
    protected int mFadeInDuration;
    private final PointF mFocusPoint;
    private boolean mForegroundBoundsChanged;
    private Drawable mForegroundDrawable;
    private Handler mHandler;
    private boolean mHasDefaultZoom;
    private boolean mIsFrozen;
    boolean mIsLoaded;
    private Runnable mLoadFromCacheRunnable;
    private Bitmap mLocalBitmap;
    private final Matrix mMatrix;
    private boolean mMayBlockLayout;
    protected OnLoadedListener mOnLoadedListener;
    private float mRequestScaleFactor;
    private final Rect mSelfBounds;
    private boolean mSupportsFifeUrlOptions;
    private boolean mToFadeInAfterLoad;
    private String mUrl;
    private boolean mUseCachedPlaceholder;

    /* loaded from: classes2.dex */
    public interface OnLoadedListener {
        void onLoaded(FifeImageView imageView, Bitmap bitmap);

        void onLoadedAndFadedIn(FifeImageView imageView);
    }

    static {
        IS_HC_OR_ABOVE = Build.VERSION.SDK_INT >= 11;
        IS_ICS_OR_ABOVE = Build.VERSION.SDK_INT >= 14;
    }

    public FifeImageView(Context context) {
        this(context, null);
    }

    public FifeImageView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FifeImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mSelfBounds = new Rect();
        this.mForegroundBoundsChanged = false;
        this.mFocusPoint = new PointF(0.5f, 0.5f);
        this.mMatrix = new Matrix();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.FifeImageView);
        this.mToFadeInAfterLoad = obtainStyledAttributes.getBoolean(R.styleable.FifeImageView_fade_in_after_load, true);
        this.mMayBlockLayout = obtainStyledAttributes.getBoolean(R.styleable.FifeImageView_fixed_bounds, false);
        int i = getResources().getDisplayMetrics().densityDpi;
        if (obtainStyledAttributes.hasValue(R.styleable.FifeImageView_cap_dpi)) {
            this.mDpiScaleFactor = Math.min(obtainStyledAttributes.getInt(R.styleable.FifeImageView_cap_dpi, i) / i, FifeUrlUtils.getDpiScaleFactor());
        } else {
            this.mDpiScaleFactor = FifeUrlUtils.getDpiScaleFactor();
        }
        boolean hasValue = obtainStyledAttributes.hasValue(R.styleable.FifeImageView_zoom);
        this.mHasDefaultZoom = hasValue;
        if (hasValue) {
            this.mDefaultZoom = obtainStyledAttributes.getFraction(R.styleable.FifeImageView_zoom, 1, 1, 1.0f);
            super.setScaleType(ImageView.ScaleType.MATRIX);
        } else {
            this.mDefaultZoom = 1.0f;
        }
        Resources resources = context.getResources();
        if (!obtainStyledAttributes.getBoolean(R.styleable.FifeImageView_is_avatar, false)) {
            if (obtainStyledAttributes.getBoolean(R.styleable.FifeImageView_is_avatar_no_ring, false)) {
                this.mBitmapTransformation = AvatarCropTransformation.getNoRingAvatarCrop(resources);
            }
        } else {
            this.mBitmapTransformation = AvatarCropTransformation.getFullAvatarCrop(resources);
        }
        this.mRequestScaleFactor = obtainStyledAttributes.getFraction(R.styleable.FifeImageView_request_scale_factor, 1, 1, 1.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attrs, new int[]{16843017});
        Drawable drawable = obtainStyledAttributes2.getDrawable(0);
        if (drawable != null) {
            setForeground(drawable);
        }
        obtainStyledAttributes2.recycle();
        this.mFadeInDuration = resources.getInteger(17694720);
        this.mUseCachedPlaceholder = true;
        this.mHandler = new Handler(Looper.getMainLooper());
    }

    public void setDefaultDrawable(Drawable drawable) {
        this.mDefaultDrawable = drawable;
    }

    @Override // android.view.View
    public void setForeground(Drawable d) {
        Drawable drawable = this.mForegroundDrawable;
        if (drawable != d) {
            if (drawable != null) {
                drawable.setCallback(null);
                unscheduleDrawable(this.mForegroundDrawable);
            }
            this.mForegroundDrawable = d;
            if (d != null) {
                setWillNotDraw(false);
                d.setCallback(this);
                if (d.isStateful()) {
                    d.setState(getDrawableState());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    public void setImage(String url, boolean supportsFifeUrlOptions, BitmapLoader bitmapLoader) {
        if (!url.equals(this.mUrl)) {
            this.mUrl = url;
            this.mSupportsFifeUrlOptions = supportsFifeUrlOptions;
            setLoaded(false, null);
        }
        this.mBitmapLoader = bitmapLoader;
        loadImageIfNecessary(false);
    }

    public void clearImage() {
        this.mDefaultDrawable = null;
        this.mUrl = null;
        BitmapLoader.BitmapContainer bitmapContainer = (BitmapLoader.BitmapContainer) getTag();
        if (bitmapContainer != null) {
            bitmapContainer.cancelRequest();
            setTag(null);
        }
        setImageBitmap(null);
        setLoaded(false, null);
        cancelTransformBitmapAsync();
    }

    public void setOnLoadedListener(OnLoadedListener onLoadedListener) {
        this.mOnLoadedListener = onLoadedListener;
    }

    public void setBitmapTransformation(BitmapTransformation bitmapTransformation) {
        this.mBitmapTransformation = bitmapTransformation;
        setWillNotDraw(false);
    }

    public void setHasFixedBounds(boolean hasFixedBounds) {
        this.mMayBlockLayout = hasFixedBounds;
    }

    protected synchronized void setLoaded(boolean isLoaded, Bitmap bitmap) {
        this.mIsLoaded = isLoaded;
        if (isLoaded && this.mOnLoadedListener != null) {
            this.mOnLoadedListener.onLoaded(this, bitmap);
        }
    }

    public void setToFadeInAfterLoad(boolean toFadeInAfterLoad) {
        this.mToFadeInAfterLoad = toFadeInAfterLoad;
    }

    protected void invokeOnFadeInDone() {
        OnLoadedListener onLoadedListener = this.mOnLoadedListener;
        if (onLoadedListener != null) {
            onLoadedListener.onLoadedAndFadedIn(this);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.android.volley.Response.Listener
    public void onResponse(BitmapLoader.BitmapContainer result) {
        if (this.mIsFrozen) {
            return;
        }
        Bitmap bitmap = result.getBitmap();
        if (bitmap == null) {
            setLoaded(false, null);
            return;
        }
        final boolean z = !this.mIsLoaded;
        cancelTransformBitmapAsync();
        if (shouldTransformBitmap(bitmap)) {
            transformBitmapAsync(bitmap, new BitmapTransformation.TransformationCallback() { // from class: com.google.android.play.image.FifeImageView.1
                @Override // com.google.android.play.image.BitmapTransformation.TransformationCallback
                public void onTransformationComplete(Bitmap transformedBitmap) {
                    FifeImageView.this.setImageAndAnimate(transformedBitmap, z);
                }
            });
        } else {
            setImageAndAnimate(bitmap, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageAndAnimate(Bitmap bitmap, boolean fadeIn) {
        setImageBitmap(bitmap);
        setLoaded(bitmap != null, bitmap);
        if (fadeIn && this.mToFadeInAfterLoad) {
            if (IS_ICS_OR_ABOVE) {
                fadeInIcs();
                return;
            } else {
                fadeInPreIcs();
                return;
            }
        }
        invokeOnFadeInDone();
    }

    private void fadeInPreIcs() {
        if (this.mFadeInAnimation == null) {
            this.mFadeInAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.play_fade_in);
        }
        if (this.mFadeInAnimationListener == null && this.mOnLoadedListener != null) {
            this.mFadeInAnimationListener = new Animation.AnimationListener() { // from class: com.google.android.play.image.FifeImageView.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    FifeImageView.this.invokeOnFadeInDone();
                }
            };
        }
        this.mFadeInAnimation.setAnimationListener(this.mFadeInAnimationListener);
        startAnimation(this.mFadeInAnimation);
    }

    protected void fadeInIcs() {
        if (this.mFadeInAnimatorListener == null && this.mOnLoadedListener != null) {
            this.mFadeInAnimatorListener = new AnimatorListenerAdapter() { // from class: com.google.android.play.image.FifeImageView.3
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    FifeImageView.this.invokeOnFadeInDone();
                }
            };
        }
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(this.mFadeInDuration).setListener(this.mFadeInAnimatorListener);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.mHasDefaultZoom) {
            throw new UnsupportedOperationException("Can't mix scale type and custom zoom");
        }
        super.setScaleType(scaleType);
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        if (this.mHasDefaultZoom) {
            throw new UnsupportedOperationException("Can't mix scale type and custom zoom");
        }
        super.setImageMatrix(matrix);
    }

    public void clearCachedState() {
        setTag(null);
    }

    private void loadImageIfNecessary(final boolean inLayoutPass) {
        int i;
        int i2;
        if (this.mIsFrozen) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        if (width == 0 && height == 0) {
            return;
        }
        computeDesiredWidthAndHeight();
        boolean isEmpty = TextUtils.isEmpty(this.mUrl);
        if (isEmpty || (this.mDesiredWidth <= 0 && this.mDesiredHeight <= 0)) {
            BitmapLoader.BitmapContainer bitmapContainer = (BitmapLoader.BitmapContainer) getTag();
            if (bitmapContainer != null) {
                bitmapContainer.cancelRequest();
                setImageBitmap(null);
            }
            cancelTransformBitmapAsync();
            if (isEmpty && shouldTransformBitmap(this.mLocalBitmap)) {
                transformBitmapAsync(this.mLocalBitmap, new BitmapTransformation.TransformationCallback() { // from class: com.google.android.play.image.FifeImageView.4
                    @Override // com.google.android.play.image.BitmapTransformation.TransformationCallback
                    public void onTransformationComplete(Bitmap transformedBitmap) {
                        FifeImageView.this.setImageBitmap(transformedBitmap);
                        FifeImageView.this.setLoaded(transformedBitmap != null, transformedBitmap);
                    }
                });
                return;
            }
            return;
        }
        if (!this.mSupportsFifeUrlOptions) {
            i = 0;
            i2 = 0;
        } else {
            int i3 = this.mDesiredWidth;
            i2 = this.mDesiredHeight;
            i = i3;
        }
        BitmapLoader.BitmapContainer bitmapContainer2 = (BitmapLoader.BitmapContainer) getTag();
        if (bitmapContainer2 != null && bitmapContainer2.getRequestUrl() != null) {
            if (bitmapContainer2.getRequestUrl().equals(this.mUrl) && bitmapContainer2.getRequestWidth() == i && bitmapContainer2.getRequestHeight() == i2) {
                return;
            }
            bitmapContainer2.cancelRequest();
        }
        BitmapLoader.BitmapContainer bitmapContainer3 = this.mBitmapLoader.get(this.mUrl, i, i2, this.mUseCachedPlaceholder, this, false);
        setTag(bitmapContainer3);
        Bitmap bitmap = bitmapContainer3.getBitmap();
        cancelTransformBitmapAsync();
        if (bitmap != null) {
            if (shouldTransformBitmap(bitmap)) {
                transformBitmapAsync(bitmap, new BitmapTransformation.TransformationCallback() { // from class: com.google.android.play.image.FifeImageView.5
                    @Override // com.google.android.play.image.BitmapTransformation.TransformationCallback
                    public void onTransformationComplete(final Bitmap transformedBitmap) {
                        FifeImageView.this.maybePostLoadFromCache(transformedBitmap, inLayoutPass);
                    }
                });
                return;
            } else {
                maybePostLoadFromCache(bitmap, inLayoutPass);
                return;
            }
        }
        setImageDrawable(this.mDefaultDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybePostLoadFromCache(final Bitmap bitmap, boolean inLayoutPass) {
        final boolean isFinalBitmapLoaded = isFinalBitmapLoaded(bitmap);
        Runnable runnable = this.mLoadFromCacheRunnable;
        if (runnable != null) {
            this.mHandler.removeCallbacks(runnable);
            this.mLoadFromCacheRunnable = null;
        }
        if (!inLayoutPass || this.mMayBlockLayout) {
            loadFromCache(bitmap, isFinalBitmapLoaded);
            return;
        }
        Runnable runnable2 = new Runnable() { // from class: com.google.android.play.image.FifeImageView.6
            @Override // java.lang.Runnable
            public void run() {
                FifeImageView.this.mLoadFromCacheRunnable = null;
                FifeImageView.this.loadFromCache(bitmap, isFinalBitmapLoaded);
            }
        };
        this.mLoadFromCacheRunnable = runnable2;
        this.mHandler.post(runnable2);
    }

    private boolean shouldTransformBitmap(Bitmap bitmap) {
        return (this.mBitmapTransformation == null || bitmap == null) ? false : true;
    }

    private void transformBitmapAsync(final Bitmap bitmap, final BitmapTransformation.TransformationCallback callback) {
        final int width = getWidth();
        final int height = getHeight();
        AsyncTask<Bitmap, Void, Bitmap> asyncTask = new AsyncTask<Bitmap, Void, Bitmap>() { // from class: com.google.android.play.image.FifeImageView.7
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Bitmap doInBackground(Bitmap... params) {
                return FifeImageView.this.mBitmapTransformation.transform(params[0], width, height);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public void onPostExecute(Bitmap result) {
                FifeImageView.this.mBitmapAsyncTask = null;
                callback.onTransformationComplete(result);
            }
        };
        this.mBitmapAsyncTask = asyncTask;
        asyncTask.execute(bitmap);
    }

    private void cancelTransformBitmapAsync() {
        AsyncTask<Bitmap, Void, Bitmap> asyncTask = this.mBitmapAsyncTask;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.mBitmapAsyncTask = null;
        }
    }

    public void setLocalImageBitmap(Bitmap bm) {
        this.mUrl = null;
        this.mLocalBitmap = bm;
        loadImageIfNecessary(false);
    }

    public void setUseCachedPlaceholder(boolean useCachedPlaceholder) {
        this.mUseCachedPlaceholder = useCachedPlaceholder;
    }

    private static boolean isFinalBitmapLoaded(Bitmap bitmap) {
        return bitmap != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadFromCache(Bitmap bitmap, boolean isLoaded) {
        if (this.mIsFrozen) {
            return;
        }
        setImageBitmap(bitmap);
        setLoaded(isLoaded, bitmap);
    }

    private void computeDesiredWidthAndHeight() {
        int i = 0;
        this.mDesiredWidth = 0;
        this.mDesiredHeight = 0;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        boolean z = layoutParams.width == -1;
        boolean z2 = layoutParams.height == -1;
        if (z && z2) {
            this.mDesiredWidth = getWidth();
            this.mDesiredHeight = getHeight();
        } else if (z) {
            this.mDesiredWidth = getWidth();
        } else if (layoutParams.width > 0) {
            this.mDesiredWidth = getWidth();
            if (layoutParams.height > 0) {
                this.mDesiredHeight = layoutParams.height;
            }
        } else if (z2) {
            this.mDesiredHeight = getHeight();
        } else {
            this.mDesiredWidth = getWidth();
            this.mDesiredHeight = getHeight();
        }
        BitmapTransformation bitmapTransformation = this.mBitmapTransformation;
        if (bitmapTransformation != null) {
            i = bitmapTransformation.getTransformationInset(this.mDesiredWidth, this.mDesiredHeight);
        }
        int i2 = this.mDesiredWidth;
        if (i2 > 0) {
            this.mDesiredWidth = i2 - i;
        }
        int i3 = this.mDesiredHeight;
        if (i3 > 0) {
            this.mDesiredHeight = i3 - i;
        }
        float totalScaleFactor = getTotalScaleFactor(this.mRequestScaleFactor, FifeUrlUtils.getNetworkScaleFactor(getContext()), this.mDpiScaleFactor);
        this.mDesiredWidth = (int) (this.mDesiredWidth * totalScaleFactor);
        this.mDesiredHeight = (int) (totalScaleFactor * this.mDesiredHeight);
    }

    private float getTotalScaleFactor(float requestScaleFactor, float networkScaleFactor, float dpiScaleFactor) {
        return requestScaleFactor * networkScaleFactor * dpiScaleFactor;
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        loadImageIfNecessary(true);
        this.mForegroundBoundsChanged = true;
    }

    @Override // android.widget.ImageView, android.view.View
    protected boolean verifyDrawable(Drawable who) {
        return super.verifyDrawable(who) || who == this.mForegroundDrawable;
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        Drawable drawable;
        super.jumpDrawablesToCurrentState();
        if (IS_HC_OR_ABOVE && (drawable = this.mForegroundDrawable) != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mForegroundDrawable;
        if (drawable != null && drawable.isStateful()) {
            this.mForegroundDrawable.setState(getDrawableState());
        }
        if (this.mBitmapTransformation != null) {
            invalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableHotspotChanged(float x, float y) {
        super.drawableHotspotChanged(x, y);
        Drawable drawable = this.mForegroundDrawable;
        if (drawable != null) {
            drawable.setHotspot(x, y);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (this.mForegroundDrawable != null) {
            this.mForegroundDrawable.setVisible(visibility == 0, false);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.mBitmapTransformation == null) {
            drawForeground(canvas);
            return;
        }
        if (isPressed() && (isDuplicateParentStateEnabled() || isClickable())) {
            this.mBitmapTransformation.drawPressedOverlay(canvas, width, height);
        }
        if (isFocused()) {
            this.mBitmapTransformation.drawFocusedOverlay(canvas, width, height);
        }
    }

    private void drawForeground(Canvas canvas) {
        if (this.mForegroundDrawable == null) {
            return;
        }
        if (this.mForegroundBoundsChanged) {
            this.mForegroundBoundsChanged = false;
            Rect rect = this.mSelfBounds;
            rect.set(0, 0, getWidth(), getHeight());
            this.mForegroundDrawable.setBounds(rect);
        }
        this.mForegroundDrawable.draw(canvas);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        blockLayoutIfPossible();
        super.setImageDrawable(drawable);
        this.mBlockLayout = false;
        if (this.mHasDefaultZoom) {
            updateMatrix();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int resId) {
        blockLayoutIfPossible();
        super.setImageResource(resId);
        this.mBlockLayout = false;
        if (this.mHasDefaultZoom) {
            updateMatrix();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (this.mHasDefaultZoom) {
            updateMatrix();
        }
        this.mForegroundBoundsChanged = true;
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        blockLayoutIfPossible();
        super.setImageURI(uri);
        this.mBlockLayout = false;
    }

    @Override // android.view.View
    public void requestLayout() {
        if (!this.mBlockLayout) {
            super.requestLayout();
        }
    }

    public void setDefaultZoom(float defaultZoom) {
        if (!this.mHasDefaultZoom || this.mDefaultZoom != defaultZoom) {
            this.mHasDefaultZoom = true;
            this.mDefaultZoom = defaultZoom;
            super.setScaleType(ImageView.ScaleType.MATRIX);
            updateMatrix();
        }
    }

    private void blockLayoutIfPossible() {
        if (this.mMayBlockLayout) {
            this.mBlockLayout = true;
        }
    }

    private void updateMatrix() {
        Drawable drawable = getDrawable();
        float width = getWidth();
        float height = getHeight();
        if (drawable == null || width == 0.0f || height == 0.0f) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0.0f || intrinsicHeight <= 0.0f) {
            this.mMatrix.reset();
        } else {
            float max = Math.max(width / intrinsicWidth, height / intrinsicHeight);
            float max2 = Math.max(intrinsicWidth - (width / max), 0.0f);
            float max3 = Math.max(intrinsicHeight - (height / max), 0.0f);
            float f = this.mFocusPoint.x * max2;
            float f2 = this.mFocusPoint.y * max3;
            float f3 = this.mDefaultZoom;
            float f4 = ((f3 - 1.0f) * intrinsicWidth) / 2.0f;
            float f5 = ((f3 - 1.0f) * intrinsicHeight) / 2.0f;
            this.mMatrix.setRectToRect(new RectF(f + f4, f2 + f5, (intrinsicWidth - (max2 - f)) - f4, (intrinsicHeight - (max3 - f2)) - f5), new RectF(0.0f, 0.0f, width, height), Matrix.ScaleToFit.FILL);
        }
        super.setImageMatrix(this.mMatrix);
    }
}
