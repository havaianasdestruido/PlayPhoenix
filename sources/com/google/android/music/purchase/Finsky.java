package com.google.android.music.purchase;

import android.accounts.Account;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.cloudclient.signup.SignupPurchaseOfferDetailsTemplateJson;
import com.google.android.music.models.innerjam.elements.FinskyOffer;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.tutorial.FamilyIntentUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.SystemUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class Finsky {
    public static Uri getBuyAlbumUri(Context context, String albumCompactMetajamId, String trackCompactMetajamId) {
        Uri.Builder buildUpon = Uri.parse("https://play.google.com/store/music/").buildUpon();
        buildUpon.appendPath("album");
        buildUpon.appendQueryParameter("id", albumCompactMetajamId);
        if (trackCompactMetajamId != null) {
            buildUpon.appendQueryParameter("pcampaignid", "android_music_buy_track");
            String valueOf = String.valueOf(trackCompactMetajamId);
            buildUpon.appendQueryParameter("tid", valueOf.length() != 0 ? "song-".concat(valueOf) : new String("song-"));
        } else {
            buildUpon.appendQueryParameter("pcampaignid", "android_music_buy_album");
        }
        return buildUpon.build();
    }

    private static Uri getManageSubscriptionsUri() {
        Uri.Builder buildUpon = Uri.parse("https://play.google.com/store/account").buildUpon();
        buildUpon.appendPath("subscriptions");
        return buildUpon.build();
    }

    private static Intent makeDirectPurchaseIntent(MusicPreferences prefs) {
        Intent intent = new Intent("com.android.vending.billing.PURCHASE");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setPackage("com.android.vending");
        intent.putExtra("backend", 2);
        intent.putExtra("offer_type", 1);
        Account syncAccount = prefs.getSyncAccount();
        if (syncAccount != null) {
            intent.putExtra("authAccount", syncAccount.name);
        }
        return intent;
    }

    public static boolean isDirectPurchaseAvailable(Context context, MusicPreferences prefs) {
        return context.getPackageManager().resolveActivity(makeDirectPurchaseIntent(prefs), 0) != null;
    }

    public static boolean doesSupportNautilusCancelation(Context context, MusicPreferences prefs) {
        return SystemUtils.getPhoneskyVersionCode(context) > 80210000 && isDirectPurchaseAvailable(context, prefs);
    }

    public static boolean startSubscriptionActivityForResult(Activity activity, MusicPreferences prefs, int requestCode, SignupPurchaseOfferDetailsTemplateJson offer) {
        return startSubscriptionActivityForResult(activity, prefs, requestCode, FinskyOffer.fromSignupPurchaseOfferDetailsTemplateJson(offer));
    }

    public static boolean startSubscriptionActivityForResult(Activity activity, MusicPreferences prefs, int requestCode, FinskyOffer offer) {
        try {
            activity.startActivityForResult(getSubscriptionPurchaseIntent(offer, prefs.getSeletectedAccountForDisplay()), requestCode);
            return true;
        } catch (ActivityNotFoundException e) {
            Log.e("MusicFinsky", "Error starting purchase activity", e);
            return false;
        }
    }

    public static Intent getSubscriptionPurchaseIntent(FinskyOffer offer, String accountName) {
        Intent intent = new Intent("com.android.vending.billing.PURCHASE");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setPackage("com.android.vending");
        intent.putExtra("backend", 2);
        intent.putExtra("offer_type", offer.getOfferType());
        intent.putExtra("document_type", offer.getDocType());
        intent.putExtra("backend_docid", offer.getBackendDocId());
        intent.putExtra("full_docid", offer.getFullDocId());
        intent.putExtra("offer_id", offer.getOfferId());
        intent.putExtra("authAccount", accountName);
        return intent;
    }

    public static boolean startUpdateAppActivity(Activity activity) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.addFlags(32768);
            intent.addFlags(524288);
            intent.setData(Uri.parse("https://market.android.com/details?id=com.google.android.music&rdid=com.google.android.music&rdot=1"));
            intent.setPackage("com.android.vending");
            activity.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            return false;
        }
    }

    public static void startCancelNautilusActivity(Context context) {
        startFinskyHomer(context, getManageSubscriptionsUri().toString(), Factory.getMusicPreferences(context).getStreamingAccount());
    }

    public static void startBuyTrackActivity(Context context, String trackMetajamId, String albumMetajamId) {
        Intent intent = new Intent("android.intent.action.VIEW", getBuyAlbumUri(context, albumMetajamId, trackMetajamId));
        intent.setPackage("com.android.vending");
        context.startActivity(intent);
    }

    public static void startFinskyHomer(Context context, String url, Account account) {
        if (TextUtils.isEmpty(url)) {
            url = "https://play.google.com/store/account";
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            FamilyIntentUtils.appendAppIdExtraToIntent(intent, context);
            if (account != null) {
                intent.putExtra("authAccount", account.name);
            }
            intent.setPackage("com.android.vending");
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(context, context.getString(R.string.upgrade_play_store_msg), 0).show();
        }
    }

    public static boolean canLaunchManageFopDialog(Context context) {
        Preconditions.checkNotNull(context);
        return ConfigUtils.isManageFopInSettingsEnabled() && ConfigUtils.getManageFopBackendId() >= 0 && ConfigUtils.getManageFopDocumentType() >= 0 && !TextUtils.isEmpty(ConfigUtils.getManageFopBackendDocumentId()) && Factory.getMusicPreferences(context).getSyncAccount() != null && context.getPackageManager().resolveActivity(getManageFopIntent(context), 65536) != null;
    }

    public static Intent getManageFopIntent(Context context) {
        Preconditions.checkNotNull(context);
        Intent intent = new Intent();
        intent.setAction("com.android.vending.billing.CHANGE_SUBSCRIPTION_INSTRUMENT");
        intent.setPackage("com.android.vending");
        Account syncAccount = Factory.getMusicPreferences(context).getSyncAccount();
        if (syncAccount == null) {
            Log.e("MusicFinsky", "no account selected");
            return null;
        }
        intent.putExtra("authAccount", syncAccount.name);
        intent.putExtra("backend_docid", ConfigUtils.getManageFopBackendDocumentId());
        intent.putExtra("backend", ConfigUtils.getManageFopBackendId());
        intent.putExtra("document_type", ConfigUtils.getManageFopDocumentType());
        return intent;
    }
}
