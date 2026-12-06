package com.google.android.music.art;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.art.ArtDescriptorHandler;
import com.google.android.music.document.Document;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.ProjectionUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Preconditions;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class DocumentArtDescriptorHandler extends ArtDescriptorHandler {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ART_RESOLVER);
    private final int mLargeImFeelingLuckyThresholdDp;

    public DocumentArtDescriptorHandler(Context context) {
        super(context);
        this.mLargeImFeelingLuckyThresholdDp = Gservices.getInt(context.getContentResolver(), "music_large_ifl_art_threshold_dps", 120);
    }

    @Override // com.google.android.music.art.ArtDescriptorHandler
    public void fillNeededItemsImpl(ArtRequest request) {
        Preconditions.checkArgument(request.getDescriptor() instanceof DocumentArtDescriptor);
        DocumentArtDescriptor documentArtDescriptor = (DocumentArtDescriptor) request.getDescriptor();
        Document document = (Document) documentArtDescriptor.identifier;
        if (documentArtDescriptor.artType == ArtType.AVATAR) {
            String profilePhotoUrl = document.getProfilePhotoUrl();
            if (!TextUtils.isEmpty(profilePhotoUrl)) {
                addRequiredUrlDescriptor(request, profilePhotoUrl);
                return;
            } else {
                addRequiredStaticArtDescriptor(request, 405);
                return;
            }
        }
        String artUrl = document.getArtUrl();
        if (!TextUtils.isEmpty(artUrl)) {
            int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4 && i != 5) {
                            addRequiredUrlDescriptor(request, artUrl);
                            return;
                        }
                    } else if (document.getPlaylistType() == 50) {
                        if (Math.abs(documentArtDescriptor.aspectRatio - 1.0f) < 0.01f) {
                            addRequiredStaticArtDescriptor(request, 411);
                        } else {
                            addRequiredStaticArtDescriptor(request, 413);
                        }
                        addRequiredUrlDescriptor(request, artUrl);
                        return;
                    }
                    addMultiUrlStringItems(request, artUrl);
                    return;
                }
            } else if (document.getRadioSeedType() == 6) {
                addRequiredUrlDescriptor(request, artUrl);
                return;
            }
            String radioSeedId = document.getRadioSeedId();
            if (documentArtDescriptor.aspectRatio > 0.4f) {
                if (Math.abs(documentArtDescriptor.aspectRatio - 1.0f) < 0.01f) {
                    String compositeSquareArtUrl = document.getCompositeSquareArtUrl();
                    if (!TextUtils.isEmpty(compositeSquareArtUrl)) {
                        addRequiredUrlDescriptor(request, compositeSquareArtUrl);
                        return;
                    } else if (document.getRadioSeedType() != 9) {
                        if (document.getRadioSeedType() == 4) {
                            addRequiredStaticArtDescriptor(request, 410);
                        } else {
                            addRequiredStaticArtDescriptor(request, 411);
                        }
                    }
                } else {
                    String compositeWideArtUrl = document.getCompositeWideArtUrl();
                    if (!TextUtils.isEmpty(compositeWideArtUrl)) {
                        addRequiredUrlDescriptor(request, compositeWideArtUrl);
                        return;
                    } else if (document.getRadioSeedType() != 9) {
                        if (document.getRadioSeedType() == 4) {
                            addRequiredStaticArtDescriptor(request, 412);
                        } else {
                            addRequiredStaticArtDescriptor(request, 413);
                        }
                    }
                }
            }
            if (document.getRadioSeedType() == 4) {
                String[] decodeStringArray = MusicUtils.decodeStringArray(artUrl);
                if (decodeStringArray.length > 2) {
                    if (LOGV) {
                        String valueOf = String.valueOf(document);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 42);
                        sb.append("Should have at most 2 art urls.  document=");
                        sb.append(valueOf);
                        Log.e("DocumentArtHandler", sb.toString());
                    }
                    addRequiredUrlDescriptor(request, decodeStringArray[0]);
                    return;
                } else if (decodeStringArray.length == 2) {
                    addRequiredUrlDescriptor(request, decodeStringArray[1]);
                    return;
                } else {
                    addRequiredUrlDescriptor(request, decodeStringArray[0]);
                    return;
                }
            }
            int addMultiUrlStringItems = addMultiUrlStringItems(request, artUrl, Math.abs(documentArtDescriptor.aspectRatio - 0.5f) < 0.01f ? 8 : 4);
            if (document.getRadioSeedType() == 8 && addMultiUrlStringItems == 0) {
                playlistLookup(request, ArtDescriptorHandler.PlaylistArtType.USER, lookupPlaylistRadioFallbackId(radioSeedId), null);
                return;
            }
            return;
        }
        switch (AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()]) {
            case 1:
                if (document.getRadioSeedType() == 6) {
                    if (documentArtDescriptor.aspectRatio < 0.4f) {
                        addRequiredStaticArtDescriptor(request, 102);
                        return;
                    }
                    if (Math.round(documentArtDescriptor.width / this.mAppContext.getResources().getDisplayMetrics().density) < this.mLargeImFeelingLuckyThresholdDp) {
                        addRequiredStaticArtDescriptor(request, 401);
                    } else {
                        addRequiredStaticArtDescriptor(request, 402);
                    }
                    if (MusicUtils.canStartImFeelingLucky(this.mAppContext)) {
                        addRequiredStaticArtDescriptor(request, 406, Bitmap.Config.ARGB_8888);
                        return;
                    } else {
                        addRequiredStaticArtDescriptor(request, 416, Bitmap.Config.ARGB_8888);
                        return;
                    }
                }
                if (documentArtDescriptor.aspectRatio > 0.4f) {
                    if (Math.abs(documentArtDescriptor.aspectRatio - 1.0f) < 0.01f) {
                        String compositeSquareArtUrl2 = document.getCompositeSquareArtUrl();
                        if (!TextUtils.isEmpty(compositeSquareArtUrl2)) {
                            addRequiredUrlDescriptor(request, compositeSquareArtUrl2);
                            return;
                        } else if (document.getRadioSeedType() == 4) {
                            addRequiredStaticArtDescriptor(request, 410);
                        } else {
                            addRequiredStaticArtDescriptor(request, 411);
                        }
                    } else {
                        String compositeWideArtUrl2 = document.getCompositeWideArtUrl();
                        if (!TextUtils.isEmpty(compositeWideArtUrl2)) {
                            addRequiredUrlDescriptor(request, compositeWideArtUrl2);
                            return;
                        } else if (document.getRadioSeedType() == 4) {
                            addRequiredStaticArtDescriptor(request, 412);
                        } else {
                            addRequiredStaticArtDescriptor(request, 413);
                        }
                    }
                }
                long id = document.getId();
                if (id == -1 || ProjectionUtils.isFauxNautilusId(id)) {
                    if (TextUtils.isEmpty(document.getRadioSeedId())) {
                        if (LOGV) {
                            String valueOf2 = String.valueOf(document);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 39);
                            sb2.append("Radio document is not in valid state = ");
                            sb2.append(valueOf2);
                            Log.w("DocumentArtHandler", sb2.toString());
                        }
                    } else {
                        id = MusicContent.RadioStations.getRadioIdIfAvailable(this.mAppContext, document.getRadioSeedId(), document.getRadioSeedType());
                    }
                }
                if (!ProjectionUtils.isFauxNautilusId(id) && id != -1) {
                    localRadioLookup(request, id);
                    return;
                }
                return;
            case 2:
                if (documentArtDescriptor.aspectRatio <= 0.4f) {
                    addAllArtByPodcastPodlistId(request, document.getPodcastPodlistId());
                    return;
                } else if (Math.abs(documentArtDescriptor.aspectRatio - 1.0f) < 0.01f) {
                    addSquareArtByPodcastPodlistId(request, document.getPodcastPodlistId());
                    return;
                } else {
                    addWideArtByPodcastPodlistId(request, document.getPodcastPodlistId());
                    return;
                }
            case 3:
                long id2 = document.getId();
                int playlistType = document.getPlaylistType();
                if (playlistType == 0 || playlistType == 1) {
                    playlistLookup(request, ArtDescriptorHandler.PlaylistArtType.USER, id2, null);
                    return;
                } else if (playlistType == 50) {
                    if (Math.abs(documentArtDescriptor.aspectRatio - 1.0f) < 0.01f) {
                        addRequiredStaticArtDescriptor(request, 411);
                    } else {
                        addRequiredStaticArtDescriptor(request, 413);
                    }
                    String radioSeedId2 = document.getRadioSeedId();
                    if (TextUtils.isEmpty(radioSeedId2) && document.getId() != -1) {
                        addArtBySuggestedMixId(request, document.getId());
                        return;
                    } else {
                        addArtByTrackSourceId(request, radioSeedId2);
                        return;
                    }
                } else if (playlistType != 51) {
                    if (playlistType == 70 || playlistType == 71) {
                        playlistLookup(request, ArtDescriptorHandler.PlaylistArtType.SHARED_WITH_ME, id2, document.getPlaylistShareToken());
                        return;
                    } else if (playlistType != 80) {
                        if (playlistType == 100) {
                            playlistLookup(request, ArtDescriptorHandler.PlaylistArtType.AUTOPLAYLIST, id2, null);
                            return;
                        }
                        int playlistType2 = document.getPlaylistType();
                        StringBuilder sb3 = new StringBuilder(45);
                        sb3.append("Unsupported playlist type=");
                        sb3.append(playlistType2);
                        sb3.append(", no art");
                        Log.wtf("DocumentArtHandler", sb3.toString(), new Throwable());
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 4:
            default:
                return;
            case 5:
            case 10:
                long id3 = document.getId();
                if (id3 == -1) {
                    String genreId = document.getGenreId();
                    if (!TextUtils.isEmpty(genreId) && TextUtils.isDigitsOnly(genreId)) {
                        id3 = Long.parseLong(genreId);
                    }
                }
                if (id3 >= 0) {
                    genreLookup(request, id3);
                    return;
                }
                return;
            case 6:
                addArtByTrackId(request, document.getId(), document.getTrackMetajamId());
                return;
            case 7:
                addArtByAlbumId(request, document.getId());
                return;
            case 8:
                addArtByArtistId(request, document.getId(), document.getArtistMetajamId());
                return;
            case 9:
                addAlbumArtsByArtistId(request, document.getId(), document.getArtistMetajamId());
                return;
            case 11:
                String videoThumbnailUrl = document.getVideoThumbnailUrl();
                if (!TextUtils.isEmpty(videoThumbnailUrl)) {
                    addRequiredUrlDescriptor(request, videoThumbnailUrl);
                    return;
                }
                return;
            case 12:
                addArtByPodcastEpisodeId(request, document.getPodcastEpisodeId());
                return;
            case 13:
                addArtByPodcastSeriesId(request, document.getPodcastSeriesId());
                return;
        }
    }

    @Override // com.google.android.music.art.ArtDescriptorHandler
    public ArtPostProcessor getPostProcessor(ArtDescriptor descriptor) {
        Preconditions.checkArgument(descriptor instanceof DocumentArtDescriptor);
        DocumentArtDescriptor documentArtDescriptor = (DocumentArtDescriptor) descriptor;
        Document document = (Document) documentArtDescriptor.identifier;
        if (descriptor.artType == ArtType.QUEUE_HEADER || descriptor.artType == ArtType.AVATAR) {
            return super.getPostProcessor(descriptor);
        }
        if (document.getType() == Document.Type.RADIO) {
            if (document.getRadioSeedType() == 6) {
                if (TextUtils.isEmpty(document.getArtUrl())) {
                    return CenteredOverlayPostProcessor.getInstance();
                }
                return SingleImageCropPostProcessor.getInstance();
            }
            return RadioCardPostProcessor.getInstance();
        }
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$art$ArtType[descriptor.artType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return getPostProcessorForEntitySuggestThumbnail(documentArtDescriptor);
                    }
                    return super.getPostProcessor(documentArtDescriptor);
                }
                return getPostProcessorForContainerHeader(documentArtDescriptor);
            }
            return getPostProcessorForPlayCard(documentArtDescriptor);
        }
        return getPostProcessorForMainstageCard(documentArtDescriptor);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.art.DocumentArtDescriptorHandler$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$art$ArtType;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[ArtType.values().length];
            $SwitchMap$com$google$android$music$art$ArtType = iArr;
            try {
                iArr[ArtType.MAINSTAGE_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.PLAY_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.CONTAINER_HEADER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$art$ArtType[ArtType.ENTITY_SUGGEST_THUMBNAIL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            int[] iArr2 = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr2;
            try {
                iArr2[Document.Type.RADIO.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_PODLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.NAUTILUS_GENRE.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.GENRE.ordinal()] = 5;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 6;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALBUM.ordinal()] = 7;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ARTIST.ordinal()] = 8;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_ARTIST.ordinal()] = 9;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALL_SONGS_GENRE.ordinal()] = 10;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.VIDEO.ordinal()] = 11;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_EPISODE.ordinal()] = 12;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PODCAST_SERIES.ordinal()] = 13;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.SITUATION.ordinal()] = 14;
            } catch (NoSuchFieldError e18) {
            }
        }
    }

    private ArtPostProcessor getPostProcessorForContainerHeader(DocumentArtDescriptor descriptor) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[((Document) descriptor.identifier).getType().ordinal()];
        if (i == 3 || i == 5) {
            if (Math.abs(descriptor.aspectRatio - 1.0f) < 0.01f) {
                return MultiImageCompositePostProcessor.getInstance(2, 2);
            }
            return SingleImageCropPostProcessor.getInstance();
        }
        return super.getPostProcessor(descriptor);
    }

    private ArtPostProcessor getPostProcessorForPlayCard(DocumentArtDescriptor descriptor) {
        Document document = (Document) descriptor.identifier;
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()];
        if (i == 3) {
            if (document.getPlaylistType() == 50) {
                return CircularOverlayPostProcessor.getInstance(0.75f);
            }
            return MultiImageCompositePostProcessor.getInstance(2, 2);
        } else if (i != 5) {
            if (i == 9 || i == 10) {
                return MultiImageCompositePostProcessor.getInstance(2, 2);
            }
            return super.getPostProcessor(descriptor);
        } else {
            return StackedLandscapeArtPostProcessor.getInstance(this.mAppContext);
        }
    }

    private ArtPostProcessor getPostProcessorForMainstageCard(DocumentArtDescriptor descriptor) {
        Document document = (Document) descriptor.identifier;
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()];
        if (i == 3) {
            int playlistType = document.getPlaylistType();
            if (playlistType == 1 || playlistType == 50) {
                return RadioCardPostProcessor.getInstance();
            }
            return MultiImageCompositePostProcessor.getInstance(2, 2);
        } else if (i != 5) {
            if (i == 7 || i == 8) {
                return SingleImageCropPostProcessor.getInstance();
            }
            String valueOf = String.valueOf(document.getType());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 41);
            sb.append("Unsupported doc type for MAINSTAGE_CARD: ");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        } else {
            return MultiImageCompositePostProcessor.getInstance(2, 2);
        }
    }

    private ArtPostProcessor getPostProcessorForEntitySuggestThumbnail(DocumentArtDescriptor descriptor) {
        if (AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[((Document) descriptor.identifier).getType().ordinal()] == 8) {
            return CircularCropPostProcessor.getInstance();
        }
        return super.getPostProcessor(descriptor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.art.ArtDescriptorHandler
    public int getDefaultArtId(ArtDescriptor descriptor) {
        if (descriptor.artType == ArtType.AVATAR) {
            return super.getDefaultArtId(descriptor);
        }
        Document document = (Document) descriptor.identifier;
        if (document.getType() == Document.Type.RADIO) {
            return document.getRadioSeedType() == 4 ? 202 : 201;
        }
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$art$ArtType[descriptor.artType.ordinal()];
        if (i == 1) {
            return AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()] != 8 ? 201 : 202;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return super.getDefaultArtId(descriptor);
                }
                return AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()] != 8 ? 201 : 405;
            }
            int i2 = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()];
            if (i2 != 5) {
                if (i2 == 14) {
                    return 414;
                }
                return super.getDefaultArtId(descriptor);
            }
            return 415;
        } else {
            int i3 = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()];
            if (i3 != 1) {
                if (i3 != 5) {
                    return (i3 == 8 || i3 == 11) ? 202 : 201;
                }
                return 203;
            } else if (document.getRadioSeedType() == 6) {
                if (Math.round(descriptor.width / this.mAppContext.getResources().getDisplayMetrics().density) < this.mLargeImFeelingLuckyThresholdDp) {
                    return 401;
                }
                return 402;
            } else {
                return super.getDefaultArtId(descriptor);
            }
        }
    }
}
