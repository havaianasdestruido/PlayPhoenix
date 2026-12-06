package com.google.android.music.ui.messages;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.google.android.music.Feature;
import com.google.android.music.log.Log;
import com.google.android.music.messages.LocalMessageManager;
import com.google.android.music.messages.MessagesContentProviderRepository;
import com.google.android.music.messages.models.LocalMessage;
import com.google.android.music.messages.models.LocalMessageContext;
import com.google.android.music.messages.models.MessageSlot;
import com.google.android.music.messages.models.MessageType;
import com.google.android.music.models.innerjam.renderers.Message;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.ContextAwareRunnable;
import com.google.common.base.Optional;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class MessageUIHelper {
    private Executor mExecutor;
    private LocalMessageContext mLocalMessageContext;
    private LocalMessageManager mLocalMessageManager;
    private LocalMessageRepository mLocalMessageRepository;
    private MessagePresenterFactory mMessagePresenterFactory;
    private MessageSlot mMessageSlot;
    private List<MessageType> mMessageTypes;
    private MessagesContentProviderRepository mMessagesContentProviderRepository;
    private boolean mRequestedMessages;
    private boolean mStopped = true;
    private boolean mHasShownMessage = false;

    public MessageUIHelper(MessageSlot messageSlot, List<MessageType> messageTypes, MessagesContentProviderRepository messagesContentProviderRepository, MessagePresenterFactory messagePresenterFactory, LocalMessageContext localMessageContext, LocalMessageRepository localMessageRepository, LocalMessageManager localMessageManager, Executor executor) {
        this.mMessagesContentProviderRepository = messagesContentProviderRepository;
        this.mMessagePresenterFactory = messagePresenterFactory;
        this.mLocalMessageContext = localMessageContext;
        this.mLocalMessageRepository = localMessageRepository;
        this.mLocalMessageManager = localMessageManager;
        this.mMessageSlot = messageSlot;
        this.mMessageTypes = messageTypes;
        this.mExecutor = executor;
    }

    public void onStart(final Fragment fragment) {
        this.mStopped = false;
        if (!Feature.get().isInActivityMessagesEnabled() || this.mRequestedMessages) {
            return;
        }
        this.mRequestedMessages = true;
        this.mExecutor.execute(new ContextAwareRunnable<Void>(fragment.getActivity()) { // from class: com.google.android.music.ui.messages.MessageUIHelper.1
            private Optional<Message> mMessage = Optional.absent();
            private Optional<LocalMessage> mLocalMessage = Optional.absent();

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.music.utils.async.ContextAwareRunnable
            public Void runInBackground(Context context) {
                Optional<Message> serverMessage = MessageUIHelper.this.getServerMessage();
                this.mMessage = serverMessage;
                if (!serverMessage.isPresent()) {
                    this.mLocalMessage = MessageUIHelper.this.getLocalMessage();
                    return null;
                }
                return null;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.music.utils.async.ContextAwareRunnable
            public void runInForeground(Context context, Void placeholder) {
                MessageUIHelper.this.showMessage(fragment, this.mMessage, this.mLocalMessage);
            }
        });
    }

    public void onStop(Fragment fragment) {
        this.mStopped = true;
    }

    public void reset() {
        this.mRequestedMessages = false;
        this.mHasShownMessage = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Optional<Message> getServerMessage() {
        if (!Feature.get().isServerMessagesEnabled()) {
            return Optional.absent();
        }
        try {
            return this.mMessagesContentProviderRepository.getNextMessage(this.mMessageSlot, this.mMessageTypes);
        } catch (MusicUtils.QueryException e) {
            Log.e("MessageUIHelper", "Unable to get next bottom sheet message ", e);
            return Optional.absent();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Optional<LocalMessage> getLocalMessage() {
        boolean haveShownMessageRecently = this.mLocalMessageManager.haveShownMessageRecently();
        for (LocalMessage localMessage : this.mLocalMessageRepository.getAllRelevantMessages(this.mLocalMessageContext)) {
            if (!haveShownMessageRecently || localMessage.shouldOverrideFrequencyCap()) {
                if (!this.mLocalMessageManager.hasMessageBeenDismissed(localMessage.id())) {
                    return Optional.of(localMessage);
                }
            }
        }
        return Optional.absent();
    }

    public boolean hasShownMessage() {
        return this.mHasShownMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMessage(Fragment fragment, Optional<Message> message, Optional<LocalMessage> localMessage) {
        if (this.mStopped) {
            return;
        }
        Optional<MessagePresenter> absent = Optional.absent();
        if (message.isPresent()) {
            absent = this.mMessagePresenterFactory.getPresenter(message.get());
        } else if (localMessage.isPresent()) {
            absent = this.mMessagePresenterFactory.getPresenter(localMessage.get());
        }
        if (absent.isPresent()) {
            this.mHasShownMessage = true;
            absent.get().show(fragment.getActivity());
        }
    }
}
