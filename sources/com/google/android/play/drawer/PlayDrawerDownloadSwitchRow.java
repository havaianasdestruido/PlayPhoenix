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
import com.google.android.play.R;
import com.google.android.play.drawer.PlayDrawerLayout;

/* loaded from: classes2.dex */
class PlayDrawerDownloadSwitchRow extends RelativeLayout implements View.OnClickListener, Checkable, CompoundButton.OnCheckedChangeListener {
    private static final boolean SUPPORTS_STYLED_SWITCH;
    private TextView mActionTextView;
    private boolean mBroadcasting;
    private boolean mChecked;
    private int mCheckedTextColor;
    private OnCheckedChangeListener mListener;
    private Switch mSwitch;
    private final View.OnTouchListener mSwitchTouchListener;
    private int mUncheckedTextColor;

    /* loaded from: classes2.dex */
    public interface OnCheckedChangeListener {
        void onCheckedChanged(PlayDrawerDownloadSwitchRow row, boolean checked);
    }

    static {
        SUPPORTS_STYLED_SWITCH = Build.VERSION.SDK_INT >= 16;
    }

    public PlayDrawerDownloadSwitchRow(Context context) {
        this(context, null);
    }

    public PlayDrawerDownloadSwitchRow(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mSwitchTouchListener = new View.OnTouchListener(this) { // from class: com.google.android.play.drawer.PlayDrawerDownloadSwitchRow.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getActionMasked() == 0) {
                    v.getParent().requestDisallowInterceptTouchEvent(true);
                    return false;
                }
                return false;
            }
        };
        this.mUncheckedTextColor = getResources().getColor(R.color.play_fg_primary);
    }

    public void configure(PlayDrawerLayout.PlayDrawerDownloadSwitchConfig config) {
        if (config.uncheckedTextColor != 0) {
            this.mUncheckedTextColor = config.uncheckedTextColor;
        }
        this.mCheckedTextColor = config.checkedTextColor;
        int i = config.thumbDrawableId;
        int i2 = config.trackDrawableId;
        if (SUPPORTS_STYLED_SWITCH) {
            if (i2 != -1) {
                this.mSwitch.setTrackResource(i2);
            }
            if (i != -1) {
                this.mSwitch.setThumbResource(i);
            }
            this.mSwitch.setContentDescription(config.actionText);
        }
        this.mActionTextView.setText(config.actionText);
        PlayDrawerUtils.setTextAlignmentStart(this.mActionTextView);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mActionTextView = (TextView) findViewById(R.id.action_text);
        setOnClickListener(this);
        View findViewById = findViewById(R.id.switch_button);
        if (findViewById != null) {
            Switch r0 = (Switch) findViewById;
            this.mSwitch = r0;
            r0.setOnCheckedChangeListener(this);
            this.mSwitch.setOnTouchListener(this.mSwitchTouchListener);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean checked) {
        if (this.mChecked != checked) {
            setCheckedNoCallbacks(checked);
            if (this.mBroadcasting) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 14) {
                sendAccessibilityEvent(2048);
            }
            this.mBroadcasting = true;
            OnCheckedChangeListener onCheckedChangeListener = this.mListener;
            if (onCheckedChangeListener != null) {
                onCheckedChangeListener.onCheckedChanged(this, checked);
            }
            this.mBroadcasting = false;
        }
    }

    public void setCheckedNoCallbacks(boolean checked) {
        Switch r0;
        this.mChecked = checked;
        if (SUPPORTS_STYLED_SWITCH && (r0 = this.mSwitch) != null) {
            r0.setChecked(checked);
            this.mSwitch.refreshDrawableState();
        }
        this.mActionTextView.setTextColor(checked ? this.mCheckedTextColor : this.mUncheckedTextColor);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.mChecked;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.mChecked);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int extraSpace) {
        int[] onCreateDrawableState = super.onCreateDrawableState(extraSpace + 1);
        if (this.mChecked) {
            mergeDrawableStates(onCreateDrawableState, new int[]{16843014});
        }
        return onCreateDrawableState;
    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener listener) {
        this.mListener = listener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        toggle();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        if (isChecked != this.mChecked) {
            setChecked(isChecked);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        info.setClassName(CheckBox.class.getName());
        info.setCheckable(true);
        info.setChecked(this.mChecked);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        super.onInitializeAccessibilityEvent(event);
        event.setClassName(PlayDrawerDownloadSwitchRow.class.getName());
        event.setChecked(this.mChecked);
    }
}
