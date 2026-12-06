package com.google.android.music.ui.settings;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.app.FragmentManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.download.keepon.KeeponSchedulingService;
import com.google.android.music.ui.BaseActivity;

/* loaded from: classes2.dex */
public class DownloadContainerActivity extends BaseActivity {
    private ServiceConnection mKeeponSchedulingServiceConnection;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle(getResources().getString(R.string.manage_downloads_title));
        replaceContent(new ManageDownloadsFragment(), false, "download_fragment");
        if (!Feature.get().isKeeponV2Enabled(this)) {
            this.mKeeponSchedulingServiceConnection = new ServiceConnection(this) { // from class: com.google.android.music.ui.settings.DownloadContainerActivity.1
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName componentName) {
                }
            };
            bindService(new Intent(this, KeeponSchedulingService.class), this.mKeeponSchedulingServiceConnection, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ServiceConnection serviceConnection = this.mKeeponSchedulingServiceConnection;
        if (serviceConnection != null) {
            unbindService(serviceConnection);
            this.mKeeponSchedulingServiceConnection = null;
        }
        super.onDestroy();
    }

    @Override // com.google.android.music.ui.BaseActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentByTag("download_fragment") != null) {
            supportFragmentManager.findFragmentByTag("download_fragment").onCreateOptionsMenu(menu, menuInflater);
            return true;
        }
        return true;
    }

    @Override // com.google.android.music.ui.BaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentByTag("download_fragment") != null) {
            supportFragmentManager.findFragmentByTag("download_fragment").onPrepareOptionsMenu(menu);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.google.android.music.ui.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager.findFragmentByTag("download_fragment") != null) {
            supportFragmentManager.findFragmentByTag("download_fragment").onOptionsItemSelected(item);
        }
        return super.onOptionsItemSelected(item);
    }
}
