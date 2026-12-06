package android.support.v4.view.accessibility;

import android.os.Bundle;
import android.view.View;

/* loaded from: classes.dex */
public interface AccessibilityViewCommand {

    /* loaded from: classes.dex */
    public abstract class CommandArguments {
        Bundle mBundle;

        public void setBundle(Bundle bundle) {
            this.mBundle = bundle;
        }
    }

    /* loaded from: classes.dex */
    public final class MoveAtGranularityArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public final class MoveHtmlArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public final class MoveWindowArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public final class ScrollToPositionArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public final class SetProgressArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public final class SetSelectionArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public final class SetTextArguments extends CommandArguments {
    }

    boolean perform(View view, CommandArguments commandArguments);
}
