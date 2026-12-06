package com.google.android.libraries.bind.data;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.libraries.bind.R;
import com.google.android.libraries.bind.data.Data;
import com.google.android.libraries.bind.logging.Logd;

/* loaded from: classes.dex */
public class BoundHelper {
    private static final Logd LOGD = Logd.get(BoundHelper.class);
    private Integer bindBackgroundKey;
    private Integer bindContentDescriptionKey;
    private Integer bindEnabledKey;
    private Integer bindImportantForAccessibilityKey;
    private Integer bindInvisibilityKey;
    private Integer bindMinHeightKey;
    private Integer bindOnClickListenerKey;
    private Integer bindTransitionNameKey;
    private Integer bindVisibilityKey;
    protected final Context context;
    private final int invisibilityMode;
    protected final View view;

    public BoundHelper(Context context, AttributeSet attrs, View view) {
        this.context = context;
        this.view = view;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.BoundView);
        this.bindBackgroundKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindBackground);
        this.bindContentDescriptionKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindContentDescription);
        this.bindImportantForAccessibilityKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindImportantForAccessibility);
        this.bindEnabledKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindEnabled);
        this.bindOnClickListenerKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindOnClickListener);
        this.bindInvisibilityKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindInvisibility);
        this.bindMinHeightKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindMinHeight);
        this.bindVisibilityKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindVisibility);
        this.bindTransitionNameKey = getInteger(obtainStyledAttributes, R.styleable.BoundView_bindTransitionName);
        this.invisibilityMode = obtainStyledAttributes.getInteger(R.styleable.BoundView_invisibilityMode, 8);
        obtainStyledAttributes.recycle();
    }

    public void updateBoundData(Data data) {
        bindBackground(data);
        bindContentDescription(data);
        bindImportantForAccessibility(data);
        bindEnabled(data);
        bindInvisibility(data);
        bindMinHeight(data);
        bindOnClickListener(data);
        bindTransitionName(data);
        bindVisibility(data);
    }

    public static Integer getInteger(TypedArray a2, int attr) {
        int resourceId = a2.getResourceId(attr, Integer.MAX_VALUE);
        if (resourceId == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(resourceId);
    }

    public static <V> Data.Key<V> getDataKey(TypedArray a2, int attr) {
        int resourceId = a2.getResourceId(attr, Integer.MAX_VALUE);
        if (resourceId == Integer.MAX_VALUE) {
            return null;
        }
        return Data.key(resourceId);
    }

    private void bindBackground(Data data) {
        Integer num = this.bindBackgroundKey;
        if (num != null) {
            Object obj = data == null ? null : data.get(num.intValue(), this.context);
            if (obj == null) {
                this.view.setBackgroundResource(0);
            } else if (obj instanceof Integer) {
                this.view.setBackgroundResource(((Integer) obj).intValue());
            } else if (obj instanceof Drawable) {
                this.view.setBackground((Drawable) obj);
            } else if (obj instanceof String) {
                setBackgroundDrawable((String) obj);
            } else {
                LOGD.e("Unrecognized bound background for key: %s", this.bindBackgroundKey);
            }
        }
    }

    protected void setBackgroundDrawable(String colorHexString) {
        this.view.setBackground(new ColorDrawable(Color.parseColor(colorHexString)));
    }

    private void bindContentDescription(Data data) {
        Integer num = this.bindContentDescriptionKey;
        if (num != null) {
            this.view.setContentDescription(data == null ? null : (CharSequence) data.get(num.intValue()));
        }
    }

    private void bindImportantForAccessibility(Data data) {
        Integer num = this.bindImportantForAccessibilityKey;
        if (num != null) {
            Integer num2 = data == null ? null : (Integer) data.get(num.intValue(), this.context);
            ViewCompat.setImportantForAccessibility(this.view, num2 == null ? 0 : num2.intValue());
        }
    }

    private void bindTransitionName(Data data) {
        if (this.bindTransitionNameKey != null && Build.VERSION.SDK_INT >= 21) {
            this.view.setTransitionName(data == null ? null : data.getAsString(this.bindTransitionNameKey.intValue(), this.context));
        }
    }

    private void bindEnabled(Data data) {
        Integer num = this.bindEnabledKey;
        if (num != null) {
            this.view.setEnabled((data == null || !data.containsKey(num.intValue()) || data.get(this.bindEnabledKey.intValue(), this.context).equals(Boolean.FALSE)) ? false : true);
        }
    }

    private void bindMinHeight(Data data) {
        Integer num = this.bindMinHeightKey;
        if (num != null) {
            Number number = data == null ? 0 : (Number) data.get(num.intValue(), this.context);
            this.view.setMinimumHeight(number != null ? number.intValue() : 0);
        }
    }

    private void bindOnClickListener(Data data) {
        Integer num = this.bindOnClickListenerKey;
        if (num != null) {
            View.OnClickListener onClickListener = data == null ? null : (View.OnClickListener) data.get(num.intValue(), this.context);
            this.view.setOnClickListener(onClickListener);
            if (onClickListener == null) {
                this.view.setClickable(false);
            }
        }
    }

    private void bindInvisibility(Data data) {
        int invisibility = getInvisibility(data);
        if (invisibility >= 0) {
            this.view.setVisibility(invisibility);
        }
    }

    public int getInvisibility(Data data) {
        return getVisibility(this.context, data, this.bindInvisibilityKey, Integer.valueOf(this.invisibilityMode), true);
    }

    private void bindVisibility(Data data) {
        int visibility = getVisibility(data);
        if (visibility >= 0) {
            this.view.setVisibility(visibility);
        }
    }

    public int getVisibility(Data data) {
        return getVisibility(this.context, data, this.bindVisibilityKey, Integer.valueOf(this.invisibilityMode), false);
    }

    private static int getVisibility(Context context, Data data, Integer key, Integer invisibilityMode, boolean negate) {
        int intValue;
        if (key != null) {
            if (data == null || !data.containsKey(key.intValue())) {
                intValue = invisibilityMode.intValue();
            } else if (data.get(key.intValue(), context) instanceof Boolean) {
                intValue = ((Boolean) data.get(key.intValue(), context)).booleanValue() ? 0 : invisibilityMode.intValue();
            } else {
                intValue = 0;
            }
            if (negate) {
                if (intValue == 0) {
                    return invisibilityMode.intValue();
                }
                return 0;
            }
            return intValue;
        }
        return -1;
    }
}
