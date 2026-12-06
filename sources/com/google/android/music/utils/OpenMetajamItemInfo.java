package com.google.android.music.utils;

import com.google.android.music.models.Coupon;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class OpenMetajamItemInfo {
    private boolean mAutoPlay;
    private Optional<Coupon> mCoupon = Optional.absent();
    private boolean mIsGSASoundSearch;
    private boolean mIsRadio;
    private String mItemId;
    private String mLink;
    private boolean mLockerOnly;
    private boolean mPlayFromListenNow;
    private boolean mSignUpForced;
    private boolean mSignUpIfNeeded;
    private boolean mSignUpNonFamily;

    public String getLink() {
        return this.mLink;
    }

    public void setLink(String link) {
        this.mLink = link;
    }

    public String getItemId() {
        return this.mItemId;
    }

    public void setItemId(String itemId) {
        this.mItemId = itemId;
    }

    public boolean isSignUpForced() {
        return this.mSignUpForced;
    }

    public void setSignUpForced(boolean signUpForced) {
        this.mSignUpForced = signUpForced;
    }

    public boolean isSignUpIfNeeded() {
        return this.mSignUpIfNeeded;
    }

    public void setSignUpIfNeeded(boolean signUpIfNeeded) {
        this.mSignUpIfNeeded = signUpIfNeeded;
    }

    public boolean isAutoPlay() {
        return this.mAutoPlay;
    }

    public void setAutoPlay(boolean autoPlay) {
        this.mAutoPlay = autoPlay;
    }

    public boolean isRadio() {
        return this.mIsRadio;
    }

    public void setIsRadio(boolean isRadio) {
        this.mIsRadio = isRadio;
    }

    public boolean isPlayFromListenNow() {
        return this.mPlayFromListenNow;
    }

    public void setPlayFromListenNow(boolean playFromListenNow) {
        this.mPlayFromListenNow = playFromListenNow;
    }

    public void setCoupon(Optional<Coupon> coupon) {
        this.mCoupon = coupon;
    }

    public Optional<Coupon> getCoupon() {
        Optional<Coupon> optional = this.mCoupon;
        return optional == null ? Optional.absent() : optional;
    }

    public boolean isGSASoundSearch() {
        return this.mIsGSASoundSearch;
    }

    public void setIsGSASoundSearch(boolean isGSASoundSearch) {
        this.mIsGSASoundSearch = isGSASoundSearch;
    }

    public boolean isSignUpNonFamily() {
        return this.mSignUpNonFamily;
    }

    public void setSignUpNonFamily(boolean signUpNonFamily) {
        this.mSignUpNonFamily = signUpNonFamily;
    }

    public boolean isLockerOnly() {
        return this.mLockerOnly;
    }

    public void setLockerOnly(boolean mLockerOnly) {
        this.mLockerOnly = mLockerOnly;
    }
}
