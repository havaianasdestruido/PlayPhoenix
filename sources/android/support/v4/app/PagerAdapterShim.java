package android.support.v4.app;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;

/* loaded from: classes.dex */
public abstract class PagerAdapterShim extends PagerAdapter {
    protected static Bundle getFragmentSavedFragmentState(Fragment fragment) {
        return fragment.mSavedFragmentState;
    }

    protected static Bundle getSavedStateInternalState(Fragment.SavedState savedState) {
        return savedState.mState;
    }
}
