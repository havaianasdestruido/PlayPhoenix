package com.google.android.music.ui.cardlib.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.innerjam.models.InnerjamPlayButton;
import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ExplicitType;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.PlayButtonBase;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.common.KeepOnView;
import com.google.android.music.utils.AccessibilityUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.StringUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.android.play.cardview.CardViewGroupDelegate;
import com.google.android.play.cardview.CardViewGroupDelegates;
import com.google.android.play.layout.ForegroundRelativeLayout;
import com.google.android.play.utils.PlayTouchDelegate;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class PlayCardView extends ForegroundRelativeLayout implements KeepOnView.KeepOnCallback {
    private boolean mCanShowExplicitIcon;
    private boolean mCanShowPodcastIcon;
    protected TextView mCardNumberView;
    protected TextView mDescription;
    private Document mDocument;
    protected TextView mDurationSubtitleSeparator;
    protected ImageView mExplicitIcon;
    protected KeepOnView mKeepOn;
    MusicEventLogger mLogger;
    protected Rect mOldOverflowArea;
    protected PlayCardOverflowView mOverflow;
    protected Rect mOverflowArea;
    protected int mOverflowTouchExtend;
    protected PlayButtonBase mPlayButton;
    protected ImageView mPodcastIcon;
    MusicPreferences mPrefs;
    protected PlayCardReason mReason1;
    protected View mRoot;
    protected TextView mSubtitle;
    protected SimpleArtView mThumbnail;
    protected float mThumbnailAspectRatio;
    protected TextView mTitle;
    private Document mTopLevelSituationDoc;
    protected TextView mTrackDuration;

    /* loaded from: classes2.dex */
    public interface ContextMenuDelegate {
        void onContextMenuPressed(PlayCardView cardView, View anchor);
    }

    public PlayCardView(Context context) {
        this(context, null);
    }

    public PlayCardView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs, 0);
    }

    public PlayCardView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(context, attrs, defStyle);
    }

    private void init(Context context, AttributeSet attrs, int defStyle) {
        this.mOverflowTouchExtend = context.getResources().getDimensionPixelSize(R.dimen.music_play_card_overflow_touch_extend);
        this.mOverflowArea = new Rect();
        this.mOldOverflowArea = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.PlayCardViewGroup, defStyle, 0);
        if (obtainStyledAttributes.hasValue(R.styleable.PlayCardViewGroup_playCardBackgroundColor)) {
            getCardViewGroupDelegate().initialize(this, context, attrs, defStyle);
        }
        obtainStyledAttributes.recycle();
        injectDependencies();
    }

    protected void injectDependencies() {
        if (this.mLogger == null) {
            this.mLogger = Factory.getMusicEventLogger(getContext());
        }
        if (this.mPrefs == null) {
            this.mPrefs = Factory.getMusicPreferences(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mRoot = getRootView();
        this.mThumbnail = (SimpleArtView) findViewById(R.id.li_thumbnail_frame);
        this.mTitle = (TextView) findViewById(R.id.li_title);
        this.mSubtitle = (TextView) findViewById(R.id.li_subtitle);
        this.mCardNumberView = (TextView) findViewById(R.id.li_card_number);
        this.mReason1 = (PlayCardReason) findViewById(R.id.li_reason_1);
        this.mOverflow = (PlayCardOverflowView) findViewById(R.id.li_overflow);
        this.mDescription = (TextView) findViewById(R.id.li_description);
        this.mTrackDuration = (TextView) findViewById(R.id.li_duration);
        this.mPlayButton = (PlayButtonBase) findViewById(R.id.li_play_button);
        this.mPodcastIcon = (ImageView) findViewById(R.id.podcast_icon);
        this.mKeepOn = (KeepOnView) findViewById(R.id.li_pin_button);
        this.mExplicitIcon = (ImageView) findViewById(R.id.li_explicit_icon);
        this.mDurationSubtitleSeparator = (TextView) findViewById(R.id.subtitle_duration_separator);
    }

    public void setThumbnailAspectRatio(float thumbnailAspectRatio) {
        this.mThumbnailAspectRatio = thumbnailAspectRatio;
    }

    public Document getDocument() {
        return this.mDocument;
    }

    public void clearThumbnail() {
        SimpleArtView simpleArtView = this.mThumbnail;
        if (simpleArtView != null) {
            simpleArtView.reset();
        }
    }

    public void bind(final InnerjamDocument innerjamDocument, final ContextMenuDelegate contextMenuDelegate) {
        Document document = innerjamDocument.getDocument();
        bind(document, contextMenuDelegate, document);
        View view = this.mRoot;
        if (view != null) {
            view.setContentDescription(innerjamDocument.getA11yText());
        }
        if (this.mCardNumberView != null && !TextUtils.isEmpty(innerjamDocument.getNumber())) {
            this.mCardNumberView.setVisibility(0);
            this.mCardNumberView.setText(innerjamDocument.getNumber());
            if (innerjamDocument.getNumberColor() != Integer.MAX_VALUE) {
                this.mCardNumberView.setTextColor(innerjamDocument.getNumberColor());
            }
            if (innerjamDocument.getNumberBackgroundColor() != Integer.MAX_VALUE) {
                this.mCardNumberView.setBackgroundColor(innerjamDocument.getNumberBackgroundColor());
            }
        }
    }

    public void bind(final Document doc, final ContextMenuDelegate contextMenuDelegate) {
        bind(doc, contextMenuDelegate, null);
    }

    public void bind(final Document doc, final ContextMenuDelegate contextMenuDelegate, final Document topLevelSituationDoc) {
        Optional<ContainerStartContext> of;
        TextView textView;
        TextView textView2;
        this.mDocument = doc;
        this.mTopLevelSituationDoc = topLevelSituationDoc;
        Context context = getContext();
        if (doc != null) {
            if (this.mTitle != null) {
                if (doc.getTitle() != null) {
                    this.mTitle.setVisibility(0);
                    this.mTitle.setText(doc.getDisplayTitle(context));
                } else {
                    this.mTitle.setVisibility(8);
                }
            }
            if (this.mSubtitle != null) {
                String subTitle = doc.getSubTitle();
                if (subTitle != null) {
                    this.mSubtitle.setVisibility(0);
                    this.mSubtitle.setText(subTitle);
                } else {
                    this.mSubtitle.setVisibility(8);
                }
            }
            if (this.mDescription != null) {
                if (!TextUtils.isEmpty(doc.getDescription())) {
                    this.mDescription.setVisibility(0);
                    this.mDescription.setText(doc.getDescription());
                } else {
                    this.mDescription.setVisibility(8);
                }
            }
            if (this.mTrackDuration != null && doc.getDuration() > 0) {
                this.mTrackDuration.setVisibility(0);
                this.mTrackDuration.setText(StringUtils.makeTimeString(context, doc.getDuration()));
                this.mTrackDuration.setContentDescription(AccessibilityUtils.makeAccessibilityTimeString(getContext(), doc.getDuration()));
            }
            TextView textView3 = this.mSubtitle;
            if (textView3 != null && textView3.getVisibility() == 0 && (textView = this.mTrackDuration) != null && textView.getVisibility() == 0 && (textView2 = this.mDurationSubtitleSeparator) != null) {
                textView2.setVisibility(0);
            }
            SimpleArtView simpleArtView = this.mThumbnail;
            if (simpleArtView != null) {
                simpleArtView.setVisibility(0);
                this.mThumbnail.setAspectRatio(this.mThumbnailAspectRatio);
                this.mThumbnail.bind(doc, getArtType());
            }
            PlayButtonBase playButtonBase = this.mPlayButton;
            if (playButtonBase != null) {
                MusicEventLogger musicEventLogger = this.mLogger;
                PlaybackClientInterface playbackClient = PlaybackClient.getInstance(getContext());
                if (this.mTopLevelSituationDoc == null) {
                    of = Optional.absent();
                } else {
                    of = Optional.of(ContainerStartContext.builder().setTopLevelSituationId(this.mTopLevelSituationDoc.getSituationId()).build());
                }
                playButtonBase.bind(doc, musicEventLogger, playbackClient, of, this.mPrefs);
            }
            if (this.mReason1 != null) {
                if (doc.getReason1() != null) {
                    this.mReason1.setVisibility(0);
                    this.mReason1.bind(String.valueOf(doc.getReason1()).concat(" "), null);
                    this.mReason1.setReasonIcon(doc);
                } else {
                    this.mReason1.setVisibility(8);
                }
            }
            setupKeepOn(doc, this.mKeepOn);
            if (contextMenuDelegate != null) {
                this.mOverflow.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.cardlib.layout.PlayCardView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        ContextMenuDelegate contextMenuDelegate2 = contextMenuDelegate;
                        PlayCardView playCardView = PlayCardView.this;
                        contextMenuDelegate2.onContextMenuPressed(playCardView, playCardView.mOverflow);
                    }
                });
            }
            setVisibility(0);
            if (this.mOverflow != null) {
                if (doc.shouldShowContextMenu(this.mPrefs)) {
                    this.mOverflow.setEnabled(true);
                    this.mOverflow.setVisibility(0);
                } else {
                    this.mOverflow.setEnabled(false);
                    this.mOverflow.setVisibility(8);
                }
                this.mOverflow.setContentDescription(doc);
            }
            if (this.mPodcastIcon != null) {
                this.mCanShowPodcastIcon = doc.isSituationContainsPodlists();
            }
            if (this.mExplicitIcon != null) {
                this.mCanShowExplicitIcon = doc.getExplicitType() == ExplicitType.EXPLICIT;
            }
            if (this.mCardNumberView != null && doc.getAdapterPosition() > -1) {
                this.mCardNumberView.setVisibility(0);
                this.mCardNumberView.setText(String.valueOf(doc.getAdapterPosition() + 1));
            }
            setVisibilityOfCornerIcons();
            return;
        }
        bindNoDocument();
    }

    public void setPlayButtonAppearance(InnerjamPlayButton innerjamPlayButton) {
        PlayButtonBase playButtonBase = this.mPlayButton;
        if (playButtonBase != null && innerjamPlayButton != null) {
            playButtonBase.setBackgroundDiscColor(innerjamPlayButton.getBackgroundColor());
            this.mPlayButton.setRingColor(innerjamPlayButton.getRingColor());
            this.mPlayButton.setForegroundColor(innerjamPlayButton.getForegroundColor());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isLayoutRtl() {
        if (Build.VERSION.SDK_INT >= 17) {
            return isLayoutRtlOnJellyBeanAndNewer();
        }
        return false;
    }

    private boolean isLayoutRtlOnJellyBeanAndNewer() {
        return getLayoutDirection() == 1;
    }

    private void setupKeepOn(final Document doc, final KeepOnView keepon) {
        if (keepon == null) {
            return;
        }
        if (doc == null || doc.getType() == null) {
            keepon.setSongList(null);
            return;
        }
        SongList songList = doc.getSongList(getContext());
        if (!Feature.get().isDownloadForOfflineUseAvailable(getContext()) || songList == null || !songList.supportsOfflineCaching(getContext())) {
            keepon.setSongList(null);
        } else if (doc.getType() == Document.Type.RADIO && doc.getId() <= 0) {
            final String radioSeedId = doc.getRadioSeedId();
            final int radioSeedType = doc.getRadioSeedType();
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.cardlib.layout.PlayCardView.2
                private long mRadioId = -1;

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    this.mRadioId = MusicContent.RadioStations.getRadioIdIfAvailable(PlayCardView.this.getContext(), radioSeedId, radioSeedType);
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    long j = this.mRadioId;
                    if (j != -1) {
                        doc.setId(j);
                    }
                    SongList songList2 = doc.getSongList(PlayCardView.this.getContext());
                    if (songList2 != null) {
                        keepon.setSongList(songList2);
                    }
                }
            });
        } else {
            SongList songList2 = doc.getSongList(getContext(), true);
            if (songList2 != null) {
                keepon.setSongList(songList2);
            }
        }
    }

    public void bindLoading() {
        this.mTitle.setVisibility(0);
        TextView textView = this.mSubtitle;
        if (textView != null) {
            textView.setVisibility(8);
        }
        SimpleArtView simpleArtView = this.mThumbnail;
        if (simpleArtView != null) {
            simpleArtView.reset();
            this.mThumbnail.setVisibility(0);
        }
        TextView textView2 = this.mDescription;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        PlayCardReason playCardReason = this.mReason1;
        if (playCardReason != null) {
            playCardReason.setVisibility(8);
        }
        TextView textView3 = this.mCardNumberView;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        this.mOverflow.setVisibility(8);
        setVisibility(0);
    }

    public void bindNoDocument() {
        setVisibility(4);
        PlayButtonBase playButtonBase = this.mPlayButton;
        if (playButtonBase != null) {
            playButtonBase.setOnClickListener(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        TextView textView = this.mDescription;
        if (textView != null) {
            textView.setMaxLines(100);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        TextView textView2 = this.mDescription;
        if (textView2 != null) {
            int measuredHeight = textView2.getMeasuredHeight();
            Layout layout = this.mDescription.getLayout();
            int i = 0;
            while (i < layout.getLineCount()) {
                if (layout.getLineBottom(i) <= measuredHeight) {
                    i++;
                } else {
                    this.mDescription.setMaxLines(i);
                    this.mDescription.setVisibility(i < 2 ? 4 : 0);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.ForegroundRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        KeepOnView keepOnView;
        super.onLayout(changed, l, t, r, b);
        if (this.mOverflow != null || ((keepOnView = this.mKeepOn) != null && !keepOnView.isInformationalOnly())) {
            View view = this.mOverflow;
            if (view == null) {
                view = this.mKeepOn;
            }
            view.getHitRect(this.mOverflowArea);
            this.mOverflowArea.top -= this.mOverflowTouchExtend;
            this.mOverflowArea.bottom += this.mOverflowTouchExtend;
            this.mOverflowArea.left -= this.mOverflowTouchExtend;
            this.mOverflowArea.right += this.mOverflowTouchExtend;
            if (this.mOverflowArea.top == this.mOldOverflowArea.top && this.mOverflowArea.bottom == this.mOldOverflowArea.bottom && this.mOverflowArea.left == this.mOldOverflowArea.left && this.mOverflowArea.right == this.mOldOverflowArea.right) {
                return;
            }
            setTouchDelegate(new PlayTouchDelegate(this.mOverflowArea, view));
            this.mOldOverflowArea.set(this.mOverflowArea);
        }
    }

    @Override // com.google.android.music.ui.common.KeepOnView.KeepOnCallback
    public void onKeepOnStatusChanged(KeepOnManager.ItemState itemState) {
        if (itemState.getIsPinned()) {
            this.mKeepOn.setVisibility(0);
        } else {
            this.mKeepOn.setVisibility(4);
        }
        setVisibilityOfCornerIcons();
    }

    protected void setVisibilityOfCornerIcons() {
        KeepOnView keepOnView = this.mKeepOn;
        if (keepOnView != null && keepOnView.getVisibility() == 0) {
            setViewInvisible(this.mPodcastIcon);
            setViewInvisible(this.mExplicitIcon);
        } else if (this.mCanShowPodcastIcon) {
            setViewVisible(this.mPodcastIcon);
            setViewInvisible(this.mExplicitIcon);
        } else if (this.mCanShowExplicitIcon) {
            setViewVisible(this.mExplicitIcon);
            setViewInvisible(this.mPodcastIcon);
        } else {
            setViewInvisible(this.mPodcastIcon);
            setViewInvisible(this.mExplicitIcon);
        }
    }

    private static void setViewVisible(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private static void setViewInvisible(View view) {
        if (view != null) {
            view.setVisibility(4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        KeepOnView keepOnView = this.mKeepOn;
        if (keepOnView != null && keepOnView.isInformationalOnly()) {
            this.mKeepOn.registerCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        KeepOnView keepOnView = this.mKeepOn;
        if (keepOnView != null && keepOnView.isInformationalOnly()) {
            this.mKeepOn.registerCallback(this);
        }
    }

    public CardViewGroupDelegate getCardViewGroupDelegate() {
        return CardViewGroupDelegates.IMPL;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        getCardViewGroupDelegate().setBackgroundColor(this, color);
    }

    protected ArtType getArtType() {
        return ArtType.PLAY_CARD;
    }
}
