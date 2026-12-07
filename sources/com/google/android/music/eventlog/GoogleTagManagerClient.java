package com.google.android.music.eventlog;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.Service;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class GoogleTagManagerClient {
    private final MessengerServiceHelper<Bundle> mMessengerServiceHelper;

    public GoogleTagManagerClient(Context context) {
        this(new DefaultMessengerServiceHelper(context));
    }

    /* loaded from: classes2.dex */
    private static class DefaultMessengerServiceHelper extends MessengerServiceHelper<Bundle> {
        public DefaultMessengerServiceHelper(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.eventlog.MessengerServiceHelper
        public void populateMessage(Message message, Bundle event) {
            message.what = 1;
            message.setData(event);
        }

        @Override // com.google.android.music.eventlog.MessengerServiceHelper
        protected Class<? extends Service> getTargetService() {
            return GoogleTagManagerService.class;
        }
    }

    GoogleTagManagerClient(MessengerServiceHelper<Bundle> messengerServiceHelper) {
        this.mMessengerServiceHelper = messengerServiceHelper;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void logEvent(final String eventKey, Object... keyValuePairs) {
        Bundle bundle = new Bundle();
        bundle.putString("com.google.android.music.eventlog.event_key", eventKey);
        mapObjectsToBundle(bundle, keyValuePairs);
        this.mMessengerServiceHelper.sendToMessengerService(bundle);
    }

    private static void mapObjectsToBundle(final Bundle data, Object... keyValuePairs) {
        if (keyValuePairs != null) {
            if (keyValuePairs.length % 2 != 0) {
                String valueOf = String.valueOf(Arrays.toString(keyValuePairs));
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Expected an even number for key/value pairs: ".concat(valueOf) : new String("Expected an even number for key/value pairs: "));
            }
            for (int i = 0; i < keyValuePairs.length; i += 2) {
                String str = (String) keyValuePairs[i];
                if (!TextUtils.isEmpty(str)) {
                    Object obj = keyValuePairs[i + 1];
                    if ("container_type".equals(str) || "section".equals(str) || "storage".equals(str)) {
                        data.putInt(str, getIntValue(str, obj).getNumber());
                    } else {
                        data.putString(str, obj == null ? null : obj.toString());
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType getIntValue(final java.lang.String r2, final java.lang.Object r3) {
        /*
            if (r3 == 0) goto L45
            r0 = r3
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.ClassCastException -> Lf
            int r0 = r0.intValue()     // Catch: java.lang.ClassCastException -> Lf
            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient$PlaylogMusicClientExtension$Container$ContainerType r3 = com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.forNumber(r0)     // Catch: java.lang.ClassCastException -> Lf
            goto L46
        Lf:
            r0 = move-exception
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r0 = r0.length()
            int r0 = r0 + 49
            java.lang.String r1 = java.lang.String.valueOf(r3)
            int r1 = r1.length()
            int r0 = r0 + r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "Expected integer for key "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", but instead got value="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r0 = "MusicGTMClient"
            android.util.Log.w(r0, r3)
        L45:
            r3 = 0
        L46:
            if (r3 != 0) goto L4c
            com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient$PlaylogMusicClientExtension$Container$ContainerType r3 = getDefaultIntForKey(r2)
        L4c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.eventlog.GoogleTagManagerClient.getIntValue(java.lang.String, java.lang.Object):com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient$PlaylogMusicClientExtension$Container$ContainerType");
    }

    private static PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType getDefaultIntForKey(final String key) {
        if ("container_type".equals(key)) {
            return PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.UNKNOWN_CONTAINER_TYPE;
        }
        if ("section".equals(key)) {
            return PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.UNKNOWN_CONTAINER_TYPE;
        }
        if ("storage".equals(key)) {
            return PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.UNKNOWN_CONTAINER_TYPE;
        }
        return PlayMusicLogClient.PlaylogMusicClientExtension.Container.ContainerType.UNKNOWN_CONTAINER_TYPE;
    }

    public void destroy() {
        this.mMessengerServiceHelper.destroy();
    }
}
