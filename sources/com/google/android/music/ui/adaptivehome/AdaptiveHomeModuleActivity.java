package com.google.android.music.ui.adaptivehome;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.music.ui.BaseActivity;
import com.google.android.music.ui.common.ImmersiveModeUtils;

/* loaded from: classes2.dex */
public class AdaptiveHomeModuleActivity extends BaseActivity {
    public static void startActivity(Context context, String moduleToken, String version) {
        Intent intent = new Intent(context, AdaptiveHomeModuleActivity.class);
        intent.putExtra("moduleToken", moduleToken);
        intent.putExtra("adaptiveHomeVersion", version);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        ImmersiveModeUtils.setupWindowInsetsListener(this);
        String stringExtra = getIntent().getStringExtra("moduleToken");
        String stringExtra2 = getIntent().getStringExtra("adaptiveHomeVersion");
        if (getContent() == null) {
            replaceContent(AdaptiveHomeModuleFragment.newInstance(stringExtra, stringExtra2), false);
        }
    }

    @Override // com.google.android.music.ui.BaseActivity, android.app.Activity
    public void onActivityReenter(int resultCode, Intent data) {
        super.onActivityReenter(resultCode, data);
    }
}
