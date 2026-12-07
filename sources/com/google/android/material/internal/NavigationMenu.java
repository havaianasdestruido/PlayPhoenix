package com.google.android.material.internal;

import android.support.v7.view.menu.MenuBuilder;
import android.support.v7.view.menu.MenuItemImpl;
import android.view.SubMenu;

/* loaded from: classes.dex */
public class NavigationMenu extends MenuBuilder {
        public NavigationMenu(Context context) {
            super(context);
        }
    public SubMenu addSubMenu(int group, int id, int categoryOrder, CharSequence title) {
        MenuItemImpl menuItemImpl = (MenuItemImpl) addInternal(group, id, categoryOrder, title);
        NavigationSubMenu navigationSubMenu = new NavigationSubMenu(getContext(), this, menuItemImpl);
        menuItemImpl.setSubMenu(navigationSubMenu);
        return navigationSubMenu;
    }
}
