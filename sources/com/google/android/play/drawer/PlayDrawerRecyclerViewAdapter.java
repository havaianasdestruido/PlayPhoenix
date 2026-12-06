package com.google.android.play.drawer;

import android.accounts.Account;
import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.android.finsky.protos.nano.DocV2;
import com.google.android.finsky.protos.nano.PlusProfileResponse;
import com.google.android.finsky.protos.nano.UserProfile;
import com.google.android.play.R;
import com.google.android.play.dfe.api.PlayDfeApiProvider;
import com.google.android.play.drawer.PlayDrawerDownloadSwitchRow;
import com.google.android.play.drawer.PlayDrawerLayout;
import com.google.android.play.drawer.PlayDrawerProfileInfoView;
import com.google.android.play.drawer.PlayDrawerRecyclerView;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.utils.PlayCommonLog;
import com.google.android.play.utils.PlayUtils;
import com.google.android.play.utils.config.PlayG;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class PlayDrawerRecyclerViewAdapter extends RecyclerView.Adapter<PlayDrawerRecyclerView.PlayDrawerViewHolder> implements PlayDrawerAdapter {
    private boolean mAccountListExpanded;
    private PlayDrawerLayout.AccountNameSanitizer mAccountNameSanitizer;
    private BitmapLoader mBitmapLoader;
    private Context mContext;
    private Account mCurrentAccount;
    private boolean mCurrentAvatarClickable;
    private boolean mDownloadOnlyEnabled;
    private PlayDrawerLayout.PlayDrawerDownloadSwitchConfig mDownloadSwitchConfig;
    private boolean mHasAccounts;
    private LayoutInflater mInflater;
    private boolean mIsMiniProfile;
    private PlayDfeApiProvider mPlayDfeApiProvider;
    private PlayDrawerLayout.PlayDrawerContentClickListener mPlayDrawerContentClickListener;
    private PlayDrawerLayout mPlayDrawerLayout;
    private int mPlayLogoId;
    private int mProfileContainerPosition;
    private final PlayDrawerRecyclerView mRecyclerView;
    private boolean mShowDownloadOnlyToggle;
    private boolean mUseUserProfileEndpoint;
    private final List<PlayDrawerLayout.PlayDrawerPrimaryAction> mPrimaryActions = new ArrayList();
    private final List<PlayDrawerLayout.PlayDrawerSecondaryAction> mSecondaryActions = new ArrayList();
    private Account[] mNonCurrentAccounts = new Account[0];
    private final Map<String, DocV2> mAccountDocV2s = new HashMap();
    private final Set<String> mIsAccountDocLoaded = new HashSet();
    private boolean mDisableRpcRequests = false;
    private boolean mShowAccountSwitcher = true;

    public PlayDrawerRecyclerViewAdapter(PlayDrawerRecyclerView view) {
        this.mRecyclerView = view;
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mRecyclerView.getContext()));
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.setItemViewCacheSize(PlayG.playdrawerRecyclerViewCacheSize.get().intValue());
    }

    @Override // com.google.android.play.drawer.PlayDrawerAdapter
    public void configure(Context context, boolean isAccountListExpanded, PlayDrawerLayout.PlayDrawerContentClickListener playDrawerContentClickListener, PlayDfeApiProvider playDfeApiProvider, BitmapLoader bitmapLoader, PlayDrawerLayout playDrawerLayout, boolean isMiniProfile, PlayDrawerLayout.AccountNameSanitizer accountNameSanitizer, boolean useUserProfileEndpoint, boolean showAccountSwitcher, int playLogoId) {
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.mPlayDfeApiProvider = playDfeApiProvider;
        this.mBitmapLoader = bitmapLoader;
        this.mPlayDrawerContentClickListener = playDrawerContentClickListener;
        this.mPlayDrawerLayout = playDrawerLayout;
        this.mShowAccountSwitcher = showAccountSwitcher;
        this.mProfileContainerPosition = -1;
        this.mAccountListExpanded = isAccountListExpanded;
        this.mIsMiniProfile = isMiniProfile;
        this.mUseUserProfileEndpoint = useUserProfileEndpoint;
        this.mRecyclerView.setAdapter(this);
        if (accountNameSanitizer == null) {
            accountNameSanitizer = new PlayDrawerLayout.AccountNameSanitizer(this) { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.1
                @Override // com.google.android.play.drawer.PlayDrawerLayout.AccountNameSanitizer
                public String sanitize(Account account) {
                    return account.name;
                }
            };
        }
        this.mAccountNameSanitizer = accountNameSanitizer;
        this.mPlayLogoId = playLogoId;
    }

    @Override // com.google.android.play.drawer.PlayDrawerAdapter
    public void updateContent(String currentAccountName, Account[] accounts, List<PlayDrawerLayout.PlayDrawerPrimaryAction> primaryActions, PlayDrawerLayout.PlayDrawerDownloadSwitchConfig downloadSwitchConfig, List<PlayDrawerLayout.PlayDrawerSecondaryAction> secondaryActions) {
        updateAccounts(currentAccountName, accounts);
        updatePrimaryActions(primaryActions);
        updateSecondaryActions(secondaryActions);
        updateDownloadSwitchConfig(downloadSwitchConfig);
    }

    private void updateAccounts(String currentAccountName, Account[] accounts) {
        boolean z;
        boolean z2;
        boolean z3;
        if (!this.mShowAccountSwitcher) {
            return;
        }
        int length = accounts.length;
        int i = 0;
        if (length == 0) {
            if (this.mHasAccounts) {
                this.mCurrentAccount = null;
                this.mNonCurrentAccounts = new Account[0];
                this.mHasAccounts = false;
                notifyItemRemoved(0);
                return;
            }
            return;
        }
        if (this.mIsAccountDocLoaded.contains(currentAccountName)) {
            z = false;
        } else {
            z = true;
        }
        Account account = this.mCurrentAccount;
        z = (account == null || !currentAccountName.equals(account.name)) ? true : true;
        int i2 = length - 1;
        Account[] accountArr = new Account[i2];
        if (this.mNonCurrentAccounts.length != i2) {
            z = true;
        }
        int length2 = accounts.length;
        boolean z4 = z;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= length2) {
                z2 = z4;
                break;
            }
            Account account2 = accounts[i3];
            if (currentAccountName.equals(account2.name)) {
                this.mCurrentAccount = account2;
            } else if (i4 == i2) {
                PlayCommonLog.e("current account not found in accounts", new Object[i]);
                this.mCurrentAccount = account2;
                z2 = true;
                break;
            } else {
                int i5 = i4 + 1;
                accountArr[i4] = account2;
                if (!z4) {
                    Account[] accountArr2 = this.mNonCurrentAccounts;
                    int length3 = accountArr2.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z3 = false;
                            break;
                        } else if (!accountArr2[i6].name.equals(account2.name)) {
                            i6++;
                        } else {
                            z3 = true;
                            break;
                        }
                    }
                    if (!z3) {
                        i4 = i5;
                        z4 = true;
                    }
                }
                i4 = i5;
            }
            i3++;
            i = 0;
        }
        if (z2) {
            this.mHasAccounts = length > 0;
            this.mNonCurrentAccounts = accountArr;
            notifyItemChanged(0);
        }
    }

    private void updatePrimaryActions(List<PlayDrawerLayout.PlayDrawerPrimaryAction> primaryActions) {
        if (primaryActions.equals(this.mPrimaryActions)) {
            return;
        }
        int size = this.mPrimaryActions.size();
        this.mPrimaryActions.clear();
        this.mPrimaryActions.addAll(primaryActions);
        if (!this.mAccountListExpanded) {
            updateItemRangeForList(getPrimaryActionStartPosition(), size, this.mPrimaryActions);
        }
    }

    private void updateSecondaryActions(List<PlayDrawerLayout.PlayDrawerSecondaryAction> secondaryActions) {
        if (secondaryActions.equals(this.mSecondaryActions)) {
            return;
        }
        int size = this.mSecondaryActions.size();
        this.mSecondaryActions.clear();
        this.mSecondaryActions.addAll(secondaryActions);
        if (!this.mAccountListExpanded) {
            updateItemRangeForList(getPrimaryActionStartPosition() + this.mPrimaryActions.size() + 1, size, this.mSecondaryActions);
        }
    }

    private void updateDownloadSwitchConfig(PlayDrawerLayout.PlayDrawerDownloadSwitchConfig downloadSwitchConfig) {
        int primaryActionStartPosition = getPrimaryActionStartPosition() + this.mPrimaryActions.size() + 1;
        if (downloadSwitchConfig == null) {
            if (this.mShowDownloadOnlyToggle) {
                this.mDownloadSwitchConfig = null;
                this.mShowDownloadOnlyToggle = false;
                this.mDownloadOnlyEnabled = false;
                notifyItemRemoved(primaryActionStartPosition);
                return;
            }
            return;
        }
        boolean z = this.mShowDownloadOnlyToggle;
        this.mDownloadSwitchConfig = downloadSwitchConfig;
        this.mShowDownloadOnlyToggle = true;
        this.mDownloadOnlyEnabled = downloadSwitchConfig.isChecked;
        if (z) {
            notifyItemChanged(primaryActionStartPosition);
        } else {
            notifyItemInserted(primaryActionStartPosition);
        }
    }

    @Override // com.google.android.play.drawer.PlayDrawerAdapter
    public void collapseAccountListIfNeeded() {
        if (this.mNonCurrentAccounts.length > 0 && this.mAccountListExpanded) {
            toggleAccountsList();
        }
    }

    @Override // com.google.android.play.drawer.PlayDrawerAdapter
    public void setCurrentAvatarClickable(boolean clickable) {
        this.mCurrentAvatarClickable = clickable;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        boolean z = this.mHasAccounts;
        if (!this.mAccountListExpanded) {
            int size = (z ? 1 : 0) + 1 + this.mPrimaryActions.size() + 1;
            if (this.mShowDownloadOnlyToggle) {
                size++;
            }
            return size + this.mSecondaryActions.size();
        }
        return (z ? 1 : 0) + this.mNonCurrentAccounts.length;
    }

    private Object getItem(int position) {
        if (this.mShowAccountSwitcher && this.mHasAccounts) {
            if (position == 0) {
                return this.mCurrentAccount.name;
            }
            position--;
        }
        if (!this.mShowAccountSwitcher) {
            if (position == 0) {
                return null;
            }
            position--;
        }
        if (!this.mShowAccountSwitcher || !this.mAccountListExpanded) {
            if (position == 0) {
                return null;
            }
            int i = position - 1;
            int size = this.mPrimaryActions.size();
            if (i < size) {
                return this.mPrimaryActions.get(i);
            }
            int i2 = i - size;
            if (this.mShowDownloadOnlyToggle) {
                if (i2 == 0) {
                    return this.mDownloadSwitchConfig;
                }
                i2--;
            }
            if (i2 == 0) {
                return null;
            }
            return this.mSecondaryActions.get(i2 - 1);
        }
        return this.mNonCurrentAccounts[position];
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.mShowAccountSwitcher && this.mHasAccounts) {
            if (position == 0) {
                return this.mIsMiniProfile ? 10 : 0;
            }
            position--;
        }
        if (!this.mShowAccountSwitcher) {
            if (position == 0) {
                return 12;
            }
            position--;
        }
        if (this.mShowAccountSwitcher && this.mAccountListExpanded) {
            return this.mIsMiniProfile ? 11 : 1;
        } else if (position == 0) {
            return 2;
        } else {
            int i = position - 1;
            if (i < this.mPrimaryActions.size()) {
                PlayDrawerLayout.PlayDrawerPrimaryAction playDrawerPrimaryAction = this.mPrimaryActions.get(i);
                if (playDrawerPrimaryAction.isSeparator) {
                    return 6;
                }
                if (this.mShowDownloadOnlyToggle && this.mDownloadOnlyEnabled && !playDrawerPrimaryAction.isAvailableInDownloadOnly) {
                    return 5;
                }
                if (playDrawerPrimaryAction.isActive) {
                    return 3;
                }
                return 4;
            }
            int size = i - this.mPrimaryActions.size();
            if (size == 0) {
                return 6;
            }
            int i2 = size - 1;
            if (this.mShowDownloadOnlyToggle && i2 == 0) {
                return 9;
            }
            return 7;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public PlayDrawerRecyclerView.PlayDrawerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View inflate;
        switch (viewType) {
            case 0:
                inflate = this.mInflater.inflate(R.layout.play_drawer_profile_info, parent, false);
                break;
            case 1:
                inflate = this.mInflater.inflate(R.layout.play_drawer_account_row, parent, false);
                break;
            case 2:
                inflate = this.mInflater.inflate(R.layout.play_drawer_primary_actions_top_spacing, parent, false);
                break;
            case 3:
                inflate = inflatePrimaryActionView(parent, true, false);
                break;
            case 4:
                inflate = inflatePrimaryActionView(parent, false, false);
                break;
            case 5:
                inflate = inflatePrimaryActionView(parent, false, true);
                break;
            case 6:
                inflate = this.mInflater.inflate(R.layout.play_drawer_secondary_actions_top_separator, parent, false);
                break;
            case 7:
                inflate = this.mInflater.inflate(R.layout.play_drawer_secondary_action, parent, false);
                break;
            case 8:
            default:
                StringBuilder sb = new StringBuilder(35);
                sb.append("View type ");
                sb.append(viewType);
                sb.append(" not supported");
                throw new UnsupportedOperationException(sb.toString());
            case 9:
                inflate = this.mInflater.inflate(R.layout.play_drawer_download_toggle, parent, false);
                break;
            case 10:
                inflate = this.mInflater.inflate(R.layout.play_drawer_mini_profile_info_view, parent, false);
                break;
            case 11:
                inflate = this.mInflater.inflate(R.layout.play_drawer_mini_account_row, parent, false);
                break;
            case 12:
                inflate = this.mInflater.inflate(this.mPlayLogoId, parent, false);
                inflate.setPadding(inflate.getPaddingLeft(), inflate.getPaddingTop() + PlayUtils.getStatusBarHeight(this.mContext, inflate), inflate.getPaddingRight(), inflate.getPaddingBottom());
                break;
        }
        return new PlayDrawerRecyclerView.PlayDrawerViewHolder(inflate);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(PlayDrawerRecyclerView.PlayDrawerViewHolder viewHolder, int position) {
        int itemViewType = getItemViewType(position);
        Object item = getItem(position);
        switch (itemViewType) {
            case 0:
                bindProfileInfoView(viewHolder.itemView, position);
                return;
            case 1:
                getAccountView(viewHolder.itemView, (Account) item);
                return;
            case 2:
            case 12:
                return;
            case 3:
            case 4:
            case 5:
                bindPrimaryActionView(viewHolder.itemView, position);
                return;
            case 6:
                return;
            case 7:
                bindSecondaryActionView(viewHolder.itemView, (PlayDrawerLayout.PlayDrawerSecondaryAction) item);
                return;
            case 8:
            default:
                StringBuilder sb = new StringBuilder(35);
                sb.append("View type ");
                sb.append(itemViewType);
                sb.append(" not supported");
                throw new UnsupportedOperationException(sb.toString());
            case 9:
                bindDownloadToggleView(viewHolder.itemView);
                return;
            case 10:
                bindMiniProfileInfoView(viewHolder.itemView, position);
                return;
            case 11:
                bindMiniAccountView(viewHolder.itemView, (Account) item);
                return;
        }
    }

    private void bindMiniProfileInfoView(View view, int position) {
        PlayDrawerMiniProfileInfoView playDrawerMiniProfileInfoView = (PlayDrawerMiniProfileInfoView) view;
        this.mProfileContainerPosition = position;
        playDrawerMiniProfileInfoView.setAccountListExpanded(this.mAccountListExpanded);
        playDrawerMiniProfileInfoView.configure(this.mCurrentAccount, this.mAccountNameSanitizer);
        if (this.mNonCurrentAccounts.length > 0) {
            playDrawerMiniProfileInfoView.setAccountListEnabled(true);
            playDrawerMiniProfileInfoView.setAccountTogglerListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onAccountListToggleButtonClicked(!PlayDrawerRecyclerViewAdapter.this.mAccountListExpanded);
                    PlayDrawerRecyclerViewAdapter.this.toggleAccountsList();
                }
            });
            return;
        }
        playDrawerMiniProfileInfoView.setAccountListEnabled(false);
        playDrawerMiniProfileInfoView.setAccountTogglerListener(null);
    }

    private void bindProfileInfoView(View view, int position) {
        final PlayDrawerProfileInfoView playDrawerProfileInfoView = (PlayDrawerProfileInfoView) view;
        this.mProfileContainerPosition = position;
        final Account account = this.mCurrentAccount;
        final String str = account.name;
        playDrawerProfileInfoView.configure(account, this.mNonCurrentAccounts, this.mAccountDocV2s, this.mBitmapLoader, this.mAccountNameSanitizer);
        playDrawerProfileInfoView.setCurrentAvatarClickable(this.mCurrentAvatarClickable);
        if (!this.mDisableRpcRequests) {
            if (this.mUseUserProfileEndpoint) {
                this.mPlayDfeApiProvider.getPlayDfeApi(account).getUserProfile(new Response.Listener<UserProfile.UserProfileResponse>() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.3
                    @Override // com.android.volley.Response.Listener
                    public void onResponse(UserProfile.UserProfileResponse userProfileResponse) {
                        PlayDrawerRecyclerViewAdapter.this.onProfileResponse(userProfileResponse.userProfile, str, playDrawerProfileInfoView, account);
                    }
                }, new Response.ErrorListener(this) { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.4
                    @Override // com.android.volley.Response.ErrorListener
                    public void onErrorResponse(VolleyError error) {
                    }
                }, true);
            } else {
                this.mPlayDfeApiProvider.getPlayDfeApi(account).getPlusProfile(new Response.Listener<PlusProfileResponse>() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.5
                    @Override // com.android.volley.Response.Listener
                    public void onResponse(PlusProfileResponse plusProfileResponse) {
                        PlayDrawerRecyclerViewAdapter.this.onProfileResponse(plusProfileResponse.partialUserProfile, str, playDrawerProfileInfoView, account);
                    }
                }, new Response.ErrorListener(this) { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.6
                    @Override // com.android.volley.Response.ErrorListener
                    public void onErrorResponse(VolleyError error) {
                    }
                }, true);
            }
            loadAllSecondaryAccountDocV2sOnce();
        }
        playDrawerProfileInfoView.setAccountListExpanded(this.mAccountListExpanded);
        playDrawerProfileInfoView.setOnAvatarClickListener(new PlayDrawerProfileInfoView.OnAvatarClickedListener() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.7
            @Override // com.google.android.play.drawer.PlayDrawerProfileInfoView.OnAvatarClickedListener
            public void onAvatarClicked(Account account2) {
                if (account2 == PlayDrawerRecyclerViewAdapter.this.mCurrentAccount) {
                    if (PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onCurrentAccountClicked(PlayDrawerRecyclerViewAdapter.this.mIsAccountDocLoaded.contains(PlayDrawerRecyclerViewAdapter.this.mCurrentAccount.name), (DocV2) PlayDrawerRecyclerViewAdapter.this.mAccountDocV2s.get(PlayDrawerRecyclerViewAdapter.this.mCurrentAccount.name))) {
                        PlayDrawerRecyclerViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                    }
                } else if (PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onSecondaryAccountClicked(account2.name)) {
                    PlayDrawerRecyclerViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        if (this.mNonCurrentAccounts.length > 0) {
            playDrawerProfileInfoView.setAccountListEnabled(true);
            playDrawerProfileInfoView.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.8
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                }
            });
            playDrawerProfileInfoView.setAccountTogglerListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.9
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onAccountListToggleButtonClicked(!PlayDrawerRecyclerViewAdapter.this.mAccountListExpanded);
                    PlayDrawerRecyclerViewAdapter.this.toggleAccountsList();
                }
            });
            return;
        }
        playDrawerProfileInfoView.setAccountListEnabled(false);
        playDrawerProfileInfoView.setOnClickListener(null);
        playDrawerProfileInfoView.setAccountTogglerListener(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProfileResponse(DocV2 newDocV2, String finalCurrentAccountName, PlayDrawerProfileInfoView profileInfoView, Account finalCurrentAccount) {
        DocV2 docV2 = this.mAccountDocV2s.get(finalCurrentAccountName);
        this.mAccountDocV2s.put(finalCurrentAccountName, newDocV2);
        this.mIsAccountDocLoaded.add(finalCurrentAccountName);
        if (isProfileContainerVisible() && docV2 == null && newDocV2 != null && finalCurrentAccountName.equals(this.mCurrentAccount.name)) {
            profileInfoView.configure(finalCurrentAccount, this.mNonCurrentAccounts, this.mAccountDocV2s, this.mBitmapLoader, this.mAccountNameSanitizer);
            notifyItemChanged(0);
        }
    }

    private void loadAllSecondaryAccountDocV2sOnce() {
        int i = 0;
        while (true) {
            Account[] accountArr = this.mNonCurrentAccounts;
            if (i < accountArr.length) {
                Account account = accountArr[i];
                final String str = account.name;
                if (!this.mIsAccountDocLoaded.contains(str)) {
                    if (this.mUseUserProfileEndpoint) {
                        this.mPlayDfeApiProvider.getPlayDfeApi(account).getUserProfile(new Response.Listener<UserProfile.UserProfileResponse>() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.10
                            @Override // com.android.volley.Response.Listener
                            public void onResponse(UserProfile.UserProfileResponse userProfileResponse) {
                                PlayDrawerRecyclerViewAdapter.this.onSecondaryProfilesResponse(userProfileResponse.userProfile, str);
                            }
                        }, new Response.ErrorListener(this) { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.11
                            @Override // com.android.volley.Response.ErrorListener
                            public void onErrorResponse(VolleyError error) {
                            }
                        }, true);
                    } else {
                        this.mPlayDfeApiProvider.getPlayDfeApi(account).getPlusProfile(new Response.Listener<PlusProfileResponse>() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.12
                            @Override // com.android.volley.Response.Listener
                            public void onResponse(PlusProfileResponse plusProfileResponse) {
                                PlayDrawerRecyclerViewAdapter.this.onSecondaryProfilesResponse(plusProfileResponse.partialUserProfile, str);
                            }
                        }, new Response.ErrorListener(this) { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.13
                            @Override // com.android.volley.Response.ErrorListener
                            public void onErrorResponse(VolleyError error) {
                            }
                        }, true);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSecondaryProfilesResponse(DocV2 userProfile, String accountName) {
        boolean z;
        this.mAccountDocV2s.put(accountName, userProfile);
        this.mIsAccountDocLoaded.add(accountName);
        int i = 0;
        while (true) {
            Account[] accountArr = this.mNonCurrentAccounts;
            if (i >= accountArr.length) {
                z = true;
                break;
            }
            if (this.mIsAccountDocLoaded.contains(accountArr[i].name)) {
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            notifyItemChanged(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleAccountsList() {
        notifyItemRangeRemoved(1, getItemCount() - 1);
        this.mAccountListExpanded = !this.mAccountListExpanded;
        notifyItemRangeInserted(1, getItemCount() - 1);
    }

    private View getAccountView(View view, Account account) {
        PlayDrawerAccountRow playDrawerAccountRow = (PlayDrawerAccountRow) view;
        final String str = account.name;
        playDrawerAccountRow.bind(this.mAccountDocV2s.get(str), this.mAccountNameSanitizer.sanitize(account), this.mBitmapLoader);
        playDrawerAccountRow.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.14
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onSecondaryAccountClicked(str)) {
                    PlayDrawerRecyclerViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        return playDrawerAccountRow;
    }

    private void bindMiniAccountView(View view, Account account) {
        PlayDrawerMiniAccountRow playDrawerMiniAccountRow = (PlayDrawerMiniAccountRow) view;
        final String str = account.name;
        playDrawerMiniAccountRow.bind(this.mAccountNameSanitizer.sanitize(account));
        playDrawerMiniAccountRow.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.15
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onSecondaryAccountClicked(str)) {
                    PlayDrawerRecyclerViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
    }

    private View inflatePrimaryActionView(ViewGroup parent, boolean active, boolean disabled) {
        PlayDrawerPrimaryActionView playDrawerPrimaryActionView = (PlayDrawerPrimaryActionView) this.mInflater.inflate(PlayDrawerPrimaryActionView.getLayoutId(active, disabled), parent, false);
        playDrawerPrimaryActionView.init(parent, active, disabled);
        return playDrawerPrimaryActionView;
    }

    private void bindPrimaryActionView(View view, int position) {
        PlayDrawerPrimaryActionView playDrawerPrimaryActionView = (PlayDrawerPrimaryActionView) view;
        final PlayDrawerLayout.PlayDrawerPrimaryAction playDrawerPrimaryAction = (PlayDrawerLayout.PlayDrawerPrimaryAction) getItem(position);
        playDrawerPrimaryActionView.bindPrimaryAction(playDrawerPrimaryAction, PlayUtils.useLtr(this.mContext));
        playDrawerPrimaryActionView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.16
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onPrimaryActionClicked(playDrawerPrimaryAction)) {
                    PlayDrawerRecyclerViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        playDrawerPrimaryActionView.setFocusable(true);
    }

    private void bindSecondaryActionView(View view, final PlayDrawerLayout.PlayDrawerSecondaryAction secondaryAction) {
        TextView textView = (TextView) view;
        textView.setText(secondaryAction.actionText);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.17
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onSecondaryActionClicked(secondaryAction)) {
                    PlayDrawerRecyclerViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        textView.setFocusable(true);
        PlayDrawerUtils.setTextAlignmentStart(textView);
    }

    private View bindDownloadToggleView(View view) {
        PlayDrawerDownloadSwitchRow playDrawerDownloadSwitchRow = (PlayDrawerDownloadSwitchRow) view;
        playDrawerDownloadSwitchRow.configure(this.mDownloadSwitchConfig);
        playDrawerDownloadSwitchRow.setOnCheckedChangeListener(new PlayDrawerDownloadSwitchRow.OnCheckedChangeListener() { // from class: com.google.android.play.drawer.PlayDrawerRecyclerViewAdapter.18
            @Override // com.google.android.play.drawer.PlayDrawerDownloadSwitchRow.OnCheckedChangeListener
            public void onCheckedChanged(PlayDrawerDownloadSwitchRow row, boolean checked) {
                PlayDrawerRecyclerViewAdapter.this.mDownloadOnlyEnabled = checked;
                PlayDrawerRecyclerViewAdapter.this.mPlayDrawerContentClickListener.onDownloadToggleClicked(checked);
            }
        });
        playDrawerDownloadSwitchRow.setCheckedNoCallbacks(this.mDownloadOnlyEnabled);
        return playDrawerDownloadSwitchRow;
    }

    private int getPrimaryActionStartPosition() {
        return (this.mHasAccounts ? 1 : 0) + 0 + 1;
    }

    private void updateItemRangeForList(int startIndex, int oldRange, List<?> newList) {
        if (oldRange == newList.size()) {
            notifyItemRangeChanged(startIndex, oldRange);
            return;
        }
        notifyItemRangeRemoved(startIndex, oldRange);
        notifyItemRangeInserted(startIndex, newList.size());
    }

    @Override // com.google.android.play.drawer.PlayDrawerAdapter
    public void setAccountNameSanitizer(PlayDrawerLayout.AccountNameSanitizer accountNameSanitizer) {
        this.mAccountNameSanitizer = accountNameSanitizer;
    }

    private boolean isProfileContainerVisible() {
        int findFirstVisibleItemPosition = ((LinearLayoutManager) this.mRecyclerView.getLayoutManager()).findFirstVisibleItemPosition();
        int childCount = (this.mRecyclerView.getChildCount() + findFirstVisibleItemPosition) - 1;
        int i = this.mProfileContainerPosition;
        return i >= findFirstVisibleItemPosition && i <= childCount;
    }

    @Override // com.google.android.play.drawer.PlayDrawerAdapter
    public void setDisableRpcRequests(boolean disable) {
        this.mDisableRpcRequests = disable;
    }
}
