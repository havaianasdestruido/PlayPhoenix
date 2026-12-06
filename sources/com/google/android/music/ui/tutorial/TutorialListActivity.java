package com.google.android.music.ui.tutorial;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity;
import com.google.android.music.models.Coupon;
import com.google.android.music.preferences.MusicPreferences;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class TutorialListActivity extends LifecycleLoggedFragmentActivity {
    private boolean isDestroyed = false;
    private ListView mListView;
    private MusicPreferences mPrefs;
    protected MusicEventLogger mTracker;

    protected abstract int getContentViewId();

    protected abstract void onListItemClick(ListView l, View v, int position, long id);

    /* JADX INFO: Access modifiers changed from: protected */
    public MusicPreferences getPrefs() {
        return this.mPrefs;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        this.mTracker = Factory.getMusicEventLogger(this);
        this.mPrefs = MusicPreferences.getMusicPreferences(this, this);
        requestWindowFeature(1);
        configureListView();
    }

    private void configureListView() {
        setContentView(getContentViewId());
        ListView listView = (ListView) findViewById(16908298);
        this.mListView = listView;
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.google.android.music.ui.tutorial.TutorialListActivity.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                TutorialListActivity tutorialListActivity = TutorialListActivity.this;
                tutorialListActivity.onListItemClick(tutorialListActivity.mListView, view, position, id);
            }
        });
        this.mListView.setEmptyView(findViewById(16908292));
    }

    public ListView getListView() {
        return this.mListView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.isDestroyed = true;
        MusicPreferences.releaseMusicPreferences(this);
        this.mPrefs = null;
        super.onDestroy();
    }

    public boolean isActivityDestroyed() {
        return this.isDestroyed;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void openSelectAccountActivity(Coupon coupon) {
        TutorialUtils.openSelectAccountActivity(this, false, coupon);
    }
}
