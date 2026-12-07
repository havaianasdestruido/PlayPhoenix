package com.google.android.music.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.music.R;
import com.google.android.music.ui.cardlib.PlayCardClusterViewHeader;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class MultiRowClusterView extends LinearLayout {
    private int mCardLayoutId;
    private final ArrayList<PlayCardView> mCards;
    private int mColumnCount;
    private PlayCardClusterViewHeader mHeaderView;
    private final LayoutInflater mInflater;
    private int mRowCount;
    private final ArrayList<Row> mRows;

    public MultiRowClusterView(Context context) {
        this(context, null);
    }

    public MultiRowClusterView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mCards = new ArrayList<>();
        this.mRows = new ArrayList<>();
        this.mInflater = LayoutInflater.from(context);
        init(context, attrs, 0);
    }

    public MultiRowClusterView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mCards = new ArrayList<>();
        this.mRows = new ArrayList<>();
        this.mInflater = LayoutInflater.from(context);
        init(context, attrs, defStyleAttr);
    }

    private void init(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.MultiRowClusterView, defStyleAttr, 0);
        this.mCardLayoutId = obtainStyledAttributes.getResourceId(R.styleable.MultiRowClusterView_cardLayoutId, R.layout.music_card_small);
        this.mColumnCount = obtainStyledAttributes.getInt(R.styleable.MultiRowClusterView_cols, 0);
        this.mRowCount = obtainStyledAttributes.getInt(R.styleable.MultiRowClusterView_rows, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mHeaderView = (PlayCardClusterViewHeader) findViewById(R.id.cluster_header);
        buildViews();
    }

    public int getCardCount() {
        return this.mColumnCount * this.mRowCount;
    }

    public PlayCardView getCard(int index) {
        Preconditions.checkPositionIndex(index, this.mCards.size());
        return this.mCards.get(index);
    }

    public void setShownCardCount(int count) {
        int i = this.mColumnCount;
        int i2 = count / i;
        if (count % i > 0) {
            i2++;
        }
        int i3 = this.mRowCount;
        if (i2 <= i3) {
            i3 = i2;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            this.mRows.get(i4).setVisibility(0);
        }
        while (i3 < this.mRowCount) {
            this.mRows.get(i3).setVisibility(8);
            i3++;
        }
        for (int i5 = 0; i5 < count && i5 < this.mCards.size(); i5++) {
            this.mCards.get(i5).setVisibility(0);
        }
        while (count < this.mCards.size()) {
            this.mCards.get(count).setVisibility(4);
            count++;
        }
    }

    public void setContent(String titleMain, String titleSecondary, String more) {
        this.mHeaderView.setContent(titleMain, titleSecondary, more);
    }

    public void setMoreButtonClickHandler(View.OnClickListener listener) {
        this.mHeaderView.setMoreButtonClickHandler(listener);
    }

    private void buildViews() {
        if (this.mRowCount == 0 || this.mColumnCount == 0) {
            Iterator<PlayCardView> it = this.mCards.iterator();
            while (it.hasNext()) {
                it.next().clearThumbnail();
            }
            this.mCards.clear();
            return;
        }
        removeAllViews();
        addView(this.mHeaderView);
        Iterator<Row> it2 = this.mRows.iterator();
        while (it2.hasNext()) {
            it2.next().removeAllViews();
        }
        if (this.mRowCount < this.mRows.size()) {
            ArrayList<Row> arrayList = this.mRows;
            arrayList.subList(this.mRowCount, arrayList.size()).clear();
        }
        int i = this.mRowCount * this.mColumnCount;
        if (i < this.mCards.size()) {
            ArrayList<PlayCardView> arrayList2 = this.mCards;
            arrayList2.subList(i, arrayList2.size()).clear();
        }
        for (int i2 = 0; i2 < this.mRowCount; i2++) {
            Row rowView = getRowView(i2);
            rowView.reset(this.mColumnCount);
            int i3 = 0;
            while (true) {
                int i4 = this.mColumnCount;
                if (i3 < i4) {
                    rowView.putCard(getCardView((i4 * i2) + i3), i3);
                    i3++;
                } else {
                    break;
                }
            }
            addView(rowView);
        }
    }

    private PlayCardView getCardView(int index) {
        if (index >= this.mCards.size()) {
            PlayCardView playCardView = (PlayCardView) this.mInflater.inflate(this.mCardLayoutId, (ViewGroup) null, false);
            playCardView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
            this.mCards.add(playCardView);
            return playCardView;
        }
        return this.mCards.get(index);
    }

    private Row getRowView(int index) {
        if (index >= this.mRows.size()) {
            Row row = new Row(getContext());
            this.mRows.add(row);
            return row;
        }
        return this.mRows.get(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class Row extends LinearLayout {
        protected PlayCardView[] mCards;

        public Row(Context context) {
            super(context);
            setOrientation(0);
            setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }

        public void reset(int capacity) {
            removeAllViews();
            this.mCards = new PlayCardView[capacity];
        }

        public void putCard(PlayCardView view, int index) {
            this.mCards[index] = view;
            addView(view, index);
        }
    }
}
