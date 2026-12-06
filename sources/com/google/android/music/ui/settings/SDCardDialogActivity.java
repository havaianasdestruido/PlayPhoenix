package com.google.android.music.ui.settings;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import com.google.android.gsf.Gservices;
import com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity;

/* loaded from: classes2.dex */
public class SDCardDialogActivity extends LifecycleLoggedFragmentActivity {
    public static final String DIALOG_SELECTION = String.valueOf(SDCardDialogActivity.class.getName()).concat(".SelectionDialog");
    public static final String DIALOG_PIN_FAILURE = String.valueOf(SDCardDialogActivity.class.getName()).concat(".PinFailureDialog");

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        DialogFragment dialogFragment;
        super.onCreate(savedState);
        if (!Gservices.getBoolean(getContentResolver(), "music_enable_secondary_sdcards", true)) {
            finish();
            return;
        }
        String action = getIntent().getAction();
        if (action.equals(DIALOG_SELECTION)) {
            dialogFragment = new SDCardSelectorFragment();
        } else if (!action.equals(DIALOG_PIN_FAILURE)) {
            dialogFragment = null;
        } else {
            dialogFragment = new SDCardPinNotAllowedDialogFragment();
        }
        if (dialogFragment != null) {
            dialogFragment.show(getSupportFragmentManager(), (String) null);
        } else {
            finish();
        }
    }

    public static void showSelectionDialog(Context context) {
        Intent intent = new Intent(context, SDCardDialogActivity.class);
        intent.setAction(DIALOG_SELECTION);
        context.startActivity(intent);
    }

    public static void showPinFailureDialog(Context context) {
        Intent intent = new Intent(context, SDCardDialogActivity.class);
        intent.setAction(DIALOG_PIN_FAILURE);
        intent.setFlags(276824064);
        context.startActivity(intent);
    }
}
