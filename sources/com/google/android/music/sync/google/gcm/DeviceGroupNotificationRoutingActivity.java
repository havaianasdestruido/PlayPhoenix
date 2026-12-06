package com.google.android.music.sync.google.gcm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity;

/* loaded from: classes2.dex */
public class DeviceGroupNotificationRoutingActivity extends LifecycleLoggedAppCompatActivity {
    @Override // com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        NotificationDetails notificationDetails = (NotificationDetails) IntentUtils.getParcelable(intent, "notification-details");
        if (notificationDetails == null) {
            Log.e("DeviceGroupRouting", "Intent did not have a NotificationDetails");
            finish();
        }
        String action = intent.getAction();
        char c = 65535;
        int hashCode = action.hashCode();
        if (hashCode != -20909890) {
            if (hashCode == 861685421 && action.equals("com.google.android.music.DEVICE_GROUP_NOTIFICATION_ROUTER_CLICK")) {
                c = 0;
            }
        } else if (action.equals("com.google.android.music.DEVICE_GROUP_NOTIFICATION_ROUTER_SETTINGS")) {
            c = 1;
        }
        if (c == 0) {
            sendBroadcast(DeviceGroupNotificationBroadcastReceiver.newNotificationClickedIntent(this, notificationDetails));
        } else if (c != 1) {
            String valueOf = String.valueOf(action);
            Log.e("DeviceGroupRouting", valueOf.length() != 0 ? "Unsupported routing action: ".concat(valueOf) : new String("Unsupported routing action: "));
        } else {
            sendBroadcast(DeviceGroupNotificationBroadcastReceiver.newNotificationSettingsIntent(this, notificationDetails));
        }
        finish();
    }

    public static Intent newClickIntent(Context context, NotificationDetails notificationDetails) {
        Intent intent = new Intent(context, DeviceGroupNotificationRoutingActivity.class);
        intent.setAction("com.google.android.music.DEVICE_GROUP_NOTIFICATION_ROUTER_CLICK");
        IntentUtils.setParcelable(intent, "notification-details", notificationDetails);
        return intent;
    }

    public static Intent newSettingsIntent(Context context, NotificationDetails notificationDetails) {
        Intent intent = new Intent(context, DeviceGroupNotificationRoutingActivity.class);
        intent.setAction("com.google.android.music.DEVICE_GROUP_NOTIFICATION_ROUTER_SETTINGS");
        IntentUtils.setParcelable(intent, "notification-details", notificationDetails);
        return intent;
    }
}
