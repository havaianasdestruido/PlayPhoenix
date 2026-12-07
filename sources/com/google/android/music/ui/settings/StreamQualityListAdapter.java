package com.google.android.music.ui.settings;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.TextView;
import com.google.android.music.R;
import java.util.List;

/* loaded from: classes2.dex */
public class StreamQualityListAdapter extends ArrayAdapter<StreamQualityListAdapter.StreamQualityListItem> {
    private final int mCheckedItem;
    private final LayoutInflater mInflater;
    private final List<StreamQualityListItem> mItemsList;
    private final int mTextViewResourceId;

    /* loaded from: classes2.dex */
    public static class StreamQualityListItem {
        public final CharSequence mStreamQuality;
        public final CharSequence mStreamQualityDescription;

        public StreamQualityListItem(String quality, String qualityDescription) {
            this.mStreamQuality = quality;
            this.mStreamQualityDescription = qualityDescription;
        }
    }

    public StreamQualityListAdapter(Context context, int textViewResourceId, List<StreamQualityListItem> itemsList, int checkedItem) {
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
        StreamQualityListItem streamQualityListItem = this.mItemsList.get(position);
        CharSequence charSequence = streamQualityListItem.mStreamQuality;
        CharSequence charSequence2 = streamQualityListItem.mStreamQualityDescription;
        TextView textView = (TextView) convertView.findViewById(16908309);
        ((TextView) convertView.findViewById(16908308)).setText(charSequence);
        if (TextUtils.isEmpty(charSequence2)) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence2);
            textView.setSingleLine(false);
            textView.setVisibility(0);
        }
        ((RadioButton) convertView.findViewById(R.id.radio)).setChecked(position == this.mCheckedItem);
        return convertView;
    }
}
