package com.google.android.music.ui.utils;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import com.google.android.music.Factory;
import com.google.android.music.document.Document;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.dialogs.SubscriptionUpsellDialogFragment;
import com.google.android.music.ui.dialogs.WoodstockRadioDialogFragment;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class UpsellDialogUtils {
    public static void showUpsellDialogForTracks(Document document, Context context) {
        showUpsellDialogForTracks(document, context, getDefaultSignupNavigationContext(document));
    }

    public static void showUpsellDialogForTracks(Document document, Context context, SignupNavigationContext signupNavigationContext) {
        Preconditions.checkArgument(document.getType() == Document.Type.TRACK);
        showUpsellDialog(document, context, signupNavigationContext);
    }

    public static void showUpsellDialogForAlbums(Document document, Context context) {
        showUpsellDialogForAlbums(document, context, getDefaultSignupNavigationContext(document));
    }

    public static void showUpsellDialogForAlbums(Document document, Context context, SignupNavigationContext signupNavigationContext) {
        Preconditions.checkArgument(document.getType() == Document.Type.ALBUM);
        showUpsellDialog(document, context, signupNavigationContext);
    }

    public static void showUpsellDialogForArtists(Document document, Context context) {
        showUpsellDialogForArtists(document, context, getDefaultSignupNavigationContext(document));
    }

    public static void showUpsellDialogForArtists(Document document, Context context, SignupNavigationContext signupNavigationContext) {
        Preconditions.checkArgument(document.getType() == Document.Type.ARTIST);
        showUpsellDialog(document, context, signupNavigationContext);
    }

    public static void showUpsellDialogForPlaylists(Document document, Context context) {
        showUpsellDialogForPlaylists(document, context, getDefaultSignupNavigationContext(document));
    }

    public static void showUpsellDialogForPlaylists(Document document, Context context, SignupNavigationContext signupNavigationContext) {
        Preconditions.checkArgument(document.getType() == Document.Type.PLAYLIST);
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (!Factory.getMusicPreferences(context).isNautilusEnabled()) {
            FragmentUtils.addFragment(fragmentActivity, SubscriptionUpsellDialogFragment.newInstance(document.getTitle(), 2, signupNavigationContext), null);
        }
    }

    public static void showUpsellDialog(Document document, Context context, SignupNavigationContext signupNavigationContext) {
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        MusicPreferences musicPreferences = Factory.getMusicPreferences(context);
        if (musicPreferences.isWoodstockEnabled()) {
            FragmentUtils.addFragment(fragmentActivity, WoodstockRadioDialogFragment.newInstance(document), null);
        } else if (!musicPreferences.isNautilusEnabled()) {
            FragmentUtils.addFragment(fragmentActivity, SubscriptionUpsellDialogFragment.newInstance(document.getTitle(), 2, signupNavigationContext), null);
        }
    }

    static SignupNavigationContext getDefaultSignupNavigationContext(Document document) {
        if (document.isRemoteSearchResult()) {
            return SignupNavigationContext.UPSELL_SEARCH_RESULT;
        }
        return SignupNavigationContext.UPSELL_DIALOG;
    }
}
