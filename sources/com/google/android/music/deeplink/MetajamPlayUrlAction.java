package com.google.android.music.deeplink;

/* loaded from: classes.dex */
public class MetajamPlayUrlAction extends AbstractMetajamPlayUrlAction {
    private MetajamPlayUrlAction(boolean lockerOnly) {
        super(lockerOnly);
    }

    public static MetajamPlayUrlAction createUnfiltered() {
        return new MetajamPlayUrlAction(false);
    }

    public static MetajamPlayUrlAction createLockerOnly() {
        return new MetajamPlayUrlAction(true);
    }

    @Override // com.google.android.music.deeplink.UrlAction
    public String getPath() {
        return isLockerOnly() ? "music/l/*" : "music/m/*";
    }
}
