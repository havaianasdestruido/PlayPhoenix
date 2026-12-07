package com.google.android.music.innerjam;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.text.TextUtils;
import com.google.android.music.cloudclient.AdaptiveHomeCloudRepository;
import com.google.android.music.cloudclient.VersionedResponse;
import com.google.android.music.store.ContentCache;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;

/* loaded from: classes2.dex */
public class DistilledContextListener implements AdaptiveHomeCloudRepository.Listener {
    private ContentCache mContentCache;

    public DistilledContextListener(ContentCache contentCache) {
        this.mContentCache = contentCache;
    }

    @Override // com.google.android.music.cloudclient.AdaptiveHomeCloudRepository.Listener
    public void onError(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType) {
    }

    @Override // com.google.android.music.cloudclient.AdaptiveHomeCloudRepository.Listener
    public void onCachedContentLoaded(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> getHomeResponse) {
    }

    @Override // com.google.android.music.cloudclient.AdaptiveHomeCloudRepository.Listener
    public void onFreshContentLoaded(ClientContextV1Proto.ClientType clientType, PlayMusicLogClient.PlaylogMusicClientExtension.InnerjamRequestTriggerInfo.TriggerType triggerType, VersionedResponse<InnerJamApiV1Proto.GetHomeResponse> getHomeResponse, boolean contentUpdated) {
        if (!clientType.equals(ClientContextV1Proto.ClientType.ANDROID)) {
            return;
        }
        String distilledContextToken = getHomeResponse.response().getDistilledContextToken();
        if (!TextUtils.isEmpty(distilledContextToken)) {
            this.mContentCache.setDistilledContextToken(distilledContextToken);
        }
    }
}
