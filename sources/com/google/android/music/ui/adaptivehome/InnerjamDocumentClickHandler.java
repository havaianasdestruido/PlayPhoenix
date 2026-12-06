package com.google.android.music.ui.adaptivehome;

import android.content.Context;
import android.view.View;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;

/* loaded from: classes2.dex */
public class InnerjamDocumentClickHandler {
    private final MusicEventLogger mLogger;
    private final MusicPreferences mPrefs;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InnerjamDocumentClickHandler(MusicEventLogger logger, MusicPreferences prefs) {
        this.mLogger = logger;
        this.mPrefs = prefs;
    }

    public void onClick(View view, InnerjamDocument innerjamDocument) {
        if (innerjamDocument == null) {
            return;
        }
        Context context = view.getContext();
        new DocumentClickHandler(context, innerjamDocument.getDocument(), ContainerStartContext.builder().setTopLevelSituationId(innerjamDocument.getSituationId()).build(), this.mLogger, this.mPrefs, PlaybackClient.getInstance(context)).onClick(view);
        this.mLogger.logInnerjamCardClickedAsync(innerjamDocument);
    }
}
