package com.google.android.music.ui.songza;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.provider.contracts.SituationContract;
import com.google.android.music.provider.contracts.SituationsHeaderContract;
import com.google.android.music.ui.MusicFragment;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentMenuHandler;
import com.google.android.music.ui.common.ViewTypes;
import com.google.android.music.ui.common.viewholders.BlankSpaceViewHolder;
import com.google.android.music.utils.FifeImageUrlUtil;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class SituationCardHelper {
    public static final String[] HEADER_PROJECTION = {"situation_header"};
    public static final String[] SITUATION_PROJECTION = {"situation_id", "situation_title", "situation_description", "situation_image_url", "situation_wide_image_url", "situation_has_subsituations", "situation_contains_podlists"};

    public static Loader<Cursor> initHeaderLoader(Context context) {
        return new CursorLoader(context, SituationsHeaderContract.getHeaderDescriptionUri(), HEADER_PROJECTION, null, null, null);
    }

    public static Loader<Cursor> initTopSituationsLoader(Context context) {
        return new CursorLoader(context, SituationContract.getTopSituationsUri(), SITUATION_PROJECTION, null, null, null);
    }

    /* loaded from: classes2.dex */
    public static class TopSituationsAdapter extends RecyclerView.Adapter {
        private final int mCardWidth;
        private Cursor mCursor;
        private final PlayCardView.ContextMenuDelegate mDelegate;
        private final int mExtraSpace;
        private final MusicFragment mFragment;

        public TopSituationsAdapter(MusicFragment fragment) {
            this.mFragment = fragment;
            this.mDelegate = new DocumentMenuHandler.DocumentContextMenuDelegate(this.mFragment);
            Resources resources = this.mFragment.getFragment().getActivity().getResources();
            this.mCardWidth = resources.getDimensionPixelSize(R.dimen.situation_card_art_width);
            this.mExtraSpace = resources.getDimensionPixelSize(R.dimen.content_padding_lr);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            if (ViewTypes.isPlayCardViewType(viewType)) {
                Preconditions.checkArgument(ViewTypes.isPlayCardViewType(viewType));
                PlayCardViewHolder playCardViewHolder = (PlayCardViewHolder) ViewTypes.createViewHolder(parent, viewType);
                View view = playCardViewHolder.itemView;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = this.mCardWidth;
                layoutParams.height = -2;
                view.setLayoutParams(layoutParams);
                return playCardViewHolder;
            } else if (viewType == 2008) {
                BlankSpaceViewHolder blankSpaceViewHolder = (BlankSpaceViewHolder) ViewTypes.createViewHolder(parent, viewType);
                blankSpaceViewHolder.setWidth(this.mExtraSpace);
                return blankSpaceViewHolder;
            } else {
                StringBuilder sb = new StringBuilder(30);
                sb.append("Unknown view type= ");
                sb.append(viewType);
                throw new IllegalStateException(sb.toString());
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            int itemViewType = getItemViewType(position);
            if (ViewTypes.isPlayCardViewType(itemViewType)) {
                Document document = getDocument(position);
                ((PlayCardViewHolder) holder).bind(document, this.mDelegate);
                Factory.getMusicEventLogger(this.mFragment.getFragment().getActivity()).logCardImpressionAsync(document);
            } else if (itemViewType != 2008) {
                StringBuilder sb = new StringBuilder(29);
                sb.append("Unknown view type ");
                sb.append(itemViewType);
                throw new IllegalStateException(sb.toString());
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            Cursor cursor = this.mCursor;
            if (cursor == null) {
                return 0;
            }
            return cursor.getCount() + 2;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            if (position == 0 || position == getItemCount() - 1) {
                return 2008;
            }
            return 106;
        }

        private Document getDocument(int rvPosition) {
            int i = rvPosition - 1;
            Cursor cursor = this.mCursor;
            if (cursor == null || !cursor.moveToPosition(i)) {
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unable to move to position ");
                sb.append(i);
                throw new IllegalArgumentException(sb.toString());
            }
            Document document = new Document();
            document.setType(Document.Type.SITUATION);
            document.setIsNautilus(true);
            document.setPosition(i);
            document.setMainstageReason(7);
            if (!this.mCursor.isNull(2)) {
                document.setDescription(this.mCursor.getString(2));
            }
            if (!this.mCursor.isNull(1)) {
                document.setTitle(this.mCursor.getString(1));
            }
            if (!this.mCursor.isNull(3)) {
                document.setArtUrl(this.mCursor.getString(3));
            }
            if (!this.mCursor.isNull(0)) {
                document.setSituationId(this.mCursor.getString(0));
            }
            if (!this.mCursor.isNull(4)) {
                document.setSituationWideArtUrl(FifeImageUrlUtil.removeFifeUrlOptions(this.mCursor.getString(4)));
            }
            if (!this.mCursor.isNull(6)) {
                document.setSituationContainsPodlists(this.mCursor.getInt(6) == 1);
            }
            document.setIsTopLevelSituation(true);
            document.setHasSubSituations(this.mCursor.getInt(5) == 1);
            document.setNavBarSection(PlayMusicLogClient.PlaylogMusicClientExtension.Section.LISTEN_NOW);
            document.setCollectionId("listen_now_concierge_1");
            return document;
        }

        private void sendChangeNotifications(int newItemCount) {
            notifyDataSetChanged();
        }

        public void swapCursor(Cursor newCursor) {
            this.mCursor = newCursor;
            sendChangeNotifications(getItemCount());
        }
    }
}
