package com.google.android.music.ui.messages.builder;

import com.google.android.music.messages.models.LocalMessage;
import com.google.android.music.messages.models.LocalMessageContext;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public interface LocalMessageBuilder {
    Optional<LocalMessage> build(LocalMessageContext context);
}
