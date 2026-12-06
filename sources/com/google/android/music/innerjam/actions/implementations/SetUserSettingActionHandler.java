package com.google.android.music.innerjam.actions.implementations;

import com.google.android.music.config.framework.ConfigEntry;
import com.google.android.music.innerjam.actions.ActionContext;
import com.google.android.music.log.Log;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.preferences.MusicPreferences;

/* loaded from: classes2.dex */
public class SetUserSettingActionHandler extends BaseActionHandler {
    private final MusicPreferences mMusicPreferences;

    public SetUserSettingActionHandler(MusicPreferences musicPreferences) {
        this.mMusicPreferences = musicPreferences;
    }

    @Override // com.google.android.music.innerjam.actions.ActionHandler
    public boolean supports(Action action) {
        return action.getSetUserSetting() != null;
    }

    @Override // com.google.android.music.innerjam.actions.implementations.BaseActionHandler, com.google.android.music.innerjam.actions.ActionHandler
    public void handle(Action action, final ActionContext actionContext) {
        super.handle(action, actionContext);
        ConfigEntry userSettingEntry = action.getSetUserSetting().getUserSettingEntry();
        String name = userSettingEntry.name();
        int dataType = userSettingEntry.dataType();
        if (dataType == 0) {
            this.mMusicPreferences.setPreference(name, userSettingEntry.stringValue());
        } else if (dataType == 1) {
            this.mMusicPreferences.setPreference(name, Integer.valueOf(userSettingEntry.integerValue()));
        } else if (dataType == 2) {
            this.mMusicPreferences.setPreference(name, Long.valueOf(userSettingEntry.longValue()));
        } else if (dataType == 3) {
            this.mMusicPreferences.setPreference(name, Boolean.valueOf(userSettingEntry.booleanValue()));
        } else {
            int dataType2 = userSettingEntry.dataType();
            StringBuilder sb = new StringBuilder(65);
            sb.append("Could not update user setting with invalid data type: ");
            sb.append(dataType2);
            Log.wtf("SetUserSettingActionHandler", sb.toString());
        }
    }
}
