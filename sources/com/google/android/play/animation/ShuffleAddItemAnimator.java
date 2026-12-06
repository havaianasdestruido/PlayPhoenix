package com.google.android.play.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ShuffleAddItemAnimator extends DefaultItemAnimator {
    private ArrayList<ArrayList<RecyclerView.ViewHolder>> mAdditionsList;
    private boolean mChangeAnimationsDisabled;
    private boolean mHasPendingShuffle;
    private final ArrayList<RecyclerView.ViewHolder> mPendingDefaultAdditions;
    private final ArrayList<RecyclerView.ViewHolder> mPendingShuffleAdditions;
    private final ArrayList<RecyclerView.ViewHolder> mRunningAddAnimations;
    private final int mShuffleMode;

    /* loaded from: classes2.dex */
    public interface AnimateAddProvider {
        boolean shouldAnimateAdd();
    }

    public ShuffleAddItemAnimator() {
        this(0);
    }

    public ShuffleAddItemAnimator(int shuffleMode) {
        this.mPendingShuffleAdditions = new ArrayList<>();
        this.mPendingDefaultAdditions = new ArrayList<>();
        this.mRunningAddAnimations = new ArrayList<>();
        this.mAdditionsList = new ArrayList<>();
        this.mChangeAnimationsDisabled = false;
        this.mHasPendingShuffle = true;
        this.mShuffleMode = shuffleMode;
    }

    private boolean shouldShufflePendingAdds() {
        int i = this.mShuffleMode;
        if (i != 0) {
            if (i == 1) {
                return this.mHasPendingShuffle;
            }
            throw new IllegalStateException("Unsupported shuffle mode.");
        }
        return true;
    }

    @Override // android.support.v7.widget.DefaultItemAnimator, android.support.v7.widget.SimpleItemAnimator
    public boolean animateChange(RecyclerView.ViewHolder oldHolder, RecyclerView.ViewHolder newHolder, int fromX, int fromY, int toX, int toY) {
        if (this.mChangeAnimationsDisabled) {
            if (oldHolder != null) {
                dispatchChangeFinished(oldHolder, true);
            }
            if (newHolder != null) {
                dispatchChangeFinished(newHolder, false);
            }
            return false;
        }
        return super.animateChange(oldHolder, newHolder, fromX, fromY, toX, toY);
    }

    @Override // android.support.v7.widget.DefaultItemAnimator, android.support.v7.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        Iterator<RecyclerView.ViewHolder> it = this.mPendingDefaultAdditions.iterator();
        while (it.hasNext()) {
            super.animateAdd(it.next());
        }
        this.mPendingDefaultAdditions.clear();
        super.runPendingAnimations();
        if (shouldShufflePendingAdds() && !this.mPendingShuffleAdditions.isEmpty()) {
            ArrayList<RecyclerView.ViewHolder> arrayList = new ArrayList<>(this.mPendingShuffleAdditions);
            this.mAdditionsList.add(arrayList);
            this.mPendingShuffleAdditions.clear();
            this.mHasPendingShuffle = false;
            Iterator<RecyclerView.ViewHolder> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                animateAddImpl(it2.next());
            }
            arrayList.clear();
            this.mAdditionsList.remove(arrayList);
        }
    }

    @Override // android.support.v7.widget.DefaultItemAnimator, android.support.v7.widget.SimpleItemAnimator
    public boolean animateAdd(final RecyclerView.ViewHolder holder) {
        endAnimation(holder);
        holder.itemView.setAlpha(0.0f);
        if (Build.VERSION.SDK_INT >= 18 && shouldAnimateAsShuffle(holder) && shouldShufflePendingAdds()) {
            this.mPendingShuffleAdditions.add(holder);
            return true;
        }
        this.mPendingDefaultAdditions.add(holder);
        return true;
    }

    private void animateAddImpl(final RecyclerView.ViewHolder holder) {
        final View view = holder.itemView;
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null) {
            dispatchAddFinished(holder);
            return;
        }
        this.mRunningAddAnimations.add(holder);
        final ViewPropertyAnimator createShuffleAnimation = createShuffleAnimation(view, viewGroup);
        createShuffleAnimation.setListener(new AnimatorListenerAdapter() { // from class: com.google.android.play.animation.ShuffleAddItemAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                view.setAlpha(1.0f);
                ShuffleAddItemAnimator.this.dispatchAddStarting(holder);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ShuffleAddItemAnimator.this.reset(view);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                createShuffleAnimation.setListener(null);
                ShuffleAddItemAnimator.this.dispatchAddFinished(holder);
                ShuffleAddItemAnimator.this.mRunningAddAnimations.remove(holder);
                ShuffleAddItemAnimator.this.dispatchFinishedWhenDone();
            }
        }).start();
    }

    protected ViewPropertyAnimator createShuffleAnimation(View view, ViewGroup parent) {
        return ShuffleAnimation.shuffleAnimator(view, parent, true);
    }

    protected boolean shouldAnimateAsShuffle(RecyclerView.ViewHolder viewHolder) {
        return (viewHolder instanceof AnimateAddProvider) && ((AnimateAddProvider) viewHolder).shouldAnimateAdd();
    }

    @Override // android.support.v7.widget.DefaultItemAnimator, android.support.v7.widget.RecyclerView.ItemAnimator
    public void endAnimation(RecyclerView.ViewHolder item) {
        super.endAnimation(item);
        View view = item.itemView;
        if (this.mPendingShuffleAdditions.remove(item)) {
            reset(view);
            dispatchAddFinished(item);
        }
        for (int size = this.mAdditionsList.size() - 1; size >= 0; size--) {
            ArrayList<RecyclerView.ViewHolder> arrayList = this.mAdditionsList.get(size);
            if (arrayList.remove(item)) {
                reset(view);
                dispatchAddFinished(item);
                if (arrayList.isEmpty()) {
                    this.mAdditionsList.remove(arrayList);
                }
            }
        }
        this.mRunningAddAnimations.remove(item);
        dispatchFinishedWhenDone();
    }

    @Override // android.support.v7.widget.DefaultItemAnimator, android.support.v7.widget.RecyclerView.ItemAnimator
    public boolean isRunning() {
        return (!super.isRunning() && this.mPendingShuffleAdditions.isEmpty() && this.mAdditionsList.isEmpty()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchFinishedWhenDone() {
        if (!isRunning()) {
            dispatchAnimationsFinished();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reset(View view) {
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
        view.setRotation(0.0f);
    }

    @Override // android.support.v7.widget.DefaultItemAnimator, android.support.v7.widget.RecyclerView.ItemAnimator
    public void endAnimations() {
        for (int size = this.mPendingShuffleAdditions.size() - 1; size >= 0; size--) {
            RecyclerView.ViewHolder viewHolder = this.mPendingShuffleAdditions.get(size);
            reset(viewHolder.itemView);
            dispatchAddFinished(viewHolder);
            this.mPendingShuffleAdditions.remove(size);
        }
        for (int size2 = this.mAdditionsList.size() - 1; size2 >= 0; size2--) {
            ArrayList<RecyclerView.ViewHolder> arrayList = this.mAdditionsList.get(size2);
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                RecyclerView.ViewHolder viewHolder2 = arrayList.get(size3);
                reset(viewHolder2.itemView);
                dispatchAddFinished(viewHolder2);
                arrayList.remove(size3);
                if (arrayList.isEmpty()) {
                    this.mAdditionsList.remove(arrayList);
                }
            }
        }
        cancelAllAnimations(this.mRunningAddAnimations);
        super.endAnimations();
    }

    private void cancelAllAnimations(List<RecyclerView.ViewHolder> viewHolders) {
        for (int size = viewHolders.size() - 1; size >= 0; size--) {
            viewHolders.get(size).itemView.animate().cancel();
        }
    }
}
