package com.google.android.music.ui.cardlib.layout;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.log.Log;
import com.google.android.music.ui.cardlib.layout.PlayPopupMenu;
import com.google.android.music.ui.utils.ViewUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LegacyPopupMenu implements DialogInterface.OnDismissListener, PlayPopupMenu {
    private static WeakReference<LegacyPopupMenu> mLegacyPopupMenuRef = new WeakReference<>(null);
    private final boolean mAllowCustomView;
    private final View mAnchor;
    private final Context mContext;
    private DialogInterface.OnDismissListener mOnDismissListener;
    private final List<PopupAction> mPopupActions = new ArrayList();
    private PopupListAdapter mPopupListAdapter;
    private PopupSelector mPopupSelector;

    public static LegacyPopupMenu createInstance(View anchor) {
        if (mLegacyPopupMenuRef.get() != null) {
            Log.v("LegacyPopupMenu", "Can't create new LegacyPopupMenu unless active one is dismissed");
            return null;
        }
        LegacyPopupMenu legacyPopupMenu = new LegacyPopupMenu(anchor.getContext(), anchor, true);
        mLegacyPopupMenuRef = new WeakReference<>(legacyPopupMenu);
        return legacyPopupMenu;
    }

    public static void dismiss() {
        LegacyPopupMenu legacyPopupMenu = mLegacyPopupMenuRef.get();
        if (legacyPopupMenu != null) {
            PopupSelector popupSelector = legacyPopupMenu.mPopupSelector;
            if (popupSelector != null) {
                popupSelector.dismiss();
            }
            mLegacyPopupMenuRef.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PopupAction {
        private final PlayPopupMenu.OnActionSelectedListener mActionListener;
        private View mCachedCustomRow;
        private final View mCustomView;
        private final boolean mIsEnabled;
        private final String mTitle;

        public PopupAction(CharSequence title, boolean isEnabled, View customView, PlayPopupMenu.OnActionSelectedListener actionListener) {
            this.mTitle = title.toString();
            this.mIsEnabled = isEnabled;
            this.mCustomView = customView;
            this.mActionListener = actionListener;
        }

        public String toString() {
            return this.mTitle;
        }
    }

    /* loaded from: classes2.dex */
    public static class PopupListAdapter extends ArrayAdapter<PopupAction> {
        private static final int CUSTOM_ROW_LAYOUT = R.layout.play_popup_selector_custom_item;
        private final boolean mAllowCustomView;

        public PopupListAdapter(Context context, boolean allowCustomView, List<PopupAction> popupActions) {
            super(context, R.layout.music_play_popup_selector_item, 16908308, popupActions);
            this.mAllowCustomView = allowCustomView;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return this.mAllowCustomView ? 2 : 1;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int position) {
            return getItem(position).mCustomView != null ? 1 : 0;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return true;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            View view;
            PopupAction item = getItem(position);
            if (this.mAllowCustomView && item.mCustomView != null) {
                if (item.mCachedCustomRow == null) {
                    View inflate = LayoutInflater.from(parent.getContext()).inflate(CUSTOM_ROW_LAYOUT, (ViewGroup) null);
                    ((TextView) inflate.findViewById(16908308)).setText(item.toString());
                    ViewUtils.removeViewFromParent(item.mCustomView);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 8388629;
                    ((ViewGroup) inflate.findViewById(16908290)).addView(item.mCustomView, layoutParams);
                    item.mCachedCustomRow = inflate;
                }
                view = item.mCachedCustomRow;
            } else {
                view = super.getView(position, convertView, parent);
            }
            view.setEnabled(item.mIsEnabled);
            return view;
        }

        public void onSelect(int position) {
            PlayPopupMenu.OnActionSelectedListener onActionSelectedListener = getItem(position).mActionListener;
            if (onActionSelectedListener != null) {
                onActionSelectedListener.onActionSelected();
            }
        }
    }

    private LegacyPopupMenu(Context context, View anchor, boolean allowCustomView) {
        this.mContext = context;
        this.mAnchor = anchor;
        this.mAllowCustomView = allowCustomView;
    }

    public void addMenuItem(CharSequence title, boolean isEnabled, PlayPopupMenu.OnActionSelectedListener onActionSelectedListener) {
        this.mPopupActions.add(new PopupAction(title, isEnabled, null, onActionSelectedListener));
    }

    public void show() {
        PopupListAdapter popupListAdapter = this.mPopupListAdapter;
        if (popupListAdapter != null) {
            popupListAdapter.notifyDataSetChanged();
            return;
        }
        this.mPopupListAdapter = new PopupListAdapter(this.mContext, this.mAllowCustomView, this.mPopupActions);
        PopupSelector popupSelector = new PopupSelector(this.mContext, this.mAnchor, this.mPopupListAdapter);
        this.mPopupSelector = popupSelector;
        popupSelector.setOnDismissListener(this);
        this.mPopupSelector.show();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        this.mPopupSelector = null;
        DialogInterface.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    public void setOnDismissListener(DialogInterface.OnDismissListener listener) {
        this.mOnDismissListener = listener;
    }
}
