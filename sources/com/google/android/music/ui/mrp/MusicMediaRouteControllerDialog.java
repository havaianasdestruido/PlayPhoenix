package com.google.android.music.ui.mrp;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.mediarouter.app.MediaRouteControllerDialog;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.R;
import com.google.android.music.utils.MediaRouterWrapper;

/* loaded from: classes2.dex */
public class MusicMediaRouteControllerDialog extends MediaRouteControllerDialog {
    private static final boolean LOGV = Log.isLoggable("MusicCast", 2);
    private static final int BUTTON_MR_CLOSE = R.id.mr_close;

    public MusicMediaRouteControllerDialog(Context context) {
        super(context, R.style.MusicDialogTheme);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.mediarouter.app.MediaRouteControllerDialog, android.support.v7.app.AlertDialog, android.support.v7.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.google.android.music.ui.mrp.MusicMediaRouteControllerDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int i;
                int id = v.getId();
                if (id == 16908313 || id == 16908314) {
                    if (MusicMediaRouteControllerDialog.LOGV) {
                        com.google.android.music.log.Log.d("MediaRouteManager", "Stop or Disconnect button clicked. ");
                    }
                    MediaRouter mediaRouter = MediaRouterWrapper.getInstance().getMediaRouter(MusicMediaRouteControllerDialog.this.getContext());
                    if (mediaRouter != null) {
                        if (id == 16908313) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        mediaRouter.unselect(i);
                    }
                    MusicMediaRouteControllerDialog.this.dismiss();
                } else if (id == MusicMediaRouteControllerDialog.BUTTON_MR_CLOSE) {
                    if (MusicMediaRouteControllerDialog.LOGV) {
                        com.google.android.music.log.Log.d("MediaRouteManager", "Close button clicked. ");
                    }
                    MusicMediaRouteControllerDialog.this.dismiss();
                }
            }
        };
        setOnClickListener(findViewById(16908313), onClickListener);
        setOnClickListener(findViewById(16908314), onClickListener);
        setOnClickListener(findViewById(BUTTON_MR_CLOSE), onClickListener);
    }

    private void setOnClickListener(View view, View.OnClickListener listener) {
        if (view != null && listener != null) {
            view.setOnClickListener(listener);
        }
    }
}
