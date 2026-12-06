package com.google.android.music.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import com.google.android.music.R;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.music.utils.RatingsUtil;

/* loaded from: classes2.dex */
public class RatingSelector extends FrameLayout implements View.OnClickListener {
    private AccessibilityManager mAccessibilityManager;
    private Context mContext;
    private int mRating;
    private RatingListener mRatingListener;
    private ImageButton mThumbsDown;
    private ImageButton mThumbsUp;
    private View mThumbsView;

    /* loaded from: classes2.dex */
    public interface RatingListener {
        void onRatingChanged(int rating);
    }

    public RatingSelector(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
        this.mAccessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
    }

    public RatingSelector(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        View findViewById = findViewById(R.id.ratingThumbs);
        this.mThumbsView = findViewById;
        this.mThumbsUp = (ImageButton) findViewById.findViewById(R.id.thumbsup);
        this.mThumbsDown = (ImageButton) this.mThumbsView.findViewById(R.id.thumbsdown);
        int dimension = (int) getResources().getDimension(R.dimen.now_playing_rating_padding);
        if (!isInEditMode()) {
            MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(this.mContext, this);
            try {
                prepButton(this.mThumbsUp, dimension, musicPreferences);
                prepButton(this.mThumbsDown, dimension, musicPreferences);
            } finally {
                MusicPreferences.releaseMusicPreferences(this);
            }
        }
    }

    private void prepButton(ImageButton button, int padding, MusicPreferences preferences) {
        button.setOnClickListener(this);
        if (!preferences.isTabletMusicExperience()) {
            button.setPadding(padding, padding, padding, padding);
        }
    }

    public void setRating(int rating) {
        this.mRating = RatingsUtil.convertRatingToThumbs(rating);
        updateRating(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.thumbsup) {
            changeRating(5);
        } else if (id == R.id.thumbsdown) {
            changeRating(1);
        } else {
            String valueOf = String.valueOf(view);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb.append("Unknown view clicked on: ");
            sb.append(valueOf);
            throw new RuntimeException(sb.toString());
        }
    }

    private void changeRating(int rating) {
        if (this.mRating == rating) {
            this.mRating = 0;
        } else {
            this.mRating = rating;
        }
        this.mRatingListener.onRatingChanged(this.mRating);
        updateRating(true);
    }

    private void updateRating(boolean shouldAnnounce) {
        String string = this.mContext.getResources().getString(R.string.accessibility_rating_added);
        if (RatingsUtil.isThumbsUp(this.mRating)) {
            this.mThumbsUp.setSelected(true);
            this.mThumbsDown.setSelected(false);
        } else if (RatingsUtil.isThumbsDown(this.mRating)) {
            this.mThumbsUp.setSelected(false);
            this.mThumbsDown.setSelected(true);
        } else {
            this.mThumbsUp.setSelected(false);
            this.mThumbsDown.setSelected(false);
            string = this.mContext.getResources().getString(R.string.accessibility_rating_removed);
        }
        if (shouldAnnounce) {
            AccessibilityManager accessibilityManager = this.mAccessibilityManager;
            View view = this.mThumbsView;
            AccessibilityUtils.announceTextForAccessibility(accessibilityManager, view, string, view.getClass().getName(), this.mContext.getPackageName());
        }
    }

    public void setRatingListener(RatingListener listener) {
        this.mRatingListener = listener;
    }
}
