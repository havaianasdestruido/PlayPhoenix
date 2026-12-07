package com.google.android.play.dfe.api;

import android.accounts.Account;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.android.volley.AuthFailureError;
import com.android.volley.Cache;
import com.android.volley.toolbox.AndroidAuthenticator;
import com.google.android.play.utils.PlayCommonLog;
import com.google.android.play.utils.PlayUtils;
import com.google.android.play.utils.config.PlayG;
import com.google.android.volley.UrlTools;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public class PlayDfeApiContext {
    private static String sObscuraNonce;
    public final boolean debugEnabled;
    private final int mAuthType;
    private final AndroidAuthenticator mAuthenticator;
    private final Cache mCache;
    private final Context mContext;
    private final Map<String, String> mHeaders = new HashMap();
    private String mLastAuthToken;

    public static PlayDfeApiContext create(Context context, Cache cache, Account account) {
        return create(context, context.getPackageName(), cache, account);
    }

    public static PlayDfeApiContext create(Context context, String appPackageName, Cache cache, Account account) {
        return create(context, appPackageName, cache, account, 0);
    }

    public static PlayDfeApiContext create(Context context, String appPackageName, Cache cache, Account account, int authType) {
        return create(context, appPackageName, cache, account, authType, false);
    }

    public static PlayDfeApiContext create(Context context, String appPackageName, Cache cache, Account account, int authType, boolean debugEnabled) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(appPackageName, 0);
            return new PlayDfeApiContext(context, account, cache, appPackageName, packageInfo.versionName, packageInfo.versionCode, 4, Locale.getDefault(), ((TelephonyManager) context.getSystemService("phone")).getSimOperator(), PlayG.clientId.get(), PlayG.loggingId.get(), authType, debugEnabled);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Can't find our own package", e);
        }
    }

    public static synchronized void setObscuraNonce(String obscuraNonce) {
        synchronized (PlayDfeApiContext.class) {
            sObscuraNonce = obscuraNonce;
        }
    }

    private static synchronized String getObscuraNonce() {
        String str;
        synchronized (PlayDfeApiContext.class) {
            str = sObscuraNonce;
        }
        return str;
    }

    private PlayDfeApiContext(Context context, Account account, Cache cache, String appPackageName, String appVersionString, int appVersionCode, int apiVersion, Locale locale, String mccmnc, String clientId, String loggingId, int authType, boolean debugEnabled) {
        String str;
        if (authType != 0 && authType != 1) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Unknown auth type: ");
            sb.append(authType);
            throw new RuntimeException(sb.toString());
        }
        this.mContext = context;
        this.debugEnabled = debugEnabled;
        if (((account == null || account.name == null || !account.name.endsWith("@android-for-work.gserviceaccount.com")) ? false : true) || authType == 1) {
            str = PlayG.authTokenTypeOAuth2.get();
            this.mAuthType = 1;
        } else {
            str = PlayG.authTokenType.get();
            this.mAuthType = 0;
        }
        this.mAuthenticator = new AndroidAuthenticator(context, account, str);
        this.mCache = cache;
        this.mHeaders.put("X-DFE-Device-Id", Long.toHexString(PlayG.androidId.get().longValue()));
        Map<String, String> map = this.mHeaders;
        String language = locale.getLanguage();
        String country = locale.getCountry();
        StringBuilder sb2 = new StringBuilder(String.valueOf(language).length() + 1 + String.valueOf(country).length());
        sb2.append(language);
        sb2.append("-");
        sb2.append(country);
        map.put("Accept-Language", sb2.toString());
        if (!TextUtils.isEmpty(mccmnc)) {
            this.mHeaders.put("X-DFE-MCCMNC", mccmnc);
        }
        if (!TextUtils.isEmpty(clientId)) {
            this.mHeaders.put("X-DFE-Client-Id", clientId);
        }
        if (!TextUtils.isEmpty(clientId)) {
            this.mHeaders.put("X-DFE-Logging-Id", loggingId);
        }
        this.mHeaders.put("User-Agent", makeUserAgentString(appPackageName, appVersionString, appVersionCode, apiVersion));
        checkUrlRules();
    }

    private void checkUrlRules() {
        String uri = PlayDfeApi.BASE_URI.toString();
        String rewrite = UrlTools.rewrite(this.mContext, uri);
        if (rewrite == null) {
            String valueOf = String.valueOf(uri);
            throw new RuntimeException(valueOf.length() != 0 ? "BASE_URI blocked by UrlRules: ".concat(valueOf) : new String("BASE_URI blocked by UrlRules: "));
        } else {
            checkUrlIsSecure(rewrite);
        }
    }

    private static void checkUrlIsSecure(String url) {
        URL url2 = null;
        try {
            url2 = new URL(url);
        } catch (MalformedURLException e) {
            String valueOf = String.valueOf(url);
            PlayCommonLog.w(valueOf.length() != 0 ? "Cannot parse URL: ".concat(valueOf) : new String("Cannot parse URL: "), new Object[0]);
        }
        if (!url2.getProtocol().toLowerCase().equals("https") && !url2.getHost().toLowerCase().endsWith("corp.google.com") && !url2.getHost().toLowerCase().endsWith("prod.google.com") && !url2.getHost().startsWith("192.168.0")) {
            if (url2.getHost().startsWith("127.0.0")) {
                if (PlayUtils.isTestDevice()) {
                    return;
                }
            }
            String valueOf2 = String.valueOf(url);
            throw new RuntimeException(valueOf2.length() != 0 ? "Insecure URL: ".concat(valueOf2) : new String("Insecure URL: "));
        }
    }

    private static String makeUserAgentString(String packageName, String versionString, int versionCode, int apiVersion) {
        return makeUserAgentString(packageName, versionString, versionCode, apiVersion, Build.VERSION.SDK_INT, Build.DEVICE, Build.HARDWARE, Build.PRODUCT);
    }

    static String makeUserAgentString(String packageName, String versionString, int versionCode, int apiVersion, int sdkInt, String device, String hardware, String product) {
        return String.format(Locale.US, "Android-%s/%s (api=%d,versionCode=%d,sdk=%d,device=%s,hardware=%s,product=%s)", packageName, sanitizeHeaderValue(versionString), Integer.valueOf(apiVersion), Integer.valueOf(versionCode), Integer.valueOf(sdkInt), sanitizeHeaderValue(device), sanitizeHeaderValue(hardware), sanitizeHeaderValue(product));
    }

    static String sanitizeHeaderValue(String value) {
        return Uri.encode(value).replace("(", "%28").replace(")", "%29");
    }

    public Account getAccount() {
        return this.mAuthenticator.getAccount();
    }

    public String getAccountName() {
        Account account = getAccount();
        if (account == null) {
            return null;
        }
        return account.name;
    }

    public void invalidateAuthToken() {
        String str = this.mLastAuthToken;
        if (str != null) {
            this.mAuthenticator.invalidateAuthToken(str);
            this.mLastAuthToken = null;
        }
    }

    public Cache getCache() {
        return this.mCache;
    }

    public synchronized Map<String, String> getHeaders() throws AuthFailureError {
        HashMap hashMap;
        this.mLastAuthToken = this.mAuthenticator.getAuthToken();
        hashMap = new HashMap();
        hashMap.putAll(this.mHeaders);
        int i = this.mAuthType;
        if (i == 0) {
            String valueOf = String.valueOf(this.mLastAuthToken);
            hashMap.put("Authorization", valueOf.length() != 0 ? "GoogleLogin auth=".concat(valueOf) : new String("GoogleLogin auth="));
        } else if (i == 1) {
            String valueOf2 = String.valueOf(this.mLastAuthToken);
            hashMap.put("Authorization", valueOf2.length() != 0 ? "Bearer ".concat(valueOf2) : new String("Bearer "));
        }
        String obscuraNonce = getObscuraNonce();
        if (obscuraNonce != null && this.debugEnabled) {
            hashMap.put("x-obscura-nonce", obscuraNonce);
        }
        return hashMap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[PlayDfeApiContext headers={");
        boolean z = true;
        for (String str : this.mHeaders.keySet()) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
            sb.append(": ");
            sb.append(this.mHeaders.get(str));
        }
        sb.append("}]");
        return sb.toString();
    }
}
