package com.google.android.music.innerjam;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import com.google.android.music.cloudclient.AdaptiveHomeCloudRepository;
import com.google.android.music.cloudclient.VersionedResponse;
import com.google.android.music.sync.google.work.AdaptiveHomePollingWorker;
import com.google.android.music.utils.GetHomeResponses;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;

/* loaded from: classes2.dex */
public class AdaptiveHomePollingListener implements AdaptiveHomeCloudRepository.Listener {
    private final AdaptiveHomePollingWorker.Scheduler mPollingScheduler;

    public AdaptiveHomePollingListener(AdaptiveHomePollingWorker.Scheduler pollingScheduler) {
        this.mPollingScheduler = pollingScheduler;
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
        long pollIntervalSeconds = GetHomeResponses.getPollIntervalSeconds(getHomeResponse.response());
        if (pollIntervalSeconds > 0) {
            this.mPollingScheduler.maybeScheduleWithDelay(pollIntervalSeconds);
        } else {
            this.mPollingScheduler.cancelScheduledTask();
        }
    }
}
