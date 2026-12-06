package com.google.android.music.ui.mylibrary;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.appdatasearch.DocumentId;
import com.google.android.music.R;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.ui.TrackUsageActivity;
import com.google.android.music.ui.ads.BaseActivityBannerAdsView;

/* loaded from: classes2.dex */
public class RadioPageActivity extends TrackUsageActivity {
    @Override // com.google.android.music.ui.TrackUsageActivity, com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        if (getContent() == null) {
            replaceContent(RadioContainerFragment.newInstance(getIntent()), false);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.material_blue_grey_800));
        }
    }

    @Override // com.google.android.music.ui.TrackUsageActivity
    protected DocumentId getDocumentId() {
        return null;
    }

    public static void launchRadioPageActivityForMetajam(Activity activity, String metajamId, boolean fromLink, String linkTitleText, boolean autoplay) {
        MixDescriptor.Type typeFromMetajamId;
        if (TextUtils.isEmpty(metajamId) || (typeFromMetajamId = MusicContent.RadioStations.getTypeFromMetajamId(metajamId)) == null) {
            return;
        }
        activity.startActivity(getLaunchRadioPageActivityForSeedIntent(activity, typeFromMetajamId, metajamId, fromLink, linkTitleText, autoplay, true));
    }

    public static void launchRadioPageActivityForPlaylist(Activity activity, String shareToken, boolean fromLink, String linkTitleText, boolean autoplay) {
        if (TextUtils.isEmpty(shareToken)) {
            return;
        }
        activity.startActivity(getLaunchRadioPageActivityForSeedIntent(activity, MixDescriptor.Type.PLAYLIST_SEED, shareToken, fromLink, linkTitleText, autoplay, false));
    }

    public static Intent getLaunchRadioPageActivityForSeedIntent(Context context, MixDescriptor.Type type, String seedId, boolean fromLink, String linkTitleText, boolean autoPlay, boolean newTask) {
        Intent putExtra = new Intent(context, RadioPageActivity.class).putExtra("mixType", type.ordinal()).putExtra("seedRemoteId", seedId).putExtra("autoplay", autoPlay).putExtra("titleText", linkTitleText).putExtra("fromLink", fromLink);
        if (newTask) {
            putExtra.addFlags(268435456);
        }
        return putExtra;
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected void setBannerAdsForegroundState(BaseActivityBannerAdsView bannerAdsView) {
        if (this.mContentFragment instanceof RadioContainerFragment) {
            ((RadioContainerFragment) this.mContentFragment).setBannerAdsForegroundState(bannerAdsView);
        }
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected void setBannerAdsBackgroundState(BaseActivityBannerAdsView bannerAdsView) {
        if (this.mContentFragment instanceof RadioContainerFragment) {
            ((RadioContainerFragment) this.mContentFragment).setBannerAdsBackgroundState(bannerAdsView);
        }
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected boolean alwaysSupportsBannerAds() {
        return true;
    }
}
