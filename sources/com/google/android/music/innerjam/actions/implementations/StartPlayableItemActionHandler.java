package com.google.android.music.innerjam.actions.implementations;

import android.content.Context;
import com.google.android.music.innerjam.actions.ActionContext;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.identifiers.PlayableItemId;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.store.ids.PlayableItemCanonicalIdConverter;
import com.google.android.music.utils.MusicUtils;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;

/* loaded from: classes2.dex */
public class StartPlayableItemActionHandler extends BaseActionHandler {
    private final CanonicalIdConverter mCanonicalIdConverter;
    private final MusicPreferences mMusicPreferences;
    private final PlayableItemCanonicalIdConverter mPlayableItemConverter;
    private final PlaybackClientInterface mPlaybackClient;

    public StartPlayableItemActionHandler(PlaybackClientInterface playbackClient, PlayableItemCanonicalIdConverter playableItemConverter, CanonicalIdConverter canonicalIdConverter, MusicPreferences musicPreferences) {
        this.mPlaybackClient = playbackClient;
        this.mPlayableItemConverter = playableItemConverter;
        this.mCanonicalIdConverter = canonicalIdConverter;
        this.mMusicPreferences = musicPreferences;
    }

    @Override // com.google.android.music.innerjam.actions.ActionHandler
    public boolean supports(Action action) {
        return action.getStartPlayableItem() != null;
    }

    @Override // com.google.android.music.innerjam.actions.implementations.BaseActionHandler, com.google.android.music.innerjam.actions.ActionHandler
    public void handle(Action action, final ActionContext actionContext) {
        super.handle(action, actionContext);
        final PlayableItemIdV1Proto.PlayableItemId proto = PlayableItemId.toProto(action.getStartPlayableItem().getItemId());
        final Context context = actionContext.getContext();
        MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.innerjam.actions.implementations.StartPlayableItemActionHandler.1
            @Override // java.lang.Runnable
            public void run() {
                SongList songListFromCanonicalId;
                String canonicalIdFromPlayableItem = StartPlayableItemActionHandler.this.mPlayableItemConverter.getCanonicalIdFromPlayableItem(proto);
                if (canonicalIdFromPlayableItem != null && (songListFromCanonicalId = StartPlayableItemActionHandler.this.mCanonicalIdConverter.getSongListFromCanonicalId(canonicalIdFromPlayableItem, StartPlayableItemActionHandler.this.mMusicPreferences, false)) != null) {
                    if (!songListFromCanonicalId.isRadioStation()) {
                        StartPlayableItemActionHandler.this.mPlaybackClient.playSongList(songListFromCanonicalId);
                        return;
                    }
                    MixDescriptor mixDescriptor = songListFromCanonicalId.getMixDescriptor(context);
                    if (mixDescriptor != null) {
                        StartPlayableItemActionHandler.this.mPlaybackClient.loadRadio(mixDescriptor, true);
                    }
                }
            }
        });
    }
}
