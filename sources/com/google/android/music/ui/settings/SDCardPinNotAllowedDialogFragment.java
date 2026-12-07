package com.google.android.music.ui.settings;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.app.AlertDialog;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class SDCardPinNotAllowedDialogFragment extends DialogFragment {
    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(R.string.sdcard_removed_dialog_title);
        builder.setNeutralButton(R.string.alert_ok_button, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.settings.SDCardPinNotAllowedDialogFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SDCardPinNotAllowedDialogFragment.this.dismiss();
            }
        });
        builder.setMessage(R.string.sdcard_removed_dialog_message);
        AlertDialog create = builder.create();
        create.setCanceledOnTouchOutside(true);
        create.show();
        return create;
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        FragmentActivity activity = (FragmentActivity) getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
