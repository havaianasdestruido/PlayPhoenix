package com.google.android.music.playback2;

import android.media.AudioManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AudioFocusManager {
    private final AudioManager mAudioManager;
    private final List<AudioFocusChangeListener> mListeners = new ArrayList();
    private final AudioManager.OnAudioFocusChangeListener mAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.google.android.music.playback2.AudioFocusManager.1
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            if (focusChange == -3) {
                AudioFocusManager.this.notifyDuck();
            } else if (focusChange == -2) {
                AudioFocusManager.this.mHasAudioFocus = false;
                AudioFocusManager.this.notifyFocusLossTransient();
            } else if (focusChange == -1) {
                AudioFocusManager.this.mHasAudioFocus = false;
                AudioFocusManager.this.notifyFocusLoss();
            } else if (focusChange == 1) {
                AudioFocusManager.this.mHasAudioFocus = true;
                AudioFocusManager.this.notifyFocusGained();
            } else {
                StringBuilder sb = new StringBuilder(34);
                sb.append("Unhandled focus change ");
                sb.append(focusChange);
                Log.w("AudioFocusManager", sb.toString());
            }
        }
    };
    private boolean mHasAudioFocus = false;

    /* loaded from: classes2.dex */
    public interface AudioFocusChangeListener {
        void onDuckAudio();

        void onFocusGained();

        void onFocusLost();

        void onFocusLostTransient();
    }

    public AudioFocusManager(AudioManager manager) {
        this.mAudioManager = manager;
    }

    public synchronized boolean requestAudioFocus() {
        if (!this.mHasAudioFocus) {
            boolean z = true;
            if (1 != this.mAudioManager.requestAudioFocus(this.mAudioFocusListener, 3, 1)) {
                z = false;
            }
            this.mHasAudioFocus = z;
        }
        return this.mHasAudioFocus;
    }

    public synchronized void abandonAudioFocus() {
        if (this.mHasAudioFocus) {
            this.mAudioManager.abandonAudioFocus(this.mAudioFocusListener);
            this.mHasAudioFocus = false;
        }
    }

    public void addListener(AudioFocusChangeListener listener) {
        this.mListeners.add(listener);
    }

    public void removeListener(AudioFocusChangeListener listener) {
        this.mListeners.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFocusLoss() {
        for (AudioFocusChangeListener audioFocusChangeListener : this.mListeners) {
            audioFocusChangeListener.onFocusLost();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFocusLossTransient() {
        for (AudioFocusChangeListener audioFocusChangeListener : this.mListeners) {
            audioFocusChangeListener.onFocusLostTransient();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDuck() {
        for (AudioFocusChangeListener audioFocusChangeListener : this.mListeners) {
            audioFocusChangeListener.onDuckAudio();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFocusGained() {
        for (AudioFocusChangeListener audioFocusChangeListener : this.mListeners) {
            audioFocusChangeListener.onFocusGained();
        }
    }
}
