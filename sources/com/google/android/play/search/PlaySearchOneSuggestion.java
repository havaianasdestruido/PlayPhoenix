package com.google.android.play.search;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.play.R;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.image.FifeImageView;

/* loaded from: classes2.dex */
public class PlaySearchOneSuggestion extends RelativeLayout {
    private Drawable mDefaultIconDrawable;
    private FifeImageView mIcon;
    private TextView mSuggestSubText;
    private TextView mSuggestText;
    private final SuggestionFormatter mSuggestionFormatter;

    public PlaySearchOneSuggestion(Context context) {
        this(context, null);
    }

    public PlaySearchOneSuggestion(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlaySearchOneSuggestion(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mSuggestionFormatter = new LevenshteinSuggestionFormatter(context);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mIcon = (FifeImageView) findViewById(R.id.icon);
        this.mSuggestText = (TextView) findViewById(R.id.suggest_text);
        this.mSuggestSubText = (TextView) findViewById(R.id.suggest_subtext);
        this.mDefaultIconDrawable = getContext().getResources().getDrawable(R.drawable.ic_search);
    }

    public void bindSuggestion(final PlaySearchSuggestionModel model, BitmapLoader bitmapLoader, String query) {
        this.mSuggestText.setText(this.mSuggestionFormatter.formatSuggestion(query, model.displayText, R.style.PlaySearchSuggestionText_Query, R.style.PlaySearchSuggestionText_Suggested));
        if (TextUtils.isEmpty(model.subText)) {
            this.mSuggestSubText.setVisibility(8);
        } else {
            this.mSuggestSubText.setVisibility(0);
            this.mSuggestSubText.setText(model.subText);
        }
        bindIcon(model, bitmapLoader, this.mIcon, this.mDefaultIconDrawable);
    }

    protected void bindIcon(final PlaySearchSuggestionModel model, BitmapLoader bitmapLoader, final FifeImageView icon, Drawable fallbackDefaultIconDrawable) {
        if (model.defaultIconDrawable != null) {
            fallbackDefaultIconDrawable = model.defaultIconDrawable;
        }
        icon.clearImage();
        icon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        icon.setBackgroundDrawable(null);
        icon.setDefaultDrawable(fallbackDefaultIconDrawable);
        if (model.iconUrl != null) {
            Uri parse = Uri.parse(model.iconUrl);
            if ("android.resource".equals(parse.getScheme())) {
                icon.setImageURI(parse);
                return;
            } else if (bitmapLoader != null) {
                icon.setOnLoadedListener(new FifeImageView.OnLoadedListener(this) { // from class: com.google.android.play.search.PlaySearchOneSuggestion.1
                    @Override // com.google.android.play.image.FifeImageView.OnLoadedListener
                    public void onLoaded(FifeImageView imageView, Bitmap bitmap) {
                        icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        icon.setBackgroundDrawable(model.iconBackgroundDrawable);
                    }

                    @Override // com.google.android.play.image.FifeImageView.OnLoadedListener
                    public void onLoadedAndFadedIn(FifeImageView imageView) {
                    }
                });
                icon.setImage(model.iconUrl, model.iconUrlSupportsFifeOptions, bitmapLoader);
                return;
            }
        }
        icon.setOnLoadedListener(null);
        icon.setImageDrawable(fallbackDefaultIconDrawable);
    }
}
