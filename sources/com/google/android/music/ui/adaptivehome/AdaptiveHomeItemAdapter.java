package com.google.android.music.ui.adaptivehome;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.innerjam.actions.ActionRegistry;
import com.google.android.music.innerjam.models.InnerjamCluster;
import com.google.android.music.innerjam.models.InnerjamContextMenuItem;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.innerjam.models.InnerjamPage;
import com.google.android.music.innerjam.models.InnerjamPlayButton;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.BaseFragment;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.ViewTypes;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AdaptiveHomeItemAdapter extends RecyclerView.Adapter {
    private final ActionRegistry mActionRegistry;
    private final BaseFragment mBaseFragment;
    private InnerjamCluster mContentCluster;
    private InnerjamPage mInnerjamPage;
    private final MusicEventLogger mMusicEventLogger;
    private final MusicPreferences mMusicPreferences;
    private int mOldItemCount;
    private List<InnerjamDocument> mRVItemDocList = new ArrayList();
    private String mVersion;

    public AdaptiveHomeItemAdapter(BaseFragment baseFragment, InnerjamPage innerjamPage, String version, MusicPreferences prefs, MusicEventLogger eventLogger, ActionRegistry actionRegistry) {
        setInnerjamPage(innerjamPage, version);
        this.mBaseFragment = baseFragment;
        this.mMusicPreferences = prefs;
        this.mMusicEventLogger = eventLogger;
        this.mActionRegistry = actionRegistry;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder createViewHolder = ViewTypes.createViewHolder(parent, viewType);
        if (AdaptiveHomeUtils.shouldUseStaggeredGridLayout(this.mContentCluster)) {
            ((StaggeredGridLayoutManager.LayoutParams) createViewHolder.itemView.getLayoutParams()).setFullSpan(ViewTypes.isFullSpan(viewType));
        }
        setListeners(createViewHolder, viewType);
        return createViewHolder;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        InnerjamDocument innerjamDocument;
        ThrillerCardViewModel thrillerCardViewModel = new ThrillerCardViewModel();
        if (position >= getHeaderViewCount() && position < getItemCount()) {
            innerjamDocument = getInnerjamDoc(position);
            InnerjamPlayButton innerjamPlayButton = getInnerjamPlayButton(position);
            thrillerCardViewModel.setInnerjamDocument(getInnerjamDoc(position));
            thrillerCardViewModel.setInnerjamPlayButton(innerjamPlayButton);
            thrillerCardViewModel.setInnerjamVersion(this.mVersion);
            this.mMusicEventLogger.logInnerjamCardImpressionAsync(innerjamDocument);
        } else {
            innerjamDocument = null;
        }
        int itemViewType = holder.getItemViewType();
        if (itemViewType != 104 && itemViewType != 106 && itemViewType != 109) {
            switch (itemViewType) {
                case 4000:
                    ((ThrillerHomeCardViewHolder) holder).bind(thrillerCardViewModel);
                    return;
                case 4001:
                    ((WideCuratedRadioCardViewHolder) holder).bind(thrillerCardViewModel);
                    return;
                case 4002:
                    ((BestGuessCardViewHolder) holder).bind(thrillerCardViewModel);
                    return;
                case 4003:
                    ((AdaptiveHomeFullBleedSpacerHolder) holder).bind(this.mInnerjamPage);
                    return;
                case 4004:
                    ((AdaptiveHomeTightSpacerHolder) holder).bind(this.mInnerjamPage);
                    return;
                default:
                    int itemViewType2 = holder.getItemViewType();
                    StringBuilder sb = new StringBuilder(34);
                    sb.append("Type is not supported: ");
                    sb.append(itemViewType2);
                    Log.w("AdaptiveHomeItemAdapter", sb.toString());
                    return;
            }
        }
        PlayCardViewHolder playCardViewHolder = (PlayCardViewHolder) holder;
        playCardViewHolder.bind(innerjamDocument, new DocumentMenuHandler.DocumentContextMenuDelegate(this.mBaseFragment, new InnerjamContextMenuInjector(playCardViewHolder.playCardView.getContext(), this.mActionRegistry, this.mMusicEventLogger, getInnerjamContextMenuList(position))), getInnerjamPlayButton(position));
    }

    private void setListeners(final RecyclerView.ViewHolder holder, int viewType) {
        if (viewType == 104 || viewType == 106 || viewType == 109) {
            final InnerjamDocumentClickHandler innerjamDocumentClickHandler = new InnerjamDocumentClickHandler(this.mMusicEventLogger, this.mMusicPreferences);
            ((PlayCardViewHolder) holder).playCardView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.adaptivehome.AdaptiveHomeItemAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    int adapterPosition = holder.getAdapterPosition();
                    if (adapterPosition != -1) {
                        innerjamDocumentClickHandler.onClick(v, AdaptiveHomeItemAdapter.this.getInnerjamDoc(adapterPosition));
                    }
                }
            });
        } else if (viewType == 4004) {
            ((AdaptiveHomeTightSpacerHolder) holder).setShuffleClickHandler(new ShuffleClickHandler());
        } else {
            switch (viewType) {
                case 4000:
                    ((ThrillerHomeCardViewHolder) holder).setModuleHeaderClickHandler(new InnerjamModuleHeaderClickHandler());
                    return;
                case 4001:
                    WideCuratedRadioCardViewHolder wideCuratedRadioCardViewHolder = (WideCuratedRadioCardViewHolder) holder;
                    wideCuratedRadioCardViewHolder.setCardClickHandler(new InnerjamDocumentClickHandler(this.mMusicEventLogger, this.mMusicPreferences));
                    wideCuratedRadioCardViewHolder.setContextMenuClickHandler(new InnerjamContextMenuClickHandler(this.mBaseFragment));
                    return;
                case 4002:
                    ((BestGuessCardViewHolder) holder).setCardClickHandler(new InnerjamDocumentClickHandler(this.mMusicEventLogger, this.mMusicPreferences));
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InnerjamDocument getInnerjamDoc(int position) {
        Preconditions.checkArgument(position >= getHeaderViewCount());
        Preconditions.checkArgument(position < getItemCount());
        return this.mRVItemDocList.get(position - getHeaderViewCount());
    }

    private InnerjamPlayButton getInnerjamPlayButton(int position) {
        Preconditions.checkArgument(position >= getHeaderViewCount());
        Preconditions.checkArgument(position < getItemCount());
        int headerViewCount = position - getHeaderViewCount();
        if (this.mContentCluster.getItemList() != null && headerViewCount <= this.mContentCluster.getItemList().size() && this.mContentCluster.getItemList().get(headerViewCount) != null) {
            return this.mContentCluster.getItemList().get(headerViewCount).getPlayButton();
        }
        String valueOf = String.valueOf(getInnerjamDoc(headerViewCount).getTitle());
        Log.w("AdaptiveHomeItemAdapter", valueOf.length() != 0 ? "Button is not set for ".concat(valueOf) : new String("Button is not set for "));
        return null;
    }

    private List<InnerjamContextMenuItem> getInnerjamContextMenuList(int position) {
        Preconditions.checkArgument(position >= getHeaderViewCount());
        Preconditions.checkArgument(position < getItemCount());
        int headerViewCount = position - getHeaderViewCount();
        if (this.mContentCluster.getItemList() != null && headerViewCount <= this.mContentCluster.getItemList().size() && this.mContentCluster.getItemList().get(headerViewCount) != null) {
            return this.mContentCluster.getItemList().get(headerViewCount).getContextMenuItemList();
        }
        String valueOf = String.valueOf(getInnerjamDoc(headerViewCount).getTitle());
        Log.w("AdaptiveHomeItemAdapter", valueOf.length() != 0 ? "Context menu is not set for ".concat(valueOf) : new String("Context menu is not set for "));
        return null;
    }

    private int getHeaderViewCount() {
        int pageDisplayType = this.mInnerjamPage.getPageDisplayType();
        return (pageDisplayType == 1 || pageDisplayType == 3) ? 1 : 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<InnerjamDocument> list = this.mRVItemDocList;
        if (list == null) {
            return getHeaderViewCount();
        }
        return list.size() + getHeaderViewCount();
    }

    private int getHeaderViewType(int position) {
        if (position == 0) {
            int pageDisplayType = this.mInnerjamPage.getPageDisplayType();
            if (pageDisplayType == 1) {
                return 4003;
            }
            if (pageDisplayType == 3) {
                return 4004;
            }
        }
        StringBuilder sb = new StringBuilder(73);
        sb.append("Header view type requested at position=");
        sb.append(position);
        sb.append(", which is out of range");
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position < getHeaderViewCount()) {
            return getHeaderViewType(position);
        }
        int headerViewCount = position - getHeaderViewCount();
        int clusterDisplayType = this.mContentCluster.getClusterDisplayType();
        if (clusterDisplayType == 1) {
            if (this.mMusicPreferences.isDownloadedOnlyMode() && Document.Type.RADIO == this.mContentCluster.getDocumentList().get(headerViewCount).getType()) {
                return 106;
            }
            return 104;
        } else if (clusterDisplayType != 2) {
            if (clusterDisplayType == 3) {
                if (this.mContentCluster.getItemList().get(headerViewCount).getCardType() == 2) {
                    return 4002;
                }
                return 4000;
            } else if (clusterDisplayType == 4) {
                return 4001;
            } else {
                int clusterDisplayType2 = this.mContentCluster.getClusterDisplayType();
                StringBuilder sb = new StringBuilder(35);
                sb.append("Unsupported cluster type");
                sb.append(clusterDisplayType2);
                throw new IllegalArgumentException(sb.toString());
            }
        } else {
            return 109;
        }
    }

    public void setInnerjamPage(InnerjamPage innerjamPage, String version) {
        this.mInnerjamPage = innerjamPage;
        this.mVersion = version;
        InnerjamCluster innerjamCluster = innerjamPage.getClusterList().get(0);
        this.mContentCluster = innerjamCluster;
        this.mRVItemDocList = innerjamCluster.getDocumentList();
        sendChangeNotifications(getItemCount());
    }

    private void sendChangeNotifications(int newItemCount) {
        int i = this.mOldItemCount;
        if (i > newItemCount) {
            notifyItemRangeRemoved(newItemCount, i - newItemCount);
            if (newItemCount > 0) {
                notifyItemRangeChanged(0, newItemCount);
            }
        } else if (newItemCount > i) {
            notifyItemRangeInserted(i, newItemCount - i);
            int i2 = this.mOldItemCount;
            if (i2 > 0) {
                notifyItemRangeChanged(0, i2);
            }
        } else if (newItemCount > 0) {
            notifyItemRangeChanged(0, newItemCount);
        }
        this.mOldItemCount = newItemCount;
    }
}
