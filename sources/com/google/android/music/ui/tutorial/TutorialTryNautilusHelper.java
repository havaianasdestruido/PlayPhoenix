package com.google.android.music.ui.tutorial;

import android.app.Activity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.settings.PrivacyPolicyLauncher;
import com.google.android.music.tutorial.SelectAccountTask;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.utils.HelpFeedbackUtil;

/* loaded from: classes2.dex */
public class TutorialTryNautilusHelper {
    public static void formatLegalText(final Activity activity, TextView termsOfService) {
        String string = activity.getString(R.string.tos_text);
        String string2 = activity.getString(R.string.privacy_policy_title);
        String string3 = activity.getString(R.string.pi_text);
        String string4 = activity.getString(R.string.tutorial_terms_of_service, new Object[]{string, string2, string3});
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string4);
        setupSpan(spannableStringBuilder, string4, string, new URLSpan(activity.getString(R.string.tutorial_terms_of_service_url)) { // from class: com.google.android.music.ui.tutorial.TutorialTryNautilusHelper.1
            @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
            public void onClick(View textView) {
                AppNavigation.openHelpLink(activity, getURL());
            }
        });
        final String seletectedAccountForDisplay = Factory.getMusicPreferences(activity).getSeletectedAccountForDisplay();
        final PrivacyPolicyLauncher privacyPolicyLauncher = new PrivacyPolicyLauncher();
        setupSpan(spannableStringBuilder, string4, string2, new ClickableSpan() { // from class: com.google.android.music.ui.tutorial.TutorialTryNautilusHelper.2
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                PrivacyPolicyLauncher.this.launch(activity, seletectedAccountForDisplay, 0);
            }
        });
        setupSpan(spannableStringBuilder, string4, string3, new ClickableSpan() { // from class: com.google.android.music.ui.tutorial.TutorialTryNautilusHelper.3
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                HelpFeedbackUtil.launchHelpFeedback(activity);
            }
        });
        termsOfService.setMovementMethod(LinkMovementMethod.getInstance());
        termsOfService.setText(spannableStringBuilder);
    }

    private static void setupSpan(SpannableStringBuilder sb, String fullText, String spanText, ClickableSpan clickableSpan) {
        int indexOf = fullText.indexOf(spanText);
        sb.setSpan(clickableSpan, indexOf, spanText.length() + indexOf, 33);
    }

    public static void onResult(TutorialActivity activity, int requestCode, int resultCode) {
        if (1 == requestCode) {
            if (resultCode != -1) {
                Log.w("MusicTutorial", "Purchase cancelled.");
            } else {
                TutorialUtils.activateNautilusAndFinishTutorial(activity);
            }
        } else if (2 == requestCode) {
            if (resultCode != -1) {
                Log.e("MusicTutorial", "enable nautilus error");
            } else {
                TutorialUtils.activateNautilusAndFinishTutorial(activity);
            }
        }
    }

    public static void finishChangingSelectedAccount(FragmentManager fm, SelectAccountTask.SelectAccountTaskFragment selectAccountFragment) {
        FragmentTransaction beginTransaction = fm.beginTransaction();
        SelectAccountTask.SelectAccountTaskFragment selectAccountTaskFragment = (SelectAccountTask.SelectAccountTaskFragment) fm.findFragmentByTag(SelectAccountTask.SelectAccountTaskFragment.FRAGMENT_TAG);
        if (selectAccountTaskFragment != null) {
            selectAccountTaskFragment.cancelOffersFetch();
            beginTransaction.remove(selectAccountTaskFragment);
        }
        beginTransaction.add(selectAccountFragment, SelectAccountTask.SelectAccountTaskFragment.FRAGMENT_TAG).commit();
    }
}
