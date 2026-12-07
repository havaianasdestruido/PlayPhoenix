package com.google.android.music.ui.common;

import android.content.Context;
import android.support.v4.util.Pair;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.ViewGroup;
import com.google.android.music.ui.MusicFragment;
import com.google.android.music.ui.common.viewholders.MusicPhllSpacerViewHolder;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.play.utils.collections.Sets;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class SegmentedRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEBUG_PRINT_SEGMENT_CHANGES = false;
    public static final int PHLL_SPACER_SEGMENT_ID = -1000;
    private static final String TAG = "SegmentedAdapter";
    private boolean mDeferInitialStateChanges;
    private ViewGroup mEmptyScreen;
    private MusicFragment mFragment;
    private boolean mHasPhllSpacer;
    private RecyclerView mRecyclerView;
    private SegmentOrderDelegate mSegmentOrder;
    private PhllSpacerSegment mSpacer;
    private int mTotalItemCount;
    private boolean mUnregisteredObservers;
    private List<SegmentPositionInfo> mPositionInfos = new ArrayList();
    private List<AdapterSegment> mSegments = new ArrayList();
    private Map<AdapterSegment, AdapterSegmentObserver> mObserverMap = new HashMap();

    /* loaded from: classes2.dex */
    public interface AdapterSegment {
        void bind(RecyclerView.ViewHolder holder, int position);

        int getItemViewType(int position);

        int getSegmentId();

        int getSegmentLength();

        int getSegmentStartIndex();

        void registerAdapterSegmentObserver(AdapterSegmentObserver observer);

        void unregisterAdapterSegmentObserver(AdapterSegmentObserver observer);
    }

    /* loaded from: classes2.dex */
    public interface PhllBindDelegate {
        void bindPhllSpacer(MusicPhllSpacerViewHolder holder);
    }

    public SegmentedRecyclerAdapter() {
        setSegmentOrderDelegate(null);
    }

    public void setPhllBindDelegate(PhllBindDelegate phllDelegate) {
        boolean z = phllDelegate != null;
        this.mHasPhllSpacer = z;
        if (z) {
            this.mSpacer = new PhllSpacerSegment(phllDelegate);
            addPhllSpacerIfNeeded();
            return;
        }
        this.mSpacer = null;
    }

    public void setSegmentOrderDelegate(SegmentOrderDelegate orderDelegate) {
        SegmentOrderDelegate segmentOrderDelegate = this.mSegmentOrder;
        if (segmentOrderDelegate != null) {
            segmentOrderDelegate.setAdapter(null);
        }
        if (orderDelegate == null) {
            this.mSegmentOrder = new DefaultSegmentOrder();
        } else {
            this.mSegmentOrder = orderDelegate;
        }
        this.mSegmentOrder.setAdapter(this);
        rebuildPositions();
    }

    public void setFragment(MusicFragment fragment) {
        this.mFragment = fragment;
    }

    public void setScreenViews(ViewGroup emptyScreen, RecyclerView recyclerView) {
        if ((emptyScreen != null && recyclerView == null) || (emptyScreen == null && recyclerView != null)) {
            String valueOf = String.valueOf(emptyScreen);
            String valueOf2 = String.valueOf(recyclerView);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 92 + String.valueOf(valueOf2).length());
            sb.append("Empty screen and recycler view must both be provided to setScreenViews. One is null: ES=");
            sb.append(valueOf);
            sb.append(" RV=");
            sb.append(valueOf2);
            throw new IllegalArgumentException(sb.toString());
        }
        this.mEmptyScreen = emptyScreen;
        this.mRecyclerView = recyclerView;
        updateEmptyScreen();
    }

    List<AdapterSegment> getSegments() {
        return this.mSegments;
    }

    List<SegmentPositionInfo> getPositionInfos() {
        return this.mPositionInfos;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        RecyclerView.ViewHolder createViewHolder = ViewTypes.createViewHolder(parent, viewType);
        if (this.mHasPhllSpacer && viewType == 2000) {
            this.mSpacer.setSpacer((MusicPhllSpacerViewHolder) createViewHolder);
        }
        return createViewHolder;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Pair<AdapterSegment, Integer> segmentAndLocalPosition = getSegmentAndLocalPosition(position);
        segmentAndLocalPosition.first.bind(holder, segmentAndLocalPosition.second.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSegmentOrderChanged() {
        rebuildPositions();
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = this.mTotalItemCount;
        if (this.mDeferInitialStateChanges) {
            return 0;
        }
        return i;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Pair<AdapterSegment, Integer> segmentAndLocalPosition = getSegmentAndLocalPosition(position);
        return segmentAndLocalPosition.first.getItemViewType(segmentAndLocalPosition.second.intValue());
    }

    public void deferNotifyEvents() {
        this.mDeferInitialStateChanges = true;
    }

    public void stopDeferringNotifyEvents() {
        if (this.mDeferInitialStateChanges) {
            this.mDeferInitialStateChanges = false;
            int i = this.mTotalItemCount;
            if (i > 0) {
                notifyItemRangeInserted(0, i);
            }
            updateEmptyScreen();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rebuildPositions() {
        this.mPositionInfos.clear();
        this.mTotalItemCount = this.mSegmentOrder.calculatePositions(this.mSegments, this.mPositionInfos);
        if (this.mSegments.size() != this.mPositionInfos.size()) {
            String valueOf = String.valueOf(this.mSegmentOrder);
            int size = this.mSegments.size();
            int size2 = this.mPositionInfos.size();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 130);
            sb.append("Order delegate: ");
            sb.append(valueOf);
            sb.append(" calculated position infos, but some are missing. total segment count=");
            sb.append(size);
            sb.append(", position info count=");
            sb.append(size2);
            throw new IllegalStateException(sb.toString());
        }
        if (this.mHasPhllSpacer) {
            AdapterSegment adapterSegment = this.mPositionInfos.get(0).adapterSegment;
            if (!(adapterSegment instanceof PhllSpacerSegment)) {
                String valueOf2 = String.valueOf(this.mSegmentOrder);
                int segmentId = adapterSegment.getSegmentId();
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 153);
                sb2.append("Order delegate: ");
                sb2.append(valueOf2);
                sb2.append(" A spacer segment was present in the input, but is not in the correct position returned. The segment in the first position is ");
                sb2.append(segmentId);
                throw new IllegalStateException(sb2.toString());
            }
        }
        updateEmptyScreen();
    }

    private void debugPrintSegmentPositions() {
        Log.v(TAG, "DEBUG SEGMENT INFO:");
        for (SegmentPositionInfo segmentPositionInfo : this.mPositionInfos) {
            Log.v(TAG, segmentPositionInfo.toString());
        }
    }

    public void addSegment(AdapterSegment segment) {
        this.mSegments.add(segment);
        addObserver(segment);
        int i = this.mTotalItemCount;
        rebuildPositions();
        int i2 = this.mTotalItemCount;
        if (i2 > i && !this.mDeferInitialStateChanges) {
            notifyItemRangeInserted(i, i2 - i);
        }
    }

    public void removeSegment(AdapterSegment segment) {
        int indexOf = this.mSegments.indexOf(segment);
        if (indexOf == -1) {
            return;
        }
        SegmentPositionInfo segmentPositionInfo = this.mPositionInfos.get(indexOf);
        this.mSegments.remove(indexOf);
        removeObserver(segment);
        rebuildPositions();
        if (!this.mDeferInitialStateChanges) {
            notifyItemRangeRemoved(segmentPositionInfo.startIndex, segmentPositionInfo.length);
        }
    }

    public void clearSegments() {
        this.mSegments.clear();
        if (!this.mDeferInitialStateChanges) {
            notifyItemRangeRemoved(0, this.mTotalItemCount);
        }
        this.mTotalItemCount = 0;
        this.mPositionInfos.clear();
        addPhllSpacerIfNeeded();
        updateEmptyScreen();
    }

    private void updateEmptyScreen() {
        if (this.mEmptyScreen != null && !this.mDeferInitialStateChanges) {
            boolean shouldShowEmptyScreen = shouldShowEmptyScreen();
            this.mEmptyScreen.setVisibility(shouldShowEmptyScreen ? 0 : 4);
            this.mRecyclerView.setVisibility(shouldShowEmptyScreen ? 4 : 0);
        }
    }

    public boolean shouldShowEmptyScreen() {
        return (this.mHasPhllSpacer ? 1 : 0) == this.mTotalItemCount;
    }

    private void addObserver(AdapterSegment segment) {
        Preconditions.checkState(!this.mObserverMap.containsKey(segment), "segment should not already be in the observer map");
        AdapterSegmentObserver adapterSegmentObserver = new AdapterSegmentObserver(this, segment);
        this.mObserverMap.put(segment, adapterSegmentObserver);
        segment.registerAdapterSegmentObserver(adapterSegmentObserver);
    }

    private void addAllObservers() {
        for (AdapterSegment adapterSegment : this.mSegments) {
            if (!this.mObserverMap.containsKey(adapterSegment)) {
                AdapterSegmentObserver adapterSegmentObserver = new AdapterSegmentObserver(this, adapterSegment);
                this.mObserverMap.put(adapterSegment, adapterSegmentObserver);
                adapterSegment.registerAdapterSegmentObserver(adapterSegmentObserver);
            } else {
                String valueOf = String.valueOf(adapterSegment);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 70);
                sb.append("addAllObservers: segment ");
                sb.append(valueOf);
                sb.append(" already had an observer registered, skipping");
                Log.i(TAG, sb.toString());
            }
        }
    }

    private void removeObserver(AdapterSegment segment) {
        AdapterSegmentObserver adapterSegmentObserver = this.mObserverMap.get(segment);
        if (adapterSegmentObserver != null) {
            this.mObserverMap.remove(segment);
            segment.unregisterAdapterSegmentObserver(adapterSegmentObserver);
        }
    }

    private void removeAllObservers() {
        for (AdapterSegment adapterSegment : this.mSegments) {
            if (this.mObserverMap.containsKey(adapterSegment)) {
                adapterSegment.unregisterAdapterSegmentObserver(this.mObserverMap.remove(adapterSegment));
            } else {
                String valueOf = String.valueOf(adapterSegment);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 57);
                sb.append("removeAllObservers: segment ");
                sb.append(valueOf);
                sb.append(" was not registered, skipping");
                Log.i(TAG, sb.toString());
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        if (this.mUnregisteredObservers) {
            addAllObservers();
            rebuildPositions();
            this.mUnregisteredObservers = false;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        removeAllObservers();
        this.mUnregisteredObservers = true;
    }

    private void addPhllSpacerIfNeeded() {
        if (this.mHasPhllSpacer) {
            if (!this.mSegments.isEmpty()) {
                throw new IllegalStateException("mSegments must be empty");
            }
            this.mSegments.add(0, this.mSpacer);
            SegmentPositionInfo segmentPositionInfo = new SegmentPositionInfo(this.mSpacer, 0, 1);
            if (!this.mPositionInfos.isEmpty()) {
                throw new IllegalStateException("mPositionInfos must be empty");
            }
            this.mPositionInfos.add(0, segmentPositionInfo);
            this.mTotalItemCount++;
            if (!this.mDeferInitialStateChanges) {
                notifyItemInserted(0);
            }
            updateEmptyScreen();
        }
    }

    private Pair<AdapterSegment, Integer> getSegmentAndLocalPosition(int position) {
        Preconditions.checkArgument(position >= 0);
        boolean z = position < this.mTotalItemCount;
        int i = this.mTotalItemCount;
        StringBuilder sb = new StringBuilder(83);
        sb.append("position must be less than total item count, position=");
        sb.append(position);
        sb.append(" total=");
        sb.append(i);
        Preconditions.checkArgument(z, sb.toString());
        Preconditions.checkState(!this.mSegments.isEmpty(), "Cannot translate to segment position with no segments added");
        Preconditions.checkState(!this.mPositionInfos.isEmpty(), "Cannot translate to segment position with no position information available");
        AdapterSegment adapterSegment = null;
        Iterator<SegmentPositionInfo> it = this.mPositionInfos.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SegmentPositionInfo next = it.next();
            AdapterSegment adapterSegment2 = next.adapterSegment;
            int i3 = next.startIndex;
            int i4 = next.startIndex + next.length;
            if (position >= next.startIndex && position < i4) {
                adapterSegment = adapterSegment2;
                i2 = i3;
                break;
            }
            adapterSegment = adapterSegment2;
            i2 = i3;
        }
        Preconditions.checkNotNull(adapterSegment);
        int i5 = position - i2;
        boolean z2 = i5 < adapterSegment.getSegmentLength();
        int segmentLength = adapterSegment.getSegmentLength();
        StringBuilder sb2 = new StringBuilder(119);
        sb2.append("startRelativePosition (");
        sb2.append(i5);
        sb2.append(")  must be < segment length (");
        sb2.append(segmentLength);
        sb2.append(") position=");
        sb2.append(position);
        sb2.append(" startIndex=");
        sb2.append(i2);
        Preconditions.checkState(z2, sb2.toString());
        return new Pair<>(adapterSegment, Integer.valueOf(i5 + adapterSegment.getSegmentStartIndex()));
    }

    /* loaded from: classes2.dex */
    public static class SegmentPositionInfo {
        final AdapterSegment adapterSegment;
        final int length;
        final int startIndex;

        public SegmentPositionInfo(AdapterSegment adapterSegment, int startIndex, int length) {
            this.adapterSegment = adapterSegment;
            this.startIndex = startIndex;
            this.length = length;
        }

        public String toString() {
            String valueOf = String.valueOf(this.adapterSegment);
            int i = this.startIndex;
            int i2 = this.length;
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 80);
            sb.append("SegmentPositionInfo{adapterSegment=");
            sb.append(valueOf);
            sb.append(", startIndex=");
            sb.append(i);
            sb.append(", length=");
            sb.append(i2);
            sb.append('}');
            return sb.toString();
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class BaseAdapterSegment implements AdapterSegment {
        private final Context mContext;
        private int mLastNotifiedLength;
        private final Set<AdapterSegmentObserver> mObservers = Sets.newHashSet();

        /* JADX INFO: Access modifiers changed from: protected */
        public BaseAdapterSegment(Context context) {
            this.mContext = context;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void registerAdapterSegmentObserver(AdapterSegmentObserver observer) {
            MusicUtils.assertUiThread();
            String valueOf = String.valueOf(observer);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 60);
            sb.append("Do not register multiple times as an observer. Observer was ");
            sb.append(valueOf);
            Preconditions.checkState(!this.mObservers.contains(observer), sb.toString());
            this.mObservers.add(observer);
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void unregisterAdapterSegmentObserver(AdapterSegmentObserver observer) {
            MusicUtils.assertUiThread();
            this.mObservers.remove(observer);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void sendChangeNotifications(int newItemCount) {
            MusicUtils.assertUiThread();
            int i = this.mLastNotifiedLength;
            this.mLastNotifiedLength = newItemCount;
            if (i > newItemCount) {
                notifyItemRangeRemoved(newItemCount, i - newItemCount);
                if (newItemCount > 0) {
                    notifyItemRangeChanged(0, newItemCount);
                }
            } else if (newItemCount > i) {
                notifyItemRangeInserted(i, newItemCount - i);
                if (i > 0) {
                    notifyItemRangeChanged(0, i);
                }
            } else if (newItemCount > 0) {
                notifyItemRangeChanged(0, newItemCount);
            }
        }

        protected final void notifyItemRangeInserted(int positionStart, int itemCount) {
            for (AdapterSegmentObserver adapterSegmentObserver : this.mObservers) {
                adapterSegmentObserver.onItemRangeInserted(positionStart, itemCount);
            }
        }

        protected final void notifyItemRangeRemoved(int positionStart, int itemCount) {
            for (AdapterSegmentObserver adapterSegmentObserver : this.mObservers) {
                adapterSegmentObserver.onItemRangeRemoved(positionStart, itemCount);
            }
        }

        protected final void notifyItemRangeChanged(int positionStart, int itemCount) {
            for (AdapterSegmentObserver adapterSegmentObserver : this.mObservers) {
                adapterSegmentObserver.onItemRangeChanged(positionStart, itemCount);
            }
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentLength() {
            return this.mLastNotifiedLength;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentStartIndex() {
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static class PhllSpacerSegment implements AdapterSegment {
        private final PhllBindDelegate mBindDelegate;
        private MusicPhllSpacerViewHolder mSpacer;

        public PhllSpacerSegment(PhllBindDelegate bindDelegate) {
            this.mBindDelegate = bindDelegate;
        }

        void setSpacer(MusicPhllSpacerViewHolder spacer) {
            this.mSpacer = spacer;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getItemViewType(int position) {
            return 2000;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentStartIndex() {
            return 0;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentLength() {
            return 1;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void bind(RecyclerView.ViewHolder holder, int position) {
            this.mBindDelegate.bindPhllSpacer(this.mSpacer);
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void registerAdapterSegmentObserver(AdapterSegmentObserver observer) {
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void unregisterAdapterSegmentObserver(AdapterSegmentObserver observer) {
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return -1000;
        }
    }

    /* loaded from: classes2.dex */
    static class PhllPagerBindDelegate implements PhllBindDelegate {
        private final int mPhllPagerSpacerHeight;

        public PhllPagerBindDelegate(Context context) {
            this.mPhllPagerSpacerHeight = ViewUtils.getTabbedPhllSpacerHeight(context);
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.PhllBindDelegate
        public void bindPhllSpacer(MusicPhllSpacerViewHolder holder) {
            holder.setMinimumHeight(this.mPhllPagerSpacerHeight);
        }
    }

    /* loaded from: classes2.dex */
    public static class AdapterSegmentObserver extends RecyclerView.AdapterDataObserver {
        private final SegmentedRecyclerAdapter mAdapter;
        private int mPreviousSegmentLength;
        private final AdapterSegment mSegment;

        private AdapterSegmentObserver(SegmentedRecyclerAdapter adapter, AdapterSegment segment) {
            this.mAdapter = adapter;
            this.mSegment = segment;
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            Log.w(SegmentedRecyclerAdapter.TAG, "onChanged received, this does nothing with SegmentedRecyclerAdapter");
        }

        private int getAdapterPosition(int index) {
            for (SegmentPositionInfo segmentPositionInfo : this.mAdapter.mPositionInfos) {
                if (segmentPositionInfo.adapterSegment.equals(this.mSegment)) {
                    return segmentPositionInfo.startIndex + index;
                }
            }
            int segmentId = this.mSegment.getSegmentId();
            StringBuilder sb = new StringBuilder(55);
            sb.append("Unable to find segment position for segment ");
            sb.append(segmentId);
            throw new IllegalStateException(sb.toString());
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            this.mAdapter.rebuildPositions();
            if (!this.mAdapter.mDeferInitialStateChanges) {
                this.mAdapter.notifyItemRangeChanged(getAdapterPosition(positionStart), itemCount);
            }
            this.mPreviousSegmentLength = this.mSegment.getSegmentLength();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            this.mAdapter.rebuildPositions();
            if (!this.mAdapter.mDeferInitialStateChanges) {
                this.mAdapter.notifyItemRangeInserted(getAdapterPosition(positionStart), itemCount);
            }
            this.mPreviousSegmentLength = this.mSegment.getSegmentLength();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            this.mAdapter.rebuildPositions();
            if (!this.mAdapter.mDeferInitialStateChanges) {
                this.mAdapter.notifyItemRangeRemoved(getAdapterPosition(positionStart), itemCount);
            }
            this.mPreviousSegmentLength = this.mSegment.getSegmentLength();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            this.mAdapter.rebuildPositions();
            if (!this.mAdapter.mDeferInitialStateChanges) {
                int adapterPosition = getAdapterPosition(fromPosition);
                int adapterPosition2 = getAdapterPosition(toPosition);
                for (int i = 0; i < itemCount; i++) {
                    this.mAdapter.notifyItemMoved(adapterPosition + i, adapterPosition2 + i);
                }
            }
            this.mPreviousSegmentLength = this.mSegment.getSegmentLength();
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class SegmentOrderDelegate {
        private SegmentedRecyclerAdapter mAdapter;

        public abstract int calculatePositions(List<AdapterSegment> segments, List<SegmentPositionInfo> positions);

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdapter(SegmentedRecyclerAdapter adapter) {
            this.mAdapter = adapter;
        }

        protected final int calculatePositionsLinearly(List<AdapterSegment> segments, List<SegmentPositionInfo> positions) {
            int i = 0;
            for (AdapterSegment adapterSegment : segments) {
                int segmentLength = adapterSegment.getSegmentLength();
                positions.add(new SegmentPositionInfo(adapterSegment, i, segmentLength));
                i += segmentLength;
            }
            return i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class DefaultSegmentOrder extends SegmentOrderDelegate {
        private DefaultSegmentOrder() {
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.SegmentOrderDelegate
        public int calculatePositions(List<AdapterSegment> segments, List<SegmentPositionInfo> positions) {
            return calculatePositionsLinearly(segments, positions);
        }
    }
}
