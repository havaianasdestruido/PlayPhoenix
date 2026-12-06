package com.google.android.music.ui.cardlib.layout;

import android.app.Dialog;
import android.content.Context;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.support.v4.util.Pair;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.google.android.music.R;
import com.google.android.music.ui.cardlib.layout.LegacyPopupMenu;
import com.google.android.music.ui.utils.ViewUtils;

/* loaded from: classes2.dex */
public class PopupSelector extends Dialog {
    private final int mAnchorHeight;
    private final int mAnchorWidth;
    private final int mAnchorX;
    private final int mAnchorY;
    private Context mContext;
    private final LegacyPopupMenu.PopupListAdapter mListAdapter;
    private ListView mListView;
    private ViewGroup mMeasureParent;
    private int mNotificationBarHeight;
    private int mScreenHeight;
    private int mScreenWidth;

    public PopupSelector(Context context, View anchorView, LegacyPopupMenu.PopupListAdapter listAdapter) {
        super(context, R.style.PlayPopupSelector);
        int[] iArr = new int[2];
        anchorView.getLocationOnScreen(iArr);
        this.mAnchorX = iArr[0];
        this.mAnchorY = iArr[1];
        this.mAnchorWidth = anchorView.getWidth();
        this.mAnchorHeight = anchorView.getHeight();
        this.mListAdapter = listAdapter;
        this.mContext = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.popup_selector);
        ListView listView = (ListView) findViewById(R.id.popup_list);
        this.mListView = listView;
        listView.setOverScrollMode(2);
        this.mListView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.android.music.ui.cardlib.layout.PopupSelector.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> list, View view, int position, long id) {
                if (position < 0) {
                    return;
                }
                PopupSelector.this.dismiss();
                PopupSelector.this.mListAdapter.onSelect(position);
            }
        });
        LegacyPopupMenu.PopupListAdapter popupListAdapter = this.mListAdapter;
        if (popupListAdapter != null) {
            this.mListView.setAdapter((ListAdapter) popupListAdapter);
            this.mListAdapter.registerDataSetObserver(new DataSetObserver() { // from class: com.google.android.music.ui.cardlib.layout.PopupSelector.2
                @Override // android.database.DataSetObserver
                public void onChanged() {
                    PopupSelector.this.layoutListView();
                }
            });
        }
        layoutListView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void layoutListView() {
        Window window = getWindow();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        window.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        View findViewById = findViewById(R.id.popup_selector);
        Pair<Integer, Integer> measureContent = measureContent();
        int actionBarHeight = ViewUtils.getActionBarHeight(this.mContext);
        this.mNotificationBarHeight = ViewUtils.getNotificationBarHeight(this.mContext);
        findViewById.measure(View.MeasureSpec.makeMeasureSpec(Math.min(measureContent.first.intValue() + this.mListView.getPaddingLeft() + this.mListView.getPaddingRight(), (this.mScreenWidth * 4) / 5), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.min(measureContent.second.intValue() + this.mListView.getPaddingTop() + this.mListView.getPaddingBottom(), (this.mScreenHeight - actionBarHeight) - this.mNotificationBarHeight), 1073741824));
        findViewById.layout(0, 0, findViewById.getMeasuredWidth(), findViewById.getMeasuredHeight());
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = findViewById.getMeasuredWidth();
        attributes.height = findViewById.getMeasuredHeight();
        calculateWindowPosition(attributes);
        attributes.gravity = 8388659;
        attributes.flags |= 131328;
        window.setAttributes(attributes);
    }

    private void calculateWindowPosition(WindowManager.LayoutParams lp) {
        lp.x = this.mAnchorX;
        lp.y = this.mAnchorY + this.mAnchorHeight;
        if (lp.x > this.mScreenWidth / 2) {
            lp.x -= lp.width - this.mAnchorWidth;
        }
        if (lp.x < 0) {
            lp.x = 0;
        } else {
            int i = lp.x + lp.width;
            int i2 = this.mScreenWidth;
            if (i > i2) {
                lp.x = i2 - lp.width;
            }
        }
        if (lp.y > this.mScreenHeight / 2) {
            lp.y -= lp.height + this.mAnchorHeight;
        }
        int i3 = lp.y;
        int i4 = this.mNotificationBarHeight;
        if (i3 < i4) {
            lp.y = i4;
            return;
        }
        int i5 = lp.y + lp.height;
        int i6 = this.mScreenHeight;
        if (i5 > i6) {
            lp.y = i6 - lp.height;
        }
    }

    private Pair<Integer, Integer> measureContent() {
        int dividerHeight = this.mListView.getDividerHeight();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = this.mListAdapter.getCount();
        View view = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = this.mListAdapter.getItemViewType(i4);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            if (this.mMeasureParent == null) {
                this.mMeasureParent = new FrameLayout(getContext());
            }
            view = this.mListAdapter.getView(i4, view, this.mMeasureParent);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i3 = Math.max(i3, view.getMeasuredWidth());
            i += Math.max(view.getLayoutParams().height, view.getMeasuredHeight()) + dividerHeight;
        }
        if (i == 0) {
            dividerHeight = 0;
        }
        return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i - dividerHeight));
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == 0) {
            cancel();
            return true;
        }
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
        if (event.getEventType() == 32) {
            event.getText().add(getContext().getResources().getString(R.string.show_options));
            return true;
        }
        return super.dispatchPopulateAccessibilityEvent(event);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        boolean onKeyDown = super.onKeyDown(keyCode, event);
        if (onKeyDown) {
            return onKeyDown;
        }
        if (keyCode == 19) {
            cancel();
            return true;
        }
        return false;
    }
}
