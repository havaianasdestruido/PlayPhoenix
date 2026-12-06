package com.google.android.music.innerjam.actions.implementations;

import android.net.Uri;
import com.google.android.music.innerjam.actions.ActionContext;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.navigation.AppNavigationHelper;

/* loaded from: classes2.dex */
public class InternalUrlActionHandler extends BaseActionHandler {
    @Override // com.google.android.music.innerjam.actions.ActionHandler
    public boolean supports(Action action) {
        return action.getInternalUrl() != null;
    }

    @Override // com.google.android.music.innerjam.actions.implementations.BaseActionHandler, com.google.android.music.innerjam.actions.ActionHandler
    public void handle(Action action, ActionContext actionContext) {
        super.handle(action, actionContext);
        AppNavigationHelper.tryStartDeepLink(actionContext.getContext(), Uri.parse(action.getInternalUrl().getUrl()));
    }
}
