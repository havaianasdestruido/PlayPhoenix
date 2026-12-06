package com.google.android.play.search;

import android.content.Context;
import android.text.Spannable;
import android.text.style.TextAppearanceSpan;

/* loaded from: classes2.dex */
public abstract class SuggestionFormatter {
    private final Context mContext;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract CharSequence formatSuggestion(String query, String suggestion, int matchedStyle, int unmatchedStyle);

    /* JADX INFO: Access modifiers changed from: protected */
    public SuggestionFormatter(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyTextStyle(int style, Spannable text, int start, int end) {
        if (start != end) {
            text.setSpan(new TextAppearanceSpan(this.mContext, style), start, end, 0);
        }
    }
}
