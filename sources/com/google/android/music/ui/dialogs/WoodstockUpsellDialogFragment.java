package com.google.android.music.ui.dialogs;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v7.app.AlertDialog;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.tutorial.TutorialUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class WoodstockUpsellDialogFragment extends DialogFragment {
    public static final String TAG = WoodstockUpsellDialogFragment.class.getSimpleName();
    private BaseActivity mParentActivity;

    public static WoodstockUpsellDialogFragment newInstance(String upsellMessage, String upsellPositiveCta, int upsellNegativeId, SignupNavigationContext signupNavigationContext) {
        Bundle bundle = new Bundle();
        bundle.putString("upsellMessage", upsellMessage);
        bundle.putString("upsellPositive", upsellPositiveCta);
        bundle.putInt("upsellNegativeId", upsellNegativeId);
        bundle.putSerializable("signupNavigationContext", signupNavigationContext);
        WoodstockUpsellDialogFragment woodstockUpsellDialogFragment = new WoodstockUpsellDialogFragment();
        woodstockUpsellDialogFragment.setArguments(bundle);
        return woodstockUpsellDialogFragment;
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof BaseActivity) {
            this.mParentActivity = (BaseActivity) activity;
            return;
        }
        throw new IllegalArgumentException("This dialog can only be attached to a BaseActivity derivative");
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Bundle arguments = getArguments();
        Preconditions.checkNotNull(arguments);
        Preconditions.checkState(arguments.containsKey("upsellMessage"));
        Preconditions.checkState(arguments.containsKey("upsellPositive"));
        Preconditions.checkState(arguments.containsKey("upsellNegativeId"));
        Preconditions.checkState(arguments.containsKey("signupNavigationContext"));
        return new AlertDialog.Builder(getActivity()).setMessage(arguments.getString("upsellMessage")).setPositiveButton(arguments.getString("upsellPositive"), new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.dialogs.WoodstockUpsellDialogFragment.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                TutorialUtils.launchUpsell((Activity) WoodstockUpsellDialogFragment.this.mParentActivity, WoodstockUpsellDialogFragment.getSignupNavigationContextFromArgs(arguments), false);
            }
        }).setNegativeButton(arguments.getInt("upsellNegativeId"), (DialogInterface.OnClickListener) null).create();
    }

    static SignupNavigationContext getSignupNavigationContextFromArgs(Bundle args) {
        SignupNavigationContext signupNavigationContext = (SignupNavigationContext) args.getSerializable("signupNavigationContext");
        if (signupNavigationContext == null) {
            throw new IllegalStateException("Signup navigation context was not set correctly.");
        }
        return signupNavigationContext;
    }
}
