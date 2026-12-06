package com.google.android.music.ui.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.TaskStackBuilder;
import android.util.Log;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.ui.HomeActivity;
import com.google.android.music.ui.RecentActivity;
import com.google.android.music.ui.playback.PlaybackUtils;
import java.util.EnumSet;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class ShortcutTrampolineActivity extends Activity {

    /* loaded from: classes2.dex */
    public enum StaticShortcut {
        START_IFL("com.google.android.music.shortcuts.START_IFL", "music-ifl"),
        RECENT_ACTIVITY("com.google.android.music.shortcuts.RECENT_ACTIVITY", "music-recents"),
        MY_LIBRARY("com.google.android.music.shortcuts.MY_LIBRARY", "music-mylibrary");
        
        public final String action;
        public final String id;

        StaticShortcut(String action, String id) {
            this.action = action;
            this.id = id;
        }

        public static StaticShortcut fromAction(String action) {
            Iterator it = EnumSet.allOf(StaticShortcut.class).iterator();
            while (it.hasNext()) {
                StaticShortcut staticShortcut = (StaticShortcut) it.next();
                if (staticShortcut.action.equals(action)) {
                    return staticShortcut;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        public String toString() {
            String str = this.id;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
            sb.append("StaticShortcut{id='");
            sb.append(str);
            sb.append('\'');
            sb.append('}');
            return sb.toString();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        StaticShortcut fromAction = StaticShortcut.fromAction(intent.getAction());
        if (fromAction == null) {
            String action = intent.getAction();
            StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 79);
            sb.append("ShortcutTrampolineActivity needs a valid action to launch, action given was '");
            sb.append(action);
            sb.append("'.");
            Log.e("MusicShortcuts", sb.toString());
            finish();
            return;
        }
        TaskStackBuilder create = TaskStackBuilder.create(this);
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$ui$navigation$ShortcutTrampolineActivity$StaticShortcut[fromAction.ordinal()];
        if (i == 1) {
            Intent createHomeScreenIntent = HomeActivity.createHomeScreenIntent(this, HomeActivity.Screen.MY_LIBRARY);
            createHomeScreenIntent.setPackage(getPackageName());
            create.addNextIntent(createHomeScreenIntent);
        } else if (i == 2) {
            Intent createHomeScreenIntent2 = HomeActivity.createHomeScreenIntent(this);
            createHomeScreenIntent2.setPackage(getPackageName());
            create.addNextIntent(createHomeScreenIntent2);
            create.addNextIntent(RecentActivity.newRecentActivityIntent(this));
        } else if (i == 3) {
            Intent createHomeScreenIntent3 = HomeActivity.createHomeScreenIntent(this);
            createHomeScreenIntent3.setPackage(getPackageName());
            create.addNextIntent(createHomeScreenIntent3);
            Intent iflStartIntentIfAvailable = PlaybackUtils.getIflStartIntentIfAvailable(this);
            if (iflStartIntentIfAvailable != null) {
                create.addNextIntent(iflStartIntentIfAvailable);
            } else {
                PlaybackClient.getInstance(this).shuffleAllSongsOnDevice();
            }
        }
        if (Build.VERSION.SDK_INT >= 25) {
            logShortcutActionTaken(this, fromAction);
        }
        create.startActivities();
        finish();
    }

    /* renamed from: com.google.android.music.ui.navigation.ShortcutTrampolineActivity$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$navigation$ShortcutTrampolineActivity$StaticShortcut;

        static {
            int[] iArr = new int[StaticShortcut.values().length];
            $SwitchMap$com$google$android$music$ui$navigation$ShortcutTrampolineActivity$StaticShortcut = iArr;
            try {
                iArr[StaticShortcut.MY_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$navigation$ShortcutTrampolineActivity$StaticShortcut[StaticShortcut.RECENT_ACTIVITY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$navigation$ShortcutTrampolineActivity$StaticShortcut[StaticShortcut.START_IFL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public static void logShortcutActionTaken(Context context, StaticShortcut shortcut) {
        ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        if (shortcutManager == null) {
            String valueOf = String.valueOf(shortcut);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 82);
            sb.append("unable to get a shortcut manager instance, usage of shortcut '");
            sb.append(valueOf);
            sb.append("' will not be logged");
            Log.w("MusicShortcuts", sb.toString());
            return;
        }
        shortcutManager.reportShortcutUsed(shortcut.id);
    }
}
