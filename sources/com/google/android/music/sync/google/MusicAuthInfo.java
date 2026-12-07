package com.google.android.music.sync.google;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.GoogleAuthUtil;
import com.google.android.gms.auth.UserRecoverableNotifiedException;
import com.google.android.gsf.Gservices;
import com.google.android.music.sync.common.AuthInfo;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import java.io.IOException;

/* loaded from: classes2.dex */
public class MusicAuthInfo implements AuthInfo {
    private final Context mContext;

    public MusicAuthInfo(Context context) {
        this.mContext = context;
    }

    public static String getAuthorizationHeaderValue(Context context, String authToken) {
        return getAuthorizationHeaderValue(authToken, isOAuth2Enabled(context));
    }

    public static String getAuthorizationHeaderValue(String authToken, boolean useOAuth2) {
        if (useOAuth2) {
            if (DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP)) {
                Log.d("MusicAuthInfo", "Using OAuth2 auth header");
            }
            String valueOf = String.valueOf(authToken);
            return valueOf.length() != 0 ? "Bearer ".concat(valueOf) : new String("Bearer ");
        }
        if (DebugUtils.isLoggable(DebugUtils.MusicTag.HTTP)) {
            Log.d("MusicAuthInfo", "Using ClientLogin auth header");
        }
        String valueOf2 = String.valueOf(authToken);
        return valueOf2.length() != 0 ? "GoogleLogin auth=".concat(valueOf2) : new String("GoogleLogin auth=");
    }

    public static String getAuthTokenType(Context context) {
        return getAuthTokenType(context, isOAuth2Enabled(context));
    }

    public static String getAuthTokenType(Context context, boolean useOAuth2) {
        if (useOAuth2) {
            return "oauth2:https://www.googleapis.com/auth/skyjam";
        }
        return Gservices.getString(context.getContentResolver(), "music_auth_token", "sj");
    }

    @Override // com.google.android.music.sync.common.AuthInfo
    public String getAuthToken(Account account) throws AuthenticatorException, IOException {
        return getAuthToken(account, isOAuth2Enabled(this.mContext));
    }

    public String getAuthToken(Account account, boolean useOAuth2) throws AuthenticatorException, IOException {
        if (account == null) {
            Log.e("MusicAuthInfo", "Given null account to MusicAuthInfo.getAuthToken()", new Throwable());
            throw new AuthenticatorException("Given null account to MusicAuthInfo.getAuthToken()");
        }
        try {
            String blockingGetAuthToken = AccountManager.get(this.mContext).blockingGetAuthToken(account, getAuthTokenType(this.mContext, useOAuth2), true);
            if (blockingGetAuthToken == null) {
                throw new AuthenticatorException("Received null auth token.");
            }
            return blockingGetAuthToken;
        } catch (OperationCanceledException e) {
            throw new AuthenticatorException(e);
        }
    }

    @Override // com.google.android.music.sync.common.AuthInfo
    public void invalidateAuthToken(Account account, String authToken) {
        AccountManager.get(this.mContext).invalidateAuthToken(account.type, authToken);
    }

    public AccountManagerFuture<Bundle> getAuthTokenForeground(Activity activity, Account account, AccountManagerCallback<Bundle> callback, Handler handler) throws AuthenticatorException {
        AccountManagerFuture<Bundle> authToken = AccountManager.get(this.mContext).getAuthToken(account, getAuthTokenType(this.mContext), new Bundle(), activity, callback, handler);
        if (authToken == null) {
            throw new AuthenticatorException("Received null auth token.");
        }
        return authToken;
    }

    public static boolean isOAuth2Enabled(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), "music_enable_oauth2_authentication", false);
    }

    public String getAuthTokenForGcm(Account account) {
        IOException e = null;
        Preconditions.checkNotNull(account, "Account must not be null");
        try {
            return GoogleAuthUtil.getTokenWithNotification(this.mContext, account.name, "oauth2:https://www.googleapis.com/auth/gcm", (Bundle) null);
        } catch (UserRecoverableNotifiedException e_caught) {
            e_caught = e_caught;
            String valueOf = String.valueOf(e_caught);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
            sb.append("exception while getting auth token: ");
            sb.append(valueOf);
            Log.e("MusicAuthInfo", sb.toString());
            return null;
        } catch (GoogleAuthException e2) {
            String valueOf2 = String.valueOf(e2);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 36);
            sb2.append("exception while getting auth token: ");
            sb2.append(valueOf2);
            Log.e("MusicAuthInfo", sb2.toString());
            return null;
        } catch (IOException e3) {
            String valueOf3 = String.valueOf(e3);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 36);
            sb3.append("exception while getting auth token: ");
            sb3.append(valueOf3);
            Log.e("MusicAuthInfo", sb3.toString());
            return null;
        }
    }
}
