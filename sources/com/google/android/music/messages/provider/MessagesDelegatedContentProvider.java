package com.google.android.music.messages.provider;

import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Pair;
import com.google.android.music.content.models.ContentProviderQuery;
import com.google.android.music.content.providers.BaseDelegatedContentProvider;
import com.google.android.music.messages.MessagesCloudRepository;
import com.google.android.music.messages.MessagesLocalRepository;
import com.google.android.music.messages.models.MessageSlot;
import com.google.android.music.messages.models.MessageType;
import com.google.android.music.models.innerjam.renderers.Message;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.provider.contracts.MessageContract;
import com.google.android.music.provider.utils.CursorUtils;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes2.dex */
public class MessagesDelegatedContentProvider extends BaseDelegatedContentProvider {
    private MessagesLocalRepository mMessagesLocalRepository;
    private MessagesCloudRepository mMessagesRepository;
    private NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private UriMatcher mUriMatcher;

    public MessagesDelegatedContentProvider(MessagesCloudRepository messagesRepository, MessagesLocalRepository messagesLocalRepository, NetworkConnectivityMonitor networkConnectivityMonitor) {
        UriMatcher uriMatcher = new UriMatcher(0);
        this.mUriMatcher = uriMatcher;
        uriMatcher.addURI("com.google.android.music.MusicContent", "messages/next-message", 1);
        this.mUriMatcher.addURI("com.google.android.music.MusicContent", "messages/id", 2);
        this.mMessagesRepository = messagesRepository;
        this.mMessagesLocalRepository = messagesLocalRepository;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public String getType(Uri uri) {
        int match = this.mUriMatcher.match(uri);
        if (match == 1 || match == 2) {
            return "vnd.android.cursor.item/vnd.google.music.message";
        }
        String valueOf = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
        sb.append("Unsupported uri: ");
        sb.append(valueOf);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return query(uri, projection, selection, selectionArgs, sortOrder, null);
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
        ContentProviderQuery.newBuilder().setUri(uri).setProjection(projection).setSelection(selection).setSelectionArguments(selectionArgs).setSortOrder(sortOrder).build().assertNoProjection().assertNoSelection().assertNoSort();
        int match = this.mUriMatcher.match(uri);
        if (match == 1) {
            MessageSlot messageSlotFromUri = MessageContract.getMessageSlotFromUri(uri);
            List<MessageType> messageTypesFromUri = MessageContract.getMessageTypesFromUri(uri);
            if (this.mNetworkConnectivityMonitor.isConnected()) {
                Optional<Message> nextMessage = this.mMessagesRepository.getNextMessage(messageSlotFromUri, messageTypesFromUri);
                if (nextMessage.isPresent()) {
                    return CursorUtils.newOptionalObjectCursor(nextMessage);
                }
            }
            return CursorUtils.newOptionalObjectCursor(this.mMessagesLocalRepository.getNextMessage(messageSlotFromUri, messageTypesFromUri));
        } else if (match == 2) {
            return CursorUtils.newOptionalObjectCursor(this.mMessagesRepository.getMessageById(MessageContract.getMessageIdFromUri(uri), MessageContract.getMessageSlotFromUri(uri), MessageContract.getMessageTypesFromUri(uri)));
        } else {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
            sb.append("Unsupported uri: ");
            sb.append(valueOf);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // com.google.android.music.content.providers.BaseDelegatedContentProvider, com.google.android.music.content.providers.DelegatedContentProvider
    public List<Pair<String, String>> getSupportedUris() {
        return ImmutableList.of(Pair.create("com.google.android.music.MusicContent", "messages/next-message"), Pair.create("com.google.android.music.MusicContent", "messages/id"));
    }
}
