package com.google.android.music.ui.songza;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.provider.contracts.SituationContract;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.ads.BaseActivityBannerAdsView;
import com.google.android.music.ui.common.ImmersiveModeUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class SituationActivity extends BaseActivity {
    private Document mParentSituationDoc;
    private Document mSituationDoc;

    public static void showSituation(Context context, String id, String title, String description, String wideArtUrl) {
        showSituation(context, id, title, description, wideArtUrl, false);
    }

    public static void showSituation(Context context, String id, String title, String description, String wideArtUrl, boolean newTask) {
        if (context == null || TextUtils.isEmpty(id)) {
            String valueOf = String.valueOf(context);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 84 + String.valueOf(id).length() + String.valueOf(title).length() + String.valueOf(description).length() + String.valueOf(wideArtUrl).length());
            sb.append("showSituation: Arguments to method: context=");
            sb.append(valueOf);
            sb.append(", id=");
            sb.append(id);
            sb.append(", title=");
            sb.append(title);
            sb.append(", description=");
            sb.append(description);
            sb.append(", wideArtUrl=");
            sb.append(wideArtUrl);
            Log.e("SituationActivity", sb.toString());
            Log.wtf("SituationActivity", "SituationActivity.showSituation: error in method, either context was null or ID was not provided. The user will not see anything as a result, as no activity will be started", new RuntimeException("Stack trace (for debugging purposes)"));
            return;
        }
        context.startActivity(getShowSituationIntent(context, createSituationDoc(id, title, description, wideArtUrl), null, newTask));
    }

    public static void showSituation(Context context, Document situationDoc, Document parentSituationDoc, boolean newTask) {
        if (context == null || TextUtils.isEmpty(situationDoc.getSituationId())) {
            String valueOf = String.valueOf(context);
            String situationId = situationDoc.getSituationId();
            String title = situationDoc.getTitle();
            String description = situationDoc.getDescription();
            String artUrl = situationDoc.getArtUrl();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 84 + String.valueOf(situationId).length() + String.valueOf(title).length() + String.valueOf(description).length() + String.valueOf(artUrl).length());
            sb.append("showSituation: Arguments to method: context=");
            sb.append(valueOf);
            sb.append(", id=");
            sb.append(situationId);
            sb.append(", title=");
            sb.append(title);
            sb.append(", description=");
            sb.append(description);
            sb.append(", wideArtUrl=");
            sb.append(artUrl);
            Log.e("SituationActivity", sb.toString());
            Log.wtf("SituationActivity", "SituationActivity.showSituation: error in method, either context was null or ID was not provided. The user will not see anything as a result, as no activity will be started", new RuntimeException("Stack trace (for debugging purposes)"));
            return;
        }
        context.startActivity(getShowSituationIntent(context, situationDoc, parentSituationDoc, newTask));
    }

    public static Document createSituationDoc(String id, String title, String description, String wideArtUrl) {
        Document document = new Document();
        document.setType(Document.Type.SITUATION);
        document.setSituationId(id);
        if (!TextUtils.isEmpty(title)) {
            document.setTitle(title);
        }
        if (!TextUtils.isEmpty(description)) {
            document.setDescription(description);
        }
        if (!TextUtils.isEmpty(wideArtUrl)) {
            document.setArtUrl(wideArtUrl);
        }
        return document;
    }

    public static Intent getShowSituationIntent(Context context, Document situationDoc, Document parentSituationDoc, boolean newTask) {
        Intent intent = new Intent(context, SituationActivity.class);
        IntentUtils.setParcelable(intent, "document", situationDoc);
        if (parentSituationDoc != null) {
            IntentUtils.setParcelable(intent, "parent_document", parentSituationDoc);
        }
        if (newTask) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    private void initFromIntentExtras() {
        Bundle extras = getIntent().getExtras();
        Preconditions.checkArgument(extras.containsKey("document"), "situation Document must be provided");
        this.mSituationDoc = (Document) IntentUtils.getParcelable(extras, "document");
        this.mParentSituationDoc = (Document) IntentUtils.getParcelable(extras, "parent_document");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        initFromIntentExtras();
        ImmersiveModeUtils.setupWindowInsetsListener(this);
        querySubsituationCount();
    }

    private void querySubsituationCount() {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.songza.SituationActivity.1
            volatile boolean mHasSubSituations;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mHasSubSituations = SituationContract.hasSubSituations(SituationActivity.this, SituationActivity.this.mSituationDoc.getSituationId());
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                SituationActivity.this.loadFragment(this.mHasSubSituations);
            }
        });
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected void setBannerAdsForegroundState(BaseActivityBannerAdsView bannerAdsView) {
        Document document = this.mParentSituationDoc;
        if (document == null) {
            document = this.mSituationDoc;
        }
        bannerAdsView.setSituationId(document.getSituationId());
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected void setBannerAdsBackgroundState(BaseActivityBannerAdsView bannerAdsView) {
        bannerAdsView.clearSituationId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadFragment(boolean hasSubSituations) {
        Fragment newInstance;
        if (isActivityDestroyed()) {
            return;
        }
        if (hasSubSituations) {
            newInstance = SubSituationsFragment.newInstance(this.mSituationDoc);
        } else {
            newInstance = SituationStationsFragment.newInstance(this.mSituationDoc, this.mParentSituationDoc);
        }
        replaceContent(newInstance, false);
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected boolean alwaysSupportsBannerAds() {
        return true;
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected boolean showShareMenuItem() {
        Document fragmentDocument = getFragmentDocument();
        if (fragmentDocument != null && fragmentDocument.isNautilus()) {
            return true;
        }
        return false;
    }
}
