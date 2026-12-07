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
public class EndpointListAdapter extends ArrayAdapter<EndpointListAdapter.EndpointListItem> {
    private final int mCheckedItem;
    private final LayoutInflater mInflater;
    private final List<EndpointListItem> mItemsList;
    private final int mTextViewResourceId;

    /* loaded from: classes2.dex */
    public static class EndpointListItem {
        public final CharSequence mName;
        public final CharSequence mUrl;

        public EndpointListItem(String name, String url) {
            this.mName = name;
            this.mUrl = url;
        }

        public String getUrl() {
            CharSequence charSequence = this.mUrl;
            if (charSequence == null) {
                return null;
            }
            return charSequence.toString();
        }
    }

    public EndpointListAdapter(Context context, int textViewResourceId, List<EndpointListItem> itemsList, int checkedItem) {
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
        EndpointListItem endpointListItem = this.mItemsList.get(position);
        CharSequence charSequence = endpointListItem.mName;
        CharSequence charSequence2 = endpointListItem.mUrl;
        ((TextView) convertView.findViewById(16908308)).setText(charSequence);
        ((TextView) convertView.findViewById(16908309)).setText(charSequence2);
        ((RadioButton) convertView.findViewById(R.id.radio)).setChecked(position == this.mCheckedItem);
        return convertView;
    }
}
