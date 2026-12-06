package com.google.android.music.ui.common.viewholders;

import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.ui.search.ClusteredSearchFragment;

/* loaded from: classes2.dex */
public class SuggestedQueryViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    private ClusteredSearchFragment mClusteredSearchFragment;
    private String mCurrentSuggestion;
    private final TextView mTextView;
    public final View rootView;

    public SuggestedQueryViewHolder(View itemView) {
        super(itemView);
        this.rootView = itemView;
        this.mTextView = (TextView) itemView.findViewById(R.id.suggested_query_text);
        this.rootView.setOnClickListener(this);
    }

    public void setSuggestion(ClusteredSearchFragment fragment, String suggestion) {
        this.mClusteredSearchFragment = fragment;
        setSuggestion(suggestion);
    }

    private Fragment getFragment() {
        ClusteredSearchFragment clusteredSearchFragment = this.mClusteredSearchFragment;
        if (clusteredSearchFragment != null) {
            return clusteredSearchFragment;
        }
        return null;
    }

    private void setSuggestion(String suggestion) {
        this.mCurrentSuggestion = suggestion;
        String htmlEncode = TextUtils.htmlEncode(suggestion);
        StringBuilder sb = new StringBuilder(String.valueOf(htmlEncode).length() + 7);
        sb.append("<b>");
        sb.append(htmlEncode);
        sb.append("</b>");
        this.mTextView.setText(Html.fromHtml(getFragment().getString(R.string.suggested_query, sb.toString())));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        ClusteredSearchFragment clusteredSearchFragment = this.mClusteredSearchFragment;
        if (clusteredSearchFragment != null) {
            clusteredSearchFragment.setQuery(this.mCurrentSuggestion);
        }
    }
}
