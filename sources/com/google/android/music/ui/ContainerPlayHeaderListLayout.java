package com.google.android.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsListView;
import com.google.android.music.R;
import com.google.android.music.ui.mylibrary.TrackContainerHeaderBg;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ContainerPlayHeaderListLayout extends MusicPlayHeaderListLayout {
    private int mSpacerHeight;

    public ContainerPlayHeaderListLayout(Context context) {
        this(context, null);
    }

    public ContainerPlayHeaderListLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ContainerPlayHeaderListLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mSpacerHeight = 0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        addOnScrollListener();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        TrackContainerHeaderBg trackContainerHeaderBg = (TrackContainerHeaderBg) findViewById(R.id.container_bg);
        int measuredHeight = trackContainerHeaderBg.getMeasuredHeight();
        if (!trackContainerHeaderBg.usingAlbumArtForBackground()) {
            measuredHeight -= getActionBarHeight() * 2;
        }
        this.mSpacerHeight = measuredHeight;
        this.mSpacerHeight = measuredHeight - getStatusBarHeight();
        View findViewById = findViewById(R.id.play_header_spacer);
        findViewById.getLayoutParams().height = this.mSpacerHeight;
        findViewById.setBackgroundColor(-16776961);
        findViewById.measure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.mSpacerHeight, 1073741824));
    }

    private void addOnScrollListener() {
        setOnScrollListener(new AbsListView.OnScrollListener(this) { // from class: com.google.android.music.ui.ContainerPlayHeaderListLayout.1
            private Map<Integer, Integer> mListViewItemHeights = new HashMap();

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
                updateAbsoluteY(view);
            }

            @Override // android.widget.AbsListView.OnScrollListener
            public void onScrollStateChanged(AbsListView view, int scrollState) {
            }

            private void updateAbsoluteY(AbsListView view) {
                int i;
                View childAt = view.getChildAt(0);
                if (childAt == null) {
                    i = -1;
                } else {
                    i = -childAt.getTop();
                    int firstVisiblePosition = view.getFirstVisiblePosition();
                    this.mListViewItemHeights.put(Integer.valueOf(firstVisiblePosition), Integer.valueOf(childAt.getHeight()));
                    for (int i2 = 0; i2 < firstVisiblePosition; i2++) {
                        if (this.mListViewItemHeights.get(Integer.valueOf(i2)) != null) {
                            i += this.mListViewItemHeights.get(Integer.valueOf(i2)).intValue();
                        }
                    }
                }
                BaseTrackListView baseTrackListView = (BaseTrackListView) view;
                if (baseTrackListView != null) {
                    baseTrackListView.setAbsoluteY(i);
                }
            }
        });
    }
}
