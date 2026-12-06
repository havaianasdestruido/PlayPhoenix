package com.google.android.music.ui.mrp;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.mediarouter.app.MediaRouteActionProvider;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class MusicMediaRouteActionProvider extends MediaRouteActionProvider {
    public MusicMediaRouteActionProvider(Context context) {
        super(getThemedContext(context));
        setDialogFactory(new MusicMediaRouteDialogFactory());
    }

    private static Context getThemedContext(Context context) {
        return new ContextThemeWrapper(context, R.style.MusicMediaRoutePickerTheme);
    }
}
