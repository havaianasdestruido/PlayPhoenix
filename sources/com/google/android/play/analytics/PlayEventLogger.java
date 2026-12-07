package com.google.android.play.analytics;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.ContentResolver;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.UserManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.common.http.UrlRules;
import com.google.android.play.adid.PlayCommonAdIdProvider;
import com.google.android.play.analytics.EventLoggerInterface;
import com.google.android.play.analytics.PlayRollingFileStream;
import com.google.android.play.analytics.nano.PlayLoggingClient;
import com.google.android.play.analytics.nano.PlaySystemHealthMetricProto;
import com.google.android.play.lifecycle.AppLifecycleStatus;
import com.google.android.play.utils.Assertions;
import com.google.android.play.utils.PlayCommonLog;
import com.google.android.play.utils.PlayUtils;
import com.google.android.play.utils.config.PlayG;
import com.google.common.io.CountingOutputStream;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.nano.MessageNano;
import com.google.android.play.analytics.nano.Metalog;
import com.google.wireless.android.play.logging.proto.OrientationTypeProto;
import com.google.wireless.android.play.playlog.proto.ClientAnalytics;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Semaphore;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes2.dex */
public final class PlayEventLogger implements EventLoggerInterface, PlayRollingFileStream.WriteCallbacks<PlayLoggingClient.PlayLogEvent> {
    private static PlayLoggingClient.ClientInfo sSimpleEventClientInfo;
    private final Account mAccount;
    private volatile boolean mAlwaysFlushBeforeUpload;
    private final long mAndroidId;
    private final long mAppInForegroundDelayBetweenUploadMs;
    private final AppLifecycleStatus mAppLifecycleStatus;
    private final String mAppVersion;
    private final String mAuthTokenType;
    private final Handler mCallbackHandler;
    private final boolean mCatchAndIgnoreLoggingSerializationException;
    private ConnectivityManager mConnectivityManager;
    private final Context mContext;
    private volatile String mCookie;
    private final String mCountry;
    private final long mDebugModeDelayBetweenUploadMs;
    private final boolean mDeferEventCreationToHandlerThread;
    private final long mDelayBetweenUploadsMs;
    private final DistributionAgreement mDeviceDistributionAgreement;
    private final long mDeviceId;
    private final boolean mDisableEventProtoRecycling;
    private final boolean mEnableAppForegroundStateLogging;
    private final boolean mEnableDeviceInteractiveStateLogging;
    private final boolean mEnableDeviceOrientationLogging;
    private final boolean mEnablePerLogEventClientInfo;
    private final int mGcoreVersion;
    private final Handler mHandler;
    private final long mInitClientTimeOffset;
    private final boolean mIsDeviceInRetailMode;
    private final boolean mIsMultiSimDevice;
    private PlayLoggingClient.ActiveExperiments mLastSentExperiments;
    private final ClientAnalytics.LogRequest.LogSource mLogSource;
    private LogUploadListener mLogUploadListener;
    private final String mLoggingId;
    private Runnable mLogsUploadDeferredNotifierRunnable;
    private final long mMaxUploadSize;
    private volatile String mMccmnc;
    private MetalogHelper mMetalogHelper;
    private final long mMinDelayBetweenUploadsMs;
    private final long mMinImmediateUploadSize;
    private volatile long mNextAllowedUploadTimeMs;
    private EventLoggerInterface.FileChangedListener mOnFileChangedListener;
    private final PairedInfo mPairedInfo;
    private PlayCommonAdIdProvider mPlayCommonAdIdProvider;
    private final PlayRollingFileStream<PlayLoggingClient.PlayLogEvent> mPlayRollingFileStream;
    private PowerManager mPowerManager;
    private final PlayProtoCache mProtoCache;
    private final ContentResolver mResolver;
    private final int mServerTimeoutMs;
    private final ServerTimestampFetcher mServerTimestampFetcher;
    private final String mServerUrl;
    private volatile boolean mShouldFlushOnNextUpload;
    private final int mStreamingChunkSizeByte;
    private volatile String mTestId;
    private final String mTimestampServerUrl;
    private final String mUserAgent;
    private static final PlayLoggingClient.ActiveExperiments EMPTY_EXPERIMENTS = PlayLoggingClient.ActiveExperiments.getDefaultInstance();
    private static final HashSet<Account> sInstantiatedAccounts = new HashSet<>();
    private static final Object cachedClientInfoLock = new Object();
    private static final Object CLIENT_SERVER_TIME_ADJUSTMENT_LOCK = new Object();
    private static Long sClientServerTimeAdjustmentMs = null;

    /* loaded from: classes2.dex */
    public static class Configuration {
        public String logDirectoryName = "logs";
        public long maxStorageSize = 2097152;
        public long recommendedLogFileSize = 51200;
        public int recommendedTempFilesCountThreshold = 3000;
        public long delayBetweenUploadsMs = 300000;
        public long minDelayBetweenUploadsMs = 60000;
        public long mDelayBetweenFastUploadMs = -1;
        public String mServerUrl = "https://play.googleapis.com/play/log";
        public String mTimestampServerUrl = "https://play.googleapis.com/play/log/timestamp";
        public int mServerTimeoutMs = 10000;
        public boolean mDisableEventProtoRecycling = false;
        public boolean mDeferEventCreationToHandlerThread = false;
        public boolean mCatchAndIgnoreLoggingSerializationException = false;
        public boolean mEnablePerLogEventClientInfo = false;
        public boolean mEnableDeviceOrientationLogging = false;
        public boolean mEnableDeviceInteractiveStateLogging = false;
        public boolean mEnableAppForegroundStateLogging = false;
        public boolean allowNonExistingLogDirs = false;
        public long mAppInForegroundDelayBetweenUploadMs = -1;
        public int mStreamingChunkSizeByte = -1;
    }

    /* loaded from: classes2.dex */
    public interface LogUploadListener {
        void onExceptionCaughtAndIgnored(Exception e);

        void onUploadDeferredMissingAuthToken();
    }

    /* loaded from: classes2.dex */
    public enum LogSource {
        MARKET(ClientAnalytics.LogRequest.LogSource.STORE),
        MUSIC(ClientAnalytics.LogRequest.LogSource.MUSIC),
        BOOKS(ClientAnalytics.LogRequest.LogSource.BOOKS),
        VIDEO(ClientAnalytics.LogRequest.LogSource.VIDEO),
        MOVIES(ClientAnalytics.LogRequest.LogSource.MOVIES),
        MAGAZINES(ClientAnalytics.LogRequest.LogSource.MAGAZINES),
        GAMES(ClientAnalytics.LogRequest.LogSource.GAMES),
        LB_A(ClientAnalytics.LogRequest.LogSource.LB_A),
        ANDROID_IDE(ClientAnalytics.LogRequest.LogSource.ANDROID_IDE),
        LB_P(ClientAnalytics.LogRequest.LogSource.LB_P),
        LB_S(ClientAnalytics.LogRequest.LogSource.LB_S),
        GMS_CORE(ClientAnalytics.LogRequest.LogSource.GMS_CORE),
        CW(ClientAnalytics.LogRequest.LogSource.CW),
        UDR(ClientAnalytics.LogRequest.LogSource.UDR),
        NEWSSTAND(ClientAnalytics.LogRequest.LogSource.NEWSSTAND),
        WORK_STORE_APP(ClientAnalytics.LogRequest.LogSource.WORK_STORE_APP),
        WESTINGHOUSE(ClientAnalytics.LogRequest.LogSource.WESTINGHOUSE_ODYSSEY),
        DAYDREAM_HOME(ClientAnalytics.LogRequest.LogSource.DAYDREAM_HOME),
        ATV_LAUNCHER(ClientAnalytics.LogRequest.LogSource.ATV_LAUNCHER),
        ULEX_GAMES(ClientAnalytics.LogRequest.LogSource.ULEX_GAMES),
        ULEX_IN_GAME_UI(ClientAnalytics.LogRequest.LogSource.ULEX_IN_GAME_UI),
        ULEX_BOOKS(ClientAnalytics.LogRequest.LogSource.ULEX_BOOKS),
        ULEX_MOVIES(ClientAnalytics.LogRequest.LogSource.ULEX_MOVIES),
        ULEX_REPLAY_CATALOG(ClientAnalytics.LogRequest.LogSource.ULEX_REPLAY_CATALOG);
        
        private final ClientAnalytics.LogRequest.LogSource mProtoValue;

        LogSource(ClientAnalytics.LogRequest.LogSource protovalue) {
            this.mProtoValue = protovalue;
        }

        public ClientAnalytics.LogRequest.LogSource getProtoValue() {
            return this.mProtoValue;
        }
    }

    /* loaded from: classes2.dex */
    public enum PairedInfo {
        UNKNOWN(PlayLoggingClient.AndroidClientInfo.PairedDeviceType.UNKNOWN),
        ANDROID(PlayLoggingClient.AndroidClientInfo.PairedDeviceType.ANDROID),
        IOS(PlayLoggingClient.AndroidClientInfo.PairedDeviceType.IOS);
        
        private final PlayLoggingClient.AndroidClientInfo.PairedDeviceType pairedDeviceType;

        PairedInfo(PlayLoggingClient.AndroidClientInfo.PairedDeviceType protovalue) {
            this.pairedDeviceType = protovalue;
        }

        public boolean shouldPopulate() {
            return this != UNKNOWN;
        }

        public PlayLoggingClient.AndroidClientInfo.PairedDeviceType getProtoValue() {
            return this.pairedDeviceType;
        }
    }

    /* loaded from: classes2.dex */
    public enum DistributionAgreement {
        UNKNOWN(PlayLoggingClient.AndroidClientInfo.DeviceDistributionAgreement.UNKNOWN_AGREEMENT),
        MADA(PlayLoggingClient.AndroidClientInfo.DeviceDistributionAgreement.MADA),
        EMADA(PlayLoggingClient.AndroidClientInfo.DeviceDistributionAgreement.EMADA);
        
        private final PlayLoggingClient.AndroidClientInfo.DeviceDistributionAgreement deviceDistributionAgreement;

        DistributionAgreement(PlayLoggingClient.AndroidClientInfo.DeviceDistributionAgreement protovalue) {
            this.deviceDistributionAgreement = protovalue;
        }

        public boolean shouldPopulate() {
            return this != UNKNOWN;
        }

        public PlayLoggingClient.AndroidClientInfo.DeviceDistributionAgreement getProtoValue() {
            return this.deviceDistributionAgreement;
        }
    }

    private PlayEventLogger(Context context, String loggingId, String authTokenType, LogSource logSource, String useragent, int gcoreVersion, long androidId, String appVersion, String mccmnc, String country, Configuration config, Account account, boolean createDirsOnWrite, boolean isMultiSimDevice, boolean shouldSkipCheckingDuplicateAccounts, PairedInfo pairedInfo, AppLifecycleStatus appLifecycleStatus, boolean alwaysFlushBeforeUpload, LogUploadListener logUploadListener, String cookie, DistributionAgreement agreement) {
        String sb;
        String sb2;
        boolean z = false;
        this.mAlwaysFlushBeforeUpload = false;
        this.mInitClientTimeOffset = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        synchronized (sInstantiatedAccounts) {
            boolean add = sInstantiatedAccounts.add(account);
            if (!shouldSkipCheckingDuplicateAccounts) {
                String valueOf = String.valueOf(account);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 43);
                sb3.append("Already instantiated a PlayEventLogger for ");
                sb3.append(valueOf);
                Assertions.checkState(add, sb3.toString());
            }
        }
        this.mHandler = new Handler(startHandlerThread().getLooper()) { // from class: com.google.android.play.analytics.PlayEventLogger.1
            @Override // android.os.Handler
            public void dispatchMessage(Message msg) {
                if (msg.getCallback() == null) {
                    PlayEventLogger.this.dispatchMessage(msg);
                } else {
                    msg.getCallback().run();
                }
            }
        };
        File file = new File(context.getCacheDir(), config.logDirectoryName);
        if (account == null) {
            sb = "null_account";
        } else {
            String str = account.type;
            String str2 = account.name;
            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
            sb4.append(str);
            sb4.append(".");
            sb4.append(str2);
            sb = sb4.toString();
        }
        File file2 = new File(file, Uri.encode(sb));
        if (account == null) {
            sb2 = "null_account.metalog";
        } else {
            String str3 = account.type;
            String str4 = account.name;
            StringBuilder sb5 = new StringBuilder(String.valueOf(str3).length() + 9 + String.valueOf(str4).length());
            sb5.append(str3);
            sb5.append(".");
            sb5.append(str4);
            sb5.append(".metalog");
            sb2 = sb5.toString();
        }
        this.mMetalogHelper = new MetalogHelper(new File(file, Uri.encode(sb2)), this.mHandler);
        this.mContext = context;
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.mResolver = context.getContentResolver();
        this.mPowerManager = (PowerManager) this.mContext.getSystemService("power");
        this.mLogSource = logSource.getProtoValue();
        this.mLoggingId = loggingId;
        this.mAccount = account;
        this.mAuthTokenType = authTokenType;
        this.mProtoCache = PlayProtoCache.getInstance();
        this.mUserAgent = useragent;
        this.mAndroidId = androidId;
        this.mGcoreVersion = gcoreVersion;
        String str5 = null;
        long j = 0;
        try {
            str5 = Settings.Secure.getString(this.mResolver, "android_id");
            j = new BigInteger(str5, 16).longValue();
        } catch (ArithmeticException e) {
            PlayCommonLog.e("Invalid device id: %s", str5);
            this.mMetalogHelper.addException(com.google.android.play.analytics.nano.Metalog.PlayMetalog.Exception.forNumber(Metalog.PlayMetalog.Exception.INVALID_DEVICE_ID.getNumber()));
        } catch (NullPointerException e2) {
            PlayCommonLog.e("Null device id or failure to read device id", new Object[0]);
            this.mMetalogHelper.addException(com.google.android.play.analytics.nano.Metalog.PlayMetalog.Exception.forNumber(Metalog.PlayMetalog.Exception.NULL_DEVICE_ID.getNumber()));
        } catch (NumberFormatException e3) {
            PlayCommonLog.e("Invalid device id: %s", str5);
            this.mMetalogHelper.addException(com.google.android.play.analytics.nano.Metalog.PlayMetalog.Exception.forNumber(Metalog.PlayMetalog.Exception.INVALID_DEVICE_ID.getNumber()));
        }
        this.mDeviceId = j;
        this.mAppVersion = appVersion;
        this.mMccmnc = mccmnc;
        this.mCountry = country;
        this.mIsMultiSimDevice = isMultiSimDevice;
        this.mPairedInfo = pairedInfo;
        this.mAppLifecycleStatus = appLifecycleStatus;
        this.mAlwaysFlushBeforeUpload = alwaysFlushBeforeUpload;
        this.mLogUploadListener = logUploadListener;
        this.mCookie = cookie;
        this.mDeviceDistributionAgreement = agreement;
        this.mServerUrl = Uri.parse(config.mServerUrl).buildUpon().appendQueryParameter(PlayG.playLogServerUrlFormatKey.get(), PlayG.playLogServerUrlFormatValue.get()).appendQueryParameter(PlayG.playLogServerUrlProtoV2Key.get(), PlayG.playLogServerUrlProtoV2Value.get().toString()).build().toString();
        this.mTimestampServerUrl = config.mTimestampServerUrl;
        this.mDelayBetweenUploadsMs = config.delayBetweenUploadsMs;
        this.mMinDelayBetweenUploadsMs = config.minDelayBetweenUploadsMs;
        this.mServerTimeoutMs = config.mServerTimeoutMs;
        this.mMinImmediateUploadSize = ((config.recommendedLogFileSize * 50) / 100) + 1;
        this.mMaxUploadSize = (config.recommendedLogFileSize * 125) / 100;
        this.mDisableEventProtoRecycling = config.mDisableEventProtoRecycling;
        this.mDeferEventCreationToHandlerThread = config.mDeferEventCreationToHandlerThread;
        this.mCatchAndIgnoreLoggingSerializationException = config.mCatchAndIgnoreLoggingSerializationException;
        this.mEnablePerLogEventClientInfo = config.mEnablePerLogEventClientInfo;
        this.mAppInForegroundDelayBetweenUploadMs = config.mAppInForegroundDelayBetweenUploadMs;
        this.mDebugModeDelayBetweenUploadMs = config.mDelayBetweenFastUploadMs;
        if (Build.VERSION.SDK_INT >= 25 && ((UserManager) context.getSystemService("user")).isDemoUser()) {
            z = true;
        }
        this.mIsDeviceInRetailMode = z;
        this.mEnableDeviceOrientationLogging = config.mEnableDeviceOrientationLogging;
        this.mEnableDeviceInteractiveStateLogging = config.mEnableDeviceInteractiveStateLogging;
        this.mEnableAppForegroundStateLogging = config.mEnableAppForegroundStateLogging;
        this.mServerTimestampFetcher = new ServerTimestampFetcher(this.mTimestampServerUrl, this.mResolver, this.mServerTimeoutMs);
        this.mStreamingChunkSizeByte = config.mStreamingChunkSizeByte;
        maybeRenameLegacyDir(account, file, file2);
        this.mPlayRollingFileStream = new PlayRollingFileStream<>(file2, "eventlog.store", ".log", config.recommendedLogFileSize, config.maxStorageSize, config.recommendedTempFilesCountThreshold, this, this.mMetalogHelper, createDirsOnWrite, config.allowNonExistingLogDirs);
        this.mCallbackHandler = new Handler(Looper.getMainLooper());
        this.mHandler.sendEmptyMessage(1);
    }

    @Deprecated
    public void enableAlwaysFlushBeforeUpload() {
        this.mAlwaysFlushBeforeUpload = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized LogUploadListener getLogUploadListener() {
        return this.mLogUploadListener;
    }

    private static HandlerThread startHandlerThread() {
        final Semaphore semaphore = new Semaphore(0);
        HandlerThread handlerThread = new HandlerThread(PlayEventLogger.class.getName(), 10) { // from class: com.google.android.play.analytics.PlayEventLogger.2
            @Override // android.os.HandlerThread
            protected void onLooperPrepared() {
                semaphore.release();
            }
        };
        handlerThread.start();
        semaphore.acquireUninterruptibly();
        return handlerThread;
    }

    @Deprecated
    public void logEvent(String tag, PlayLoggingClient.ActiveExperiments experiments, MessageNano sourceExtension, long eventTimeMs, String... extras) {
        logEvent(tag, experiments, MessageNano.toByteArray(sourceExtension), eventTimeMs, null, extras);
    }

    public void logSystemHealthMetric(final PlayLoggingClient.ActiveExperiments experiments, final PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric, final long eventTimeMs) {
        if (this.mDeferEventCreationToHandlerThread) {
            this.mHandler.post(new Runnable() { // from class: com.google.android.play.analytics.PlayEventLogger.3
                @Override // java.lang.Runnable
                public void run() {
                    PlayEventLogger.this.generateAndLogSystemHealthEvent(experiments, eventTimeMs, systemHealthMetric);
                }
            });
        } else {
            generateAndLogSystemHealthEvent(experiments, eventTimeMs, systemHealthMetric);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generateAndLogSystemHealthEvent(PlayLoggingClient.ActiveExperiments experiments, long eventTimeMs, PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric) {
        PlayLoggingClient.PlayLogEvent generateEvent = generateEvent(experiments, eventTimeMs);
        generateEvent.systemHealth = systemHealthMetric;
        this.mHandler.obtainMessage(2, generateEvent).sendToTarget();
    }

    public void logSystemHealthMetric(PlayLoggingClient.ActiveExperiments experiments, PlaySystemHealthMetricProto.PlaySystemHealthMetric systemHealthMetric) {
        logSystemHealthMetric(experiments, systemHealthMetric, System.currentTimeMillis());
    }

    private void logEvent(final String tag, final PlayLoggingClient.ActiveExperiments experiments, final byte[] sourceExtension, final long eventTimeMs, final PlayLoggingClient.PlayCommonInfo playCommonInfo, final String... extras) {
        if (this.mDeferEventCreationToHandlerThread) {
            this.mHandler.post(new Runnable() { // from class: com.google.android.play.analytics.PlayEventLogger.4
                @Override // java.lang.Runnable
                public void run() {
                    PlayEventLogger.this.generateAndLogEvent(tag, experiments, sourceExtension, eventTimeMs, playCommonInfo, extras);
                }
            });
        } else {
            generateAndLogEvent(tag, experiments, sourceExtension, eventTimeMs, playCommonInfo, extras);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void generateAndLogEvent(String tag, PlayLoggingClient.ActiveExperiments experiments, byte[] sourceExtension, long eventTimeMs, PlayLoggingClient.PlayCommonInfo playCommonInfo, String[] extras) {
        Assertions.checkState(extras == null || extras.length % 2 == 0, "Extras must be null or of even length.");
        PlayLoggingClient.PlayLogEvent generateEvent = generateEvent(experiments, eventTimeMs);
        generateEvent.setTag(tag);
        if (this.mTestId != null) {
            generateEvent.setTestId(this.mTestId);
        }
        if (sourceExtension != null) {
            generateEvent.setSourceExtension(sourceExtension);
        }
        if (extras != null && extras.length != 0) {
            int length = extras.length / 2;
            generateEvent.value = new PlayLoggingClient.LogEventKeyValues[length];
            for (int i = 0; i < length; i++) {
                PlayLoggingClient.LogEventKeyValues logEventKeyValues = this.mDisableEventProtoRecycling ? new PlayLoggingClient.LogEventKeyValues() : this.mProtoCache.obtainKeyValue();
                int i2 = i * 2;
                logEventKeyValues.setKey(extras[i2]);
                int i3 = i2 + 1;
                logEventKeyValues.setValue(extras[i3] != null ? extras[i3] : "null");
                generateEvent.value[i] = logEventKeyValues;
            }
        }
        recordPlayCommonInfo(generateEvent, playCommonInfo);
        this.mHandler.obtainMessage(2, generateEvent).sendToTarget();
    }

    PlayLoggingClient.PlayLogEvent generateEvent(PlayLoggingClient.ActiveExperiments experiments, long eventTimeMs) {
        PlayLoggingClient.PlayLogEvent playLogEvent = this.mDisableEventProtoRecycling ? new PlayLoggingClient.PlayLogEvent() : this.mProtoCache.obtainEvent();
        playLogEvent.setEventTimeMs(eventTimeMs);
        playLogEvent.setTimezoneOffsetSeconds(TimeZone.getDefault().getRawOffset() / 1000);
        Long l = sClientServerTimeAdjustmentMs;
        if (l != null) {
            playLogEvent.setEventTimeFixedMs(l.longValue() + this.mInitClientTimeOffset + SystemClock.elapsedRealtime());
        } else {
            playLogEvent.setEventTimeFixedMs(this.mInitClientTimeOffset + SystemClock.elapsedRealtime());
            playLogEvent.setIsTimeFixRequired(true);
        }
        playLogEvent.exp = experiments;
        if (this.mEnablePerLogEventClientInfo) {
            playLogEvent.clientInfo = getCachedSimpleClientInfo();
        }
        return playLogEvent;
    }

    public void flush(Runnable onFlushCompletedCallback) {
        this.mHandler.obtainMessage(4, onFlushCompletedCallback).sendToTarget();
    }

    private void queueUpload(long delayMs) {
        long currentTimeMillis = System.currentTimeMillis();
        if (delayMs <= 0) {
            this.mHandler.sendEmptyMessage(3);
        } else {
            if (currentTimeMillis + delayMs < this.mNextAllowedUploadTimeMs) {
                delayMs = this.mNextAllowedUploadTimeMs - currentTimeMillis;
            }
            this.mHandler.sendEmptyMessageDelayed(3, delayMs);
        }
        this.mNextAllowedUploadTimeMs = Math.max(this.mNextAllowedUploadTimeMs, currentTimeMillis + getMinDelaysBetweenUploadsMs());
    }

    private void maybeQueueImmediateUpload() {
        if (this.mPlayRollingFileStream.totalUnreadFileLength() >= this.mMinImmediateUploadSize) {
            queueUpload(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchMessage(Message msg) {
        int i = msg.what;
        if (i == 1) {
            this.mMetalogHelper.addFlushReason(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.FlushReason.forNumber(Metalog.LogsUploadAttempt.FlushReason.APP_START.getNumber()));
            maybeQueueImmediateUpload();
            queueUpload(getDelaysBetweenUploadsMs());
        } else if (i == 2) {
            addEventImpl(msg);
        } else if (i != 3) {
            if (i == 4) {
                if (this.mPlayRollingFileStream.flushCurrentFile()) {
                    this.mMetalogHelper.addFlushReason(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.FlushReason.forNumber(Metalog.LogsUploadAttempt.FlushReason.FLUSH_CALL.getNumber()));
                }
                boolean uploadEventsImpl = uploadEventsImpl();
                while (uploadEventsImpl) {
                    uploadEventsImpl = uploadEventsImpl();
                }
                Runnable runnable = (Runnable) msg.obj;
                if (runnable != null) {
                    this.mCallbackHandler.post(runnable);
                }
                queueUpload(getDelaysBetweenUploadsMs());
                return;
            }
            PlayCommonLog.w("Unknown msg: %d", Integer.valueOf(msg.what));
        } else {
            this.mHandler.removeMessages(3);
            boolean flushCurrentFile = (this.mShouldFlushOnNextUpload || this.mAlwaysFlushBeforeUpload) ? this.mPlayRollingFileStream.flushCurrentFile() : false;
            if (this.mShouldFlushOnNextUpload && flushCurrentFile) {
                this.mMetalogHelper.addFlushReason(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.FlushReason.forNumber(Metalog.LogsUploadAttempt.FlushReason.FLUSH_ON_NEXT_UPLOAD.getNumber()));
                this.mShouldFlushOnNextUpload = false;
            }
            if (this.mAlwaysFlushBeforeUpload && flushCurrentFile) {
                this.mMetalogHelper.addFlushReason(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.FlushReason.forNumber(Metalog.LogsUploadAttempt.FlushReason.ALWAYS_FLUSH_BEFORE_UPLOAD.getNumber()));
            }
            if (uploadEventsImpl()) {
                maybeQueueImmediateUpload();
            }
            queueUpload(getDelaysBetweenUploadsMs());
        }
    }

    private void addEventImpl(Message msg) {
        PlayLoggingClient.PlayLogEvent playLogEvent = (PlayLoggingClient.PlayLogEvent) msg.obj;
        try {
            try {
                if (this.mPlayRollingFileStream.write(playLogEvent)) {
                    this.mMetalogHelper.addFlushReason(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.FlushReason.forNumber(Metalog.LogsUploadAttempt.FlushReason.BUFFER_FULL.getNumber()));
                    maybeQueueImmediateUpload();
                }
                this.mMetalogHelper.incrementLogEventsAddedCountByOne();
                if (this.mDisableEventProtoRecycling) {
                    return;
                }
            } catch (IOException e) {
                PlayCommonLog.e("Could not write an event into file", new Object[0]);
                this.mMetalogHelper.addException(com.google.android.play.analytics.nano.Metalog.PlayMetalog.Exception.forNumber(Metalog.PlayMetalog.Exception.FAILED_WRITE_LOGS_TO_LOCAL_FILE.getNumber()));
                if (this.mDisableEventProtoRecycling) {
                    return;
                }
            }
            this.mProtoCache.recycle(playLogEvent);
        } catch (Throwable th) {
            if (!this.mDisableEventProtoRecycling) {
                this.mProtoCache.recycle(playLogEvent);
            }
            throw th;
        }
    }

    @Override // com.google.android.play.analytics.PlayRollingFileStream.WriteCallbacks
    public void onNewOutputFile() {
        this.mLastSentExperiments = null;
        EventLoggerInterface.FileChangedListener fileChangedListener = this.mOnFileChangedListener;
        if (fileChangedListener != null) {
            fileChangedListener.onFileChanged();
        }
    }

    @Override // com.google.android.play.analytics.PlayRollingFileStream.WriteCallbacks
    public void onWrite(PlayLoggingClient.PlayLogEvent event, OutputStream out) throws IOException {
        Object EMPTY_EXPERIMENTS = null;
        if (event.exp == this.mLastSentExperiments) {
            event.exp = null;
        } else {
            this.mLastSentExperiments = event.exp;
            if (event.exp == null) {
                event.exp = EMPTY_EXPERIMENTS;
            }
        }
        try {
            byte[] byteArray = MessageNano.toByteArray(event);
            writeRawVarint32(byteArray.length, out);
            out.write(byteArray);
        } catch (Exception e) {
            if (this.mCatchAndIgnoreLoggingSerializationException) {
                this.mMetalogHelper.addException(com.google.android.play.analytics.nano.Metalog.PlayMetalog.Exception.forNumber(Metalog.PlayMetalog.Exception.FAILED_SERIALIZE_LOG.getNumber()));
                LogUploadListener logUploadListener = this.mLogUploadListener;
                if (logUploadListener != null) {
                    logUploadListener.onExceptionCaughtAndIgnored(e);
                    return;
                }
                return;
            }
            throw e;
        }
    }

    private void writeRawVarint32(int value, OutputStream out) throws IOException {
        while ((value & (-128)) != 0) {
            out.write((value & 127) | 128);
            value >>>= 7;
        }
        out.write(value);
    }

    private boolean uploadEventsImpl() {
        boolean r1 = false;
        int i = (int) this.mPlayRollingFileStream.totalUnreadFileLength();
        int unreadFileCount = this.mPlayRollingFileStream.unreadFileCount();
        int tempBufferSize = (int) this.mPlayRollingFileStream.tempBufferSize();
        if (!this.mPlayRollingFileStream.hasUnreadFiles()) {
            this.mMetalogHelper.incrementUploadSkippedCount(tempBufferSize > 0);
            return false;
        }
        try {
            byte[][] readSerializedLogEvents = readSerializedLogEvents();
            if (readSerializedLogEvents == null) {
                PlayCommonLog.w("Thought we had files ready to send, but didn't", new Object[0]);
                MetalogHelper metalogHelper = this.mMetalogHelper;
                if (tempBufferSize <= 0) {
                    r1 = false;
                }
                metalogHelper.incrementUploadSkippedCount(r1);
                return false;
            }
            PlayCommonLog.i("Preparing logs for uploading", new Object[0]);
            this.mMetalogHelper.newUploadAttmpt(System.currentTimeMillis(), i, unreadFileCount, tempBufferSize, ConnectionTypeUtils.getConnectionType(this.mConnectivityManager.getActiveNetworkInfo()));
            PlayLoggingClient.PlayLogRequest playLogRequest = new PlayLoggingClient.PlayLogRequest();
            playLogRequest.setRequestTimeMs(System.currentTimeMillis());
            playLogRequest.serializedLogEvents = readSerializedLogEvents;
            playLogRequest.setLogSource(this.mLogSource);
            playLogRequest.clientInfo = getFullClientInfo();
            playLogRequest.metalog = this.mMetalogHelper.getPlayMetalog();
            boolean uploadLog = uploadLog(playLogRequest);
            if (uploadLog) {
                this.mPlayRollingFileStream.deleteAllReadFiles();
            } else {
                this.mPlayRollingFileStream.markAllFilesAsUnread();
            }
            return uploadLog;
        } catch (IOException e) {
            PlayCommonLog.e("Failed to read logs", new Object[0]);
            this.mMetalogHelper.addException(com.google.android.play.analytics.nano.Metalog.PlayMetalog.Exception.forNumber(Metalog.PlayMetalog.Exception.FAILED_READ_LOGS_FROM_LOCAL_FILE.getNumber()));
            this.mPlayRollingFileStream.markAllFilesAsUnread();
            return false;
        }
    }

    private byte[][] readSerializedLogEvents() throws IOException {
        long peekNextReadLength;
        ArrayList arrayList = new ArrayList();
        long j = 0;
        do {
            byte[] read = this.mPlayRollingFileStream.read();
            if (read == null) {
                break;
            }
            if (read.length > 0) {
                arrayList.add(read);
                j += read.length;
            }
            peekNextReadLength = this.mPlayRollingFileStream.peekNextReadLength();
            if (peekNextReadLength < 0) {
                break;
            }
        } while (peekNextReadLength + j <= this.mMaxUploadSize);
        if (arrayList.isEmpty()) {
            return null;
        }
        byte[][] bArr = new byte[arrayList.size()][];
        arrayList.toArray(bArr);
        return bArr;
    }

    private boolean uploadLog(PlayLoggingClient.PlayLogRequest logRequest) {
        synchronized (CLIENT_SERVER_TIME_ADJUSTMENT_LOCK) {
            if (sClientServerTimeAdjustmentMs == null) {
                sClientServerTimeAdjustmentMs = this.mServerTimestampFetcher.getClientServerTimeAdjustmentMs(this.mInitClientTimeOffset + SystemClock.elapsedRealtime());
            }
        }
        Long l = sClientServerTimeAdjustmentMs;
        if (l != null) {
            PlayCommonLog.v("clientServerTimeAdjustmentMs = : %s", l);
            logRequest.setClientServerTimeAdjustmentMs(sClientServerTimeAdjustmentMs.longValue());
        }
        PlayCommonAdIdProvider playCommonAdIdProvider = this.mPlayCommonAdIdProvider;
        if (playCommonAdIdProvider != null) {
            String adIdBlocking = playCommonAdIdProvider.getAdIdBlocking();
            Boolean isLimitAdTrackingEnabled = this.mPlayCommonAdIdProvider.isLimitAdTrackingEnabled();
            if (adIdBlocking != null && !adIdBlocking.isEmpty()) {
                logRequest.setAdid(adIdBlocking);
                if (isLimitAdTrackingEnabled != null) {
                    logRequest.setIsLimitAdTrackingEnabled(isLimitAdTrackingEnabled.booleanValue());
                }
            }
        }
        String authToken = getAuthToken(this.mAccount);
        if (TextUtils.isEmpty(authToken) && this.mAccount != null) {
            PlayCommonLog.w("Deferring log upload because couldn't retrieve auth token", new Object[0]);
            if (getLogUploadListener() != null) {
                if (this.mLogsUploadDeferredNotifierRunnable == null) {
                    this.mLogsUploadDeferredNotifierRunnable = new Runnable() { // from class: com.google.android.play.analytics.PlayEventLogger.5
                        @Override // java.lang.Runnable
                        public void run() {
                            if (PlayEventLogger.this.getLogUploadListener() != null) {
                                PlayEventLogger.this.getLogUploadListener().onUploadDeferredMissingAuthToken();
                            }
                        }
                    };
                }
                this.mCallbackHandler.post(this.mLogsUploadDeferredNotifierRunnable);
            }
            return false;
        }
        try {
            HttpURLConnection makeConnection = makeConnection(authToken);
            if (makeConnection == null) {
                PlayCommonLog.i("Failed to connect to server: request was blocked", new Object[0]);
                return true;
            }
            try {
                return handleResponse(makeConnection, authToken, sendRequest(makeConnection, logRequest));
            } catch (IOException e) {
                PlayCommonLog.e("Failed to upload logs: %s", e.toString());
                this.mMetalogHelper.addUploadException(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.Exception.forNumber(Metalog.LogsUploadAttempt.Exception.FAILED_UPLOAD_LOGS_TO_ODYSSEY.getNumber()));
                return false;
            } finally {
                makeConnection.disconnect();
            }
        } catch (IOException e2) {
            PlayCommonLog.e("Failed to connect to server: %s", e2.toString());
            this.mMetalogHelper.addUploadException(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.Exception.forNumber(Metalog.LogsUploadAttempt.Exception.FAILED_CONNECT_TO_ODYSSEY.getNumber()));
            return false;
        }
    }

    private HttpURLConnection makeConnection(String authToken) throws IOException {
        String apply = UrlRules.getRules(this.mResolver).matchRule(this.mServerUrl).apply(this.mServerUrl);
        if (TextUtils.isEmpty(apply)) {
            return null;
        }
        PlayCommonLog.i("Connecting to server: %s", apply);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(apply).openConnection();
        httpURLConnection.setConnectTimeout(this.mServerTimeoutMs);
        httpURLConnection.setReadTimeout(this.mServerTimeoutMs);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/x-gzip");
        httpURLConnection.setRequestProperty("User-Agent", this.mUserAgent);
        if (this.mCookie != null) {
            httpURLConnection.setRequestProperty("Cookie", this.mCookie);
        }
        if (authToken != null) {
            String valueOf = String.valueOf(this.mAuthTokenType.startsWith("oauth2:") ? "Bearer " : "GoogleLogin auth=");
            String valueOf2 = String.valueOf(authToken);
            httpURLConnection.setRequestProperty("Authorization", valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        }
        int i = this.mStreamingChunkSizeByte;
        if (i != -1) {
            httpURLConnection.setChunkedStreamingMode(i);
        }
        httpURLConnection.connect();
        return httpURLConnection;
    }

    int sendRequest(HttpURLConnection connection, PlayLoggingClient.PlayLogRequest logRequest) throws IOException {
        PlayCommonLog.d("Uploading %d logs...", Integer.valueOf(logRequest.serializedLogEvents.length));
        OutputStream outputStream = connection.getOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            CountingOutputStream countingOutputStream = new CountingOutputStream(gZIPOutputStream);
            countingOutputStream.write(MessageNano.toByteArray(logRequest));
            countingOutputStream.flush();
            int count = (int) countingOutputStream.getCount();
            countingOutputStream.close();
            gZIPOutputStream.close();
            if (outputStream != null) {
                outputStream.close();
            }
            return count;
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th2) {
                    ThrowableExtension.addSuppressed(th, th2);
                }
            }
            throw th;
        }
    }

    private boolean handleResponse(HttpURLConnection connection, String authToken, int logSize) throws IOException {
        int responseCode = connection.getResponseCode();
        this.mMetalogHelper.setResponseCode(responseCode);
        String responseMessage = connection.getResponseMessage();
        boolean z = true;
        boolean z2 = false;
        if (200 > responseCode || responseCode >= 300) {
            if (300 <= responseCode && responseCode < 400) {
                PlayCommonLog.e("Too many redirects for HttpUrlConnection: %d", Integer.valueOf(responseCode));
                return false;
            } else if (responseCode == 400) {
                PlayCommonLog.e("Server returned 400... deleting local malformed logs", new Object[0]);
                return true;
            } else if (responseCode == 401) {
                PlayCommonLog.w("Server returned 401... invalidating auth token", new Object[0]);
                if (this.mAccount != null) {
                    AccountManager.get(this.mContext).invalidateAuthToken(this.mAccount.type, authToken);
                    return false;
                }
                return false;
            } else if (responseCode == 500) {
                PlayCommonLog.w("Server returned 500... server crashed", new Object[0]);
                return false;
            } else if (responseCode == 501) {
                PlayCommonLog.w("Server returned 501... service doesn't seem to exist", new Object[0]);
                return false;
            } else if (responseCode == 502) {
                PlayCommonLog.w("Server returned 502... servers are down", new Object[0]);
                return false;
            } else if (responseCode != 503) {
                if (responseCode == 504) {
                    PlayCommonLog.w("Server returned 504... timeout", new Object[0]);
                    return false;
                }
                PlayCommonLog.e("Unexpected error received from server: %d %s", Integer.valueOf(responseCode), responseMessage);
                return true;
            } else {
                String headerField = connection.getHeaderField("Retry-After");
                if (headerField != null) {
                    try {
                        long longValue = Long.valueOf(headerField).longValue();
                        PlayCommonLog.w("Server said to retry after %d seconds", Long.valueOf(longValue));
                        setNextUploadTimeAfter(longValue * 1000);
                        z2 = true;
                    } catch (NumberFormatException e) {
                        String valueOf = String.valueOf(headerField);
                        PlayCommonLog.e(valueOf.length() != 0 ? "Unknown retry value: %s".concat(valueOf) : new String("Unknown retry value: %s"), new Object[0]);
                        this.mMetalogHelper.addUploadException(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.Exception.forNumber(Metalog.LogsUploadAttempt.Exception.INVALID_RETRY_AFTER_FIELD.getNumber()));
                    }
                    z = !z2;
                } else {
                    PlayCommonLog.e("Status 503 without retry-after header", new Object[0]);
                }
                return z;
            }
        }
        PlayCommonLog.i("Successfully uploaded logs.", new Object[0]);
        this.mMetalogHelper.clear();
        this.mMetalogHelper.updateCurrentTempBufferMaxSize((int) this.mPlayRollingFileStream.tempBufferSize());
        this.mMetalogHelper.setSuccessfulLogUploadRequestCountToOne();
        this.mMetalogHelper.setLogUploadSizeByte(logSize);
        handleResponseBodyQuietly(connection);
        return true;
    }

    private void handleResponseBodyQuietly(HttpURLConnection connection) {
        try {
            InputStream inputStream = connection.getInputStream();
            PlayLoggingClient.LogResponse parseFrom = PlayLoggingClient.LogResponse.parseFrom(createByteArrayFrom(inputStream, connection.getContentLength()), ExtensionRegistryLite.getEmptyRegistry());
            if (this.mDebugModeDelayBetweenUploadMs > 0) {
                setNextUploadTimeAfter(this.mDebugModeDelayBetweenUploadMs);
            } else if (parseFrom.getNextRequestWaitMillis() >= 0) {
                setNextUploadTimeAfter(parseFrom.getNextRequestWaitMillis());
            }
            this.mMetalogHelper.setLastSuccessfulUploadTimeMs(parseFrom.getServerTimeMs());
            inputStream.close();
        } catch (InvalidProtocolBufferException e) {
            PlayCommonLog.e("Error parsing content: %s", e.toString());
        } catch (IOException e2) {
            PlayCommonLog.e("Error reading the content of the response body: %s", e2.toString());
        } catch (IllegalStateException e3) {
            PlayCommonLog.e("Error getting the content of the response body: %s", e3.toString());
        }
    }

    private static byte[] createByteArrayFrom(InputStream inputStream, int expectedStreamLength) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        int read;
        if (expectedStreamLength > 0) {
            byteArrayOutputStream = new ByteArrayOutputStream(expectedStreamLength);
        } else {
            byteArrayOutputStream = new ByteArrayOutputStream();
        }
        byte[] bArr = new byte[128];
        do {
            read = inputStream.read(bArr);
            if (read > 0) {
                byteArrayOutputStream.write(bArr, 0, read);
                continue;
            }
        } while (read >= 0);
        return byteArrayOutputStream.toByteArray();
    }

    private void setNextUploadTimeAfter(long waitTimeInMillis) {
        this.mNextAllowedUploadTimeMs = System.currentTimeMillis() + Math.max(getMinDelaysBetweenUploadsMs(), waitTimeInMillis);
    }

    private String getAuthToken(Account account) {
        if (account == null) {
            PlayCommonLog.w("No account for auth token provided", new Object[0]);
            return null;
        }
        try {
            return AccountManager.get(this.mContext).blockingGetAuthToken(account, this.mAuthTokenType, true);
        } catch (AuthenticatorException e) {
            PlayCommonLog.e("Failed to get auth token: %s", e.toString());
            this.mMetalogHelper.addUploadException(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.Exception.forNumber(Metalog.LogsUploadAttempt.Exception.FAILED_GET_AUTH_TOKEN_AUTHENTICATOR_EXCEPTION.getNumber()));
            return null;
        } catch (OperationCanceledException e2) {
            PlayCommonLog.e("Failed to get auth token: %s", e2.toString());
            this.mMetalogHelper.addUploadException(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.Exception.forNumber(Metalog.LogsUploadAttempt.Exception.FAILED_GET_AUTH_TOKEN_OPERATION_CANCELLED_EXCEPTION.getNumber()));
            return null;
        } catch (IOException e3) {
            PlayCommonLog.e("Failed to get auth token: %s", e3.toString());
            this.mMetalogHelper.addUploadException(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.Exception.forNumber(Metalog.LogsUploadAttempt.Exception.FAILED_GET_AUTH_TOKEN_IO_EXCEPTION.getNumber()));
            return null;
        } catch (IllegalArgumentException e4) {
            PlayCommonLog.e("Failed to get auth token: %s", e4.toString());
            this.mMetalogHelper.addUploadException(com.google.android.play.analytics.nano.Metalog.LogsUploadAttempt.Exception.forNumber(Metalog.LogsUploadAttempt.Exception.FAILED_GET_AUTH_TOKEN_ILLEGAL_ARGUMENT_EXCEPTION.getNumber()));
            return null;
        }
    }

    private static void maybeRenameLegacyDir(Account account, File baseDir, File newDir) {
        if (account == null || newDir.exists()) {
            return;
        }
        File file = new File(baseDir, Uri.encode(account.name));
        if (file.exists() && file.isDirectory()) {
            file.renameTo(newDir);
        }
    }

    private static String getRadioVersion() {
        if (Build.VERSION.SDK_INT >= 14) {
            return Build.getRadioVersion();
        }
        return Build.RADIO;
    }

    void recordPlayCommonInfo(PlayLoggingClient.PlayLogEvent event, PlayLoggingClient.PlayCommonInfo playCommonInfo) {
        event.playCommonInfo = playCommonInfo;
        if (event.playCommonInfo == null && (this.mEnableDeviceOrientationLogging || this.mEnableDeviceInteractiveStateLogging || this.mEnableAppForegroundStateLogging || this.mIsDeviceInRetailMode)) {
            event.playCommonInfo = this.mProtoCache.obtainCommonInfo();
        }
        if (this.mEnableDeviceOrientationLogging) {
            setOrientationIfEmpty(event.playCommonInfo);
        }
        if (this.mEnableDeviceInteractiveStateLogging) {
            setDeviceInteractiveStateIfEmpty(event.playCommonInfo);
        }
        if (this.mEnableAppForegroundStateLogging) {
            setAppForegroundStateIfEmpty(event.playCommonInfo);
        }
        if (this.mIsDeviceInRetailMode) {
            setRetailModeStateIfEmpty(event.playCommonInfo);
        }
    }

    private void setOrientationIfEmpty(PlayLoggingClient.PlayCommonInfo playCommonInfo) {
        if (playCommonInfo.hasDeviceOrientation()) {
            return;
        }
        int i = this.mContext.getResources().getConfiguration().orientation;
        if (i == 1) {
            playCommonInfo.setDeviceOrientation(OrientationTypeProto.OrientationType.Id.ORIENTATION_PORTRAIT);
        } else if (i == 2) {
            playCommonInfo.setDeviceOrientation(OrientationTypeProto.OrientationType.Id.ORIENTATION_LANDSCAPE);
        } else {
            playCommonInfo.setDeviceOrientation(OrientationTypeProto.OrientationType.Id.ORIENTATION_UNDEFINED);
        }
    }

    private void setDeviceInteractiveStateIfEmpty(PlayLoggingClient.PlayCommonInfo playCommonInfo) {
        if (playCommonInfo.hasIsDeviceInteractive()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            playCommonInfo.setIsDeviceInteractive(this.mPowerManager.isInteractive());
        } else {
            playCommonInfo.setIsDeviceInteractive(this.mPowerManager.isScreenOn());
        }
    }

    private void setAppForegroundStateIfEmpty(PlayLoggingClient.PlayCommonInfo playCommonInfo) {
        AppLifecycleStatus appLifecycleStatus;
        if (playCommonInfo.hasIsAppInForeground() || (appLifecycleStatus = this.mAppLifecycleStatus) == null) {
            return;
        }
        playCommonInfo.setIsAppInForeground(!appLifecycleStatus.isInBackgroundInstant());
    }

    private void setRetailModeStateIfEmpty(PlayLoggingClient.PlayCommonInfo playCommonInfo) {
        if (playCommonInfo.hasIsDeviceInRetailMode()) {
            return;
        }
        playCommonInfo.setIsDeviceInRetailMode(true);
    }

    private PlayLoggingClient.ClientInfo getFullClientInfo() {
        PlayLoggingClient.AndroidClientInfo.Builder deviceId = PlayLoggingClient.AndroidClientInfo.newBuilder().setAndroidId(this.mAndroidId).setDeviceId(this.mDeviceId);
        if (!TextUtils.isEmpty(this.mLoggingId)) {
            deviceId.setLoggingId(this.mLoggingId);
        }
        deviceId.setSdkVersion(Build.VERSION.SDK_INT).setManufacturer(Build.MANUFACTURER).setModel(Build.MODEL).setProduct(Build.PRODUCT).setHardware(Build.HARDWARE).setDevice(Build.DEVICE).setOsBuild(Build.ID).setBrand(Build.BRAND).setBoard(Build.BOARD).setFingerprint(Build.FINGERPRINT);
        String radioVersion = getRadioVersion();
        if (!TextUtils.isEmpty(radioVersion)) {
            deviceId.setRadioVersion(radioVersion);
        }
        if (!TextUtils.isEmpty(this.mMccmnc)) {
            deviceId.setMccMnc(this.mMccmnc);
        }
        deviceId.setLocale(Locale.getDefault().getLanguage());
        if (!TextUtils.isEmpty(this.mCountry)) {
            deviceId.setCountry(this.mCountry);
        }
        int i = this.mGcoreVersion;
        if (i != -1) {
            deviceId.setGmsCoreVersionCode(i);
        }
        if (PlayUtils.isSidewinderDevice(this.mContext)) {
            deviceId.setIsSidewinderDevice(true);
        }
        if (!TextUtils.isEmpty(this.mAppVersion)) {
            deviceId.setApplicationBuild(this.mAppVersion);
        }
        PairedInfo pairedInfo = this.mPairedInfo;
        if (pairedInfo != null && pairedInfo.shouldPopulate()) {
            deviceId.setPairedType(this.mPairedInfo.getProtoValue());
        }
        if (this.mIsMultiSimDevice) {
            deviceId.setIsMultiSimDevice(true);
        }
        DistributionAgreement distributionAgreement = this.mDeviceDistributionAgreement;
        if (distributionAgreement != null && distributionAgreement.shouldPopulate()) {
            deviceId.setDeviceDistributionAgreement(this.mDeviceDistributionAgreement.getProtoValue());
        }
        return PlayLoggingClient.ClientInfo.newBuilder().setAndroidClientInfo(deviceId).setClientType(ClientAnalytics.ClientInfo.ClientType.ANDROID).build();
    }

    private PlayLoggingClient.ClientInfo getCachedSimpleClientInfo() {
        Object sSimpleEventClientInfo = null;
        synchronized (cachedClientInfoLock) {
            if (sSimpleEventClientInfo == null) {
                PlayLoggingClient.AndroidClientInfo.Builder newBuilder = PlayLoggingClient.AndroidClientInfo.newBuilder();
                if (!TextUtils.isEmpty(this.mAppVersion)) {
                    newBuilder.setApplicationBuild(this.mAppVersion);
                }
                sSimpleEventClientInfo = PlayLoggingClient.ClientInfo.newBuilder().setAndroidClientInfo(newBuilder).build();
            }
        }
        return sSimpleEventClientInfo;
    }

    private long getCustomDelayBetweenUploadMs(long defaultDelayMs) {
        long j = this.mDebugModeDelayBetweenUploadMs;
        if (j > 0) {
            return j;
        }
        AppLifecycleStatus appLifecycleStatus = this.mAppLifecycleStatus;
        if (appLifecycleStatus != null && !appLifecycleStatus.isInBackgroundDebounced()) {
            long j2 = this.mAppInForegroundDelayBetweenUploadMs;
            if (j2 > 0) {
                return j2;
            }
        }
        return defaultDelayMs;
    }

    long getDelaysBetweenUploadsMs() {
        return getCustomDelayBetweenUploadMs(this.mDelayBetweenUploadsMs);
    }

    long getMinDelaysBetweenUploadsMs() {
        return getCustomDelayBetweenUploadMs(this.mMinDelayBetweenUploadsMs);
    }

    public static Builder builder() {
        return new Builder().setGcoreVersion(-1).setCountry(Locale.getDefault().getCountry()).setCreateDirsOnWrite(true).setShouldSkipCheckingDuplicateAccounts(true);
    }

    /* loaded from: classes2.dex */
    public static final class Builder {
        private Account mAccount;
        private boolean mAlwaysFlushBeforeUpload;
        private long mAndroidId;
        private AppLifecycleStatus mAppLifecycleStatus;
        private String mAppVersion;
        private String mAuthTokenType;
        private Configuration mConfiguration;
        private Context mContext;
        private String mCookie;
        private String mCountry;
        private boolean mCreateDirsOnWrite;
        private DistributionAgreement mDeviceDistributionAgreement;
        private int mGcoreVersion;
        private boolean mIsMultiSimDevice;
        private LogSource mLogSource;
        private LogUploadListener mLogUploadListener;
        private String mLoggingId;
        private String mMccmnc;
        private PairedInfo mPairedInfo;
        private boolean mShouldSkipCheckingDuplicateAccounts;
        private String mUserAgent;

        private Builder() {
        }

        public Builder setContext(Context context) {
            this.mContext = context;
            return this;
        }

        public Builder setLoggingId(String loggingId) {
            this.mLoggingId = loggingId;
            return this;
        }

        public Builder setAuthTokenType(String authTokenType) {
            this.mAuthTokenType = authTokenType;
            return this;
        }

        public Builder setLogSource(LogSource logSource) {
            this.mLogSource = logSource;
            return this;
        }

        public Builder setUserAgent(String userAgent) {
            this.mUserAgent = userAgent;
            return this;
        }

        public Builder setGcoreVersion(int gcoreVersion) {
            this.mGcoreVersion = gcoreVersion;
            return this;
        }

        public Builder setAndroidId(long androidId) {
            this.mAndroidId = androidId;
            return this;
        }

        public Builder setAppVersion(String appVersion) {
            this.mAppVersion = appVersion;
            return this;
        }

        public Builder setMccmnc(String mccmnc) {
            this.mMccmnc = mccmnc;
            return this;
        }

        public Builder setCountry(String country) {
            this.mCountry = country;
            return this;
        }

        public Builder setConfiguration(Configuration configuration) {
            this.mConfiguration = configuration;
            return this;
        }

        public Builder setAccount(Account account) {
            this.mAccount = account;
            return this;
        }

        public Builder setCreateDirsOnWrite(boolean createDirsOnWrite) {
            this.mCreateDirsOnWrite = createDirsOnWrite;
            return this;
        }

        public Builder setShouldSkipCheckingDuplicateAccounts(boolean shouldSkipCheckingDuplicateAccounts) {
            this.mShouldSkipCheckingDuplicateAccounts = shouldSkipCheckingDuplicateAccounts;
            return this;
        }

        public PlayEventLogger build() {
            checkRequiredField(this.mContext, "Context");
            checkRequiredField(this.mLogSource, "LogSource");
            checkRequiredField(this.mConfiguration, "Configuration");
            return new PlayEventLogger(this.mContext, this.mLoggingId, this.mAuthTokenType, this.mLogSource, this.mUserAgent, this.mGcoreVersion, this.mAndroidId, this.mAppVersion, this.mMccmnc, this.mCountry, this.mConfiguration, this.mAccount, this.mCreateDirsOnWrite, this.mIsMultiSimDevice, this.mShouldSkipCheckingDuplicateAccounts, this.mPairedInfo, this.mAppLifecycleStatus, this.mAlwaysFlushBeforeUpload, this.mLogUploadListener, this.mCookie, this.mDeviceDistributionAgreement);
        }

        private static void checkRequiredField(Object field, String name) {
            if (field == null) {
                throw new IllegalStateException(String.valueOf(name).concat(" must be set when building a PlayEventLogger!"));
            }
        }
    }
}
