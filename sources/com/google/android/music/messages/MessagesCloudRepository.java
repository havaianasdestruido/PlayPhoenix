package com.google.android.music.messages;

import android.content.Context;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.innerjam.database.InnerjamDismissalsDatabaseRepository;
import com.google.android.music.log.Log;
import com.google.android.music.messages.models.MessageSlot;
import com.google.android.music.messages.models.MessageType;
import com.google.android.music.models.innerjam.renderers.Message;
import com.google.android.music.store.ContentDiskCache;
import com.google.android.music.utils.DurationUtils;
import com.google.android.music.utils.ProtoUtils;
import com.google.common.base.Optional;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;
import com.google.internal.play.music.innerjam.v1.MessageV1Proto;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class MessagesCloudRepository {
    private static final long DEFAULT_MESSAGE_EXPIRATION_MILLIS = TimeUnit.MINUTES.toMillis(30);
    private final ContentDiskCache mContentDiskCache;
    private final Context mContext;
    private final InnerjamDismissalsDatabaseRepository mDismissalsDatabaseRepository;
    private final MusicCloud mMusicCloud;

    public MessagesCloudRepository(Context context, ContentDiskCache contentDiskCache, InnerjamDismissalsDatabaseRepository dismissalsDatabaseRepository, MusicCloud musicCloud) {
        this.mContext = context;
        this.mContentDiskCache = contentDiskCache;
        this.mDismissalsDatabaseRepository = dismissalsDatabaseRepository;
        this.mMusicCloud = musicCloud;
    }

    public Optional<Message> getMessageById(String id, MessageSlot slot, List<MessageType> types) {
        try {
            return Optional.of(Message.fromProto(this.mMusicCloud.getMessageById(id, slot.getCloudSlot(), MessageType.toProtoListFromCloudType(types)).getSlotResponses(0).getMessages(0)));
        } catch (IOException | InterruptedException | NullPointerException e) {
            Log.e("MessagesCloudRepo", "Unable to fetch messages from server", e);
            return Optional.absent();
        }
    }

    public Optional<Message> getNextMessage(MessageSlot slot, List<MessageType> types) {
        Message fromProto = null;
        try {
            InnerJamApiV1Proto.MessageSlotResponse messageSlotResponse = getMessageSlotResponse(slot, types);
            Set<String> innerjamDismissalKeys = this.mDismissalsDatabaseRepository.getInnerjamDismissalKeys();
            Iterator<MessageV1Proto.Message> it = messageSlotResponse.getMessagesList().iterator();
            while (it.hasNext()) {
                MessageV1Proto.Message next = it.next();
                try {
                    fromProto = Message.fromProto(next);
                } catch (IllegalStateException | NullPointerException e) {
                    Log.e("MessagesCloudRepo", "Unable to parse message:");
                    ProtoUtils.log("MessagesCloudRepo", next);
                }
                if (!innerjamDismissalKeys.contains(next.getDismissalKey())) {
                    return Optional.of(fromProto);
                }
            }
            return Optional.absent();
        } catch (IOException | InterruptedException | NullPointerException e2) {
            Log.e("MessagesCloudRepo", "Unable to fetch messages from server", e2);
            return Optional.absent();
        }
    }

    private InnerJamApiV1Proto.MessageSlotResponse getMessageSlotResponse(MessageSlot messageSlot, List<MessageType> messageTypes) throws IOException, InterruptedException {
        String valueOf = String.valueOf("messages-in-slot:");
        String valueOf2 = String.valueOf(messageSlot.getContentSlot());
        String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        InnerJamApiV1Proto.MessageSlotResponse messageSlotResponse = (InnerJamApiV1Proto.MessageSlotResponse) this.mContentDiskCache.getProtoLite(concat, InnerJamApiV1Proto.MessageSlotResponse.getDefaultInstance());
        if (messageSlotResponse != null) {
            return messageSlotResponse;
        }
        InnerJamApiV1Proto.MessageSlotResponse slotResponses = this.mMusicCloud.getMessages(messageSlot.getCloudSlot(), MessageType.toProtoListFromCloudType(messageTypes), 1).getSlotResponses(0);
        this.mContentDiskCache.putProtoLite(concat, slotResponses, DurationUtils.getMillis(slotResponses.getExpirationPolicy().getTtlDuration()));
        return slotResponses;
    }
}
