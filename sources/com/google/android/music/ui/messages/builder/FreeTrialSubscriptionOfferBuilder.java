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
public class FreeTrialSubscriptionOfferBuilder implements LocalMessageBuilder {
    private boolean matchesContext(LocalMessageContext localMessageContext) {
        return (localMessageContext.getIsNautilusEnabled() || ConfigUtils.wasEverInNautilus() || ConfigUtils.isWoodstockUser() || !localMessageContext.getIsFreeNautilusTrialAvailable() || !localMessageContext.getIsOnline()) ? false : true;
    }

    @Override // com.google.android.music.ui.messages.builder.LocalMessageBuilder
    public Optional<LocalMessage> build(LocalMessageContext localMessageContext) {
        if (!matchesContext(localMessageContext)) {
            return Optional.absent();
        }
        final Context context = localMessageContext.getContext();
        return Optional.of(LocalMessage.newBuilder().id("BasicTryNautilusAgain9").loggingId("info_card_try_subscription").titleString(context.getString(R.string.local_message_try_subscription_title)).contentString(context.getString(R.string.local_message_try_subscription_body)).dismissString(context.getString(R.string.local_message_try_subscription_dismissive_action)).actionString(context.getString(R.string.local_message_try_subscription_affirmative_action)).actionButtonLoggingId(3).action(new LocalMessage.Action(this) { // from class: com.google.android.music.ui.messages.builder.FreeTrialSubscriptionOfferBuilder.1
            @Override // com.google.android.music.messages.models.LocalMessage.Action
            public void performAction() {
                TutorialUtils.launchUpsell(context, SignupNavigationContext.FROM_LISTEN_NOW);
            }
        }).build());
    }
}
