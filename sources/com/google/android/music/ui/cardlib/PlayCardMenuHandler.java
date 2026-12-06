package com.google.android.music.ui.cardlib;

import android.content.res.Resources;
import android.view.View;
import com.google.android.music.ui.cardlib.layout.PlayPopupMenu;

/* loaded from: classes2.dex */
public interface PlayCardMenuHandler {
    void showPopupMenu(View anchor);

    /* loaded from: classes2.dex */
    public static abstract class MenuEntry implements PlayPopupMenu.OnActionSelectedListener {
        public final boolean isEnabled;
        public final int menuId;
        public final String menuTitle;

        public abstract boolean shouldRunAsync();

        public MenuEntry(int id, String title) {
            this(id, title, true);
        }

        public MenuEntry(int id, String title, boolean enabled) {
            this.menuId = id;
            this.menuTitle = title;
            this.isEnabled = enabled;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class AsyncMenuEntry extends MenuEntry {
        public AsyncMenuEntry(Resources res, int id, int titleId) {
            super(id, res.getString(titleId));
        }

        public AsyncMenuEntry(Resources res, int id, int titleId, boolean isEnabled) {
            super(id, res.getString(titleId), isEnabled);
        }

        @Override // com.google.android.music.ui.cardlib.PlayCardMenuHandler.MenuEntry
        public boolean shouldRunAsync() {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class UIThreadMenuEntry extends MenuEntry {
        public UIThreadMenuEntry(Resources res, int id, int titleId) {
            super(id, res.getString(titleId));
        }

        public UIThreadMenuEntry(int id, String title) {
            super(id, title);
        }

        @Override // com.google.android.music.ui.cardlib.PlayCardMenuHandler.MenuEntry
        public boolean shouldRunAsync() {
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public static class MenuTask implements Runnable {
        private final MenuEntry mEntry;

        public MenuTask(MenuEntry entry) {
            this.mEntry = entry;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.mEntry.onActionSelected();
        }
    }
}
