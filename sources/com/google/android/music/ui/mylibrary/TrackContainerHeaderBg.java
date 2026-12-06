package com.google.android.music.ui.mylibrary;

import android.content.Context;
import android.database.Cursor;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.music.Factory;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.ArtResolver;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.PodcastEpisodeList;
import com.google.android.music.medialist.PodcastPodlistEpisodeList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.ui.cardlib.ContainerMetadata;
import com.google.android.music.utils.MusicUtils;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes2.dex */
public class TrackContainerHeaderBg extends ContainerHeaderBg {
    private Document mContainerDocument;
    private SongList mSongList;

    public TrackContainerHeaderBg(Context context) {
        super(context);
    }

    public TrackContainerHeaderBg(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public TrackContainerHeaderBg(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public TrackContainerHeaderBg(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int makeMeasureSpec;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredWidth = getMeasuredWidth();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (usingAlbumArtForBackground() && !(this.mSongList instanceof PodcastPodlistEpisodeList)) {
            this.mHeight = measuredWidth;
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824);
            getSingleContainerImage().measure(makeMeasureSpec2, makeMeasureSpec);
        } else {
            double d = measuredWidth;
            Double.isNaN(d);
            this.mHeight = (int) (d * 0.5d);
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824);
            if (getViewFlipper() != null) {
                getViewFlipper().measure(makeMeasureSpec2, makeMeasureSpec);
            }
        }
        setMeasuredDimension(makeMeasureSpec2, makeMeasureSpec);
    }

    public boolean usingAlbumArtForBackground() {
        return getSingleContainerImage() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSongList(final SongList songList) {
        this.mSongList = songList;
        if ((songList instanceof PodcastPodlistEpisodeList) && getSingleContainerImage() != null) {
            getSingleContainerImage().setAspectRatio(0.5f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setContainerDocument(Document document) {
        this.mContainerDocument = document;
        if (usingAlbumArtForBackground()) {
            updateAlbumArtBackground();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.music.ui.mylibrary.ContainerHeaderBg
    public void setHeaderArt(final ContainerMetadata metadata, Document document) {
        if (usingAlbumArtForBackground()) {
            updateAlbumArtBackground();
        } else if (shouldTryArtistSlideShow()) {
        } else {
            if (this.mSongList instanceof PodcastEpisodeList) {
                Factory.getArtResolver(getContext()).getArt(Factory.getArtDescriptorFactory().createArtDescriptor(ArtType.CONTAINER_HEADER, 192, 1.0f, document), new ArtResolver.RequestListener() { // from class: com.google.android.music.ui.mylibrary.TrackContainerHeaderBg.1
                    @Override // com.google.android.music.art.ArtResolver.RequestListener
                    public void onArtRequestComplete(ArtRequest request) {
                        if (request.didRenderSuccessfully()) {
                            int darkVibrantColor = request.getPalette().getDarkVibrantColor(-16777216);
                            TrackContainerHeaderBg.this.setSolidColorBackground(darkVibrantColor);
                            TrackContainerHeaderBg.this.getArtistArtHolderTop().showSolidColor(darkVibrantColor);
                        }
                    }
                });
            } else if (!TextUtils.isEmpty(metadata.profileImageUrl)) {
                setSingleArtistArtUrl(metadata.profileImageUrl);
                getArtistArtHolderTop().requestBitmap(metadata.profileImageUrl);
            } else {
                showDefaultForNoArtistArt();
            }
        }
    }

    private void updateAlbumArtBackground() {
        if (this.mContainerDocument != null) {
            getSingleContainerImage().bind(this.mContainerDocument, ArtType.CONTAINER_HEADER);
        } else {
            getSingleContainerImage().reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCursor(final Cursor cursor) {
        if (getViewFlipper() != null && shouldTryArtistSlideShow() && shouldTryArtistSlideShow() && getArtistArtUrls() == null && MusicUtils.hasCount(cursor)) {
            extractArtistArtUrls(cursor);
            if (artistSlideshowAvailable()) {
                setupArtistArtSlideShow();
            } else if (getArtistArtUrls().size() > 0) {
                getArtistArtHolderTop().requestBitmap(getArtistArtUrls().get(0));
            } else {
                showDefaultForNoArtistArt();
            }
        }
    }

    @Override // com.google.android.music.ui.mylibrary.ContainerHeaderBg
    protected boolean artistSlideshowAvailable() {
        return shouldTryArtistSlideShow() && getArtistArtUrls() != null && getArtistArtUrls().size() > 2;
    }

    private void extractArtistArtUrls(Cursor c) {
        long uptimeMillis = SystemClock.uptimeMillis();
        int columnIndexOrThrow = c.getColumnIndexOrThrow("ArtistArtLocation");
        int position = c.getPosition();
        c.moveToPosition(-1);
        HashSet hashSet = new HashSet();
        int i = 0;
        while (c.moveToNext() && hashSet.size() < 10 && i < 1000) {
            String string = (columnIndexOrThrow < 0 || c.isNull(columnIndexOrThrow)) ? null : c.getString(columnIndexOrThrow);
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
            i++;
        }
        if (!c.moveToPosition(position) && position != -1) {
            int position2 = c.getPosition();
            StringBuilder sb = new StringBuilder(58);
            sb.append("Failed to restore cursor position. Current pos=");
            sb.append(position2);
            Log.w("TrackContainerHeaderBg", sb.toString());
        }
        setArtistArtUrls(new ArrayList<>(hashSet.size()));
        getArtistArtUrls().addAll(hashSet);
        if (LOGV) {
            Log.d("TrackContainerHeaderBg", String.format("Gathering %d artist urls took: %d ms. Looked at %d rows.", Integer.valueOf(getArtistArtUrls().size()), Long.valueOf(SystemClock.uptimeMillis() - uptimeMillis), Integer.valueOf(i)));
        }
    }

    private boolean shouldTryArtistSlideShow() {
        if (this.mContainerDocument == null) {
            return false;
        }
        int i = AnonymousClass2.$SwitchMap$com$google$android$music$document$Document$Type[this.mContainerDocument.getType().ordinal()];
        return i == 1 || i == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.mylibrary.TrackContainerHeaderBg$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.GENRE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }
}
