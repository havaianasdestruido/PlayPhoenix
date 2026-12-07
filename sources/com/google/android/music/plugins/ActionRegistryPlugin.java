package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.music.Factory;
import com.google.android.music.innerjam.actions.ActionHandler;
import com.google.android.music.innerjam.actions.implementations.ExternalUrlActionHandler;
import com.google.android.music.innerjam.actions.implementations.InternalUrlActionHandler;
import com.google.android.music.innerjam.actions.implementations.RequestCapabilityActionHandler;
import com.google.android.music.innerjam.actions.implementations.SetUserSettingActionHandler;
import com.google.android.music.innerjam.actions.implementations.StartFeedbackActionHandler;
import com.google.android.music.innerjam.actions.implementations.StartPlayableItemActionHandler;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.TagNormalizer;
import com.google.android.music.store.ids.CanonicalIdConverter;
import com.google.android.music.store.ids.PlayableItemCanonicalIdConverter;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes.dex */
public class ActionRegistryPlugin extends BaseApplicationLifecyclePlugin {
    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        CanonicalIdConverter canonicalIdConverter = new CanonicalIdConverter(application, TagNormalizer.getDefaultInstance());
        MusicPreferences musicPreferences = Factory.getMusicPreferences(application);
        Factory.getActionRegistry(application).addActionHandlers(ImmutableSet.<ActionHandler>of((ActionHandler) new InternalUrlActionHandler(), (SetUserSettingActionHandler) new ExternalUrlActionHandler(), (SetUserSettingActionHandler) new RequestCapabilityActionHandler(), (SetUserSettingActionHandler) new StartPlayableItemActionHandler(PlaybackClient.getInstance(application), new PlayableItemCanonicalIdConverter(canonicalIdConverter), canonicalIdConverter, musicPreferences), (SetUserSettingActionHandler) new StartFeedbackActionHandler(musicPreferences, StartFeedbackActionHandler.newFeedbackApiClient(application, musicPreferences)), new SetUserSettingActionHandler(musicPreferences), (SetUserSettingActionHandler[]) new ActionHandler[0]));
    }
}
