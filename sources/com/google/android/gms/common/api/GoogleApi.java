package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.ApiKey;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.GoogleApiWrapper;
import com.google.android.gms.common.api.internal.NonGmsServiceBrokerClient;
import com.google.android.gms.common.api.internal.SignInCoordinator;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class GoogleApi<O extends Api.ApiOptions> {
    private final Api<O> mApi;
    private final ApiKey<O> mApiKey;
    private final O mApiOptions;
    private final String mAttributionTag;
    private final Context mContext;
    private final int mId;
    private final Looper mLooper;
    protected final GoogleApiManager mManager;
    private final StatusExceptionMapper mMapper;
    private final GoogleApiClient mWrapper;

    /* loaded from: classes.dex */
    public class Settings {
        public static final Settings DEFAULT_SETTINGS = new Builder().build();
        public final Looper looper;
        public final StatusExceptionMapper mapper;

        /* loaded from: classes.dex */
        public class Builder {
            private Account mAccount;
            private Looper mLooper;
            private StatusExceptionMapper mMapper;

            public Settings build() {
                if (this.mMapper == null) {
                    this.mMapper = new ApiExceptionMapper();
                }
                if (this.mLooper == null) {
                    this.mLooper = Looper.getMainLooper();
                }
                return new Settings(this.mMapper, this.mAccount, this.mLooper);
            }
        }

        private Settings(StatusExceptionMapper statusExceptionMapper, Account account, Looper looper) {
            this.mapper = statusExceptionMapper;
            this.looper = looper;
        }
    }

    public GoogleApi(Context context, Api<O> api, O o, Settings settings) {
        Preconditions.checkNotNull(context, "Null context is not permitted.");
        Preconditions.checkNotNull(api, "Api must not be null.");
        Preconditions.checkNotNull(settings, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        String attributionTag = getAttributionTag(context);
        this.mAttributionTag = attributionTag;
        this.mApi = api;
        this.mApiOptions = o;
        this.mLooper = settings.looper;
        this.mApiKey = ApiKey.getSharedApiKey(api, o, attributionTag);
        this.mWrapper = new GoogleApiWrapper(this);
        GoogleApiManager googleApiManager = GoogleApiManager.getInstance(applicationContext);
        this.mManager = googleApiManager;
        this.mId = googleApiManager.getNextInstanceId();
        this.mMapper = settings.mapper;
        googleApiManager.register(this);
    }

    private <TResult, A extends Api.AnyClient> Task<TResult> doNonListenerCall(int i, TaskApiCall<A, TResult> taskApiCall) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.mManager.execute(this, i, taskApiCall, taskCompletionSource, this.mMapper);
        return taskCompletionSource.getTask();
    }

    private Account getAccount() {
        GoogleSignInAccount googleSignInAccount;
        O o = this.mApiOptions;
        if (!(o instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccount = ((Api.ApiOptions.HasGoogleSignInAccountOptions) o).getGoogleSignInAccount()) == null) {
            O o2 = this.mApiOptions;
            if (o2 instanceof Api.ApiOptions.HasAccountOptions) {
                return ((Api.ApiOptions.HasAccountOptions) o2).getAccount();
            }
            return null;
        }
        return googleSignInAccount.getAccount();
    }

    private static String getAttributionTag(Object obj) {
        if (PlatformVersion.isAtLeastR()) {
            try {
                return (String) Context.class.getMethod("getAttributionTag", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException e) {
                return null;
            } catch (NoSuchMethodException e2) {
                return null;
            } catch (InvocationTargetException e3) {
                return null;
            }
        }
        return null;
    }

    private Set<Scope> getRequiredScopes() {
        GoogleSignInAccount googleSignInAccount;
        O o = this.mApiOptions;
        if ((o instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) && (googleSignInAccount = ((Api.ApiOptions.HasGoogleSignInAccountOptions) o).getGoogleSignInAccount()) != null) {
            return googleSignInAccount.getRequestedScopes();
        }
        return Collections.emptySet();
    }

    public Api.Client buildApiClient(Looper looper, GoogleApiManager.ClientConnection<O> clientConnection) {
        Api.Client buildClient = ((Api.AbstractClientBuilder) Preconditions.checkNotNull(this.mApi.getClientBuilder())).buildClient(this.mContext, looper, createClientSettingsBuilder().build(), (ClientSettings) this.mApiOptions, (GoogleApiClient.ConnectionCallbacks) clientConnection, (GoogleApiClient.OnConnectionFailedListener) clientConnection);
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (buildClient instanceof BaseGmsClient)) {
            ((BaseGmsClient) buildClient).setAttributionTag(contextAttributionTag);
        }
        if (contextAttributionTag != null && (buildClient instanceof NonGmsServiceBrokerClient)) {
            ((NonGmsServiceBrokerClient) buildClient).setAttributionTag(contextAttributionTag);
        }
        return buildClient;
    }

    protected ClientSettings.Builder createClientSettingsBuilder() {
        return new ClientSettings.Builder().setAccount(getAccount()).addAllRequiredScopes(getRequiredScopes()).setRealClientClassName(this.mContext.getClass().getName()).setRealClientPackageName(this.mContext.getPackageName());
    }

    public SignInCoordinator createSignInCoordinator(Context context, Handler handler) {
        return new SignInCoordinator(context, handler, createClientSettingsBuilder().build());
    }

    public <TResult, A extends Api.AnyClient> Task<TResult> doBestEffortWrite(TaskApiCall<A, TResult> taskApiCall) {
        return doNonListenerCall(2, taskApiCall);
    }

    public <TResult, A extends Api.AnyClient> Task<TResult> doRead(TaskApiCall<A, TResult> taskApiCall) {
        return doNonListenerCall(0, taskApiCall);
    }

    public ApiKey<O> getApiKey() {
        return this.mApiKey;
    }

    protected String getContextAttributionTag() {
        return this.mAttributionTag;
    }

    public int getInstanceId() {
        return this.mId;
    }
}
