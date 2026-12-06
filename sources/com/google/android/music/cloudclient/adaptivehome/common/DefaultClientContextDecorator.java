package com.google.android.music.cloudclient.adaptivehome.common;

import android.content.Context;
import com.google.android.gsf.Gservices;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.Store;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DurationUtils;
import com.google.android.music.utils.SystemUtils;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import java.util.TimeZone;

/* loaded from: classes.dex */
public class DefaultClientContextDecorator implements ClientContextDecorator {
    private final Clock mClock;
    private final Context mContext;
    private final MusicPreferences mMusicPreferences;

    public DefaultClientContextDecorator(Context context, Clock clock, MusicPreferences musicPreferences) {
        this.mContext = context;
        this.mClock = clock;
        this.mMusicPreferences = musicPreferences;
    }

    @Override // com.google.android.music.cloudclient.adaptivehome.common.ClientContextDecorator
    public void decorate(ClientContextV1Proto.ClientContext.Builder clientContext) {
        ClientContextV1Proto.ContentFilter contentFilter;
        ClientContextV1Proto.ClientContext.Builder addAllCapabilities = clientContext.setBuildVersion(8261L).setCapabilitiesVersion(2L).setDeviceId(String.valueOf(Gservices.getLong(this.mContext.getContentResolver(), "android_id", 0L))).setTimezoneOffset(DurationUtils.getTimeZoneOffset(TimeZone.getDefault(), this.mClock)).setRequestId(Store.generateClientId()).setLocale(MusicUrl.getLanguageParam()).addAllCapabilities(CapabilityStatusUtils.getOverrides(this.mContext));
        if (this.mMusicPreferences.getContentFilter() == 2) {
            contentFilter = ClientContextV1Proto.ContentFilter.FORBID_EXPLICIT;
        } else {
            contentFilter = ClientContextV1Proto.ContentFilter.NO_PREFERENCE;
        }
        addAllCapabilities.setContentFilter(contentFilter).setPhoneskyVersion(SystemUtils.getPhoneskyVersionCode(this.mContext)).setGmsCoreVersion(SystemUtils.getGmsCoreVersionCode(this.mContext));
    }
}
