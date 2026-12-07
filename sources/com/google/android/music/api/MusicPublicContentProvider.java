package com.google.android.music.api;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.accounts.Account;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.support.v4.util.SimpleArrayMap;
import android.text.TextUtils;
import com.google.android.music.ApplicationSetup;
import com.google.android.music.Factory;
import com.google.android.music.LazyProvider;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.config.serializers.BooleanConfigSerializer;
import com.google.android.music.config.serializers.ConfigSerializationException;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.LazyInitializedContentProvider;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PrivacyUtil;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class MusicPublicContentProvider extends LazyInitializedContentProvider {
    private BooleanConfigSerializer mBooleanConfigSerializer = new BooleanConfigSerializer();
    LazyProvider<MusicEventLogger> mMusicEventLoggerProvider;
    private SimpleArrayMap<String, SettingsProvider> mSettingsProviders;
    WhitelistManager mWhitelistManager;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private static String[] DEFAULT_CAPABILITIES_PROJECTION = {"CanDownloadSubscriptionContent", "CanDownloadLockerContent"};
    private static final UriMatcher sUriMatcher = initUriMatcher();

    private static UriMatcher initUriMatcher() {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI(PublicContentProviderConstants.AUTHORITY, PublicContentProviderConstants.Preferences.PATH, 1);
        uriMatcher.addURI(PublicContentProviderConstants.AUTHORITY, PublicContentProviderConstants.Account.PATH, 2);
        uriMatcher.addURI(PublicContentProviderConstants.AUTHORITY, "account/*", 2);
        uriMatcher.addURI(PublicContentProviderConstants.AUTHORITY, "capability", 3);
        return uriMatcher;
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected void initialize() {
        ApplicationSetup.init(getContext());
        injectDependencies();
        this.mSettingsProviders = new SimpleArrayMap<>();
        addSettingsProvider(new StreamOnlyOnWifiSettings(this.mBooleanConfigSerializer));
        addSettingsProvider(new DownloadOnlyOnWifiSettings(this.mBooleanConfigSerializer));
        addSettingsProvider(new StreamingMobileQualitySettings());
        addSettingsProvider(new StreamingWifiQualitySettings());
        addSettingsProvider(new DownloadQualitySettings());
        addSettingsProvider(new DownloadedOnlySettings(this.mBooleanConfigSerializer));
    }

    private void injectDependencies() {
        if (this.mWhitelistManager == null) {
            this.mWhitelistManager = new WhitelistManager(getContext());
        }
        if (this.mMusicEventLoggerProvider == null) {
            this.mMusicEventLoggerProvider = Factory.getMusicEventLoggerProvider(getContext());
        }
    }

    private void addSettingsProvider(SettingsProvider provider) {
        this.mSettingsProviders.put(provider.getName(), provider);
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected Cursor queryImpl(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        logv(String.format("query:uri=%s", uri));
        String callingPackageAfterKitkat = getCallingPackageAfterKitkat();
        MusicEventLogger musicEventLogger = this.mMusicEventLoggerProvider.get();
        if (!isWhitelisted()) {
            musicEventLogger.logPublicContentProviderAccessDeniedEvent(callingPackageAfterKitkat);
            throw new SecurityException("Calling app is not authorized");
        }
        int match = sUriMatcher.match(uri);
        if (match == 1) {
            musicEventLogger.logPublicContentProviderEvent(callingPackageAfterKitkat, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.GET_PREFERENCES);
            return queryPreferences(projection);
        } else if (match != 2) {
            if (match == 3) {
                return queryCapabilities(projection);
            }
            musicEventLogger.logPublicContentProviderEvent(callingPackageAfterKitkat, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.UNKNOWN);
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
            sb.append(valueOf);
            sb.append(" is not valid");
            throw new IllegalArgumentException(sb.toString());
        } else {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2 || !PublicContentProviderConstants.Account.PATH_CURRENT.equals(pathSegments.get(1))) {
                if (pathSegments.size() == 1) {
                    musicEventLogger.logPublicContentProviderEvent(callingPackageAfterKitkat, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.GET_ACCOUNTS);
                    return queryAccounts(projection);
                }
                musicEventLogger.logPublicContentProviderEvent(callingPackageAfterKitkat, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.UNKNOWN);
                String valueOf2 = String.valueOf(uri);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 13);
                sb2.append(valueOf2);
                sb2.append(" is not valid");
                throw new IllegalArgumentException(sb2.toString());
            }
            musicEventLogger.logPublicContentProviderEvent(callingPackageAfterKitkat, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.GET_ACCOUNTS);
            return getCurrentSyncAccount();
        }
    }

    private MatrixCursor queryPreferences(String[] projection) {
        if (projection == null || projection.length == 0) {
            projection = new String[]{"StreamOnlyOnWifi", PublicContentProviderConstants.Preferences.DOWNLOAD_ONLY_ON_WIFI_COLUMN, PublicContentProviderConstants.Preferences.STREAMING_MOBILE_QUALITY_COLUMN, PublicContentProviderConstants.Preferences.STREAMING_WIFI_QUALITY_COLUMN, "DownloadQuality", PublicContentProviderConstants.Preferences.DOWNLOADED_ONLY_COLUMN};
        }
        MatrixCursor matrixCursor = new MatrixCursor(projection, 1);
        Object[] objArr = new Object[projection.length];
        MusicPreferences musicPreferences = Factory.getMusicPreferences(getContext());
        int length = projection.length;
        for (int i = 0; i < length; i++) {
            String str = projection[i];
            SettingsProvider settingsProvider = this.mSettingsProviders.get(str);
            if (settingsProvider != null) {
                objArr[i] = settingsProvider.getValue(musicPreferences);
            } else {
                String valueOf = String.valueOf(str);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported projection column: ".concat(valueOf) : new String("Unsupported projection column: "));
            }
        }
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    private Cursor queryAccounts(String[] projection) {
        String[] strArr = projection;
        Account[] availableAccounts = MusicUtils.getAvailableAccounts(getContext());
        if (availableAccounts == null || availableAccounts.length == 0) {
            return null;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = new String[]{PublicContentProviderConstants.Account.NAME_COLUMN, PublicContentProviderConstants.Account.TYPE_COLUMN};
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr, availableAccounts.length);
        for (Account account : availableAccounts) {
            Object[] objArr = new Object[strArr.length];
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                String str = strArr[i];
                char c = 65535;
                int hashCode = str.hashCode();
                if (hashCode != 2420395) {
                    if (hashCode == 2622298 && str.equals(PublicContentProviderConstants.Account.TYPE_COLUMN)) {
                        c = 1;
                    }
                } else if (str.equals(PublicContentProviderConstants.Account.NAME_COLUMN)) {
                    c = 0;
                }
                if (c == 0) {
                    objArr[i] = account.name;
                } else if (c == 1) {
                    objArr[i] = account.type;
                } else {
                    String valueOf = String.valueOf(strArr[i]);
                    throw new IllegalArgumentException(valueOf.length() != 0 ? "Unsupported projection column: ".concat(valueOf) : new String("Unsupported projection column: "));
                }
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    private Cursor queryCapabilities(String[] projection) {
        if (projection == null || projection.length == 0) {
            projection = DEFAULT_CAPABILITIES_PROJECTION;
        }
        MatrixCursor matrixCursor = new MatrixCursor(projection, projection.length);
        Object[] objArr = new Object[projection.length];
        MusicPreferences musicPreferences = Factory.getMusicPreferences(getContext());
        for (int i = 0; i < projection.length; i++) {
            String str = projection[i];
            char c = 65535;
            int hashCode = str.hashCode();
            if (hashCode != 88991945) {
                if (hashCode == 1692982564 && str.equals("CanDownloadSubscriptionContent")) {
                    c = 0;
                }
            } else if (str.equals("CanDownloadLockerContent")) {
                c = 1;
            }
            int i2 = 2;
            if (c != 0) {
                if (c == 1) {
                    if (ConfigUtils.isAcceptedUser()) {
                        i2 = 1;
                    }
                } else {
                    i2 = 0;
                }
            } else if (musicPreferences.isNautilusEnabled()) {
                i2 = 1;
            }
            objArr[i] = Integer.valueOf(i2);
        }
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected String getTypeImpl(Uri uri) {
        int match = sUriMatcher.match(uri);
        if (match != 1) {
            if (match != 2) {
                if (match == 3) {
                    return "vnd.android.cursor.item/vnd.google.music.public.capability";
                }
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
                sb.append(valueOf);
                sb.append(" is not valid");
                throw new IllegalArgumentException(sb.toString());
            }
            return PublicContentProviderConstants.Account.CONTENT_TYPE;
        }
        return PublicContentProviderConstants.Preferences.CONTENT_TYPE;
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected int updateImpl(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        logv(String.format("update:uri=%s,values=%s", uri, values));
        String callingPackageAfterKitkat = getCallingPackageAfterKitkat();
        MusicEventLogger musicEventLogger = this.mMusicEventLoggerProvider.get();
        if (!isWhitelisted()) {
            musicEventLogger.logPublicContentProviderAccessDeniedEvent(callingPackageAfterKitkat);
            throw new SecurityException("Calling app is not authorized");
        }
        int match = sUriMatcher.match(uri);
        if (match != 1) {
            if (match == 2) {
                musicEventLogger.logPublicContentProviderEvent(callingPackageAfterKitkat, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.SET_ACCOUNT);
                return updateAccount(values.getAsString(PublicContentProviderConstants.Account.NAME_COLUMN));
            }
            musicEventLogger.logPublicContentProviderEvent(callingPackageAfterKitkat, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.UNKNOWN);
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
            sb.append(valueOf);
            sb.append(" is not valid");
            throw new IllegalArgumentException(sb.toString());
        }
        musicEventLogger.logPublicContentProviderEvent(callingPackageAfterKitkat, PlayMusicLogClient.PlaylogMusicClientExtension.AndroidGpmApiUseInfo.ContentProviderEventInfo.ContentProviderEventType.SET_PREFERENCES);
        updatePreferences(values);
        return 1;
    }

    private int updateAccount(String accountName) {
        if (TextUtils.isEmpty(accountName)) {
            String valueOf = String.valueOf(accountName);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid account to set:".concat(valueOf) : new String("Invalid account to set:"));
        }
        Account[] availableAccounts = MusicUtils.getAvailableAccounts(getContext());
        if (availableAccounts != null) {
            for (Account account : availableAccounts) {
                if (account.name.equals(accountName)) {
                    try {
                        Factory.getMusicPreferences(getContext()).setStreamingAccountAsync(account).get(10L, TimeUnit.SECONDS);
                        return 1;
                    } catch (Exception e) {
                        String valueOf2 = String.valueOf(PrivacyUtil.accountNameToString(accountName));
                        Log.w("MusicPubContProvider", valueOf2.length() != 0 ? "Time out while setting streaming account: ".concat(valueOf2) : new String("Time out while setting streaming account: "));
                        return 1;
                    }
                }
            }
        }
        String valueOf3 = String.valueOf(PrivacyUtil.accountNameToString(accountName));
        throw new IllegalArgumentException(valueOf3.length() != 0 ? "Invalid account to set:".concat(valueOf3) : new String("Invalid account to set:"));
    }

    private void updatePreferences(ContentValues values) {
        MusicPreferences musicPreferences = Factory.getMusicPreferences(getContext());
        for (String str : values.keySet()) {
            SettingsProvider settingsProvider = this.mSettingsProviders.get(str);
            if (settingsProvider != null) {
                settingsProvider.setValue(musicPreferences, values.getAsString(str));
            } else {
                throw new IllegalArgumentException(String.valueOf(str).concat(" is invalid"));
            }
        }
    }

    private boolean isWhitelisted() {
        return this.mWhitelistManager.isWhitelistedForPublicContentProvider(getCallingPackageAfterKitkat());
    }

    private String getCallingPackageAfterKitkat() {
        if (Build.VERSION.SDK_INT >= 19) {
            return getCallingPackage();
        }
        return null;
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected Uri insertImpl(Uri uri, ContentValues values) {
        String valueOf = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
        sb.append(valueOf);
        sb.append(" is not supported");
        throw new UnsupportedOperationException(sb.toString());
    }

    @Override // com.google.android.music.provider.LazyInitializedContentProvider
    protected int deleteImpl(Uri uri, String selection, String[] selectionArgs) {
        String valueOf = String.valueOf(uri);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
        sb.append(valueOf);
        sb.append(" is not supported");
        throw new UnsupportedOperationException(sb.toString());
    }

    public Cursor getCurrentSyncAccount() {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{PublicContentProviderConstants.Account.NAME_COLUMN, PublicContentProviderConstants.Account.TYPE_COLUMN}, 1);
        Object[] objArr = new Object[2];
        Account syncAccount = Factory.getMusicPreferences(getContext()).getSyncAccount();
        if (syncAccount != null) {
            objArr[0] = syncAccount.name;
            objArr[1] = syncAccount.type;
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    static void logv(String s) {
        if (LOGV) {
            Log.v("MusicPubContProvider", s);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class SettingsProvider {
        protected abstract String getName();

        protected abstract String getValue(MusicPreferences pref);

        private SettingsProvider() {
        }

        protected void setValue(MusicPreferences pref, String value) {
            String name = getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 12 + String.valueOf(value).length());
            sb.append("Setting ");
            sb.append(name);
            sb.append(" to ");
            sb.append(value);
            MusicPublicContentProvider.logv(sb.toString());
        }

        protected IllegalArgumentException newIllegalArgumentException(String value) {
            String name = getName();
            StringBuilder sb = new StringBuilder(String.valueOf(value).length() + 13 + String.valueOf(name).length());
            sb.append("Invalid ");
            sb.append(value);
            sb.append(" for ");
            sb.append(name);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    /* loaded from: classes.dex */
    private static class StreamOnlyOnWifiSettings extends SettingsProvider {
        private final BooleanConfigSerializer mBooleanConfigSerializer;

        public StreamOnlyOnWifiSettings(BooleanConfigSerializer booleanConfigSerializer) {
            super();
            this.mBooleanConfigSerializer = booleanConfigSerializer;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getName() {
            return "StreamOnlyOnWifi";
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getValue(MusicPreferences pref) {
            return this.mBooleanConfigSerializer.toString(Boolean.valueOf(pref.isStreamOnlyOnWifi()));
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public void setValue(MusicPreferences pref, String value) {
            super.setValue(pref, value);
            try {
                Boolean fromString = this.mBooleanConfigSerializer.fromString(value);
                if (fromString != null) {
                    pref.setStreamOnlyOnWifi(fromString.booleanValue());
                    return;
                }
                throw newIllegalArgumentException(value);
            } catch (ConfigSerializationException e) {
                throw newIllegalArgumentException(value);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class DownloadOnlyOnWifiSettings extends SettingsProvider {
        private final BooleanConfigSerializer mBooleanConfigSerializer;

        public DownloadOnlyOnWifiSettings(BooleanConfigSerializer booleanConfigSerializer) {
            super();
            this.mBooleanConfigSerializer = booleanConfigSerializer;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getName() {
            return PublicContentProviderConstants.Preferences.DOWNLOAD_ONLY_ON_WIFI_COLUMN;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getValue(MusicPreferences pref) {
            return this.mBooleanConfigSerializer.toString(Boolean.valueOf(pref.isOfflineDLOnlyOnWifi()));
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public void setValue(MusicPreferences pref, String value) {
            super.setValue(pref, value);
            try {
                Boolean fromString = this.mBooleanConfigSerializer.fromString(value);
                if (fromString != null) {
                    pref.setOffineDLOnlyOnWifi(fromString.booleanValue());
                    return;
                }
                throw newIllegalArgumentException(value);
            } catch (ConfigSerializationException e) {
                throw newIllegalArgumentException(value);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class StreamingMobileQualitySettings extends SettingsProvider {
        private StreamingMobileQualitySettings() {
            super();
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getName() {
            return PublicContentProviderConstants.Preferences.STREAMING_MOBILE_QUALITY_COLUMN;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getValue(MusicPreferences pref) {
            int streamMobileQuality = pref.getStreamMobileQuality();
            if (streamMobileQuality != 0) {
                if (streamMobileQuality != 1) {
                    if (streamMobileQuality != 2) {
                        if (streamMobileQuality == 3) {
                            return PublicContentProviderConstants.Preferences.QUALITY_ALWAYS_HIGH;
                        }
                        int streamMobileQuality2 = pref.getStreamMobileQuality();
                        StringBuilder sb = new StringBuilder(72);
                        sb.append("MusicPreferences should return NORMAL by default but returns ");
                        sb.append(streamMobileQuality2);
                        Log.wtf("MusicPubContProvider", sb.toString());
                        return PublicContentProviderConstants.Preferences.QUALITY_MEDIUM;
                    }
                    return PublicContentProviderConstants.Preferences.QUALITY_HIGH;
                }
                return PublicContentProviderConstants.Preferences.QUALITY_MEDIUM;
            }
            return PublicContentProviderConstants.Preferences.QUALITY_LOW;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public void setValue(MusicPreferences pref, String value) {
            char c;
            super.setValue(pref, value);
            int hashCode = value.hashCode();
            int i = 0;
            if (hashCode == 3329) {
                if (value.equals(PublicContentProviderConstants.Preferences.QUALITY_HIGH)) {
                    c = 2;
                }
                c = 65535;
            } else if (hashCode == 3459) {
                if (value.equals(PublicContentProviderConstants.Preferences.QUALITY_LOW)) {
                    c = 0;
                }
                c = 65535;
            } else if (hashCode != 107980) {
                if (hashCode == 1146581297 && value.equals(PublicContentProviderConstants.Preferences.QUALITY_ALWAYS_HIGH)) {
                    c = 3;
                }
                c = 65535;
            } else {
                if (value.equals(PublicContentProviderConstants.Preferences.QUALITY_MEDIUM)) {
                    c = 1;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c == 1) {
                    i = 1;
                } else if (c == 2) {
                    i = 2;
                } else if (c == 3) {
                    i = 3;
                } else {
                    throw newIllegalArgumentException(value);
                }
            }
            pref.setStreamMobileQuality(i);
        }
    }

    /* loaded from: classes.dex */
    private static class StreamingWifiQualitySettings extends SettingsProvider {
        private StreamingWifiQualitySettings() {
            super();
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getName() {
            return PublicContentProviderConstants.Preferences.STREAMING_WIFI_QUALITY_COLUMN;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getValue(MusicPreferences pref) {
            int streamWifiQuality = pref.getStreamWifiQuality();
            if (streamWifiQuality != 0) {
                if (streamWifiQuality != 1) {
                    if (streamWifiQuality != 2) {
                        if (streamWifiQuality == 3) {
                            return PublicContentProviderConstants.Preferences.QUALITY_ALWAYS_HIGH;
                        }
                        int streamWifiQuality2 = pref.getStreamWifiQuality();
                        StringBuilder sb = new StringBuilder(72);
                        sb.append("MusicPreferences should return NORMAL by default but returns ");
                        sb.append(streamWifiQuality2);
                        Log.wtf("MusicPubContProvider", sb.toString());
                        return PublicContentProviderConstants.Preferences.QUALITY_MEDIUM;
                    }
                    return PublicContentProviderConstants.Preferences.QUALITY_HIGH;
                }
                return PublicContentProviderConstants.Preferences.QUALITY_MEDIUM;
            }
            return PublicContentProviderConstants.Preferences.QUALITY_LOW;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public void setValue(MusicPreferences pref, String value) {
            char c;
            super.setValue(pref, value);
            int hashCode = value.hashCode();
            int i = 0;
            if (hashCode == 3329) {
                if (value.equals(PublicContentProviderConstants.Preferences.QUALITY_HIGH)) {
                    c = 2;
                }
                c = 65535;
            } else if (hashCode == 3459) {
                if (value.equals(PublicContentProviderConstants.Preferences.QUALITY_LOW)) {
                    c = 0;
                }
                c = 65535;
            } else if (hashCode != 107980) {
                if (hashCode == 1146581297 && value.equals(PublicContentProviderConstants.Preferences.QUALITY_ALWAYS_HIGH)) {
                    c = 3;
                }
                c = 65535;
            } else {
                if (value.equals(PublicContentProviderConstants.Preferences.QUALITY_MEDIUM)) {
                    c = 1;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c == 1) {
                    i = 1;
                } else if (c == 2) {
                    i = 2;
                } else if (c == 3) {
                    i = 3;
                } else {
                    throw newIllegalArgumentException(value);
                }
            }
            pref.setStreamWifiQuality(i);
        }
    }

    /* loaded from: classes.dex */
    private static class DownloadQualitySettings extends SettingsProvider {
        private DownloadQualitySettings() {
            super();
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getName() {
            return "DownloadQuality";
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getValue(MusicPreferences pref) {
            int downloadQuality = pref.getDownloadQuality();
            if (downloadQuality != 0) {
                if (downloadQuality != 1) {
                    if (downloadQuality != 2) {
                        int streamMobileQuality = pref.getStreamMobileQuality();
                        StringBuilder sb = new StringBuilder(70);
                        sb.append("MusicPreferences should return HIGH by default but returns ");
                        sb.append(streamMobileQuality);
                        Log.wtf("MusicPubContProvider", sb.toString());
                        return PublicContentProviderConstants.Preferences.QUALITY_HIGH;
                    }
                    return PublicContentProviderConstants.Preferences.QUALITY_HIGH;
                }
                return PublicContentProviderConstants.Preferences.QUALITY_MEDIUM;
            }
            return PublicContentProviderConstants.Preferences.QUALITY_LOW;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public void setValue(MusicPreferences pref, String value) {
            char c;
            super.setValue(pref, value);
            int hashCode = value.hashCode();
            int i = 0;
            if (hashCode == 3329) {
                if (value.equals(PublicContentProviderConstants.Preferences.QUALITY_HIGH)) {
                    c = 2;
                }
                c = 65535;
            } else if (hashCode != 3459) {
                if (hashCode == 107980 && value.equals(PublicContentProviderConstants.Preferences.QUALITY_MEDIUM)) {
                    c = 1;
                }
                c = 65535;
            } else {
                if (value.equals(PublicContentProviderConstants.Preferences.QUALITY_LOW)) {
                    c = 0;
                }
                c = 65535;
            }
            if (c != 0) {
                if (c == 1) {
                    i = 1;
                } else if (c == 2) {
                    i = 2;
                } else {
                    throw newIllegalArgumentException(value);
                }
            }
            pref.setDownloadQuality(i);
        }
    }

    /* loaded from: classes.dex */
    private static class DownloadedOnlySettings extends SettingsProvider {
        private final BooleanConfigSerializer mBooleanConfigSerializer;

        public DownloadedOnlySettings(BooleanConfigSerializer booleanConfigSerializer) {
            super();
            this.mBooleanConfigSerializer = booleanConfigSerializer;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getName() {
            return PublicContentProviderConstants.Preferences.DOWNLOADED_ONLY_COLUMN;
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public String getValue(MusicPreferences pref) {
            return this.mBooleanConfigSerializer.toString(Boolean.valueOf(pref.isDownloadedOnlyMode()));
        }

        @Override // com.google.android.music.api.MusicPublicContentProvider.SettingsProvider
        public void setValue(MusicPreferences pref, String value) {
            super.setValue(pref, value);
            try {
                Boolean fromString = this.mBooleanConfigSerializer.fromString(value);
                if (fromString != null) {
                    pref.setDownloadOnlyMode(fromString.booleanValue());
                    return;
                }
                throw newIllegalArgumentException(value);
            } catch (ConfigSerializationException e) {
                throw newIllegalArgumentException(value);
            }
        }
    }
}
