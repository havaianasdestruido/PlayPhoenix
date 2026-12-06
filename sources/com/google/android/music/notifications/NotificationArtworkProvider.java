package com.google.android.music.notifications;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.android.music.Factory;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.ArtResolver;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.store.PodcastSeries;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class NotificationArtworkProvider {
    private ArtResolver mArtResolver;
    private Context mContext;

    public NotificationArtworkProvider(ArtResolver artResolver, Context context) {
        this.mArtResolver = artResolver;
        this.mContext = context;
    }

    public Optional<Bitmap> getPodcastSeriesArtwork(PodcastSeries podcastSeries) {
        Document document = new Document();
        document.setType(Document.Type.PODCAST_SERIES);
        document.setPodcastSeriesId(podcastSeries.getSourceId());
        return getArtworkForDocument(document);
    }

    public Optional<Bitmap> getArtworkForDocument(Document document) {
        ArtRequest andRetainArtSync = this.mArtResolver.getAndRetainArtSync(Factory.getArtDescriptorFactory().createArtDescriptor(ArtType.NOTIFICATION, this.mContext.getResources().getDimensionPixelSize(17104901), 1.0f, document));
        try {
            if (andRetainArtSync.didRenderSuccessfully()) {
                Bitmap resultBitmap = andRetainArtSync.getResultBitmap();
                Bitmap.Config config = resultBitmap.getConfig();
                if (config == null) {
                    String valueOf = String.valueOf(document);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 35);
                    sb.append("Invalid bitmap config for document ");
                    sb.append(valueOf);
                    Log.wtf("NotificationArtwork", sb.toString());
                    config = Bitmap.Config.ARGB_8888;
                }
                return Optional.fromNullable(resultBitmap.copy(config, false));
            }
            andRetainArtSync.release();
            return Optional.absent();
        } finally {
            andRetainArtSync.release();
        }
    }
}
