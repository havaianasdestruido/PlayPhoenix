package com.google.android.play.search;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public class PlaySearchSuggestionModel {
    public final Drawable defaultIconDrawable;
    public final String displayText;
    public final String docId;
    public final Drawable iconBackgroundDrawable;
    public final String iconUrl;
    public final boolean iconUrlSupportsFifeOptions;
    public final String subText;
    public final boolean updateQueryOnClick;

    public PlaySearchSuggestionModel(String displayText, String subText, String docId, Drawable defaultIconDrawable, String iconUrl, boolean iconUrlSupportsFifeOptions, Drawable iconBackgroundDrawable) {
        this(displayText, subText, docId, defaultIconDrawable, iconUrl, iconUrlSupportsFifeOptions, iconBackgroundDrawable, true);
    }

    public PlaySearchSuggestionModel(String displayText, String subText, String docId, Drawable defaultIconDrawable, String iconUrl, boolean iconUrlSupportsFifeOptions, Drawable iconBackgroundDrawable, boolean updateQueryOnClick) {
        this.displayText = displayText;
        this.subText = subText;
        this.docId = docId;
        this.defaultIconDrawable = defaultIconDrawable;
        this.iconUrl = iconUrl;
        this.iconUrlSupportsFifeOptions = iconUrlSupportsFifeOptions;
        this.iconBackgroundDrawable = iconBackgroundDrawable;
        this.updateQueryOnClick = updateQueryOnClick;
    }
}
