package com.google.android.music.ui.explore;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.Cluster;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.layout.PlayCardViewRow;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.TypefaceUtil;
import com.google.android.play.cardview.CardViewGroupDelegate;
import com.google.android.play.cardview.CardViewGroupDelegates;
import com.google.android.play.layout.ForegroundRelativeLayout;
import com.google.common.base.Preconditions;
import java.util.List;

/* loaded from: classes2.dex */
public class TopChartsHeaderView extends ForegroundRelativeLayout implements View.OnClickListener {
    private static final int[] CARD_VIEW_IDS = {R.id.header_card_1, R.id.header_card_2, R.id.header_card_3, R.id.header_card_4, R.id.header_card_5};
    private static final int VIEW_POSITION_TAG_KEY = R.id.top_charts_header_card_position_tag;
    private PlayCardViewRow[] mCardViews;
    private Cluster mCluster;
    private PlayCardView.ContextMenuDelegate mContextMenuDelegate;
    MusicEventLogger mLogger;
    private Button mMoreButton;
    MusicPreferences mPrefs;
    private View mUpsellLayout;

    public TopChartsHeaderView(Context context) {
        this(context, null);
    }

    public TopChartsHeaderView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public TopChartsHeaderView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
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

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        Button button = (Button) findViewById(R.id.more_button);
        this.mMoreButton = button;
        TypefaceUtil.setTypeface(button, 5);
        this.mCardViews = new PlayCardViewRow[CARD_VIEW_IDS.length];
        this.mUpsellLayout = findViewById(R.id.top_charts_upsell);
        int i = 0;
        while (true) {
            int[] iArr = CARD_VIEW_IDS;
            if (i < iArr.length) {
                this.mCardViews[i] = (PlayCardViewRow) findViewById(iArr[i]);
                this.mCardViews[i].setOnClickListener(this);
                this.mCardViews[i].setTag(VIEW_POSITION_TAG_KEY, Integer.valueOf(i));
                this.mCardViews[i].setThumbnailAspectRatio(1.0f);
                i++;
            } else {
                return;
            }
        }
    }

    public void setContextMenuDelegate(PlayCardView.ContextMenuDelegate contextMenuDelegate) {
        this.mContextMenuDelegate = contextMenuDelegate;
    }

    public void bind(Cluster cluster, boolean showUpsell) {
        PlayCardViewRow[] playCardViewRowArr;
        Preconditions.checkNotNull(this.mContextMenuDelegate, "Context menu delegate must not be null at bind time");
        this.mCluster = cluster;
        if (cluster == null) {
            for (PlayCardViewRow playCardViewRow : this.mCardViews) {
                playCardViewRow.setOnClickListener(null);
                playCardViewRow.bindNoDocument();
                playCardViewRow.setTag(null);
                playCardViewRow.setVisibility(4);
            }
            return;
        }
        List<Document> visibleContent = cluster.getVisibleContent();
        if (visibleContent.size() > this.mCardViews.length) {
            Log.w("TopChartsHeaderView", "Cluster misconfigured, more documents are in the visible region than there are spaces for in this view. Some documents will not be shown.");
        }
        int min = Math.min(this.mCardViews.length, visibleContent.size());
        int i = 0;
        while (i < min) {
            Document document = visibleContent.get(i);
            document.setCollectionId("top_charts_track");
            document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.TOP_CHARTS);
            document.setPosition(i);
            Factory.getMusicEventLogger(getContext()).logCardImpressionAsync(document);
            PlayCardViewRow playCardViewRow2 = this.mCardViews[i];
            playCardViewRow2.bind(document, this.mContextMenuDelegate);
            playCardViewRow2.setTag(document);
            playCardViewRow2.setVisibility(0);
            playCardViewRow2.setOnClickListener(this);
            i++;
        }
        while (true) {
            PlayCardViewRow[] playCardViewRowArr2 = this.mCardViews;
            if (i >= playCardViewRowArr2.length) {
                break;
            }
            PlayCardViewRow playCardViewRow3 = playCardViewRowArr2[i];
            playCardViewRow3.setOnClickListener(null);
            playCardViewRow3.bindNoDocument();
            playCardViewRow3.setTag(null);
            playCardViewRow3.setVisibility(8);
            i++;
        }
        if (cluster.getFullContent().size() > this.mCardViews.length) {
            this.mMoreButton.setVisibility(0);
            this.mMoreButton.setOnClickListener(cluster.getMoreOnClickListener());
        } else {
            this.mMoreButton.setVisibility(8);
            this.mMoreButton.setOnClickListener(null);
        }
        if (showUpsell) {
            this.mUpsellLayout.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Preconditions.checkArgument(view instanceof PlayCardViewRow, "Click handler got an unexpected view");
        Document document = (Document) view.getTag();
        Preconditions.checkNotNull(document, "View needs a document attached");
        Cluster cluster = this.mCluster;
        if (cluster != null && cluster.getItemOnClickListener() != null) {
            this.mCluster.getItemOnClickListener().onClick(view);
        } else {
            new DocumentClickHandler(getContext(), document, null, this.mLogger, this.mPrefs, PlaybackClient.getInstance(getContext())).onClick(view);
        }
    }

    public CardViewGroupDelegate getCardViewGroupDelegate() {
        return CardViewGroupDelegates.IMPL;
    }

    /* loaded from: classes2.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TopChartsHeaderView mHeaderView;
        private final Button mUpsellButton;
        private final View mUpsellView;

        public ViewHolder(TopChartsHeaderView itemView) {
            super(itemView);
            this.mHeaderView = itemView;
            View findViewById = itemView.findViewById(R.id.top_charts_upsell);
            this.mUpsellView = findViewById;
            this.mUpsellButton = (Button) findViewById.findViewById(R.id.upsell_button);
        }

        public void bind(Cluster cluster, boolean showUpsell, final Activity parentActivity) {
            this.mHeaderView.bind(cluster, showUpsell);
            if (showUpsell) {
                TypefaceUtil.setMediumOrBold(this.mUpsellButton);
                this.mUpsellButton.setText(ConfigUtils.getUpsellChartsMessage(parentActivity));
                this.mUpsellView.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.music.ui.explore.TopChartsHeaderView.ViewHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        TutorialUtils.launchUpsell(parentActivity, SignupNavigationContext.UPSELL_CHARTS, false);
                    }
                });
            }
        }

        public void setContextMenuDelegate(PlayCardView.ContextMenuDelegate contextMenuDelegate) {
            this.mHeaderView.setContextMenuDelegate(contextMenuDelegate);
        }
    }
}
