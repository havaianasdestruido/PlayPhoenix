package com.google.android.music.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Parcelable;
import android.support.v4.app.ActivityOptionsCompat;
import android.support.v4.app.SharedElementCallback;
import android.view.View;
import com.google.android.gsf.Gservices;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.sync.google.gcm.IntentUtils;

/* loaded from: classes2.dex */
public class SharedElementTransition {
    protected BaseActivity mBaseActivity;

    public static final void startActivity(Context context, Intent i, View view) {
        if ((view instanceof ShareableElement) && isTransitionEnabled(context)) {
            startActivityWithTransition(context, i, view);
        } else {
            context.startActivity(i);
        }
    }

    private static void startActivityWithTransition(Context context, Intent i, View view) {
        updateSnapshot(context);
        TransitionInfo transitionInfo = ((ShareableElement) view).getTransitionInfo();
        String sharedElementName = transitionInfo.getSharedElementName();
        IntentUtils.setParcelable(i, "transitionInfo", transitionInfo);
        context.startActivity(i, ActivityOptionsCompat.makeSceneTransitionAnimation((Activity) context, view, sharedElementName).toBundle());
    }

    private static boolean isTransitionEnabled(Context context) {
        return (Build.VERSION.SDK_INT >= 21) && Gservices.getBoolean(context.getContentResolver(), "music_enable_activity_transitions", true) && context.getResources().getBoolean(R.bool.enable_activity_transitions);
    }

    private static void updateSnapshot(Context context) {
        if (context instanceof BaseActivity) {
            ((BaseActivity) context).setExitSharedElementCallback(new SharedElementCallback() { // from class: com.google.android.music.ui.SharedElementTransition.1
                @Override // android.support.v4.app.SharedElementCallback
                public Parcelable onCaptureSharedElementSnapshot(View sharedElement, Matrix viewToGlobalMatrix, RectF screenBounds) {
                    ShareableElement shareableElement = (ShareableElement) sharedElement;
                    shareableElement.setSharedElementSnapshotInfo(viewToGlobalMatrix, screenBounds);
                    return super.onCaptureSharedElementSnapshot(shareableElement.getSnapshotElement(), viewToGlobalMatrix, screenBounds);
                }
            });
        }
    }

    public static SharedElementTransition createFromInfo(TransitionInfo info, BaseActivity a2, Document doc) {
        if (info.getTransitionType() == 0) {
            return new AlbumTransition(info, a2, doc);
        }
        throw new IllegalArgumentException("No valid transition type specified.");
    }

    public SharedElementTransition(TransitionInfo info, BaseActivity activity) {
        this.mBaseActivity = activity;
    }

    public void setup() {
    }

    public void destroy() {
        this.mBaseActivity = null;
    }
}
