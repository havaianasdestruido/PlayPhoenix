package com.google.android.music.deeplink;

import android.content.Context;
import com.google.android.music.Feature;
import com.google.android.music.deeplink.UrlPlayAction;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes.dex */
public class PlayableMusicUrlHandler extends MusicUrlHandler<UrlPlayAction.Input, UrlPlayAction.Result> {
    private static final List<? extends UrlPlayAction> DEEPLINK_ACTIONS_NO_LOCKER_RADIO = ImmutableList.<UrlPlayAction>of((UrlPlayAction) new PlaylistPlayUrlAction(), new RadioPlaylistUrlAction(), MetajamPlayUrlAction.createLockerOnly(), MetajamPlayUrlAction.createUnfiltered(), RadioMetajamPlayUrlAction.createUnfiltered(), new AutoplaylistUrlPlayAction(), new IFLUrlPlayAction(), new IcingPlayUrlAction());
    private static final List<? extends UrlPlayAction> DEEPLINK_ACTIONS_WITH_LOCKER_RADIO = new ImmutableList.Builder().addAll((Iterable) DEEPLINK_ACTIONS_NO_LOCKER_RADIO).add(RadioMetajamPlayUrlAction.createLockerOnly()).build();

    public PlayableMusicUrlHandler(Context context) {
        this(Feature.isLockerOnlyRadioEnabled(context));
    }

    public PlayableMusicUrlHandler(boolean isLockerOnlyRadioEnabled) {
        super(isLockerOnlyRadioEnabled ? DEEPLINK_ACTIONS_WITH_LOCKER_RADIO : DEEPLINK_ACTIONS_NO_LOCKER_RADIO);
    }
}
