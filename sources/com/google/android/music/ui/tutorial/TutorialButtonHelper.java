package com.google.android.music.ui.tutorial;

import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.music.cloudclient.OffersResponseJson;
import com.google.android.music.cloudclient.signup.SignupLinkDetailsTemplateJson;
import com.google.android.music.utils.TypefaceUtil;
import java.util.List;

/* loaded from: classes2.dex */
public class TutorialButtonHelper {
    public static void setupButtonExtraText(TextView offerTextView, TextView extraOfferTextView, List<String> extraTextList) {
        String str;
        if (extraTextList == null || extraTextList.isEmpty()) {
            return;
        }
        String str2 = null;
        if (extraTextList.size() >= 2) {
            str2 = extraTextList.get(0);
            str = extraTextList.get(1);
        } else if (extraTextList.size() != 1) {
            str = null;
        } else {
            str2 = extraTextList.get(0);
            str = null;
        }
        if (!TextUtils.isEmpty(str2) && offerTextView != null) {
            offerTextView.setText(str2);
            offerTextView.setVisibility(0);
        }
        if (!TextUtils.isEmpty(str) && extraOfferTextView != null) {
            extraOfferTextView.setText(str);
            extraOfferTextView.setVisibility(0);
        }
    }

    public static void setupButton(TutorialActivity activity, Button button, OffersResponseJson offerResponse, SignupLinkDetailsTemplateJson templateJson) {
        if (button == null) {
            return;
        }
        if (templateJson == null || !templateJson.isValid()) {
            button.setVisibility(4);
            button.setClickable(false);
            return;
        }
        button.setTag(templateJson);
        TypefaceUtil.setMediumOrBold(button);
        button.setText(templateJson.mLinkDisplayDetails.mLinkText);
        button.setOnClickListener(new TemplateLinkClickHandler(activity, offerResponse));
    }
}
