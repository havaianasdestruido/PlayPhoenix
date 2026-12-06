package com.google.android.music.models.innerjam.elements;

import android.os.Parcelable;
import com.google.android.music.models.innerjam.elements.C$AutoValue_Action;
import com.google.common.collect.ImmutableList;
import com.google.internal.play.music.innerjam.v1.elements.ActionListV1Proto;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class Action implements Parcelable {
    public abstract DismissalOption getDismissalOption();

    public abstract ExternalUrl getExternalUrl();

    public abstract InternalUrl getInternalUrl();

    public abstract NavigationAction getNavigationAction();

    public abstract PurchaseOption getPurchaseOption();

    public abstract RequestCapability getRequestCapability();

    public abstract SetUserSetting getSetUserSetting();

    public abstract ShowModule getShowModule();

    public abstract ShowPage getShowPage();

    public abstract StartFeedback getStartFeedback();

    public abstract StartPlayableItem getStartPlayableItem();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract Action autoBuild();

        public abstract Builder setDismissalOption(DismissalOption dismissalOption);

        public abstract Builder setExternalUrl(ExternalUrl externalUrl);

        public abstract Builder setInternalUrl(InternalUrl internalUrl);

        public abstract Builder setNavigationAction(NavigationAction navigationAction);

        public abstract Builder setPurchaseOption(PurchaseOption purchaseOption);

        public abstract Builder setRequestCapability(RequestCapability requestCapability);

        public abstract Builder setShowModule(ShowModule showModule);

        public abstract Builder setStartPlayableItem(StartPlayableItem startPlayableItem);

        public Action build() {
            Action autoBuild = autoBuild();
            autoBuild.validate();
            return autoBuild;
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_Action.Builder();
    }

    public static ImmutableList<Action> fromProtoList(List<ActionListV1Proto.Action> actionProtoList) {
        if (actionProtoList == null) {
            return null;
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (ActionListV1Proto.Action action : actionProtoList) {
            builder.add((ImmutableList.Builder) fromProto(action));
        }
        return builder.build();
    }

    public static Action fromProto(ActionListV1Proto.Action actionProto) {
        Builder newBuilder = newBuilder();
        ActionListV1Proto.Action.TypeCase typeCase = actionProto.getTypeCase();
        switch (AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase[typeCase.ordinal()]) {
            case 1:
                newBuilder.setDismissalOption(DismissalOption.fromProto(actionProto.getDismissalOption()));
                break;
            case 2:
                newBuilder.setExternalUrl(ExternalUrl.fromProto(actionProto.getExternalUrl()));
                break;
            case 3:
                newBuilder.setInternalUrl(InternalUrl.fromProto(actionProto.getInternalUrl()));
                break;
            case 4:
                newBuilder.setRequestCapability(RequestCapability.fromProto(actionProto.getRequestCapability()));
                break;
            case 5:
                newBuilder.setStartPlayableItem(StartPlayableItem.fromProto(actionProto.getStartPlayableItem()));
                break;
            case 6:
                newBuilder.setPurchaseOption(PurchaseOption.fromProto(actionProto.getPurchaseOption()));
                break;
            case 7:
                newBuilder.setNavigationAction(NavigationAction.fromProto(actionProto.getNavigationAction()));
                break;
            default:
                String valueOf = String.valueOf(typeCase.name());
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Cannot parse unsupported action: ".concat(valueOf) : new String("Cannot parse unsupported action: "));
        }
        return newBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.innerjam.elements.Action$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase;

        static {
            int[] iArr = new int[ActionListV1Proto.Action.TypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase = iArr;
            try {
                iArr[ActionListV1Proto.Action.TypeCase.DISMISSAL_OPTION.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase[ActionListV1Proto.Action.TypeCase.EXTERNAL_URL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase[ActionListV1Proto.Action.TypeCase.INTERNAL_URL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase[ActionListV1Proto.Action.TypeCase.REQUEST_CAPABILITY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase[ActionListV1Proto.Action.TypeCase.START_PLAYABLE_ITEM.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase[ActionListV1Proto.Action.TypeCase.PURCHASE_OPTION.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase[ActionListV1Proto.Action.TypeCase.NAVIGATION_ACTION.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    void validate() {
        if (getDismissalOption() != null) {
        }
        if (getExternalUrl() != null) {
        }
        if (getInternalUrl() != null) {
        }
        if (getRequestCapability() != null) {
        }
        if (getShowPage() != null) {
        }
        if (getShowModule() != null) {
        }
        if (getStartPlayableItem() != null) {
        }
        if (getPurchaseOption() != null) {
        }
        if (getNavigationAction() != null) {
        }
        if (getStartFeedback() != null) {
        }
        if (getSetUserSetting() != null) {
        }
    }
}
