package com.google.android.music.messages;

import android.content.ContentResolver;
import com.google.android.gsf.Gservices;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.Clock;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class LocalMessageManager {
    private Clock mClock;
    private ContentResolver mContentResolver;
    private MusicPreferences mMusicPreferences;

    public LocalMessageManager(Clock clock, ContentResolver contentResolver, MusicPreferences musicPreferences) {
        this.mClock = clock;
        this.mContentResolver = contentResolver;
        this.mMusicPreferences = musicPreferences;
    }

    public boolean haveShownMessageRecently() {
        long time = this.mClock.nowAsDate().getTime();
        long lastTimeTutorialCardDismissed = this.mMusicPreferences.getLastTimeTutorialCardDismissed();
        if (lastTimeTutorialCardDismissed == 0) {
            return false;
        }
        return time - lastTimeTutorialCardDismissed < TimeUnit.SECONDS.toMillis(Gservices.getLong(this.mContentResolver, "music_show_tutorial_cards_threshold_sec", MusicGservicesKeys.DEFAULT_SHOW_TUTORIAL_CARDS_THRESHOLD_SEC));
    }

    public boolean hasMessageBeenDismissed(String messageId) {
        return !this.mMusicPreferences.shouldShowTutorialCard(getMessagePreferencesKey(messageId));
    }

    public void markMessageAsDismissed(String messageId) {
        this.mMusicPreferences.setShouldShowTutorialCard(getMessagePreferencesKey(messageId), false);
        this.mMusicPreferences.setLastTimeTutorialCardDismissed();
    }

    private String getMessagePreferencesKey(String messageId) {
        String valueOf = String.valueOf("Mainstage");
        String valueOf2 = String.valueOf(messageId);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }
}
