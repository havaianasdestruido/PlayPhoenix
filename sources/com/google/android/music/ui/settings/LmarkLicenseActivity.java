package com.google.android.music.ui.settings;

import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity;

/* loaded from: classes2.dex */
public class LmarkLicenseActivity extends LifecycleLoggedFragmentActivity {
    private LmarkDialogFragment dialogFragment;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LmarkDialogFragment newInstance = LmarkDialogFragment.newInstance();
        this.dialogFragment = newInstance;
        newInstance.show(getSupportFragmentManager(), "dialog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        LmarkDialogFragment lmarkDialogFragment = this.dialogFragment;
        if (lmarkDialogFragment != null) {
            lmarkDialogFragment.dismiss();
        }
        super.onDestroy();
    }

    /* loaded from: classes2.dex */
    public static class LmarkDialogFragment extends DialogFragment {
        static LmarkDialogFragment newInstance() {
            return new LmarkDialogFragment();
        }

        @Override // android.support.v4.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            return inflater.inflate(R.layout.lmark_dialog, (ViewGroup) null);
        }

        @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
        public void onDismiss(final DialogInterface dialog) {
            super.onDismiss(dialog);
            getActivity().finish();
        }
    }
}
