package com.google.android.music.sync.google.gcm;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.iid.InstanceID;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.http.MusicHttpClient;
import com.google.android.music.sync.google.MusicAuthInfo;
import com.google.android.music.utils.DebugUtils;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.StringEntity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class GcmRegistrationHandler {
    private final Context mContext;
    private final GcmPreferences mGcmPreferences;
    private final MusicHttpClient mHttpClient;
    private final InstanceID mInstanceID;
    private final MusicAuthInfo mMusicAuth;
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.NOTIFICATIONS);
    static final Uri BASE_GROUP_URI = Uri.parse("https://android.googleapis.com/gcm/groups");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class GcmRequestException extends Exception {
        public GcmRequestException(String message) {
            super(message);
        }

        public GcmRequestException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public GcmRegistrationHandler(MusicHttpClient httpClient, GcmPreferences gcmPreferences, MusicAuthInfo musicAuth, InstanceID instanceID, Context context) {
        this.mHttpClient = httpClient;
        this.mGcmPreferences = gcmPreferences;
        this.mMusicAuth = musicAuth;
        this.mInstanceID = instanceID;
        this.mContext = context;
    }

    public void registerForDeviceGroup(Account account, boolean forcedRefresh, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.InitiatingEvent initiatingEvent) {
        if (!forcedRefresh) {
            String instanceIdToken = this.mGcmPreferences.getInstanceIdToken();
            String deviceGroup = this.mGcmPreferences.getDeviceGroup(account);
            if (instanceIdToken != null) {
                if (deviceGroup == null) {
                    Log.w("MusicGcmRegistration", "Could not find device group in preferences; re-associating.");
                    registerTokenForDeviceGroup(account, instanceIdToken, initiatingEvent);
                }
                Log.i("MusicGcmRegistration", "Found saved IID token and registered device group. Nothing to do.");
                if (DEBUG) {
                    Log.d("MusicGcmRegistration", String.format("Saved IID token: %s; saved group ID: %s", instanceIdToken, deviceGroup));
                    return;
                }
                return;
            }
        }
        try {
            String token = this.mInstanceID.getToken("241337957434", "GCM", null);
            String valueOf = String.valueOf(token);
            Log.i("MusicGcmRegistration", valueOf.length() != 0 ? "Received GCM Registration Token: ".concat(valueOf) : new String("Received GCM Registration Token: "));
            this.mGcmPreferences.setUnregisteredInstanceIdToken(token);
            registerTokenForDeviceGroup(account, token, initiatingEvent);
        } catch (IOException e) {
            Log.e("MusicGcmRegistration", "Failed to get new instance id token refresh", e);
            logEvent(account, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType.REGISTRATION, initiatingEvent, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.GcmResult.FAILED_TO_GENERATE_INSTANCE_ID);
        }
    }

    private void registerTokenForDeviceGroup(Account account, String token, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.InitiatingEvent initiatingEvent) {
        try {
            this.mGcmPreferences.setDeviceGroup(account, addOrRemoveInstanceIdTokenForAccount(account, token, "add"));
            logEvent(account, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType.REGISTRATION, initiatingEvent, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.GcmResult.SUCCESS);
        } catch (GcmRequestException e) {
            Log.e("MusicGcmRegistration", "Failed to register token for device group", e);
            logEvent(account, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType.REGISTRATION, initiatingEvent, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.GcmResult.GCM_OPERATION_FAILED);
        }
    }

    public void unRegisterDeviceGroup(Account account, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.InitiatingEvent initiatingEvent) {
        String instanceIdToken = this.mGcmPreferences.getInstanceIdToken();
        if (TextUtils.isEmpty(instanceIdToken)) {
            Log.e("MusicGcmRegistration", "Unable to unregister account. No existing registration id was found");
        } else if (TextUtils.isEmpty(this.mGcmPreferences.getDeviceGroup(account))) {
            Log.e("MusicGcmRegistration", "Unable to unregister account. No existing device group was found");
        } else {
            try {
                addOrRemoveInstanceIdTokenForAccount(account, instanceIdToken, "remove");
                this.mGcmPreferences.deleteDeviceGroup(account);
                logEvent(account, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType.UNREGISTRATION, initiatingEvent, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.GcmResult.SUCCESS);
            } catch (GcmRequestException e) {
                Log.e("MusicGcmRegistration", "Failed to unregister account", e);
                logEvent(account, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType.REGISTRATION, initiatingEvent, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.GcmResult.GCM_OPERATION_FAILED);
            }
        }
    }

    private String addOrRemoveInstanceIdTokenForAccount(Account account, String token, String operation) throws GcmRequestException {
        AccountUtils.assertValidAccount(account);
        try {
            String authTokenForGcm = this.mMusicAuth.getAuthTokenForGcm(account);
            if (authTokenForGcm == null) {
                throw new GcmRequestException("Failed to update GCM device group: null auth token.");
            }
            HttpUriRequest httpPost = new HttpPost(BASE_GROUP_URI.toString());
            httpPost.addHeader("project_id", "241337957434");
            httpPost.addHeader("Authorization", String.format("AuthSub token=%s", authTokenForGcm));
            StringEntity stringEntity = new StringEntity(new JSONObject().put("operation", operation).put("notification_key_name", account.name).put("registration_ids", new JSONArray().put(token)).toString());
            stringEntity.setContentType("application/json");
            ((org.apache.http.client.methods.HttpEntityEnclosingRequestBase) httpPost).setEntity(stringEntity);
            HttpResponse execute = this.mHttpClient.execute(httpPost);
            HttpEntity entity = execute.getEntity();
            if (entity != null && entity.getContentLength() <= 1024) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                entity.writeTo(byteArrayOutputStream);
                String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                StatusLine statusLine = execute.getStatusLine();
                if (statusLine.getStatusCode() == 200) {
                    if (byteArrayOutputStream2 != null) {
                        String string = new JSONObject(byteArrayOutputStream2).getString("notification_key");
                        String valueOf = String.valueOf(string);
                        Log.i("MusicGcmRegistration", valueOf.length() != 0 ? "Received GCM Device Group: ".concat(valueOf) : new String("Received GCM Device Group: "));
                        if (TextUtils.isEmpty(string)) {
                            throw new GcmRequestException("Returned device group was empty.");
                        }
                        return string;
                    }
                    throw new GcmRequestException(String.format("No data in response from GCM server, type:%s", entity.getContentType().getValue()));
                }
                throw new GcmRequestException(String.format("GCM group update failed: %s; %s", statusLine.toString(), byteArrayOutputStream2));
            }
            Object[] objArr = new Object[1];
            objArr[0] = entity != null ? entity.getContentType().getValue() : "unknown";
            throw new GcmRequestException(String.format("Bad response from GCM Server, type:%s", objArr));
        } catch (IOException | JSONException e) {
            String valueOf2 = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 35);
            sb.append("Failed to update GCM device group: ");
            sb.append(valueOf2);
            throw new GcmRequestException(sb.toString(), e);
        }
    }

    private void logEvent(Account account, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.EventType eventType, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.InitiatingEvent initiatingEvent, PlayMusicLogClient.PlaylogMusicClientExtension.GcmEventInfo.OperationInfo.GcmResult gcmResult) {
        if (!account.equals(AccountUtils.getSyncAccount(this.mContext))) {
            Log.e("MusicGcmRegistration", String.format("Unable to log GCM event of type:%s to play logs. Event was not performed for the current sync account", Integer.valueOf(eventType.getNumber())));
        } else {
            Factory.getMusicEventLogger(this.mContext).logGcmEvent(eventType, initiatingEvent, gcmResult);
        }
    }
}
