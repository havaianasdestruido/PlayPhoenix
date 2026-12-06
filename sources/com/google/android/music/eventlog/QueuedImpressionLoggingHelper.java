package com.google.android.music.eventlog;

import android.support.v4.app.Fragment;
import com.google.android.music.document.Document;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class QueuedImpressionLoggingHelper {
    private final Fragment mFragment;
    private final MusicEventLogger mLogger;
    private final List<InnerjamDocument> mQueuedInnerjamImpressions = new ArrayList();
    private final List<Document> mQueuedCardImpressions = new ArrayList();

    public QueuedImpressionLoggingHelper(Fragment fragment, MusicEventLogger logger) {
        Preconditions.checkNotNull(fragment);
        Preconditions.checkNotNull(logger);
        this.mFragment = fragment;
        this.mLogger = logger;
    }

    public void logCardImpression(Document doc) {
        if (this.mFragment.getUserVisibleHint()) {
            this.mLogger.logCardImpressionAsync(doc);
        } else {
            this.mQueuedCardImpressions.add(doc);
        }
    }

    public void notifyUserHintVisibleChanged() {
        if (this.mFragment.getUserVisibleHint()) {
            for (InnerjamDocument innerjamDocument : this.mQueuedInnerjamImpressions) {
                this.mLogger.logInnerjamCardImpressionAsync(innerjamDocument);
            }
            this.mQueuedInnerjamImpressions.clear();
            for (Document document : this.mQueuedCardImpressions) {
                this.mLogger.logCardImpressionAsync(document);
            }
            this.mQueuedCardImpressions.clear();
        }
    }
}
