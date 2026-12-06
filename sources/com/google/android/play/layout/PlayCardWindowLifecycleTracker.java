package com.google.android.play.layout;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PlayCardWindowLifecycleTracker {
    private static PlayCardWindowLifecycleTracker INSTANCE = new PlayCardWindowLifecycleTracker();
    private List<CardLifecycleListener> mListenerList = new ArrayList();

    /* loaded from: classes2.dex */
    public interface CardLifecycleListener {
        void onCardAttachedToWindow(PlayCardViewBase card);

        void onCardDetachedFromWindow(PlayCardViewBase card);
    }

    private PlayCardWindowLifecycleTracker() {
    }

    public static PlayCardWindowLifecycleTracker getInstance() {
        return INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void cardAttachedToWindow(PlayCardViewBase card) {
        for (int size = this.mListenerList.size() - 1; size >= 0; size--) {
            this.mListenerList.get(size).onCardAttachedToWindow(card);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void cardDetachedFromWindow(PlayCardViewBase card) {
        for (int size = this.mListenerList.size() - 1; size >= 0; size--) {
            this.mListenerList.get(size).onCardDetachedFromWindow(card);
        }
    }
}
