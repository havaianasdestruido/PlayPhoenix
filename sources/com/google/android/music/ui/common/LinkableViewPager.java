package com.google.android.music.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LinkableViewPager extends ViewPager {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.UI);
    private final String TAG;
    private boolean mForwardingToChild;
    private boolean mIsFakeDragging;
    private boolean mIsNextDisabled;
    private boolean mIsPrevDisabled;
    private float mOriginalDownX;
    private float mOriginalDownY;
    private final float mTouchSlop;
    private List<LinkableViewPager> mViewPagers;

    public LinkableViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.TAG = "LinkableViewPager";
        this.mIsPrevDisabled = false;
        this.mIsNextDisabled = false;
        this.mViewPagers = new ArrayList();
        this.mForwardingToChild = false;
        this.mIsFakeDragging = false;
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public void link(LinkableViewPager pager) {
        pager.mViewPagers.add(this);
        this.mViewPagers.add(pager);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        for (LinkableViewPager linkableViewPager : this.mViewPagers) {
            linkableViewPager.superSetCurrentItem(i);
        }
        super.setCurrentItem(i);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i, boolean smoothScroll) {
        for (LinkableViewPager linkableViewPager : this.mViewPagers) {
            linkableViewPager.superSetCurrentItem(i, smoothScroll);
        }
        super.setCurrentItem(i, smoothScroll);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        return true;
    }

    public void disablePrev(boolean enable) {
        this.mIsPrevDisabled = enable;
    }

    public void disableNext(boolean enable) {
        this.mIsNextDisabled = enable;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        int action = ev.getAction();
        if ((this.mIsPrevDisabled || this.mIsNextDisabled) && action != 0) {
            if (this.mIsPrevDisabled && this.mOriginalDownX + this.mTouchSlop < ev.getX()) {
                return false;
            }
            if (this.mIsNextDisabled && this.mOriginalDownX - this.mTouchSlop > ev.getX()) {
                return false;
            }
        }
        if (!(this.mIsPrevDisabled && this.mIsNextDisabled) && this.mIsFakeDragging) {
            return true;
        }
        for (LinkableViewPager linkableViewPager : this.mViewPagers) {
            if (linkableViewPager.getVisibility() == 0) {
                linkableViewPager.superOnTouchEvent(ev);
            }
        }
        if (action == 0) {
            this.mForwardingToChild = true;
            this.mOriginalDownX = ev.getX();
            this.mOriginalDownY = ev.getY();
        } else if (ev.getAction() == 2 && (Math.abs(ev.getY() - this.mOriginalDownY) > this.mTouchSlop || Math.abs(ev.getX() - this.mOriginalDownX) > this.mTouchSlop)) {
            this.mForwardingToChild = false;
        } else if (action == 3) {
            this.mForwardingToChild = false;
        }
        if (this.mForwardingToChild) {
            float x = ev.getX() + getScrollX();
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt.getLeft() < x && childAt.getRight() > x) {
                    childAt.dispatchTouchEvent(ev);
                    break;
                }
            }
        }
        try {
            return super.onTouchEvent(ev);
        } catch (Exception e) {
            if (LOGV) {
                String valueOf = String.valueOf(ev.toString());
                Log.d("LinkableViewPager", valueOf.length() != 0 ? "Unexpected event action in ViewPager - ".concat(valueOf) : new String("Unexpected event action in ViewPager - "));
            }
            return true;
        }
    }

    private boolean superOnTouchEvent(MotionEvent ev) {
        if (ev.getAction() == 0) {
            this.mIsFakeDragging = true;
        } else if (ev.getAction() == 1 || ev.getAction() == 3) {
            this.mIsFakeDragging = false;
        }
        try {
            return super.onTouchEvent(ev);
        } catch (Exception e) {
            if (LOGV) {
                String valueOf = String.valueOf(ev.toString());
                Log.d("LinkableViewPager", valueOf.length() != 0 ? "Unexpected event action in ViewPager - ".concat(valueOf) : new String("Unexpected event action in ViewPager - "));
            }
            return true;
        }
    }

    private void superSetCurrentItem(int i) {
        super.setCurrentItem(i);
    }

    private void superSetCurrentItem(int i, boolean smoothScroll) {
        super.setCurrentItem(i, smoothScroll);
    }
}
