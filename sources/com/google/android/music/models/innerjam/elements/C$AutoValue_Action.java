package com.google.android.music.models.innerjam.elements;

import com.google.android.music.models.innerjam.elements.Action;

/* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_Action  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_Action extends Action {
    private final DismissalOption dismissalOption;
    private final ExternalUrl externalUrl;
    private final InternalUrl internalUrl;
    private final NavigationAction navigationAction;
    private final PurchaseOption purchaseOption;
    private final RequestCapability requestCapability;
    private final SetUserSetting setUserSetting;
    private final ShowModule showModule;
    private final ShowPage showPage;
    private final StartFeedback startFeedback;
    private final StartPlayableItem startPlayableItem;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_Action(DismissalOption dismissalOption, ExternalUrl externalUrl, InternalUrl internalUrl, RequestCapability requestCapability, ShowPage showPage, ShowModule showModule, StartPlayableItem startPlayableItem, PurchaseOption purchaseOption, NavigationAction navigationAction, StartFeedback startFeedback, SetUserSetting setUserSetting) {
        this.dismissalOption = dismissalOption;
        this.externalUrl = externalUrl;
        this.internalUrl = internalUrl;
        this.requestCapability = requestCapability;
        this.showPage = showPage;
        this.showModule = showModule;
        this.startPlayableItem = startPlayableItem;
        this.purchaseOption = purchaseOption;
        this.navigationAction = navigationAction;
        this.startFeedback = startFeedback;
        this.setUserSetting = setUserSetting;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public DismissalOption getDismissalOption() {
        return this.dismissalOption;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public ExternalUrl getExternalUrl() {
        return this.externalUrl;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public InternalUrl getInternalUrl() {
        return this.internalUrl;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public RequestCapability getRequestCapability() {
        return this.requestCapability;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public ShowPage getShowPage() {
        return this.showPage;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public ShowModule getShowModule() {
        return this.showModule;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public StartPlayableItem getStartPlayableItem() {
        return this.startPlayableItem;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public PurchaseOption getPurchaseOption() {
        return this.purchaseOption;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public NavigationAction getNavigationAction() {
        return this.navigationAction;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public StartFeedback getStartFeedback() {
        return this.startFeedback;
    }

    @Override // com.google.android.music.models.innerjam.elements.Action
    public SetUserSetting getSetUserSetting() {
        return this.setUserSetting;
    }

    public String toString() {
        String valueOf = String.valueOf(this.dismissalOption);
        String valueOf2 = String.valueOf(this.externalUrl);
        String valueOf3 = String.valueOf(this.internalUrl);
        String valueOf4 = String.valueOf(this.requestCapability);
        String valueOf5 = String.valueOf(this.showPage);
        String valueOf6 = String.valueOf(this.showModule);
        String valueOf7 = String.valueOf(this.startPlayableItem);
        String valueOf8 = String.valueOf(this.purchaseOption);
        String valueOf9 = String.valueOf(this.navigationAction);
        String valueOf10 = String.valueOf(this.startFeedback);
        String valueOf11 = String.valueOf(this.setUserSetting);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 185 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length() + String.valueOf(valueOf7).length() + String.valueOf(valueOf8).length() + String.valueOf(valueOf9).length() + String.valueOf(valueOf10).length() + String.valueOf(valueOf11).length());
        sb.append("Action{dismissalOption=");
        sb.append(valueOf);
        sb.append(", externalUrl=");
        sb.append(valueOf2);
        sb.append(", internalUrl=");
        sb.append(valueOf3);
        sb.append(", requestCapability=");
        sb.append(valueOf4);
        sb.append(", showPage=");
        sb.append(valueOf5);
        sb.append(", showModule=");
        sb.append(valueOf6);
        sb.append(", startPlayableItem=");
        sb.append(valueOf7);
        sb.append(", purchaseOption=");
        sb.append(valueOf8);
        sb.append(", navigationAction=");
        sb.append(valueOf9);
        sb.append(", startFeedback=");
        sb.append(valueOf10);
        sb.append(", setUserSetting=");
        sb.append(valueOf11);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Action) {
            Action action = (Action) o;
            DismissalOption dismissalOption = this.dismissalOption;
            if (dismissalOption != null ? dismissalOption.equals(action.getDismissalOption()) : action.getDismissalOption() == null) {
                ExternalUrl externalUrl = this.externalUrl;
                if (externalUrl != null ? externalUrl.equals(action.getExternalUrl()) : action.getExternalUrl() == null) {
                    InternalUrl internalUrl = this.internalUrl;
                    if (internalUrl != null ? internalUrl.equals(action.getInternalUrl()) : action.getInternalUrl() == null) {
                        RequestCapability requestCapability = this.requestCapability;
                        if (requestCapability != null ? requestCapability.equals(action.getRequestCapability()) : action.getRequestCapability() == null) {
                            ShowPage showPage = this.showPage;
                            if (showPage != null ? showPage.equals(action.getShowPage()) : action.getShowPage() == null) {
                                ShowModule showModule = this.showModule;
                                if (showModule != null ? showModule.equals(action.getShowModule()) : action.getShowModule() == null) {
                                    StartPlayableItem startPlayableItem = this.startPlayableItem;
                                    if (startPlayableItem != null ? startPlayableItem.equals(action.getStartPlayableItem()) : action.getStartPlayableItem() == null) {
                                        PurchaseOption purchaseOption = this.purchaseOption;
                                        if (purchaseOption != null ? purchaseOption.equals(action.getPurchaseOption()) : action.getPurchaseOption() == null) {
                                            NavigationAction navigationAction = this.navigationAction;
                                            if (navigationAction != null ? navigationAction.equals(action.getNavigationAction()) : action.getNavigationAction() == null) {
                                                StartFeedback startFeedback = this.startFeedback;
                                                if (startFeedback != null ? startFeedback.equals(action.getStartFeedback()) : action.getStartFeedback() == null) {
                                                    SetUserSetting setUserSetting = this.setUserSetting;
                                                    if (setUserSetting == null) {
                                                        if (action.getSetUserSetting() == null) {
                                                            return true;
                                                        }
                                                    } else if (setUserSetting.equals(action.getSetUserSetting())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        DismissalOption dismissalOption = this.dismissalOption;
        int hashCode = ((dismissalOption == null ? 0 : dismissalOption.hashCode()) ^ 1000003) * 1000003;
        ExternalUrl externalUrl = this.externalUrl;
        int hashCode2 = (hashCode ^ (externalUrl == null ? 0 : externalUrl.hashCode())) * 1000003;
        InternalUrl internalUrl = this.internalUrl;
        int hashCode3 = (hashCode2 ^ (internalUrl == null ? 0 : internalUrl.hashCode())) * 1000003;
        RequestCapability requestCapability = this.requestCapability;
        int hashCode4 = (hashCode3 ^ (requestCapability == null ? 0 : requestCapability.hashCode())) * 1000003;
        ShowPage showPage = this.showPage;
        int hashCode5 = (hashCode4 ^ (showPage == null ? 0 : showPage.hashCode())) * 1000003;
        ShowModule showModule = this.showModule;
        int hashCode6 = (hashCode5 ^ (showModule == null ? 0 : showModule.hashCode())) * 1000003;
        StartPlayableItem startPlayableItem = this.startPlayableItem;
        int hashCode7 = (hashCode6 ^ (startPlayableItem == null ? 0 : startPlayableItem.hashCode())) * 1000003;
        PurchaseOption purchaseOption = this.purchaseOption;
        int hashCode8 = (hashCode7 ^ (purchaseOption == null ? 0 : purchaseOption.hashCode())) * 1000003;
        NavigationAction navigationAction = this.navigationAction;
        int hashCode9 = (hashCode8 ^ (navigationAction == null ? 0 : navigationAction.hashCode())) * 1000003;
        StartFeedback startFeedback = this.startFeedback;
        int hashCode10 = (hashCode9 ^ (startFeedback == null ? 0 : startFeedback.hashCode())) * 1000003;
        SetUserSetting setUserSetting = this.setUserSetting;
        return hashCode10 ^ (setUserSetting != null ? setUserSetting.hashCode() : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.$AutoValue_Action$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends Action.Builder {
        private DismissalOption dismissalOption;
        private ExternalUrl externalUrl;
        private InternalUrl internalUrl;
        private NavigationAction navigationAction;
        private PurchaseOption purchaseOption;
        private RequestCapability requestCapability;
        private SetUserSetting setUserSetting;
        private ShowModule showModule;
        private ShowPage showPage;
        private StartFeedback startFeedback;
        private StartPlayableItem startPlayableItem;

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        public Action.Builder setDismissalOption(DismissalOption dismissalOption) {
            this.dismissalOption = dismissalOption;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        public Action.Builder setExternalUrl(ExternalUrl externalUrl) {
            this.externalUrl = externalUrl;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        public Action.Builder setInternalUrl(InternalUrl internalUrl) {
            this.internalUrl = internalUrl;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        public Action.Builder setRequestCapability(RequestCapability requestCapability) {
            this.requestCapability = requestCapability;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        public Action.Builder setShowModule(ShowModule showModule) {
            this.showModule = showModule;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        public Action.Builder setStartPlayableItem(StartPlayableItem startPlayableItem) {
            this.startPlayableItem = startPlayableItem;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        public Action.Builder setPurchaseOption(PurchaseOption purchaseOption) {
            this.purchaseOption = purchaseOption;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        public Action.Builder setNavigationAction(NavigationAction navigationAction) {
            this.navigationAction = navigationAction;
            return this;
        }

        @Override // com.google.android.music.models.innerjam.elements.Action.Builder
        Action autoBuild() {
            return new AutoValue_Action(this.dismissalOption, this.externalUrl, this.internalUrl, this.requestCapability, this.showPage, this.showModule, this.startPlayableItem, this.purchaseOption, this.navigationAction, this.startFeedback, this.setUserSetting);
        }
    }
}
