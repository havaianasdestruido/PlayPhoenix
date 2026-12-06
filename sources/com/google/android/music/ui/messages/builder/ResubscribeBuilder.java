package com.google.android.music.ui.messages.builder;

import android.content.Context;
import com.google.android.music.R;
import com.google.android.music.messages.models.LocalMessage;
import com.google.android.music.messages.models.LocalMessageContext;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class ResubscribeBuilder implements LocalMessageBuilder {
    private boolean matchesContext(LocalMessageContext localMessageContext) {
        if (!localMessageContext.getIsNautilusEnabled() && ConfigUtils.wasEverInNautilus()) {
            return localMessageContext.getIsOnline();
        }
        return false;
    }

    @Override // com.google.android.music.ui.messages.builder.LocalMessageBuilder
    public Optional<LocalMessage> build(LocalMessageContext localMessageContext) {
        if (!matchesContext(localMessageContext)) {
            return Optional.absent();
        }
        final Context context = localMessageContext.getContext();
        return Optional.of(LocalMessage.newBuilder().id("ResubscribeNautilus").loggingId("info_card_resubscribe").titleString(context.getString(R.string.mainstage_tutorial_resubscribe_nautilus_title)).contentString(context.getString(R.string.mainstage_tutorial_resubscribe_nautilus_body)).dismissString(context.getString(R.string.upsell_no_thanks)).actionString(context.getString(R.string.upsell_subscribe)).action(new LocalMessage.Action(this) { // from class: com.google.android.music.ui.messages.builder.ResubscribeBuilder.1
            @Override // com.google.android.music.messages.models.LocalMessage.Action
            public void performAction() {
                TutorialUtils.launchUpsell(context, SignupNavigationContext.FROM_LISTEN_NOW);
            }
        }).build());
    }
}
