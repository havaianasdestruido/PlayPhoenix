package com.google.android.music.ui.settings;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import com.google.android.music.R;
import java.util.List;

/* loaded from: classes2.dex */
public class CastAppIdListAdapter extends ArrayAdapter<CastAppIdListAdapter.CastAppIdListItem> {
    private final int mCheckedItem;
    private final LayoutInflater mInflater;
    private final List<CastAppIdListItem> mItemsList;
    private final int mTextViewResourceId;

    /* loaded from: classes2.dex */
    public static class CastAppIdListItem {
        public final CharSequence mCastAppId;
        public final CharSequence mName;

        public CastAppIdListItem(String name, String castAppId) {
            this.mName = name;
            this.mCastAppId = castAppId;
        }

        public String getCastAppId() {
            CharSequence charSequence = this.mCastAppId;
            if (charSequence == null) {
                return null;
            }
            return charSequence.toString();
        }
    }

    public CastAppIdListAdapter(Context context, int textViewResourceId, List<CastAppIdListItem> itemsList, int checkedItem) {
        super(context, textViewResourceId, itemsList);
        this.mTextViewResourceId = textViewResourceId;
        this.mItemsList = itemsList;
        this.mCheckedItem = checkedItem;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = this.mInflater.inflate(this.mTextViewResourceId, (ViewGroup) null);
        }
        if (position < 0 || position >= this.mItemsList.size()) {
            return convertView;
        }
        CastAppIdListItem castAppIdListItem = this.mItemsList.get(position);
        CharSequence charSequence = castAppIdListItem.mName;
        CharSequence charSequence2 = castAppIdListItem.mCastAppId;
        ((TextView) convertView.findViewById(16908308)).setText(charSequence);
        ((TextView) convertView.findViewById(16908309)).setText(charSequence2);
        ((RadioButton) convertView.findViewById(R.id.radio)).setChecked(position == this.mCheckedItem);
        return convertView;
    }
}
