package com.google.android.music.messages;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.api.MusicLinks;
import com.google.android.music.document.Document;
import com.google.android.music.document.MainstageDocumentHelper;
import com.google.android.music.document.RecentDocumentBuilder;
import com.google.android.music.keepon.KeepOnException;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;
import com.google.android.music.messages.models.MessageSlot;
import com.google.android.music.messages.models.MessageType;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.elements.DismissalOption;
import com.google.android.music.models.innerjam.elements.Icon;
import com.google.android.music.models.innerjam.elements.InternalUrl;
import com.google.android.music.models.innerjam.elements.StartPlayableItem;
import com.google.android.music.models.innerjam.identifiers.PlayableItemId;
import com.google.android.music.models.innerjam.renderers.CompatibilityLoggingTokens;
import com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor;
import com.google.android.music.models.innerjam.renderers.Message;
import com.google.android.music.models.innerjam.renderers.RenderContext;
import com.google.android.music.models.innerjam.renderers.SystemNotificationMessage;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PlayableItemIdUtils;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.InnerJamIconV1Proto;
import java.util.List;

/* loaded from: classes2.dex */
public class MessagesLocalRepository {
    private final Context mContext;
    private final KeepOnManager mKeepOnManager;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;

    public MessagesLocalRepository(Context context, KeepOnManager keepOnManager, NetworkConnectivityMonitor networkConnectivityMonitor) {
        this.mContext = context;
        this.mKeepOnManager = keepOnManager;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
    }

    public Optional<Message> getNextMessage(MessageSlot slot, List<MessageType> types) {
        if (slot.equals(MessageSlot.SYSTEM_NOTIFICATION_AREA_BEST_GUESS) && types.contains(MessageType.SYSTEM_NOTIFICATION)) {
            return getSystemNotificationAreaBestGuessSystemNotification();
        }
        return Optional.absent();
    }

    private Optional<Message> getSystemNotificationAreaBestGuessSystemNotification() {
        PlayableItemIdV1Proto.PlayableItemId fromDocument;
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, MusicContent.Recent.getRecentUri(10), RecentDocumentBuilder.RECENT_PROJECTION, null, null, null);
        if (query == null) {
            return Optional.absent();
        }
        while (query.moveToNext()) {
            try {
                Document buildSingleDocument = RecentDocumentBuilder.buildSingleDocument(this.mContext, query);
                if (canBePlayed(buildSingleDocument) && hasSupportedDetailsPageUrl(buildSingleDocument, this.mContext) && (fromDocument = PlayableItemIdUtils.fromDocument(buildSingleDocument)) != null) {
                    return Optional.of(documentToSystemNotificationMessage(buildSingleDocument, fromDocument));
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        IOUtils.safeClose(query);
        return Optional.absent();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.messages.MessagesLocalRepository$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$document$Document$Type;

        static {
            int[] iArr = new int[Document.Type.values().length];
            $SwitchMap$com$google$android$music$document$Document$Type = iArr;
            try {
                iArr[Document.Type.RADIO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.TRACK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ARTIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.ALBUM.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$document$Document$Type[Document.Type.PLAYLIST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    private static boolean hasSupportedDetailsPageUrl(Document document, Context context) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$document$Document$Type[document.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return !TextUtils.isEmpty(document.getPlaylistShareToken());
                        }
                        return false;
                    }
                    return !TextUtils.isEmpty(document.getAlbumMetajamId());
                }
                return !TextUtils.isEmpty(document.getArtistMetajamId());
            }
            return !TextUtils.isEmpty(document.getTrackMetajamId());
        }
        return document.isRadioSharable(context);
    }

    private boolean canBePlayed(Document document) {
        if (this.mNetworkConnectivityMonitor.isConnected()) {
            return true;
        }
        SongList songList = document.getSongList(this.mContext);
        if (songList == null) {
            return false;
        }
        try {
            KeepOnManager.ItemState queryItemStateForSongList = this.mKeepOnManager.queryItemStateForSongList(songList);
            if (queryItemStateForSongList.getIsPinned()) {
                return queryItemStateForSongList.isFullyDownloaded();
            }
            return false;
        } catch (KeepOnException e) {
            String valueOf = String.valueOf(songList);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
            sb.append("Unable to determine offline state for songList: ");
            sb.append(valueOf);
            Log.e("MessagesLocalRepo", sb.toString(), e);
            return false;
        }
    }

    private Message documentToSystemNotificationMessage(Document document, PlayableItemIdV1Proto.PlayableItemId playableItemIdProto) {
        String title = document.getTitle();
        if (!TextUtils.isEmpty(document.getSubTitle())) {
            title = String.format("%s - %s", document.getTitle(), document.getSubTitle());
        }
        return Message.newBuilder().setRenderContext(newUnsetRenderContext()).setDismissalKey("NOTIF-best_guess_local_recommendation").setDismissalOption(DismissalOption.newBuilder().setDismissalToken("").build()).setCompatibilityLoggingTokens(CompatibilityLoggingTokens.newBuilder().setInfoCardCollectionType("info_card_NOTIF-best_guess_local_recommendation").setNotificationPcampaignId("NOTIF-best_guess_local_recommendation").build()).setSystemNotificationMessage(SystemNotificationMessage.newBuilder().setTitle(newAttributedText(title)).setBody(newAttributedText(MainstageDocumentHelper.getReasonString(this.mContext, document))).setButtons(ImmutableList.of(IconTextButtonDescriptor.newBuilder().setRenderContext(newUnsetRenderContext()).setBackgroundColor(Integer.MAX_VALUE).setIcon(Icon.newBuilder().setIconType(InnerJamIconV1Proto.Icon.IconType.PLAY_ARROW).build()).setAccessibilityText(this.mContext.getString(R.string.headphone_notification_play_action)).setDisplayText(newAttributedText(this.mContext.getString(R.string.headphone_notification_play_action))).setClickActions(ImmutableList.of(Action.newBuilder().setStartPlayableItem(StartPlayableItem.newBuilder().setItemId(PlayableItemId.fromProto(playableItemIdProto)).build()).build())).build())).setThumbnailImageReference(document.getArtUrl()).setBodyClickActions(ImmutableList.of(Action.newBuilder().setInternalUrl(InternalUrl.newBuilder().setUrl(MusicLinks.generateDetailsPageUriFromDocument(document)).build()).build())).build()).build();
    }

    private static RenderContext newUnsetRenderContext() {
        return RenderContext.newBuilder().setLogToken("").build();
    }

    private static AttributedText newAttributedText(String text) {
        return AttributedText.newBuilder().setColor(Integer.MAX_VALUE).setText(text).build();
    }
}
