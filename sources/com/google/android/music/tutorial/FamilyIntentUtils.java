package com.google.android.music.tutorial;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.signup.SignupPurchaseOfferDetailsTemplateJson;
import com.google.android.music.models.innerjam.elements.FinskyOffer;
import com.google.android.music.purchase.Finsky;
import com.google.android.music.utils.SystemUtils;

/* loaded from: classes2.dex */
public class FamilyIntentUtils {
    public static void launchFamilyCreation(Activity activity, String accountName) {
        if (TextUtils.isEmpty(accountName)) {
            Log.e("FamilyIntentUtils", "No account is selected to create family");
            return;
        }
        try {
            activity.startActivityForResult(getFamilyCreationIntent(accountName), 10);
        } catch (ActivityNotFoundException e) {
            Log.e("FamilyIntentUtils", "Error starting Unicorn activity", e);
        }
    }

    public static void appendAppIdExtraToIntent(Intent intent, final Context context) {
        intent.putExtra("family_app_id", ((long) SystemUtils.getPhoneskyVersionCode(context)) >= 80680000 ? "pfm" : "music.and");
    }

    public static boolean startFamilyOnboarding(Activity activity, String accountName, SignupPurchaseOfferDetailsTemplateJson purchaseOffer) {
        return startFamilyOnboarding(activity, accountName, FinskyOffer.fromSignupPurchaseOfferDetailsTemplateJson(purchaseOffer));
    }

    public static boolean startFamilyOnboarding(Activity activity, String accountName, FinskyOffer purchaseOffer) {
        if (TextUtils.isEmpty(accountName)) {
            Log.e("FamilyIntentUtils", "No account is selected to create family");
            return false;
        } else if (activity.getPackageManager().resolveActivity(new Intent("com.google.android.gms.family.v2.CREATE"), 0) == null) {
            Log.e("FamilyIntentUtils", "Cannot resolve: com.google.android.gms.family.v2.CREATE");
            return false;
        } else {
            try {
                activity.startActivityForResult(getFamilyOnboardingIntent(accountName, purchaseOffer), 11);
                return true;
            } catch (ActivityNotFoundException e) {
                Log.e("FamilyIntentUtils", "Error starting Family On-boarding flow", e);
                return false;
            }
        }
    }

    public static Intent getFamilyOnboardingIntent(String accountName, FinskyOffer offer) {
        Intent intent = new Intent("com.google.android.finsky.family.SETUP");
        intent.putExtra("purchase_intent", Finsky.getSubscriptionPurchaseIntent(offer, accountName));
        intent.putExtra("family_app_id", "pfm");
        intent.putExtra("accountName", accountName);
        return intent;
    }

    private static Intent getFamilyCreationIntent(String accountName) {
        return new Intent("com.google.android.gms.kids.familymanagement.CREATE").putExtra("appId", "music.and").putExtra("accountName", accountName);
    }
}
