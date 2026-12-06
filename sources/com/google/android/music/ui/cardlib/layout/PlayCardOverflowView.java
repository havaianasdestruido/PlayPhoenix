package com.google.android.music.ui.cardlib.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.google.android.music.R;
import com.google.android.music.document.Document;

/* loaded from: classes2.dex */
public class PlayCardOverflowView extends ImageView {
    public PlayCardOverflowView(Context context) {
        this(context, null);
    }

    public PlayCardOverflowView(Context context, AttributeSet attrs) {
        super(context, attrs);
        setContentDescription(context.getText(R.string.overflow_menu_description));
    }

    public void setContentDescription(Document document) {
        setContentDescription(getResources().getString(R.string.overflow_menu_description_with_title, document.getDisplayTitle(getContext())));
    }
}
