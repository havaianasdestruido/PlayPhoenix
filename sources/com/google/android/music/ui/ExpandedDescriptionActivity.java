package com.google.android.music.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.ui.cardlib.ContainerMetadata;

/* loaded from: classes2.dex */
public class ExpandedDescriptionActivity extends BaseActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ContainerMetadata containerMetadata = (ContainerMetadata) IntentUtils.getParcelable(getIntent(), "containerMetadata");
        if (getContent() == null) {
            ExpandedDescriptionFragment expandedDescriptionFragment = new ExpandedDescriptionFragment();
            expandedDescriptionFragment.setArguments(ExpandedDescriptionFragment.createArguments(containerMetadata));
            replaceContent(expandedDescriptionFragment, false);
        }
    }

    public static final Intent buildStartIntent(Context context, ContainerMetadata metadata) {
        Intent intent = new Intent(context, ExpandedDescriptionActivity.class);
        IntentUtils.setParcelable(intent, "containerMetadata", metadata);
        return intent;
    }
}
