package com.google.android.music.ui.tutorial;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.OffersResponseJson;
import com.google.android.music.cloudclient.signup.SignupLinkDetailsTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferErrorTemplateJson;
import com.google.android.music.cloudclient.signup.SignupOfferTemplateJson;
import com.google.android.music.log.Log;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class SignupOfferErrorTemplateFragment extends DialogFragment {
    private String mErrorMsg = "";
    private OffersResponseJson mOfferResponse;
    private SignupOfferErrorTemplateJson mSignupOfferErrorTemplate;
    private String mTemplateId;

    public static SignupOfferErrorTemplateFragment createInstance(OffersResponseJson offersResponseJson, String offerTemplateId) {
        SignupOfferErrorTemplateFragment signupOfferErrorTemplateFragment = new SignupOfferErrorTemplateFragment();
        Bundle bundle = new Bundle();
        bundle.putString("offerResponse", LegacyJsonUtils.toJsonString(offersResponseJson));
        bundle.putString("templateId", offerTemplateId);
        signupOfferErrorTemplateFragment.setArguments(bundle);
        return signupOfferErrorTemplateFragment;
    }

    private void initFromArgs(Bundle args) {
        Preconditions.checkNotNull(args, "arguments must not be null");
        Preconditions.checkArgument(args.containsKey("offerResponse"), "args must contain offer response");
        try {
            this.mOfferResponse = (OffersResponseJson) LegacyJsonUtils.parseFromJsonString(OffersResponseJson.class, args.getString("offerResponse"));
            String string = args.getString("templateId");
            this.mTemplateId = string;
            SignupOfferTemplateJson signupOfferByTemplateId = this.mOfferResponse.getSignupOfferByTemplateId(string);
            if (signupOfferByTemplateId == null || !signupOfferByTemplateId.isValid() || signupOfferByTemplateId.mType != 5) {
                Log.e("ErrorTemplateFragment", "OfferResponse does not contain a valid error template");
                dismiss();
            } else {
                this.mSignupOfferErrorTemplate = signupOfferByTemplateId.mSignupOffer.mSignupOfferErrorTemplateJson;
            }
            List<String> list = this.mSignupOfferErrorTemplate.errorMessages;
            StringBuilder sb = new StringBuilder();
            if (list != null && !list.isEmpty()) {
                for (String str : list) {
                    sb.append(str);
                }
            }
            this.mErrorMsg = sb.toString();
        } catch (IOException e) {
            Log.e("ErrorTemplateFragment", "Failure to parse offers json", e);
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initFromArgs(getArguments());
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Preconditions.checkNotNull(this.mSignupOfferErrorTemplate);
        Preconditions.checkNotNull(this.mTemplateId);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(this.mErrorMsg);
        SignupLinkDetailsTemplateJson signupLinkDetailsTemplateJson = this.mSignupOfferErrorTemplate.linkDetails_action;
        if (isValidLinkDetails(signupLinkDetailsTemplateJson)) {
            builder.setPositiveButton(signupLinkDetailsTemplateJson.mLinkDisplayDetails.mLinkText, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.tutorial.SignupOfferErrorTemplateFragment.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    new TemplateLinkClickHandler((TutorialActivity) SignupOfferErrorTemplateFragment.this.getActivity(), SignupOfferErrorTemplateFragment.this.mOfferResponse, SignupOfferErrorTemplateFragment.this.mTemplateId);
                }
            });
        }
        SignupLinkDetailsTemplateJson signupLinkDetailsTemplateJson2 = this.mSignupOfferErrorTemplate.linkDetails_cancel;
        if (isValidLinkDetails(signupLinkDetailsTemplateJson2)) {
            builder.setNegativeButton(signupLinkDetailsTemplateJson2.mLinkDisplayDetails.mLinkText, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.tutorial.SignupOfferErrorTemplateFragment.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    SignupOfferErrorTemplateFragment.this.dismiss();
                }
            });
        }
        AlertDialog create = builder.create();
        create.show();
        AlertDialog alertDialog = create;
        alertDialog.getButton(-1).setTag(signupLinkDetailsTemplateJson);
        alertDialog.getButton(-2).setTag(signupLinkDetailsTemplateJson2);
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

    private boolean isValidLinkDetails(SignupLinkDetailsTemplateJson linkDetails) {
        return (linkDetails == null || linkDetails.mLinkDisplayDetails == null || TextUtils.isEmpty(linkDetails.mLinkDisplayDetails.mLinkText)) ? false : true;
    }
}
