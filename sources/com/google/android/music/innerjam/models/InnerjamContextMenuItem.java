package com.google.android.music.innerjam.models;

import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.innerjam.models.C$AutoValue_InnerjamContextMenuItem;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.RenderContext;
import com.google.internal.play.music.innerjam.v1.elements.ActionListV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.ContextMenuV1Proto;

/* loaded from: classes2.dex */
public abstract class InnerjamContextMenuItem implements Parcelable {
    public abstract String getA11yText();

    public abstract Action getClickAction();

    public abstract String getDisplayText();

    public abstract RenderContext getRenderContext();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract InnerjamContextMenuItem autoBuild();

        public abstract Builder setA11yText(String a11yText);

        public abstract Builder setClickAction(Action action);

        public abstract Builder setDisplayText(String displayText);

        public abstract Builder setRenderContext(RenderContext rendererContext);

        public InnerjamContextMenuItem build() {
            return autoBuild();
        }
    }

    public static boolean isValid(ContextMenuV1Proto.ContextMenuItemDescriptor descriptor) {
        if (TextUtils.isEmpty(descriptor.getDisplayText())) {
            Log.d("InnerjamContextMenuItem", "Invalid context menu item, empty display text.");
            return false;
        } else if (!descriptor.hasClickAction()) {
            String valueOf = String.valueOf(descriptor.getDisplayText());
            Log.d("InnerjamContextMenuItem", valueOf.length() != 0 ? "Invalid context menu item, no click action associated: ".concat(valueOf) : new String("Invalid context menu item, no click action associated: "));
            return false;
        } else {
            ActionListV1Proto.Action clickAction = descriptor.getClickAction();
            int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$elements$ActionListV1Proto$Action$TypeCase[clickAction.getTypeCase().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    String valueOf2 = String.valueOf(descriptor.getClickAction().getTypeCase().name());
                    Log.d("InnerjamContextMenuItem", valueOf2.length() != 0 ? "Invalid context menu item, unsupported click action: ".concat(valueOf2) : new String("Invalid context menu item, unsupported click action: "));
                    return false;
                }
                return true;
            }
            return !TextUtils.isEmpty(clickAction.getDismissalOption().getDismissalToken());
        }
    }

    /* renamed from: com.google.android.music.innerjam.models.InnerjamContextMenuItem$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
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
        }
    }

    public static Builder newBuilder() {
        return new C$AutoValue_InnerjamContextMenuItem.Builder();
    }
}
