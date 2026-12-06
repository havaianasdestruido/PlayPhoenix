package com.google.android.play.drawer;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.google.android.play.R$color;
import com.google.android.play.R$id;

/* loaded from: classes.dex */
class PlayDrawerDownloadSwitchRow extends RelativeLayout implements Checkable, View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    private static final boolean SUPPORTS_STYLED_SWITCH;
    private TextView mActionTextView;
    private boolean mBroadcasting;
    private boolean mChecked;
    private int mCheckedTextColor;
    private OnCheckedChangeListener mListener;
    private Switch mSwitch;
    private final View.OnTouchListener mSwitchTouchListener;
    private int mUncheckedTextColor;

    /* loaded from: classes.dex */
    public interface OnCheckedChangeListener {
        void onCheckedChanged(PlayDrawerDownloadSwitchRow playDrawerDownloadSwitchRow, boolean z);
    }

    static {
        SUPPORTS_STYLED_SWITCH = Build.VERSION.SDK_INT >= 16;
    }

    public PlayDrawerDownloadSwitchRow(Context context) {
        this(context, null);
    }

    public PlayDrawerDownloadSwitchRow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSwitchTouchListener = new View.OnTouchListener(this) { // from class: com.google.android.play.drawer.PlayDrawerDownloadSwitchRow.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() == 0) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    return false;
                }
                return false;
            }
        };
        this.mUncheckedTextColor = getResources().getColor(R$color.play_fg_primary);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.mChecked;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (z != this.mChecked) {
            setChecked(z);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        toggle();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (this.mChecked) {
            mergeDrawableStates(onCreateDrawableState, new int[]{16843014});
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mActionTextView = (TextView) findViewById(R$id.action_text);
        setOnClickListener(this);
        View findViewById = findViewById(R$id.switch_button);
        if (findViewById != null) {
            Switch r0 = (Switch) findViewById;
            this.mSwitch = r0;
            r0.setOnCheckedChangeListener(this);
            this.mSwitch.setOnTouchListener(this.mSwitchTouchListener);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(PlayDrawerDownloadSwitchRow.class.getName());
        accessibilityEvent.setChecked(this.mChecked);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(CheckBox.class.getName());
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.mChecked);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.mChecked != z) {
            setCheckedNoCallbacks(z);
            if (this.mBroadcasting) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 14) {
                sendAccessibilityEvent(2048);
            }
            this.mBroadcasting = true;
            OnCheckedChangeListener onCheckedChangeListener = this.mListener;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, z);
            }
            this.mBroadcasting = false;
        }
    }

    public void setCheckedNoCallbacks(boolean z) {
        Switch r0;
        this.mChecked = z;
        if (SUPPORTS_STYLED_SWITCH && (r0 = this.mSwitch) != null) {
            r0.setChecked(z);
            this.mSwitch.refreshDrawableState();
        }
        this.mActionTextView.setTextColor(z ? this.mCheckedTextColor : this.mUncheckedTextColor);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.mChecked);
    }
}
