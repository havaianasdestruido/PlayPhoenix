package android.support.v7.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.support.v4.widget.CompoundButtonCompat;
import android.widget.CompoundButton;

/* loaded from: classes.dex */
class AppCompatCompoundButtonHelper {
    private ColorStateList mButtonTintList = null;
    private PorterDuff.Mode mButtonTintMode = null;
    private boolean mHasButtonTint = false;
    private boolean mHasButtonTintMode = false;
    private boolean mSkipNextApply;
    private final CompoundButton mView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.mView = compoundButton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:3:0x000e, B:5:0x0016, B:7:0x001e, B:12:0x0033, B:14:0x003b, B:16:0x0043, B:17:0x0052, B:19:0x005a, B:20:0x0065, B:22:0x006d), top: B:28:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {all -> 0x0083, blocks: (B:3:0x000e, B:5:0x0016, B:7:0x001e, B:12:0x0033, B:14:0x003b, B:16:0x0043, B:17:0x0052, B:19:0x005a, B:20:0x0065, B:22:0x006d), top: B:28:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void loadFromAttributes(android.util.AttributeSet r4, int r5) {
        /*
            r3 = this;
            android.widget.CompoundButton r0 = r3.mView
            android.content.Context r0 = r0.getContext()
            int[] r1 = android.support.v7.appcompat.R.styleable.CompoundButton
            r2 = 0
            android.content.res.TypedArray r4 = r0.obtainStyledAttributes(r4, r1, r5, r2)
            int r5 = android.support.v7.appcompat.R.styleable.CompoundButton_buttonCompat     // Catch: java.lang.Throwable -> L83
            boolean r5 = r4.hasValue(r5)     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L30
            int r5 = android.support.v7.appcompat.R.styleable.CompoundButton_buttonCompat     // Catch: java.lang.Throwable -> L83
            int r5 = r4.getResourceId(r5, r2)     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L30
            android.widget.CompoundButton r0 = r3.mView     // Catch: android.content.res.Resources.NotFoundException -> L2f java.lang.Throwable -> L83
            android.widget.CompoundButton r1 = r3.mView     // Catch: android.content.res.Resources.NotFoundException -> L2f java.lang.Throwable -> L83
            android.content.Context r1 = r1.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L2f java.lang.Throwable -> L83
            android.graphics.drawable.Drawable r5 = android.support.v7.content.res.AppCompatResources.getDrawable(r1, r5)     // Catch: android.content.res.Resources.NotFoundException -> L2f java.lang.Throwable -> L83
            r0.setButtonDrawable(r5)     // Catch: android.content.res.Resources.NotFoundException -> L2f java.lang.Throwable -> L83
            r5 = 1
            goto L31
        L2f:
            r5 = move-exception
        L30:
            r5 = 0
        L31:
            if (r5 != 0) goto L52
            int r5 = android.support.v7.appcompat.R.styleable.CompoundButton_android_button     // Catch: java.lang.Throwable -> L83
            boolean r5 = r4.hasValue(r5)     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L52
            int r5 = android.support.v7.appcompat.R.styleable.CompoundButton_android_button     // Catch: java.lang.Throwable -> L83
            int r5 = r4.getResourceId(r5, r2)     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L52
            android.widget.CompoundButton r0 = r3.mView     // Catch: java.lang.Throwable -> L83
            android.widget.CompoundButton r1 = r3.mView     // Catch: java.lang.Throwable -> L83
            android.content.Context r1 = r1.getContext()     // Catch: java.lang.Throwable -> L83
            android.graphics.drawable.Drawable r5 = android.support.v7.content.res.AppCompatResources.getDrawable(r1, r5)     // Catch: java.lang.Throwable -> L83
            r0.setButtonDrawable(r5)     // Catch: java.lang.Throwable -> L83
        L52:
            int r5 = android.support.v7.appcompat.R.styleable.CompoundButton_buttonTint     // Catch: java.lang.Throwable -> L83
            boolean r5 = r4.hasValue(r5)     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L65
            android.widget.CompoundButton r5 = r3.mView     // Catch: java.lang.Throwable -> L83
            int r0 = android.support.v7.appcompat.R.styleable.CompoundButton_buttonTint     // Catch: java.lang.Throwable -> L83
            android.content.res.ColorStateList r0 = r4.getColorStateList(r0)     // Catch: java.lang.Throwable -> L83
            android.support.v4.widget.CompoundButtonCompat.setButtonTintList(r5, r0)     // Catch: java.lang.Throwable -> L83
        L65:
            int r5 = android.support.v7.appcompat.R.styleable.CompoundButton_buttonTintMode     // Catch: java.lang.Throwable -> L83
            boolean r5 = r4.hasValue(r5)     // Catch: java.lang.Throwable -> L83
            if (r5 == 0) goto L7e
            android.widget.CompoundButton r5 = r3.mView     // Catch: java.lang.Throwable -> L83
            int r0 = android.support.v7.appcompat.R.styleable.CompoundButton_buttonTintMode     // Catch: java.lang.Throwable -> L83
            r1 = -1
            int r0 = r4.getInt(r0, r1)     // Catch: java.lang.Throwable -> L83
            r1 = 0
            android.graphics.PorterDuff$Mode r0 = android.support.v7.widget.DrawableUtils.parseTintMode(r0, r1)     // Catch: java.lang.Throwable -> L83
            android.support.v4.widget.CompoundButtonCompat.setButtonTintMode(r5, r0)     // Catch: java.lang.Throwable -> L83
        L7e:
            r4.recycle()
            return
        L83:
            r5 = move-exception
            r4.recycle()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v7.widget.AppCompatCompoundButtonHelper.loadFromAttributes(android.util.AttributeSet, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        this.mButtonTintList = colorStateList;
        this.mHasButtonTint = true;
        applyButtonTint();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList getSupportButtonTintList() {
        return this.mButtonTintList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        this.mButtonTintMode = mode;
        this.mHasButtonTintMode = true;
        applyButtonTint();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode getSupportButtonTintMode() {
        return this.mButtonTintMode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onSetButtonDrawable() {
        if (this.mSkipNextApply) {
            this.mSkipNextApply = false;
            return;
        }
        this.mSkipNextApply = true;
        applyButtonTint();
    }

    void applyButtonTint() {
        Drawable buttonDrawable = CompoundButtonCompat.getButtonDrawable(this.mView);
        if (buttonDrawable != null) {
            if (this.mHasButtonTint || this.mHasButtonTintMode) {
                Drawable mutate = DrawableCompat.wrap(buttonDrawable).mutate();
                if (this.mHasButtonTint) {
                    DrawableCompat.setTintList(mutate, this.mButtonTintList);
                }
                if (this.mHasButtonTintMode) {
                    DrawableCompat.setTintMode(mutate, this.mButtonTintMode);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.mView.getDrawableState());
                }
                this.mView.setButtonDrawable(mutate);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getCompoundPaddingLeft(int i) {
        Drawable buttonDrawable;
        if (Build.VERSION.SDK_INT < 17 && (buttonDrawable = CompoundButtonCompat.getButtonDrawable(this.mView)) != null) {
            return i + buttonDrawable.getIntrinsicWidth();
        }
        return i;
    }
}
