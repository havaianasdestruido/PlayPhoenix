package com.google.android.music.ui.adaptivehome;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.innerjam.models.InnerjamPlayButton;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.ui.StateListPlayButton;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class ThrillerHomeCard extends FrameLayout {
    private SimpleArtView mContentArt;
    private TextView mContentDescription;
    private TextView mContentTitle;
    private final Context mContext;
    private ImageView mExplicitIcon;
    private View mGradient;
    private InnerjamDocument mInnerjamDocument;
    private TextView mModuleSubTitle;
    private TextView mModuleTitle;
    MusicEventLogger mMusicEventLogger;
    private View mPageDivider;
    private StateListPlayButton mPlayButton;
    PlaybackClientInterface mPlaybackClient;
    MusicPreferences mPrefs;
    private String mVersion;

    public ThrillerHomeCard(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
        injectDependencies();
    }

    protected void injectDependencies() {
        if (this.mMusicEventLogger == null) {
            this.mMusicEventLogger = Factory.getMusicEventLogger(this.mContext);
        }
        if (this.mPlaybackClient == null) {
            this.mPlaybackClient = PlaybackClient.getInstance(this.mContext);
        }
        if (this.mPrefs == null) {
            this.mPrefs = Factory.getMusicPreferences(this.mContext);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mPlayButton = (StateListPlayButton) findViewById(R.id.play_button);
        this.mContentArt = (SimpleArtView) findViewById(R.id.content_art);
        this.mGradient = findViewById(R.id.bottom_gradient);
        this.mModuleTitle = (TextView) findViewById(R.id.module_title);
        this.mModuleSubTitle = (TextView) findViewById(R.id.module_subtitle);
        this.mPageDivider = findViewById(R.id.page_divider);
        this.mContentTitle = (TextView) findViewById(R.id.content_title);
        this.mExplicitIcon = (ImageView) findViewById(R.id.explicit_icon);
        this.mContentDescription = (TextView) findViewById(R.id.content_description);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i = 0;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredWidth = getMeasuredWidth();
        float f = measuredWidth;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.thriller_home_card_max_height);
        this.mContentArt.setAspectRatio(Math.min(i, dimensionPixelSize) / f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.min((int) (0.833f * f), dimensionPixelSize), 1073741824);
        this.mContentArt.measure(makeMeasureSpec, makeMeasureSpec2);
        this.mGradient.measure(makeMeasureSpec, makeMeasureSpec2);
        setMeasuredDimension(makeMeasureSpec, makeMeasureSpec2);
    }

    public void setModuleHeaderClickHandler(final InnerjamModuleHeaderClickHandler handler) {
        setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.adaptivehome.ThrillerHomeCard.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                handler.onClick(v, ThrillerHomeCard.this.mInnerjamDocument, ThrillerHomeCard.this.mVersion);
            }
        });
    }

    public void bind(ThrillerCardViewModel viewModel) {
        this.mInnerjamDocument = viewModel.getInnerjamDocument();
        this.mVersion = viewModel.getInnerjamVersion();
        if (this.mInnerjamDocument == null) {
            return;
        }
        bindModuleHeader(viewModel);
        bindContent(viewModel);
        bindArt(viewModel);
        bindPlayButton(viewModel);
    }

    private void bindModuleHeader(ThrillerCardViewModel viewModel) {
        this.mModuleTitle.setText(viewModel.getModuleHeaderTitle());
        this.mModuleTitle.setTextColor(viewModel.getModuleHeaderTitleColor());
        if (!TextUtils.isEmpty(viewModel.getModuleHeaderSubtitle())) {
            this.mModuleSubTitle.setVisibility(0);
            this.mModuleSubTitle.setText(viewModel.getModuleHeaderSubtitle());
            this.mModuleSubTitle.setTextColor(viewModel.getModuleHeaderSubtitleColor());
            return;
        }
        this.mModuleSubTitle.setVisibility(8);
    }

    private void bindContent(ThrillerCardViewModel viewModel) {
        this.mContentTitle.setText(viewModel.getContentTitle());
        this.mContentTitle.setTextColor(viewModel.getContentTitleColor());
        if (!TextUtils.isEmpty(viewModel.getContentDescription())) {
            this.mContentDescription.setText(viewModel.getContentDescription());
            this.mContentDescription.setVisibility(0);
            this.mContentDescription.setTextColor(viewModel.getContentDescriptionColor());
        } else {
            this.mContentDescription.setVisibility(8);
        }
        this.mPageDivider.setBackgroundColor(this.mInnerjamDocument.getTitleUnderlineColor());
        this.mExplicitIcon.setVisibility(this.mInnerjamDocument.getExplicitType() != ExplicitType.EXPLICIT ? 8 : 0);
    }

    private void bindArt(ThrillerCardViewModel viewModel) {
        if (viewModel.getBottomGradient(viewModel.getScrimColor()) != null) {
            this.mGradient.setVisibility(0);
            this.mGradient.setBackground(viewModel.getBottomGradient(viewModel.getScrimColor()));
        } else {
            this.mGradient.setVisibility(8);
        }
        if (this.mInnerjamDocument.getModuleHeader() != null && !TextUtils.isEmpty(this.mInnerjamDocument.getModuleHeader().getImageUrl())) {
            Document document = new Document();
            document.setType(Document.Type.HERO_VIEW);
            document.setArtUrl(this.mInnerjamDocument.getModuleHeader().getImageUrl());
            document.setTitle(this.mInnerjamDocument.getModuleHeader().getTitle());
            this.mContentArt.bind(document, ArtType.CONTAINER_HEADER);
            this.mContentArt.setVisibility(0);
            return;
        }
        this.mContentArt.setVisibility(8);
        this.mContentArt.reset();
        this.mPlayButton.reset();
    }

    private void bindPlayButton(ThrillerCardViewModel viewModel) {
        this.mPlayButton.bind(this.mInnerjamDocument.getDocument(), this.mMusicEventLogger, this.mPlaybackClient, Optional.of(ContainerStartContext.builder().setTopLevelSituationId(this.mInnerjamDocument.getSituationId()).setContentCategory(this.mInnerjamDocument.getRadioContentCategory().orNull()).build()), this.mPrefs);
        InnerjamPlayButton innerjamPlayButton = viewModel.getInnerjamPlayButton();
        if (innerjamPlayButton == null) {
            return;
        }
        this.mPlayButton.setBackgroundDiscColor(innerjamPlayButton.getBackgroundColor());
        this.mPlayButton.setRingColor(innerjamPlayButton.getRingColor());
        this.mPlayButton.setForegroundColor(innerjamPlayButton.getForegroundColor());
    }
}
