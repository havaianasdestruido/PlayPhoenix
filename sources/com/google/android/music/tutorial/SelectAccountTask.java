package com.google.android.music.tutorial;

import java.io.IOException;
import android.accounts.Account;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.widget.Toast;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.cloudclient.EntitlementStatusJson;
import com.google.android.music.cloudclient.MissingJsonFieldException;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.OffersResponseJson;
import com.google.android.music.firebase.appindex.AppIndex;
import com.google.android.music.models.Coupon;
import com.google.android.music.models.SignupNavigationContext;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.api.MusicApiClient;
import com.google.android.music.sync.api.MusicApiClientFactory;
import com.google.android.music.sync.google.model.ConfigEntry;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PrivacyUtil;
import com.google.android.music.utils.async2.MusicExecutors;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class SelectAccountTask {
    private Context mAppContext;
    private Callbacks mCallbacks;
    private Context mContext;
    private boolean mForceFetchOffers;
    private SelectAccountAsyncTask mGetOffersAsyncTask;
    private boolean mIsPostExecutePending;
    private boolean mPreferTryNautilus;
    private SignupNavigationContext mSignupNavigationContext;

    /* loaded from: classes2.dex */
    public interface Callbacks {
        void onAccountSelectError();

        void onAccountSelectSuccess(Account account, EntitlementStatusJson entitlements, OffersResponseJson offersResponseJson);

        void onEntitlementCheckFailed(Coupon coupon);

        void onSelectedAccountInvalidOrDisabled();
    }

    public SelectAccountTask(Context context, Callbacks callbacks, Account account) {
        this.mIsPostExecutePending = false;
        setContextAndCallbacks(context, callbacks);
        initialize(account, null, false, false, SignupNavigationContext.UNKNOWN_SIGNUP_NAVIGATION_CONTEXT);
    }

    private SelectAccountTask() {
        this.mIsPostExecutePending = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize(Account account, Coupon coupon, boolean preferTryNautilus, boolean forceFetchOffers, SignupNavigationContext signupNavigationContext) {
        if (isInitialized()) {
            Log.w("SelectAccountTask", "Task was previously initialized; keeping old values.");
            return;
        }
        this.mPreferTryNautilus = preferTryNautilus;
        this.mForceFetchOffers = forceFetchOffers;
        this.mGetOffersAsyncTask = new SelectAccountAsyncTask(account, coupon);
        this.mSignupNavigationContext = signupNavigationContext;
        beginOffersFetch();
    }

    public boolean isInitialized() {
        return this.mGetOffersAsyncTask != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void beginOffersFetch() {
        if (!isInitialized() || this.mAppContext == null) {
            Log.w("SelectAccountTask", "SelectAccountTask is not yet initialized, cannot get offers.");
        } else if (this.mGetOffersAsyncTask.getStatus() != AsyncTask.Status.PENDING) {
            Log.i("SelectAccountTask", "The offers task is already running, not calling execute again.");
        } else {
            this.mGetOffersAsyncTask.execute(new Void[0]);
        }
    }

    public void reset() {
        cancelOffersFetch();
        this.mContext = null;
        this.mAppContext = null;
        this.mCallbacks = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getTaskResults() {
        if (this.mAppContext != null && isInitialized() && this.mGetOffersAsyncTask.getStatus() == AsyncTask.Status.FINISHED) {
            this.mGetOffersAsyncTask.onPostExecute((Void) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContextAndCallbacks(Context context, Callbacks callbacks) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(callbacks);
        this.mContext = context;
        this.mAppContext = context.getApplicationContext();
        this.mCallbacks = callbacks;
        if (this.mIsPostExecutePending) {
            this.mGetOffersAsyncTask.onPostExecute((Void) null);
            this.mIsPostExecutePending = false;
        }
    }

    private void cancelOffersFetch() {
        if (isInitialized()) {
            this.mGetOffersAsyncTask.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SelectAccountAsyncTask extends AsyncTask<Void, Void, Void> {
        private Account mAccount;
        private final Coupon mCoupon;
        private boolean mEntitlementCheckFailed;
        private EntitlementStatusJson mEntitlements;
        private OffersResponseJson mResponse;

        SelectAccountAsyncTask(Account account, Coupon coupon) {
            this.mAccount = account;
            this.mCoupon = coupon;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... ignored) {
            MusicApiClient createApiClientWithAuthInfo = MusicApiClientFactory.getInstance().createApiClientWithAuthInfo(SelectAccountTask.this.mAppContext, null);
            try {
                if (this.mAccount == null) {
                    autoSelectAccount(createApiClientWithAuthInfo);
                } else {
                    selectSingleAccount(createApiClientWithAuthInfo);
                }
                createApiClientWithAuthInfo.close();
                AppIndex appIndex = Factory.getAppIndex(SelectAccountTask.this.mContext);
                appIndex.await();
                appIndex.clear();
                return null;
            } catch (Throwable th) {
                createApiClientWithAuthInfo.close();
                throw th;
            }
        }

        private void autoSelectAccount(final MusicApiClient musicApiClient) {
            final Account[] availableAccounts = MusicUtils.getAvailableAccounts(SelectAccountTask.this.mAppContext);
            if (availableAccounts.length == 0) {
                return;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(availableAccounts.length);
            final EntitlementStatusJson[] entitlementStatusJsonArr = new EntitlementStatusJson[availableAccounts.length];
            ExecutorService newThreadPoolExecutorService = MusicExecutors.newThreadPoolExecutorService(Runtime.getRuntime().availableProcessors());
            for (int i = 0; i < availableAccounts.length; i++) {
                final int i2 = i;
                newThreadPoolExecutorService.execute(new Runnable() { // from class: com.google.android.music.tutorial.SelectAccountTask.SelectAccountAsyncTask.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            EntitlementStatusJson entitlementsForAccount = SelectAccountAsyncTask.this.getEntitlementsForAccount(musicApiClient, availableAccounts[i2]);
                            synchronized (entitlementStatusJsonArr) {
                                entitlementStatusJsonArr[i2] = entitlementsForAccount;
                            }
                        } finally {
                            countDownLatch.countDown();
                        }
                    }
                });
            }
            try {
                try {
                    if (!countDownLatch.await(5L, TimeUnit.SECONDS)) {
                        this.mEntitlementCheckFailed = true;
                        Log.i("SelectAccountTask", "Unable to fetch entitlements in time, showing account picker");
                        return;
                    }
                } catch (InterruptedException e){
                    Log.e("SelectAccountTask", "Exception while awaiting latch in getOffers", e);
                }
                pickBestAccountFromEntitlements(availableAccounts, entitlementStatusJsonArr);
                if (this.mEntitlements != null) {
                    setAccountInPrefs();
                    if (shouldGetOffers(this.mEntitlements)) {
                        try {
                            try {
                        } catch (Exception e2) {
                        }
                            this.mResponse = getOffersForAccount(Factory.getMusicCloud(SelectAccountTask.this.mAppContext), this.mAccount, false);
                        } catch (Exception e2) {
                        }
                    }
                }
            } finally {
                newThreadPoolExecutorService.shutdown();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public EntitlementStatusJson getEntitlementsForAccount(MusicApiClient musicApiClient, Account account) {
            char c;
            try {
                MusicApiClient.GetResult<ConfigEntry> config = musicApiClient.getConfig(account, new HashMap<>());
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    boolean z = true;
                    if (config.mItems.hasNext()) {
                        ConfigEntry next = config.mItems.next();
                        String str = next.mKey;
                        switch (str.hashCode()) {
                            case -2119885984:
                                if (str.equals("wsAccess")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -643520297:
                                if (str.equals("nautilusAccess")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 562897436:
                                if (str.equals("partridgeAccess")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1036263877:
                                if (str.equals("purchaseAccess")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1285998843:
                                if (str.equals("partridgeManagement")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2075421381:
                                if (str.equals("uploadAccess")) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        if (c == 0) {
                            i = Integer.parseInt(next.mValue);
                        } else if (c == 1) {
                            i2 = Integer.parseInt(next.mValue);
                        } else if (c == 2) {
                            i3 = Integer.parseInt(next.mValue);
                        } else if (c == 3) {
                            i4 = Integer.parseInt(next.mValue);
                        } else if (c == 4) {
                            i5 = Integer.parseInt(next.mValue);
                        } else if (c == 5) {
                            i6 = Integer.parseInt(next.mValue);
                        }
                    } else {
                        if (i < 1 || i2 < 1 || i3 < 1 || i4 < 1 || i5 < 1 || i6 < 1) {
                            z = false;
                        }
                        Preconditions.checkState(z, "Got incomplete entitlements from config sync");
                        return new EntitlementStatusJson(i, i2, i3, i4, i5, i6);
                    }
                }
            } catch (Exception e) {
                String valueOf = String.valueOf(PrivacyUtil.accountNameToString(account.name));
                Log.e("SelectAccountTask", valueOf.length() != 0 ? "Exception fetching config for ".concat(valueOf) : new String("Exception fetching config for "), e);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public OffersResponseJson getOffersForAccount(MusicCloud cloudClient, Account account, boolean redeemOffers)  throws IOException, InterruptedException {
            if (redeemOffers) {
                try {
                    if (this.mCoupon != null) {
                        return cloudClient.getOffersForAccountAndRedeemCoupon(account, this.mCoupon, SelectAccountTask.this.mSignupNavigationContext.getNavigationOrigin());
                    }
                } catch (Exception e) {
                    Log.e("SelectAccountTask", "getOffersFailed", e);
                    return null;
                }
            }
            return cloudClient.getOffersForAccount(account, SelectAccountTask.this.mSignupNavigationContext.getNavigationOrigin());
        }

        private void pickBestAccountFromEntitlements(final Account[] accounts, final EntitlementStatusJson[] allEntitlements) {
            Preconditions.checkArgument(accounts.length == allEntitlements.length && accounts.length > 0);
            int i = RecyclerView.UNDEFINED_DURATION;
            for (int i2 = 0; i2 < accounts.length; i2++) {
                int entitlementScore = getEntitlementScore(allEntitlements[i2]);
                if (entitlementScore > i) {
                    this.mAccount = accounts[i2];
                    this.mEntitlements = allEntitlements[i2];
                    i = entitlementScore;
                }
            }
        }

        private int getEntitlementScore(EntitlementStatusJson entitlements) {
            if (entitlements == null) {
                return -1;
            }
            if (entitlements.isSignedUpForNautilus()) {
                return 16;
            }
            int i = 0;
            if (entitlements.isWoodstockAvailable()) {
                i = 0 + (1 << (SelectAccountTask.this.mPreferTryNautilus ? 2 : 3));
            }
            if (entitlements.isNautilusUpsellAvailable()) {
                i += 1 << (SelectAccountTask.this.mPreferTryNautilus ? 3 : 2);
            }
            if (entitlements.isSignedUpForLocker()) {
                i += 2;
            }
            if (entitlements.isValidMusicAccount()) {
                return i + 1;
            }
            return i;
        }

        private void selectSingleAccount(final MusicApiClient musicApiClient) {
            Preconditions.checkNotNull(this.mAccount);
            ExecutorCompletionService executorCompletionService = new ExecutorCompletionService(MusicExecutors.newThreadPoolExecutorService(Runtime.getRuntime().availableProcessors()));
            executorCompletionService.submit(new Callable<Object>() { // from class: com.google.android.music.tutorial.SelectAccountTask.SelectAccountAsyncTask.2
                @Override // java.util.concurrent.Callable
                public Object call() throws Exception {
                    SelectAccountAsyncTask selectAccountAsyncTask = SelectAccountAsyncTask.this;
                    return selectAccountAsyncTask.getEntitlementsForAccount(musicApiClient, selectAccountAsyncTask.mAccount);
                }
            });
            if (!Feature.get().isAdaptiveSignupEnabled(SelectAccountTask.this.mContext, this.mCoupon)) {
                executorCompletionService.submit(new Callable<Object>() { // from class: com.google.android.music.tutorial.SelectAccountTask.SelectAccountAsyncTask.3
                    @Override // java.util.concurrent.Callable
                    public Object call() throws Exception {
                        MusicCloud musicCloud = Factory.getMusicCloud(SelectAccountTask.this.mAppContext);
                        SelectAccountAsyncTask selectAccountAsyncTask = SelectAccountAsyncTask.this;
                        return selectAccountAsyncTask.getOffersForAccount(musicCloud, selectAccountAsyncTask.mAccount, true);
                    }
                });
            }
            try {
                try {
                    Object obj = executorCompletionService.take().get();
                    if (obj instanceof EntitlementStatusJson) {
                        EntitlementStatusJson entitlementStatusJson = (EntitlementStatusJson) obj;
                        this.mEntitlements = entitlementStatusJson;
                        if (shouldGetOffers(entitlementStatusJson)) {
                            Object obj2 = executorCompletionService.take().get();
                            if (obj2 instanceof OffersResponseJson) {
                                this.mResponse = (OffersResponseJson) obj2;
                            } else {
                                Log.wtf("SelectAccountTask", "Wrong object type returned from completion service");
                            }
                        }
                    } else if (obj instanceof OffersResponseJson) {
                        OffersResponseJson offersResponseJson = (OffersResponseJson) obj;
                        this.mResponse = offersResponseJson;
                        try {
                            this.mEntitlements = offersResponseJson.getEntitlementStatus();
                        } catch (MissingJsonFieldException e) {
                            Log.e("SelectAccountTask", "Offers missing required entitlements", e);
                        }
                    } else {
                        Log.e("SelectAccountTask", "null or wrong object type returned from completion service");
                    }
                    if (this.mEntitlements == null) {
                    }
                } catch (InterruptedException | ExecutionException e2) {
                    Log.e("SelectAccountTask", "Exception while fetching entitlements and offers", e2);
                }
            } finally {
                if (this.mEntitlements != null) {
                    setAccountInPrefs();
                }
            }
        }

        private boolean shouldGetOffers(EntitlementStatusJson entitlements) {
            return entitlements.isNautilusUpsellAvailable() && (SelectAccountTask.this.mForceFetchOffers || SelectAccountTask.this.mPreferTryNautilus || ConfigUtils.forceSignup() || !entitlements.isWoodstockAvailable()) && !Feature.get().isAdaptiveSignupEnabled(SelectAccountTask.this.mContext, this.mCoupon);
        }

        private void setAccountInPrefs() {
            Preconditions.checkNotNull(this.mEntitlements, "Account entitlements must be fetched before calling setAccountInPrefs.");
            MusicPreferences musicPreferences = Factory.getMusicPreferences(SelectAccountTask.this.mAppContext);
            if (!this.mEntitlements.isValidMusicAccount()) {
                musicPreferences.setInvalidStreamingAccountSync(this.mAccount);
            } else {
                musicPreferences.setStreamingAccountSync(this.mAccount);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Void ignored) {
            if (SelectAccountTask.this.mCallbacks == null) {
                SelectAccountTask.this.mIsPostExecutePending = true;
            } else if (this.mEntitlementCheckFailed) {
                SelectAccountTask.this.mCallbacks.onEntitlementCheckFailed(this.mCoupon);
            } else if (this.mEntitlements == null) {
                SelectAccountTask.this.mCallbacks.onAccountSelectError();
            } else {
                if (this.mResponse != null && this.mCoupon != null && Gservices.getBoolean(SelectAccountTask.this.mContext.getContentResolver(), "music_show_coupon_status", false)) {
                    int couponStatus = this.mResponse.getCouponStatus();
                    Toast.makeText(SelectAccountTask.this.mContext, couponStatus != 1 ? couponStatus != 3 ? couponStatus != 4 ? couponStatus != 5 ? couponStatus != 7 ? couponStatus != 8 ? couponStatus != 9 ? SelectAccountTask.this.mContext.getResources().getString(R.string.coupon_status_invalid) : SelectAccountTask.this.mContext.getResources().getString(R.string.coupon_status_ineligible_for_dcb_offer) : SelectAccountTask.this.mContext.getResources().getString(R.string.coupon_status_user_not_eligible_for_family_plan) : SelectAccountTask.this.mContext.getResources().getString(R.string.coupon_status_offer_only_for_new_users) : SelectAccountTask.this.mContext.getResources().getString(R.string.coupon_status_user_not_eligible) : SelectAccountTask.this.mContext.getResources().getString(R.string.coupon_status_expired) : SelectAccountTask.this.mContext.getResources().getString(R.string.coupon_status_already_redeemed) : SelectAccountTask.this.mContext.getResources().getString(R.string.coupon_status_ok), 0).show();
                }
                if (!this.mEntitlements.isValidMusicAccount()) {
                    SelectAccountTask.this.mCallbacks.onSelectedAccountInvalidOrDisabled();
                } else {
                    SelectAccountTask.this.mCallbacks.onAccountSelectSuccess(this.mAccount, this.mEntitlements, this.mResponse);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class SelectAccountTaskFragment extends Fragment {
        public static final String FRAGMENT_TAG = SelectAccountTaskFragment.class.getCanonicalName();
        private SelectAccountTask mSelectAccountTask = new SelectAccountTask();

        @Override // android.support.v4.app.Fragment
        public void onAttach(Context context) {
            super.onAttach(context);
            Preconditions.checkState(context instanceof Callbacks, "Activity must implement SelectAccountTask.Callbacks.");
            this.mSelectAccountTask.setContextAndCallbacks(context, (Callbacks) context);
            this.mSelectAccountTask.beginOffersFetch();
        }

        @Override // android.support.v4.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setRetainInstance(true);
        }

        @Override // android.support.v4.app.Fragment
        public void onDetach() {
            this.mSelectAccountTask.reset();
            super.onDetach();
        }

        public void initialize(Account account, Coupon coupon, boolean preferTryNautilus, boolean forceFetchOffers, SignupNavigationContext signupNavigationContext) {
            this.mSelectAccountTask.initialize(account, coupon, preferTryNautilus, forceFetchOffers, signupNavigationContext);
        }

        public void cancelOffersFetch() {
            this.mSelectAccountTask.reset();
        }

        public void checkCompletion() {
            MusicUtils.assertUiThread();
            this.mSelectAccountTask.getTaskResults();
        }
    }
}
