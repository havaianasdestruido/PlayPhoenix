package com.google.android.music.deeplink;

import android.net.Uri;
import com.google.android.music.deeplink.UrlPlayAction;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MetajamLookupHelper;
import com.google.android.music.utils.OpenMetajamItemInfo;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public abstract class AbstractMetajamPlayUrlAction extends UrlPlayAction {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DEEPLINK);
    private final boolean mLockerOnly;
    protected final MetajamLookupHelper.OnLaunchTutorialCallback mOnLaunchTutorialCallback;

    public AbstractMetajamPlayUrlAction() {
        this(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractMetajamPlayUrlAction(boolean lockerOnly) {
        this.mOnLaunchTutorialCallback = new MetajamLookupHelper.OnLaunchTutorialCallback() { // from class: com.google.android.music.deeplink.AbstractMetajamPlayUrlAction.1
            @Override // com.google.android.music.utils.MetajamLookupHelper.OnLaunchTutorialCallback
            public boolean onLaunchTutorialToTryNautilusWithMetajamIdDestination() {
                return false;
            }
        };
        this.mLockerOnly = lockerOnly;
    }

    @Override // com.google.android.music.utils.UriActionMatcher.Action
    public UrlPlayAction.Result run(final Uri uri, final UrlPlayAction.Input input) {
        if (LOGV) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 6);
            sb.append("uri = ");
            sb.append(valueOf);
            Log.d("MetajamPlayUrlAction", sb.toString());
        }
        Preconditions.checkNotNull(input.getMusicPreferences());
        Preconditions.checkNotNull(input.getOpenMetajamItemCallback());
        OpenMetajamItemInfo openMetajamItemInfo = new OpenMetajamItemInfo();
        openMetajamItemInfo.setItemId(uri.getLastPathSegment());
        openMetajamItemInfo.setLockerOnly(this.mLockerOnly);
        MetajamLookupHelper.Result process = null;
        try {
            process = new MetajamLookupHelper(input.getContext(), input.getOpenMetajamItemCallback(), input.getMusicPreferences(), null, this.mOnLaunchTutorialCallback).process(openMetajamItemInfo);
        } catch (Throwable th) {
        }
        if (LOGV) {
            String valueOf2 = String.valueOf(process);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 9);
            sb2.append("result = ");
            sb2.append(valueOf2);
            Log.d("MetajamPlayUrlAction", sb2.toString());
        }
        if (process == null) {
            return null;
        }
        if (process.getSongList() != null) {
            process.getSongList().setLockerOnly(openMetajamItemInfo.isLockerOnly());
        }
        return UrlPlayAction.Result.newBuilder().setMixDescriptor(process.getMixDescriptor()).setSongList(process.getSongList()).setPlayWhenReady(input.getPlayWhenReady()).build();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isLockerOnly() {
        return this.mLockerOnly;
    }
}
