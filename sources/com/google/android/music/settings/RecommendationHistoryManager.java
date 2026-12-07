package com.google.android.music.settings;

import android.content.Context;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.log.Log;
import com.google.android.music.provider.repositories.AdaptiveHomeContentProviderRepository;
import com.google.android.music.settings.RecommendationHistoryManager;
import com.google.android.music.utils.MusicUtils;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;
import java.io.IOException;
import org.apache.http.client.HttpResponseException;

/* loaded from: classes2.dex */
public class RecommendationHistoryManager {
    private final AdaptiveHomeContentProviderRepository adaptiveHomeRepository;
    private final MusicCloud musicCloud;

    /* loaded from: classes2.dex */
    public interface OnDeleteHistoryResult {
        void onDeleteRecommendationHistory(int status);
    }

    public RecommendationHistoryManager(MusicCloud musicCloud, AdaptiveHomeContentProviderRepository adaptiveHomeRepository) {
        this.musicCloud = musicCloud;
        this.adaptiveHomeRepository = adaptiveHomeRepository;
    }

    public void deleteRecommendationsHistory(OnDeleteHistoryResult listener, Context context) {
        IOException e = null;
        try {
            this.musicCloud.deleteRecommendationHistory();
            this.adaptiveHomeRepository.invalidateAdaptiveHome(ClientContextV1Proto.ClientType.ANDROID);
            notifyUiThread(context, listener, 1);
        } catch (HttpResponseException e_caught) {
            Log.e("RecomHistoryMngr", "API error deleting recommendations", e_caught);
            notifyUiThread(context, listener, 3);
        } catch (IOException e2) {
            Log.e("RecomHistoryMngr", "Network error deleting recommendations", e2);
            notifyUiThread(context, listener, 2);
        } catch (InterruptedException e3) {
            Log.e("RecomHistoryMngr", "Network error deleting recommendations", e3);
            notifyUiThread(context, listener, 2);
        }
    }

    private void notifyUiThread(Context context, final OnDeleteHistoryResult listener, final int status) {
        if (listener != null) {
            MusicUtils.runOnUiThread(new Runnable(listener, status) { // from class: com.google.android.music.settings.RecommendationHistoryManager$$Lambda$0
                private final RecommendationHistoryManager.OnDeleteHistoryResult arg$1;
                private final int arg$2;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = listener;
                    this.arg$2 = status;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.arg$1.onDeleteRecommendationHistory(this.arg$2);
                }
            }, context);
        }
    }
}
