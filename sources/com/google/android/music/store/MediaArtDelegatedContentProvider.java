package com.google.android.music.store;

import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.support.v4.app.NotificationCompat;
import android.util.Pair;
import com.google.android.music.art.ArtDescriptor;
import com.google.android.music.art.ArtDescriptorFactory;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.ArtResolver;
import com.google.android.music.art.ArtType;
import com.google.android.music.browse.MediaId;
import com.google.android.music.content.providers.BaseDelegatedContentProvider;
import com.google.android.music.document.Document;
import com.google.android.music.document.DocumentFactory;
import com.google.android.music.log.Log;
import com.google.android.music.provider.framework.utils.ParcelFileDescriptorFactory;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.utils.UriParameterUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class MediaArtDelegatedContentProvider extends BaseDelegatedContentProvider {
    private static final UriMatcher sUriMatcher;
    private final ArtDescriptorFactory mArtDescriptorFactory;
    private final ArtResolver mArtResolver;
    private final Handler mHandler;
    private final MediaIdToDocumentMapper mMediaIdToDocumentMapper;
    private final ParcelFileDescriptorFactory.PipeFactory mPipeFactory;
    private final LocalRadioArtUriLoader mRadioArtUriLoader;
    static final ArtType DEFAULT_ART_TYPE = ArtType.PLAY_CARD;
    static final ArtDescriptor.SizeHandling DEFAULT_SIZE_HANDLING = ArtDescriptor.SizeHandling.EXACT;
    static final String[] RADIO_COLUMNS = {"radio_art"};
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_CONTENT_PROVIDER);
    private static final ImmutableList<Pair<String, String>> SUPPORTED_URIS = ImmutableList.of(new Pair("com.google.android.music.MusicContent", "/art/mediaId/*"));

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        sUriMatcher = uriMatcher;
        uriMatcher.addURI("com.google.android.music.MusicContent", "/art/mediaId/*", 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaArtDelegatedContentProvider(Context context, ArtDescriptorFactory artDescriptorFactory, ArtResolver artResolver) {
        this(artDescriptorFactory, artResolver, new ParcelFileDescriptorFactory.PipeFactory(), new MediaIdToDocumentMapper(), new LocalRadioArtUriLoader(context), new LoggableHandler("MediaArtProvider"));
    }

    MediaArtDelegatedContentProvider(ArtDescriptorFactory artDescriptorFactory, ArtResolver artResolver, ParcelFileDescriptorFactory.PipeFactory pipeFactory, MediaIdToDocumentMapper mediaIdToDocumentMapper, LocalRadioArtUriLoader localRadioArtUriLoader, Handler handler) {
        this.mRadioArtUriLoader = localRadioArtUriLoader;
        this.mArtDescriptorFactory = artDescriptorFactory;
        this.mArtResolver = artResolver;
        this.mPipeFactory = pipeFactory;
        this.mMediaIdToDocumentMapper = mediaIdToDocumentMapper;
        this.mHandler = handler;
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public List<Pair<String, String>> getSupportedUris() {
        return SUPPORTED_URIS;
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        if (sUriMatcher.match(uri) == -1) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
            sb.append("Unexpected uri=");
            sb.append(valueOf);
            Log.e("MediaArtProvider", sb.toString());
            String valueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 15);
            sb2.append("Unexpected uri=");
            sb2.append(valueOf2);
            throw new FileNotFoundException(sb2.toString());
        }
        MediaId parseFromExportString = MediaId.parseFromExportString(uri.getLastPathSegment());
        if (parseFromExportString == null) {
            String valueOf3 = String.valueOf(uri);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 21);
            sb3.append("Invalid MediaId. uri=");
            sb3.append(valueOf3);
            Log.e("MediaArtProvider", sb3.toString());
            String valueOf4 = String.valueOf(uri);
            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 19);
            sb4.append("Null media id. uri=");
            sb4.append(valueOf4);
            throw new FileNotFoundException(sb4.toString());
        }
        if (LOGV) {
            String valueOf5 = String.valueOf(uri);
            StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf5).length() + 27);
            sb5.append("Loading media art from uri=");
            sb5.append(valueOf5);
            Log.d("MediaArtProvider", sb5.toString());
        }
        Document createDocument = this.mMediaIdToDocumentMapper.createDocument(parseFromExportString);
        if (createDocument == null) {
            int type = parseFromExportString.getType();
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Unsupported media type=");
            sb6.append(type);
            throw new FileNotFoundException(sb6.toString());
        }
        if (createDocument.getType() == Document.Type.RADIO) {
            this.mRadioArtUriLoader.loadRadioArtUri(parseFromExportString, createDocument);
        }
        final ArtDescriptor createDocumentArtDescriptor = createDocumentArtDescriptor(uri, createDocument);
        try {
            ParcelFileDescriptor[] createPipe = this.mPipeFactory.createPipe();
            ParcelFileDescriptor parcelFileDescriptor = createPipe[0];
            final ParcelFileDescriptor parcelFileDescriptor2 = createPipe[1];
            this.mHandler.post(new Runnable() { // from class: com.google.android.music.store.MediaArtDelegatedContentProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaArtDelegatedContentProvider.this.requestArt(createDocumentArtDescriptor, parcelFileDescriptor2);
                }
            });
            return parcelFileDescriptor;
        } catch (IOException e) {
            String valueOf6 = String.valueOf(e.getLocalizedMessage());
            throw new FileNotFoundException(valueOf6.length() != 0 ? "Cannot create pipe: ".concat(valueOf6) : new String("Cannot create pipe: "));
        }
    }

    private ArtDescriptor createDocumentArtDescriptor(Uri uri, Document document) {
        return this.mArtDescriptorFactory.createArtDescriptor(optionalArtTypeParameter(uri, "artType", DEFAULT_ART_TYPE), optionalSizeHandlingParameter(uri, "exactSize", DEFAULT_SIZE_HANDLING), UriParameterUtils.getIntParameter(uri, "width", NotificationCompat.FLAG_GROUP_SUMMARY), UriParameterUtils.getFloatParameter(uri, "aspect", 1.0f), document, uri.getBooleanQueryParameter("default", true));
    }

    private static ArtType optionalArtTypeParameter(Uri uri, String key, ArtType defaultArtType) {
        String stringParameter = UriParameterUtils.getStringParameter(uri, key, null);
        return stringParameter != null ? ArtType.valueOf(stringParameter) : defaultArtType;
    }

    private static ArtDescriptor.SizeHandling optionalSizeHandlingParameter(Uri uri, String key, ArtDescriptor.SizeHandling defaultSizeHandling) {
        String stringParameter = UriParameterUtils.getStringParameter(uri, key, null);
        if (stringParameter == null) {
            return defaultSizeHandling;
        }
        if (Boolean.parseBoolean(stringParameter)) {
            return ArtDescriptor.SizeHandling.EXACT;
        }
        return ArtDescriptor.SizeHandling.SLOPPY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestArt(ArtDescriptor artDescriptor, final ParcelFileDescriptor writeSide) {
        this.mArtResolver.getArt(artDescriptor, new ArtResolver.RequestListener() { // from class: com.google.android.music.store.MediaArtDelegatedContentProvider.2
            @Override // com.google.android.music.art.ArtResolver.RequestListener
            public void onArtRequestComplete(final ArtRequest request) {
                if (MediaArtDelegatedContentProvider.LOGV) {
                    boolean isInErrorState = request.isInErrorState();
                    StringBuilder sb = new StringBuilder(32);
                    sb.append("onArtRequestComplete error=");
                    sb.append(isInErrorState);
                    Log.d("MediaArtProvider", sb.toString());
                }
                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(writeSide);
                try {
                    try {
                        MediaArtDelegatedContentProvider.this.sendBitmapData(request, autoCloseOutputStream);
                    } catch (IOException e) {
                        Log.w("MediaArtProvider", "Cannot write bytes to stream.", e);
                    }
                } finally {
                    request.release();
                    IOUtils.safeClose(autoCloseOutputStream);
                }
            }
        }).retain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBitmapData(ArtRequest request, OutputStream outputStream) throws IOException {
        if (request.didRenderSuccessfully()) {
            outputStream.write(bitmapToBytes(request.getResultBitmap()));
        } else {
            Log.w("MediaArtProvider", "Error rendering art bitmap.");
        }
    }

    private byte[] bitmapToBytes(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* loaded from: classes2.dex */
    static class MediaIdToDocumentMapper {
        MediaIdToDocumentMapper() {
        }

        Document createDocument(MediaId mediaId) {
            int type = mediaId.getType();
            if (type != 0) {
                if (type == 1) {
                    return DocumentFactory.makeAutoPlaylistDocument(mediaId.getLocalId());
                }
                if (type != 2) {
                    if (type == 3) {
                        return DocumentFactory.makeAlbumDocument(mediaId.getLocalId(), mediaId.getMetajamId(), null, null, null, null, false);
                    }
                    if (type == 4) {
                        return DocumentFactory.makeAlbumDocument(mediaId.getLocalId(), mediaId.getMetajamId(), null, null, null, null, true);
                    }
                    if (type == 5) {
                        Document document = new Document();
                        document.setType(Document.Type.RADIO);
                        document.setId(mediaId.getLocalId());
                        document.setRadioSeedId(mediaId.getExtId());
                        document.setRadioSeedType(Integer.parseInt(mediaId.getExtData()));
                        return document;
                    } else if (type == 9) {
                        return DocumentFactory.makeArtistDocument(mediaId.getLocalId(), mediaId.getMetajamId(), mediaId.getName(), null, false);
                    } else {
                        if (type == 10) {
                            Document document2 = new Document();
                            document2.setType(Document.Type.TRACK);
                            document2.setTrackMetajamId(mediaId.getMetajamId());
                            document2.setId(mediaId.getLocalId());
                            return document2;
                        } else if (type != 15) {
                            StringBuilder sb = new StringBuilder(42);
                            sb.append("Unsupported MediaId.Type. type=");
                            sb.append(type);
                            Log.w("MediaArtProvider", sb.toString());
                            return null;
                        }
                    }
                }
            }
            if (mediaId.getLocalId() > 0) {
                return DocumentFactory.makePlaylistDocument(mediaId.getLocalId(), mediaId.getName(), getPlaylistType(type), mediaId.getExtId(), null);
            }
            return null;
        }

        private int getPlaylistType(int type) {
            if (type != 2) {
                if (type == 15) {
                    return 70;
                }
                return 0;
            }
            return 71;
        }
    }

    /* loaded from: classes2.dex */
    static class LocalRadioArtUriLoader {
        private final Context mContext;

        LocalRadioArtUriLoader(Context context) {
            this.mContext = context;
        }

        void loadRadioArtUri(MediaId mediaId, Document document) {
            Uri radioStationUri = MusicContent.RadioStations.getRadioStationUri(mediaId.getLocalId());
            Optional absent = Optional.absent();
            try {
                absent = Optional.fromNullable(MusicUtils.query(this.mContext, radioStationUri, MediaArtDelegatedContentProvider.RADIO_COLUMNS, null, null, null));
                if (absent.isPresent() && ((Cursor) absent.get()).moveToNext()) {
                    document.setArtUrl(((Cursor) absent.get()).getString(0));
                }
            } finally {
                if (absent.isPresent()) {
                    IOUtils.safeClose((Closeable) absent.get());
                }
            }
        }
    }
}
