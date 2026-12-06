package com.google.android.music.models.innerjam.visuals;

import android.content.Context;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.view.View;
import com.google.android.music.innerjam.actions.ActionContext;
import com.google.android.music.innerjam.actions.ActionRegistry;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.visuals.C$AutoValue_ActionableText;
import com.google.common.base.Optional;
import com.google.internal.play.music.innerjam.v1.visuals.ActionableTextV1Proto;

/* loaded from: classes2.dex */
public abstract class ActionableText implements Parcelable {

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        public abstract ActionableText build();

        public abstract Builder setAction(Action action);

        public abstract Builder setAttributedText(AttributedText attributedText);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Action action();

    public abstract AttributedText attributedText();

    public Optional<Action> getAction() {
        return Optional.fromNullable(action());
    }

    public static Builder newBuilder() {
        return new C$AutoValue_ActionableText.Builder();
    }

    public static ActionableText fromProto(ActionableTextV1Proto.ActionableText actionableText) {
        Action action;
        Builder attributedText = newBuilder().setAttributedText(AttributedText.fromProto(actionableText.getAttributedText()));
        if (actionableText.hasAction()) {
            action = Action.fromProto(actionableText.getAction());
        } else {
            action = null;
        }
        return attributedText.setAction(action).build();
    }

    public CharSequence decorate(final ActionRegistry actionRegistry, final Context context) {
        CharSequence decorate = attributedText().decorate();
        SpannableString spannableString = new SpannableString(decorate);
        if (getAction().isPresent()) {
            final Action action = getAction().get();
            spannableString.setSpan(new URLSpan(this, validateActionAndGetUrl(action)) { // from class: com.google.android.music.models.innerjam.visuals.ActionableText.1
                @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
                public void onClick(View textView) {
                    actionRegistry.tryHandle(action, ActionContext.newBuilder().setContext(context).build());
                }
            }, 0, decorate.length(), 33);
        }
        return spannableString;
    }

    private String validateActionAndGetUrl(Action action) {
        if (action.getExternalUrl() != null) {
            return action.getExternalUrl().getUrl();
        }
        if (action.getInternalUrl() != null) {
            return action.getInternalUrl().getUrl();
        }
        return "";
    }
}
