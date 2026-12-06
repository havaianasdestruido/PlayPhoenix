package com.google.android.music.ui.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.support.v4.util.Pair;
import android.support.v4.view.ViewCompat;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import com.google.android.gsf.Gservices;
import com.google.android.music.R;
import com.google.android.play.headerlist.PlayHeaderListLayout;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class ViewUtils {
    public static View createOrReuseView(View convertView, ViewGroup parent, int layoutId) {
        if (convertView == null) {
            return LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        }
        return convertView;
    }

    public static void removeViewFromParent(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    @Deprecated
    public static void fadeViewForPosition(View view, int size, int viewPos, int numberOfFadedItems) {
        int i = size - viewPos;
        float f = 1.0f / (numberOfFadedItems + 1.0f);
        if (viewPos != -1 && size != -1 && i <= numberOfFadedItems) {
            if (i > 0) {
                view.setAlpha(i * f);
                return;
            }
            return;
        }
        view.setAlpha(1.0f);
    }

    public static void fadeOverlayViewForPosition(View view, int size, int viewPos, int numberOfFadedItems) {
        ColorDrawable colorDrawable;
        int i = size - viewPos;
        float f = 1.0f / (numberOfFadedItems + 1.0f);
        if (viewPos != -1 && size != -1 && i <= numberOfFadedItems && i > 0) {
            colorDrawable = new ColorDrawable(Color.argb(Math.round((1.0f - (i * f)) * 255.0f), 255, 255, 255));
        } else {
            colorDrawable = null;
        }
        view.setBackgroundDrawable(colorDrawable);
    }

    public static void getSize(Display display, Point size) {
        display.getSize(size);
    }

    public static boolean canScrollVertically(View v, boolean checkV, int dy, int x, int y) {
        int i;
        int i2;
        if (v instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) v;
            int scrollX = v.getScrollX();
            int scrollY = v.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getVisibility() == 0 && (i = x + scrollX) >= childAt.getLeft() && i < childAt.getRight() && (i2 = y + scrollY) >= childAt.getTop() && i2 < childAt.getBottom() && canScrollVertically(childAt, true, dy, i - childAt.getLeft(), i2 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return checkV && ((v instanceof ListView) || ViewCompat.canScrollVertically(v, -dy));
    }

    public static int getScreenColumnCount(Resources res) {
        return res.getInteger(R.integer.small_card_columns);
    }

    public static Pair<Integer, Integer> getScreenSortedDimensions(Display display) {
        Point rawSize = getRawSize(display);
        return new Pair<>(Integer.valueOf(rawSize.x < rawSize.y ? rawSize.x : rawSize.y), Integer.valueOf(rawSize.x >= rawSize.y ? rawSize.x : rawSize.y));
    }

    public static Point getRawSize(Display display) {
        if (Build.VERSION.SDK_INT >= 17) {
            Point point = new Point();
            display.getRealSize(point);
            return point;
        }
        try {
            return new Point(((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(display, new Object[0])).intValue(), ((Integer) Display.class.getMethod("getRawHeight", new Class[0]).invoke(display, new Object[0])).intValue());
        } catch (Exception e) {
            Point point2 = new Point();
            getSize(display, point2);
            return point2;
        }
    }

    public static void setTextAndExplicitIconForTextView(Context context, TextView textView, CharSequence text) {
        setTextWithAppendedIconAndUsingGivenAccessibilityDescriptionForTextView(context, textView, text, R.drawable.ic_explicit, R.string.accessibility_explicit_content);
    }

    private static void setTextWithAppendedIconAndUsingGivenAccessibilityDescriptionForTextView(Context context, TextView textView, CharSequence text, int iconResourceId, int contentDescriptionStringResourceId) {
        ImageSpan imageSpan = new ImageSpan(context, iconResourceId, 1);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(text).append((CharSequence) " ￼");
        spannableStringBuilder.setSpan(imageSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        textView.setText(spannableStringBuilder);
        textView.setContentDescription(context.getString(R.string.accessibility_concatenation, text, context.getString(contentDescriptionStringResourceId)));
    }

    public static int getActionBarHeight(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return (int) dipToPixels(context, Gservices.getInt(context.getContentResolver(), "music_action_bar_height", 48));
    }

    public static int getNotificationBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return (int) dipToPixels(context, Gservices.getInt(context.getContentResolver(), "music_notification_bar_height", 25));
    }

    public static float dipToPixels(Context context, float dipValue) {
        return TypedValue.applyDimension(1, dipValue, context.getResources().getDisplayMetrics());
    }

    public static int getTabbedPhllSpacerHeight(Context context) {
        return PlayHeaderListLayout.getMinimumHeaderHeight(context, 0, getTabbedPhllBottomMargin(context));
    }

    public static int getTabbedPhllBottomMargin(Context context) {
        return (int) context.getResources().getDimension(R.dimen.tabbed_phll_bottom_margin);
    }

    public static Rect getBoundsMinusAncestorPadding(View view, Rect padding) {
        Rect rect = new Rect();
        rect.left = view.getLeft() - padding.left;
        rect.top = view.getTop() - padding.top;
        rect.right = view.getRight() - padding.left;
        rect.bottom = view.getBottom() - padding.top;
        return rect;
    }

    public static int underlayColor(int overallColor, int overlayColor) {
        Preconditions.checkArgument(Color.alpha(overallColor) == 255);
        Preconditions.checkArgument((16777215 & overlayColor) == 0);
        float alpha = 1.0f / (1.0f - (Color.alpha(overlayColor) / 255.0f));
        return Color.rgb(Math.min(255, (int) ((Color.red(overallColor) * alpha) + 0.5f)), Math.min(255, (int) ((Color.green(overallColor) * alpha) + 0.5f)), Math.min(255, (int) ((Color.blue(overallColor) * alpha) + 0.5f)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        return (com.google.android.music.ui.cardlib.layout.PlayCardView) r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.music.ui.cardlib.layout.PlayCardView getPlayCardFromChildView(android.view.View r4) {
        /*
            int r0 = r4.getId()
            r1 = 0
        L6:
            boolean r2 = r4 instanceof com.google.android.music.ui.cardlib.layout.PlayCardView
            if (r2 != 0) goto L2c
            r3 = 16908290(0x1020002, float:2.3877235E-38)
            if (r0 == r3) goto L2c
            r0 = 16
            if (r1 >= r0) goto L2c
            android.view.ViewParent r0 = r4.getParent()
            if (r0 == 0) goto L2c
            android.view.ViewParent r0 = r4.getParent()
            if (r0 == r4) goto L2c
            android.view.ViewParent r4 = r4.getParent()
            android.view.View r4 = (android.view.View) r4
            int r0 = r4.getId()
            int r1 = r1 + 1
            goto L6
        L2c:
            if (r2 == 0) goto L31
            com.google.android.music.ui.cardlib.layout.PlayCardView r4 = (com.google.android.music.ui.cardlib.layout.PlayCardView) r4
            return r4
        L31:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.ui.utils.ViewUtils.getPlayCardFromChildView(android.view.View):com.google.android.music.ui.cardlib.layout.PlayCardView");
    }

    public static int calculateInSampleSize(final int width, final int height, int displayWidth, int displayHeight) {
        int i = 1;
        if (height > displayHeight || width > displayWidth) {
            int i2 = height / 2;
            int i3 = width / 2;
            while (i2 / i >= displayHeight && i3 / i >= displayWidth) {
                i *= 2;
            }
        }
        return i;
    }
}
