package com.google.android.music.ui.dialogs;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.support.v4.content.ContextCompat;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.purchase.Finsky;
import com.google.common.base.Preconditions;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;

/* loaded from: classes2.dex */
public class SubscriptionCancellationReasonsDialogFactory {
    private Activity mActivity;
    private int mPosition;

    public SubscriptionCancellationReasonsDialogFactory(Activity activity) {
        Preconditions.checkNotNull(activity, "Calling activity cannot be null.");
        this.mActivity = activity;
    }

    public void createDialog() {
        String[] stringArray = this.mActivity.getResources().getStringArray(R.array.subsCancellationReasons);
        final int length = stringArray.length - 1;
        AlertDialog.Builder builder = new AlertDialog.Builder(this.mActivity);
        builder.setTitle(R.string.cancel_nautilus_reasons_dialog_title).setSingleChoiceItems(stringArray, -1, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.SubscriptionCancellationReasonsDialogFactory.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                AlertDialog alertDialog = (AlertDialog) dialogInterface;
                ListView listView = alertDialog.getListView();
                SubscriptionCancellationReasonsDialogFactory.this.mPosition = listView.getCheckedItemPosition();
                Button button = alertDialog.getButton(-1);
                if (SubscriptionCancellationReasonsDialogFactory.this.mPosition == length) {
                    SubscriptionCancellationReasonsDialogFactory subscriptionCancellationReasonsDialogFactory = SubscriptionCancellationReasonsDialogFactory.this;
                    subscriptionCancellationReasonsDialogFactory.enableContinueButton(subscriptionCancellationReasonsDialogFactory.mActivity, button, false);
                    SubscriptionCancellationReasonsDialogFactory subscriptionCancellationReasonsDialogFactory2 = SubscriptionCancellationReasonsDialogFactory.this;
                    subscriptionCancellationReasonsDialogFactory2.launchOtherReasonDialog(subscriptionCancellationReasonsDialogFactory2.mActivity, alertDialog);
                    return;
                }
                SubscriptionCancellationReasonsDialogFactory subscriptionCancellationReasonsDialogFactory3 = SubscriptionCancellationReasonsDialogFactory.this;
                subscriptionCancellationReasonsDialogFactory3.enableContinueButton(subscriptionCancellationReasonsDialogFactory3.mActivity, button, true);
            }
        }).setNegativeButton(R.string.cancel_nautilus_reasons_dialog_dismiss, new DialogInterface.OnClickListener(this) { // from class: com.google.android.music.ui.dialogs.SubscriptionCancellationReasonsDialogFactory.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setPositiveButton(R.string.cancel_nautilus_reasons_dialog_continue, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.SubscriptionCancellationReasonsDialogFactory.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SubscriptionCancellationReasonsDialogFactory subscriptionCancellationReasonsDialogFactory = SubscriptionCancellationReasonsDialogFactory.this;
                subscriptionCancellationReasonsDialogFactory.logReason(subscriptionCancellationReasonsDialogFactory.mPosition, null);
                Finsky.startCancelNautilusActivity(SubscriptionCancellationReasonsDialogFactory.this.mActivity);
                dialogInterface.dismiss();
            }
        });
        AlertDialog create = builder.create();
        create.show();
        enableContinueButton(this.mActivity, create.getButton(-1), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchOtherReasonDialog(final Context context, final Dialog parent) {
        parent.hide();
        final View inflate = LayoutInflater.from(context).inflate(R.layout.cancel_nautilus_other_reason, (ViewGroup) null);
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.cancel_nautilus_other_reason_title).setNegativeButton(R.string.cancel_nautilus_other_reason_back, new DialogInterface.OnClickListener(this) { // from class: com.google.android.music.ui.dialogs.SubscriptionCancellationReasonsDialogFactory.5
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int i) {
                dialog.dismiss();
                parent.show();
            }
        }).setPositiveButton(R.string.cancel_nautilus_reasons_dialog_continue, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.SubscriptionCancellationReasonsDialogFactory.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int i) {
                SubscriptionCancellationReasonsDialogFactory subscriptionCancellationReasonsDialogFactory = SubscriptionCancellationReasonsDialogFactory.this;
                subscriptionCancellationReasonsDialogFactory.logReason(subscriptionCancellationReasonsDialogFactory.mPosition, ((EditText) inflate.findViewById(R.id.other_input)).getText().toString());
                Finsky.startCancelNautilusActivity(SubscriptionCancellationReasonsDialogFactory.this.mActivity);
                dialog.dismiss();
            }
        });
        builder.setView(inflate);
        final AlertDialog create = builder.create();
        EditText editText = (EditText) inflate.findViewById(R.id.other_input);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.google.android.music.ui.dialogs.SubscriptionCancellationReasonsDialogFactory.6
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    create.getWindow().setSoftInputMode(5);
                }
            }
        });
        final TextView textView = (TextView) inflate.findViewById(R.id.other_char_count);
        textView.setText(context.getResources().getString(R.string.cancel_nautilus_other_reason_char_count, 0, 300));
        editText.addTextChangedListener(new TextWatcher(this) { // from class: com.google.android.music.ui.dialogs.SubscriptionCancellationReasonsDialogFactory.7
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                textView.setText(context.getResources().getString(R.string.cancel_nautilus_other_reason_char_count, Integer.valueOf(s.length()), 300));
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }
        });
        create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableContinueButton(final Context context, final Button button, boolean enabled) {
        button.setEnabled(enabled);
        button.setTextColor(ContextCompat.getColor(context, enabled ? R.color.app_color_primary : R.color.cancel_nautilus_dialog_disabled_button_color));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logReason(final int reason, final String otherReason) {
        Factory.getMusicEventLogger(this.mActivity).logSubscriptionCancellationReason(getLoggingResonse(reason), otherReason);
    }

    public static PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason getLoggingResonse(int reason) {
        switch (reason) {
            case 0:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.WANT_TO_SAVE_MONEY;
            case 1:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.CANT_FIND_LIKED_MUSIC;
            case 2:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.CANT_FIND_FEATURES;
            case 3:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.EXPERIENCE_TECHNICAL_ISSUES;
            case 4:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.FREE_VERSION_ENOUGH;
            case 5:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.HAVE_FAMILY_SUBSCRIPTION;
            case 6:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.SWITCHING_TO_ANOTHER_APP;
            case 7:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.PURCHASED_BY_MISTAKE;
            case 8:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.OTHER;
            default:
                return PlayMusicLogClient.PlaylogMusicClientExtension.SignupEventInfo.SubscriptionCancellationInfo.CancellationReason.UNKNOWN_CANCELLATION_REASON;
        }
    }
}
