package com.google.android.music.innerjam.actions.implementations;

import com.google.android.music.innerjam.actions.ActionContext;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.elements.NavigationAction;

/* loaded from: classes2.dex */
public class NavigationActionHandler extends BaseActionHandler {
    @Override // com.google.android.music.innerjam.actions.ActionHandler
    public boolean supports(Action action) {
        return action.getNavigationAction() != null;
    }

    @Override // com.google.android.music.innerjam.actions.implementations.BaseActionHandler, com.google.android.music.innerjam.actions.ActionHandler
    public void handle(Action action, ActionContext actionContext) {
        super.handle(action, actionContext);
        NavigationAction navigationAction = action.getNavigationAction();
        if (navigationAction.getModuleToken() != null && actionContext.getLocalNavigationController() != null) {
            actionContext.getLocalNavigationController().navigateToModule(navigationAction.getModuleToken());
        }
    }
}
