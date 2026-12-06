package com.google.android.play.search;

import android.content.Context;
import android.text.Spannable;
import android.text.style.TextAppearanceSpan;

/* loaded from: classes.dex */
public abstract class SuggestionFormatter {
    private final Context mContext;

    /* JADX INFO: Access modifiers changed from: protected */
    public SuggestionFormatter(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void applyTextStyle(int i, Spannable spannable, int i2, int i3) {
        if (i2 != i3) {
            spannable.setSpan(new TextAppearanceSpan(this.mContext, i), i2, i3, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract CharSequence formatSuggestion(String str, String str2, int i, int i2);
}
