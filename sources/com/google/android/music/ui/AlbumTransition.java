package com.google.android.music.ui;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.app.SharedElementCallback;
import android.support.v4.view.ViewCompat;
import android.transition.ChangeTransform;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.cardlib.layout.PlayCardReason;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AlbumTransition extends SharedElementTransition {
    private int mBackgroundContainerId;
    private Document mDocument;
    private int mEndingSharedElementColor;
    private int mFabId;
    private int mImageId;
    private float mInitScale;
    private List<Integer> mLateFadeIds;
    private int mListId;
    private int mMetaId;
    private int mRootSharedElementId;
    private Rect mSharedElBounds;
    private ImageView mSnapshotAlbum;
    private Bitmap mSnapshotAlbumBitmap;
    private int mSpacerId;
    private int mStartingSharedElementColor;
    private int mSubtitleId;
    private int mTitleId;
    private RelativeLayout mTransitionContent;
    private int mTransitionContentId;
    private AlbumTransitionInfo mTransitionInfo;

    public AlbumTransition(TransitionInfo info, BaseActivity activity, Document document) {
        super(info, activity);
        this.mTransitionInfo = (AlbumTransitionInfo) info;
        this.mDocument = document;
        initialize();
    }

    private void initialize() {
        this.mRootSharedElementId = R.id.play_header_list;
        this.mFabId = R.id.fab_play;
        this.mImageId = R.id.single_container_image;
        this.mBackgroundContainerId = R.id.background_container;
        this.mListId = R.id.fragment_list;
        this.mTitleId = R.id.title;
        this.mSubtitleId = R.id.subtitle;
        this.mSpacerId = R.id.play_header_spacer;
        this.mMetaId = R.id.li_title_bg;
        this.mTransitionContentId = R.id.transition_content_wrapper;
        ArrayList arrayList = new ArrayList();
        this.mLateFadeIds = arrayList;
        arrayList.add(Integer.valueOf(R.id.avatar));
        this.mLateFadeIds.add(Integer.valueOf(R.id.additional_info_first_part));
        this.mLateFadeIds.add(Integer.valueOf(R.id.additional_info_text_separator));
        this.mLateFadeIds.add(Integer.valueOf(R.id.additional_info_second_part));
        this.mLateFadeIds.add(Integer.valueOf(R.id.description));
        this.mLateFadeIds.add(Integer.valueOf(R.id.play_header_toolbar));
        this.mLateFadeIds.add(Integer.valueOf(R.id.controls_container));
        this.mLateFadeIds.add(Integer.valueOf(R.id.header_shadow));
        int backgroundColor = this.mTransitionInfo.getBackgroundColor();
        int color = this.mBaseActivity.getResources().getColor(R.color.app_background);
        this.mStartingSharedElementColor = backgroundColor;
        this.mEndingSharedElementColor = color;
    }

    @Override // com.google.android.music.ui.SharedElementTransition
    public void setup() {
        customizeEnterTransitions();
        customizeReturnTransitions();
        this.mBaseActivity.setEnterSharedElementCallback(new SharedElementCallback() { // from class: com.google.android.music.ui.AlbumTransition.1
            @Override // android.support.v4.app.SharedElementCallback
            public void onSharedElementStart(List<String> sharedElementNames, List<View> sharedElements, List<View> sharedElementSnapshots) {
                if (AlbumTransition.this.mDocument != null) {
                    AlbumTransition.this.setSharedMetaValues();
                    if (AlbumTransition.this.mTransitionContent == null && AlbumTransition.this.haveTransitionContentLayout()) {
                        AlbumTransition.this.initTransitionContent();
                    }
                }
                if (sharedElements.size() > 0) {
                    View view = sharedElements.get(0);
                    AlbumTransition.this.setSharedElInitialPos(view);
                    view.setBackgroundColor(AlbumTransition.this.mStartingSharedElementColor);
                    if (((ImageView) view.findViewById(AlbumTransition.this.mImageId)) != null) {
                        View findViewById = view.findViewById(AlbumTransition.this.mBackgroundContainerId);
                        if (sharedElementSnapshots.size() > 0 && AlbumTransition.this.mSnapshotAlbum == null && (findViewById instanceof FrameLayout)) {
                            Drawable drawable = ((ImageView) sharedElementSnapshots.get(0)).getDrawable();
                            if (drawable == null) {
                                return;
                            }
                            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                            if (bitmap.getWidth() == bitmap.getHeight()) {
                                AlbumTransition.this.mSnapshotAlbumBitmap = bitmap;
                            } else if (bitmap.getWidth() < bitmap.getHeight()) {
                                AlbumTransition.this.mSnapshotAlbumBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getWidth());
                            } else {
                                int width = (bitmap.getWidth() / 2) - (bitmap.getHeight() / 2);
                                AlbumTransition.this.mSnapshotAlbumBitmap = Bitmap.createBitmap(bitmap, width, 0, bitmap.getHeight(), bitmap.getHeight());
                            }
                            AlbumTransition.this.mSnapshotAlbum = new ImageView(AlbumTransition.this.mBaseActivity);
                            AlbumTransition.this.mSnapshotAlbum.setImageBitmap(AlbumTransition.this.mSnapshotAlbumBitmap);
                            ((FrameLayout) findViewById).addView(AlbumTransition.this.mSnapshotAlbum, 0);
                        }
                        int width2 = view.getWidth();
                        if (AlbumTransition.this.mSnapshotAlbum != null) {
                            AlbumTransition.this.mSnapshotAlbum.layout(0, 0, width2, width2);
                        }
                        View findViewById2 = view.findViewById(AlbumTransition.this.mFabId);
                        ViewCompat.setScaleX(findViewById2, 0.0f);
                        ViewCompat.setScaleY(findViewById2, 0.0f);
                        AlbumTransition albumTransition = AlbumTransition.this;
                        albumTransition.toggleVisibility(albumTransition.findViewById(albumTransition.mListId), false);
                        AlbumTransition albumTransition2 = AlbumTransition.this;
                        albumTransition2.toggleVisibility((List<Integer>) albumTransition2.mLateFadeIds, false);
                        AlbumTransition albumTransition3 = AlbumTransition.this;
                        ((BaseTrackListView) albumTransition3.findViewById(albumTransition3.mListId)).setAbsoluteY(0);
                        if (findViewById != null) {
                            findViewById.layout(0, 0, view.getWidth(), view.getWidth());
                            findViewById.setTranslationY(0.0f);
                        }
                        if (AlbumTransition.this.mTransitionContent != null) {
                            int left = view.getLeft();
                            int top = view.getTop();
                            int right = view.getRight();
                            int bottom = view.getBottom();
                            AlbumTransition.this.mSharedElBounds = new Rect(left, top, right, bottom);
                            AlbumTransition.this.setTransitionContentScaleAndPos();
                            AlbumTransition albumTransition4 = AlbumTransition.this;
                            albumTransition4.toggleVisibility((View) albumTransition4.mTransitionContent, true);
                        }
                    }
                }
            }

            @Override // android.support.v4.app.SharedElementCallback
            public void onSharedElementEnd(List<String> sharedElementNames, List<View> sharedElements, List<View> sharedElementSnapshots) {
                if (sharedElements.size() > 0 && AlbumTransition.this.mSnapshotAlbum != null) {
                    View view = sharedElements.get(0);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    View findViewById = view.findViewById(AlbumTransition.this.mBackgroundContainerId);
                    if (findViewById != null) {
                        findViewById.setTranslationY(0.0f);
                    }
                    AlbumTransition albumTransition = AlbumTransition.this;
                    albumTransition.toggleVisibility(albumTransition.findViewById(albumTransition.mListId), true);
                    if (AlbumTransition.this.mTransitionContent != null) {
                        AlbumTransition.this.setTransitionContentScaleAndPos();
                        AlbumTransition albumTransition2 = AlbumTransition.this;
                        albumTransition2.toggleVisibility((View) albumTransition2.mTransitionContent, false);
                    }
                }
            }
        });
    }

    @Override // com.google.android.music.ui.SharedElementTransition
    public void destroy() {
        clearBitmaps();
        super.destroy();
    }

    private void customizeEnterTransitions() {
        Transition sharedElementEnterTransition = this.mBaseActivity.getWindow().getSharedElementEnterTransition();
        if (sharedElementEnterTransition == null) {
            return;
        }
        sharedElementEnterTransition.setDuration(200L);
        Transition inflateTransition = TransitionInflater.from(this.mBaseActivity).inflateTransition(17760257);
        inflateTransition.addTarget(this.mTransitionContentId);
        Fade fade = new Fade();
        fade.addTarget(this.mTransitionContentId);
        fade.setDuration(50L);
        Fade fade2 = new Fade();
        fade2.addTarget(this.mListId);
        fade2.setStartDelay(150L);
        fade2.setDuration(50L);
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition(sharedElementEnterTransition);
        transitionSet.addTransition(fade);
        transitionSet.addTransition(fade2);
        transitionSet.addTransition(inflateTransition);
        transitionSet.addListener(new Transition.TransitionListener() { // from class: com.google.android.music.ui.AlbumTransition.2
            @Override // android.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition) {
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionResume(Transition arg0) {
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionPause(Transition arg0) {
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                if (AlbumTransition.this.mBaseActivity == null) {
                    return;
                }
                TransitionSet transitionSet2 = new TransitionSet();
                transitionSet2.setDuration(200L);
                Fade fade3 = new Fade();
                for (Integer num : AlbumTransition.this.mLateFadeIds) {
                    fade3.addTarget(num.intValue());
                }
                transitionSet2.addTransition(fade3);
                AlbumTransition albumTransition = AlbumTransition.this;
                View findViewById = albumTransition.findViewById(albumTransition.mFabId);
                ChangeTransform changeTransform = new ChangeTransform();
                changeTransform.addTarget(findViewById);
                transitionSet2.addTransition(changeTransform);
                transitionSet2.addListener(new Transition.TransitionListener() { // from class: com.google.android.music.ui.AlbumTransition.2.1
                    @Override // android.transition.Transition.TransitionListener
                    public void onTransitionStart(Transition arg0) {
                    }

                    @Override // android.transition.Transition.TransitionListener
                    public void onTransitionResume(Transition arg0) {
                    }

                    @Override // android.transition.Transition.TransitionListener
                    public void onTransitionPause(Transition arg0) {
                    }

                    @Override // android.transition.Transition.TransitionListener
                    public void onTransitionEnd(Transition transition2) {
                        if (AlbumTransition.this.mBaseActivity == null) {
                            return;
                        }
                        AlbumTransition.this.findViewById(AlbumTransition.this.mRootSharedElementId).setBackgroundColor(AlbumTransition.this.mEndingSharedElementColor);
                    }

                    @Override // android.transition.Transition.TransitionListener
                    public void onTransitionCancel(Transition arg0) {
                    }
                });
                TransitionManager.beginDelayedTransition(AlbumTransition.this.mBaseActivity.getContentContainer(), transitionSet2);
                AlbumTransition albumTransition2 = AlbumTransition.this;
                albumTransition2.toggleVisibility((List<Integer>) albumTransition2.mLateFadeIds, true);
                ViewCompat.setScaleX(findViewById, 1.0f);
                ViewCompat.setScaleY(findViewById, 1.0f);
            }

            @Override // android.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition arg0) {
            }
        });
        this.mBaseActivity.getWindow().setSharedElementEnterTransition(transitionSet);
    }

    private void customizeReturnTransitions() {
        Transition sharedElementEnterTransition = this.mBaseActivity.getWindow().getSharedElementEnterTransition();
        if (sharedElementEnterTransition != null) {
            Transition inflateTransition = TransitionInflater.from(this.mBaseActivity).inflateTransition(17760257);
            for (View view : sharedElementEnterTransition.getTargets()) {
                inflateTransition.addTarget(view);
            }
            inflateTransition.setDuration(200L);
            BaseTrackListScrollTransition baseTrackListScrollTransition = new BaseTrackListScrollTransition(this.mBaseActivity);
            baseTrackListScrollTransition.addTarget(this.mListId);
            baseTrackListScrollTransition.setDuration(200L);
            ChangeTransform changeTransform = new ChangeTransform();
            changeTransform.addTarget(this.mFabId);
            changeTransform.setDuration(50L);
            Fade fade = new Fade();
            fade.addTarget(this.mTransitionContentId);
            fade.setDuration(50L);
            fade.setStartDelay(150L);
            Fade fade2 = new Fade();
            fade2.addTarget(this.mListId);
            for (Integer num : this.mLateFadeIds) {
                fade2.addTarget(num.intValue());
            }
            fade2.setDuration(50L);
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.addTransition(inflateTransition);
            transitionSet.addTransition(baseTrackListScrollTransition);
            transitionSet.addTransition(changeTransform);
            transitionSet.addTransition(fade);
            transitionSet.addTransition(fade2);
            transitionSet.setOrdering(0);
            this.mBaseActivity.getWindow().setSharedElementReturnTransition(transitionSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean haveTransitionContentLayout() {
        return this.mTransitionInfo.getTransitionContentLayout() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSharedMetaValues() {
        ((TextView) findViewById(this.mTitleId)).setText(this.mDocument.getTitle());
        ((TextView) findViewById(this.mSubtitleId)).setText(this.mDocument.getSubTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initTransitionContent() {
        LayoutInflater from = LayoutInflater.from(this.mBaseActivity);
        ViewGroup viewGroup = (ViewGroup) findViewById(this.mRootSharedElementId);
        from.inflate(this.mTransitionInfo.getTransitionContentLayout(), viewGroup, true);
        RelativeLayout relativeLayout = (RelativeLayout) viewGroup.findViewById(this.mTransitionContentId);
        this.mTransitionContent = relativeLayout;
        View findViewById = relativeLayout.findViewById(this.mMetaId);
        if (findViewById != null) {
            findViewById.setBackground(new ColorDrawable(this.mTransitionInfo.getMetaColor()));
            ((TextView) findViewById.findViewById(R.id.li_title)).setText(this.mDocument.getTitle());
            ((TextView) findViewById.findViewById(R.id.li_subtitle)).setText(this.mDocument.getSubTitle());
            ((TextView) findViewById.findViewById(R.id.li_description)).setText(this.mDocument.getDescription());
            Rect metaBounds = this.mTransitionInfo.getMetaBounds();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(metaBounds.width(), metaBounds.height());
            layoutParams.leftMargin = metaBounds.left;
            layoutParams.topMargin = metaBounds.top;
            findViewById.setLayoutParams(layoutParams);
        } else {
            TextView textView = (TextView) this.mTransitionContent.findViewById(R.id.li_title);
            if (textView != null) {
                textView.setText(this.mDocument.getTitle());
                Rect titleBounds = this.mTransitionInfo.getTitleBounds();
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(titleBounds.width(), titleBounds.height());
                layoutParams2.leftMargin = titleBounds.left;
                layoutParams2.topMargin = titleBounds.top;
                textView.setLayoutParams(layoutParams2);
            }
            TextView textView2 = (TextView) this.mTransitionContent.findViewById(R.id.li_subtitle);
            if (textView2 != null) {
                textView2.setText(this.mDocument.getSubTitle());
                Rect subTitleBounds = this.mTransitionInfo.getSubTitleBounds();
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(subTitleBounds.width(), subTitleBounds.height());
                layoutParams3.leftMargin = subTitleBounds.left;
                layoutParams3.topMargin = subTitleBounds.top;
                textView2.setLayoutParams(layoutParams3);
            }
        }
        View findViewById2 = this.mTransitionContent.findViewById(R.id.li_avatar);
        Bitmap avatarBitmap = this.mTransitionInfo.getAvatarBitmap();
        if (findViewById2 != null && avatarBitmap != null) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById2.getParent();
            int indexOfChild = viewGroup2.indexOfChild(findViewById2);
            ViewGroup.LayoutParams layoutParams4 = findViewById2.getLayoutParams();
            viewGroup2.removeView(findViewById2);
            ImageView imageView = new ImageView(this.mBaseActivity);
            imageView.setImageBitmap(avatarBitmap);
            imageView.setLayoutParams(layoutParams4);
            viewGroup2.addView(imageView, indexOfChild);
        }
        PlayCardReason playCardReason = (PlayCardReason) this.mTransitionContent.findViewById(R.id.li_reason_1);
        if (playCardReason != null) {
            playCardReason.bind(this.mDocument.getReason1(), null);
            playCardReason.setReasonIcon(this.mDocument);
            Rect reasonBounds = this.mTransitionInfo.getReasonBounds();
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(reasonBounds.width(), reasonBounds.height());
            layoutParams5.leftMargin = reasonBounds.left;
            layoutParams5.topMargin = reasonBounds.top;
            playCardReason.setLayoutParams(layoutParams5);
        }
        View findViewById3 = this.mTransitionContent.findViewById(R.id.li_overflow);
        if (findViewById3 != null) {
            Rect overflowBounds = this.mTransitionInfo.getOverflowBounds();
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(overflowBounds.width(), overflowBounds.height());
            layoutParams6.leftMargin = overflowBounds.left;
            layoutParams6.topMargin = overflowBounds.top;
            findViewById3.setLayoutParams(layoutParams6);
        }
    }

    protected void setSharedElInitialPos(View sharedElement) {
        AlbumTransitionInfo albumTransitionInfo;
        Rect sharedElementPadding;
        if (this.mBaseActivity.getIntent().getExtras() != null && (albumTransitionInfo = (AlbumTransitionInfo) IntentUtils.getParcelable(this.mBaseActivity.getIntent(), "transitionInfo")) != null && (sharedElementPadding = albumTransitionInfo.getSharedElementPadding()) != null) {
            int left = sharedElement.getLeft() + sharedElementPadding.left;
            int top = sharedElement.getTop() + sharedElementPadding.top;
            int right = sharedElement.getRight() - sharedElementPadding.right;
            int bottom = sharedElement.getBottom() - sharedElementPadding.bottom;
            float f = (left + right) / 2.0f;
            float f2 = (top + bottom) / 2.0f;
            int i = right - left;
            int i2 = bottom - top;
            Display defaultDisplay = this.mBaseActivity.getWindowManager().getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            float f3 = point.x;
            float f4 = i / f3;
            this.mInitScale = f4;
            float f5 = i2 / f4;
            float f6 = f3 / 2.0f;
            int round = Math.round(f - f6);
            float f7 = f5 / 2.0f;
            int round2 = Math.round(f2 - f7);
            int round3 = Math.round(f2 + f7);
            int round4 = Math.round(f + f6);
            sharedElement.measure(View.MeasureSpec.makeMeasureSpec(Math.round(f3), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(f5), 1073741824));
            sharedElement.layout(round, round2, round4, round3);
            sharedElement.setScaleX(this.mInitScale);
            sharedElement.setScaleY(this.mInitScale);
        }
    }

    protected void setTransitionContentScaleAndPos() {
        float f = 1.0f / this.mInitScale;
        double d = f;
        Double.isNaN(d);
        double d2 = d - 1.0d;
        double width = this.mSharedElBounds.width();
        Double.isNaN(width);
        int round = (int) Math.round((width * d2) / 2.0d);
        double height = this.mSharedElBounds.height();
        Double.isNaN(height);
        int round2 = (int) Math.round((d2 * height) / 2.0d);
        this.mTransitionContent.layout(round, round2, this.mSharedElBounds.width() + round, this.mSharedElBounds.height() + round2);
        this.mTransitionContent.setScaleX(f);
        this.mTransitionContent.setScaleY(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleVisibility(List<Integer> ids, boolean makeVisible) {
        for (Integer num : ids) {
            toggleVisibility(findViewById(num.intValue()), makeVisible);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleVisibility(View v, boolean makeVisible) {
        if (v != null) {
            if (makeVisible) {
                if (v.getVisibility() == 4) {
                    v.setVisibility(0);
                }
            } else if (v.getVisibility() == 0) {
                v.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View findViewById(int id) {
        return this.mBaseActivity.findViewById(id);
    }

    public void clearBitmaps() {
        ImageView imageView = this.mSnapshotAlbum;
        if (imageView != null && this.mSnapshotAlbumBitmap != null) {
            imageView.setImageDrawable(null);
            this.mSnapshotAlbumBitmap = null;
            if (this.mSnapshotAlbum.getParent() instanceof ViewGroup) {
                ((ViewGroup) this.mSnapshotAlbum.getParent()).removeView(this.mSnapshotAlbum);
            }
            this.mSnapshotAlbum = null;
        }
    }
}
