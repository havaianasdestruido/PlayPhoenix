package com.google.android.music.ui.url;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.music.navigation.OpenMetajamItemCallback;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.AppNavigationMetajamHelper;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public abstract class MusicUrlActionContext {
    public abstract Activity getActivity();

    public abstract AppNavigationMetajamHelper getAppNavigationMetajamHelper();

    public abstract MusicPreferences getMusicPreferences();

    public abstract OpenMetajamItemCallback getOpenMetajamItemCallback();

    public Optional<Uri> getOriginalDataUri() {
        Intent intent;
        Activity activity = getActivity();
        Optional<Uri> absent = Optional.absent();
        if (activity != null && (intent = activity.getIntent()) != null) {
            return Optional.fromNullable(intent.getData());
        }
        return absent;
    }

    public static MusicUrlActionContext create(Activity activity, MusicPreferences musicPreferences, AppNavigationMetajamHelper appNavigationMetajamHelper, OpenMetajamItemCallback openMetajamItemCallback) {
        return new AutoValue_MusicUrlActionContext(activity, musicPreferences, appNavigationMetajamHelper, openMetajamItemCallback);
    }
}
