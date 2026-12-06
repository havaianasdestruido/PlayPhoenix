package com.google.android.play.drawer;

import android.accounts.Account;
import android.content.Context;
import android.support.v4.view.AccessibilityDelegateCompat;
import android.support.v4.view.ViewCompat;
import android.support.v4.view.accessibility.AccessibilityNodeInfoCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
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
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.utils.PlayCommonLog;
import com.google.android.play.utils.PlayUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class PlayDrawerListViewAdapter extends BaseAdapter implements PlayDrawerAdapter {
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
    private final ListView mListView;
    private PlayDfeApiProvider mPlayDfeApiProvider;
    private PlayDrawerLayout.PlayDrawerContentClickListener mPlayDrawerContentClickListener;
    private PlayDrawerLayout mPlayDrawerLayout;
    private int mPlayLogoId;
    private int mProfileContainerPosition;
    private boolean mShowDownloadOnlyToggle;
    private boolean mUseUserProfileEndpoint;
    private final List<PlayDrawerLayout.PlayDrawerPrimaryAction> mPrimaryActions = new ArrayList();
    private final List<PlayDrawerLayout.PlayDrawerSecondaryAction> mSecondaryActions = new ArrayList();
    private Account[] mNonCurrentAccounts = new Account[0];
    private final Map<String, DocV2> mAccountDocV2s = new HashMap();
    private final Set<String> mIsAccountDocLoaded = new HashSet();
    private boolean mDisableRpcRequests = false;
    private boolean mShowAccountSwitcher = true;

    public PlayDrawerListViewAdapter(ListView listView) {
        this.mListView = listView;
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (view instanceof PlayDrawerProfileInfoView) {
                    ((PlayDrawerProfileInfoView) view).clickAccountInfoContainer();
                } else {
                    view.callOnClick();
                }
            }
        });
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
        this.mListView.setAdapter((ListAdapter) this);
        ViewCompat.setAccessibilityDelegate(this.mListView, new AccessibilityDelegateCompat() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.2
            @Override // android.support.v4.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat nodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, nodeInfo);
                nodeInfo.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(PlayDrawerListViewAdapter.this.getInteractiveItemCount(), 1, false, 1));
            }
        });
        if (accountNameSanitizer == null) {
            accountNameSanitizer = new PlayDrawerLayout.AccountNameSanitizer(this) { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.3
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
        boolean z = true;
        if (this.mShowAccountSwitcher) {
            int length = accounts.length;
            if (length == 0) {
                this.mCurrentAccount = null;
                this.mNonCurrentAccounts = new Account[0];
            } else {
                int i = length - 1;
                this.mNonCurrentAccounts = new Account[i];
                int length2 = accounts.length;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    Account account = accounts[i2];
                    if (currentAccountName.equals(account.name)) {
                        this.mCurrentAccount = account;
                    } else if (i3 == i) {
                        PlayCommonLog.e("current account not found in accounts", new Object[0]);
                        this.mCurrentAccount = account;
                        break;
                    } else {
                        this.mNonCurrentAccounts[i3] = account;
                        i3++;
                    }
                    i2++;
                }
            }
            this.mHasAccounts = length > 0;
        }
        this.mPrimaryActions.clear();
        this.mSecondaryActions.clear();
        this.mPrimaryActions.addAll(primaryActions);
        this.mSecondaryActions.addAll(secondaryActions);
        this.mDownloadSwitchConfig = downloadSwitchConfig;
        boolean z2 = downloadSwitchConfig != null;
        this.mShowDownloadOnlyToggle = z2;
        this.mDownloadOnlyEnabled = (z2 && downloadSwitchConfig.isChecked) ? false : false;
        notifyDataSetChanged();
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    public int getCount() {
        int i;
        if (this.mShowAccountSwitcher) {
            i = this.mHasAccounts;
        } else {
            i = 1;
        }
        if (!this.mShowAccountSwitcher || !this.mAccountListExpanded) {
            int size = this.mPrimaryActions.size();
            int size2 = this.mSecondaryActions.size();
            int i2 = i + 1 + size;
            if (size > 0 && (this.mShowDownloadOnlyToggle || size2 > 0)) {
                i2++;
            }
            if (this.mShowDownloadOnlyToggle) {
                i2++;
            }
            return i2 + size2 + 1;
        }
        return i + this.mNonCurrentAccounts.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getInteractiveItemCount() {
        int count = getCount();
        int i = 0;
        for (int i2 = 0; i2 < count; i2++) {
            int itemViewType = getItemViewType(i2);
            if (itemViewType != 2 && itemViewType != 6) {
                i++;
            }
        }
        return i;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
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
            int size2 = this.mSecondaryActions.size();
            if (i < size) {
                return this.mPrimaryActions.get(i);
            }
            int i2 = i - size;
            if (size > 0 && (this.mShowDownloadOnlyToggle || size2 > 0)) {
                if (i2 == 0) {
                    return null;
                }
                i2--;
            }
            if (this.mShowDownloadOnlyToggle) {
                if (i2 == 0) {
                    return this.mDownloadSwitchConfig;
                }
                i2--;
            }
            if (i2 < size2) {
                return this.mSecondaryActions.get(i2);
            }
            return null;
        }
        return this.mNonCurrentAccounts[position];
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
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
            int size = this.mPrimaryActions.size();
            int size2 = this.mSecondaryActions.size();
            if (i < size) {
                PlayDrawerLayout.PlayDrawerPrimaryAction playDrawerPrimaryAction = this.mPrimaryActions.get(i);
                if (playDrawerPrimaryAction.isSeparator) {
                    return 6;
                }
                if (playDrawerPrimaryAction.isDisabled) {
                    return 5;
                }
                if (this.mShowDownloadOnlyToggle && this.mDownloadOnlyEnabled && !playDrawerPrimaryAction.isAvailableInDownloadOnly) {
                    return 5;
                }
                if (playDrawerPrimaryAction.isActive) {
                    return 3;
                }
                return 4;
            }
            int i2 = i - size;
            if (size > 0 && (this.mShowDownloadOnlyToggle || size2 > 0)) {
                if (i2 == 0) {
                    return 6;
                }
                i2--;
            }
            if (this.mShowDownloadOnlyToggle) {
                if (i2 == 0) {
                    return 9;
                }
                i2--;
            }
            if (i2 < 0 || i2 >= this.mSecondaryActions.size()) {
                return 2;
            }
            if (this.mSecondaryActions.get(i2).isDisabled) {
                return 8;
            }
            return 7;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 13;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        int itemViewType = getItemViewType(position);
        if (itemViewType != 2 && itemViewType != 8) {
            if (itemViewType == 5) {
                Object item = getItem(position);
                return ((item instanceof PlayDrawerLayout.PlayDrawerPrimaryAction) && ((PlayDrawerLayout.PlayDrawerPrimaryAction) item).shouldViewEnabledMatchActionEnabled) ? false : true;
            } else if (itemViewType != 6) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        int itemViewType = getItemViewType(position);
        Object item = getItem(position);
        switch (itemViewType) {
            case 0:
                return getProfileInfoView(convertView, parent, position);
            case 1:
                return getAccountView(convertView, parent, (Account) item);
            case 2:
                return getSpacing(convertView, parent);
            case 3:
                return getPrimaryActionView(convertView, parent, (PlayDrawerLayout.PlayDrawerPrimaryAction) item, true, false);
            case 4:
                return getPrimaryActionView(convertView, parent, (PlayDrawerLayout.PlayDrawerPrimaryAction) item, false, false);
            case 5:
                return getPrimaryActionView(convertView, parent, (PlayDrawerLayout.PlayDrawerPrimaryAction) item, false, true);
            case 6:
                return getSecondaryActionsTopSeparator(convertView, parent);
            case 7:
                return getSecondaryActionView((TextView) convertView, parent, (PlayDrawerLayout.PlayDrawerSecondaryAction) item, false);
            case 8:
                return getSecondaryActionView((TextView) convertView, parent, (PlayDrawerLayout.PlayDrawerSecondaryAction) item, true);
            case 9:
                return getDownloadToggleView(convertView, parent);
            case 10:
                return getMiniProfileInfoView(convertView, parent, position);
            case 11:
                return getMiniAccountView(convertView, parent, (Account) item);
            case 12:
                return getPlayLogo(convertView, parent);
            default:
                StringBuilder sb = new StringBuilder(35);
                sb.append("View type ");
                sb.append(itemViewType);
                sb.append(" not supported");
                throw new UnsupportedOperationException(sb.toString());
        }
    }

    private View getMiniProfileInfoView(View convertView, ViewGroup parent, int position) {
        if (convertView == null) {
            convertView = this.mInflater.inflate(R.layout.play_drawer_mini_profile_info_view, parent, false);
        }
        PlayDrawerMiniProfileInfoView playDrawerMiniProfileInfoView = (PlayDrawerMiniProfileInfoView) convertView;
        this.mProfileContainerPosition = position;
        playDrawerMiniProfileInfoView.setAccountListExpanded(this.mAccountListExpanded);
        playDrawerMiniProfileInfoView.configure(this.mCurrentAccount, this.mAccountNameSanitizer);
        if (this.mNonCurrentAccounts.length > 0) {
            playDrawerMiniProfileInfoView.setAccountListEnabled(true);
            playDrawerMiniProfileInfoView.setAccountTogglerListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.4
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onAccountListToggleButtonClicked(!PlayDrawerListViewAdapter.this.mAccountListExpanded);
                    PlayDrawerListViewAdapter.this.toggleAccountsList();
                }
            });
        } else {
            playDrawerMiniProfileInfoView.setAccountListEnabled(false);
            playDrawerMiniProfileInfoView.setAccountTogglerListener(null);
        }
        return playDrawerMiniProfileInfoView;
    }

    private View getProfileInfoView(View convertView, ViewGroup parent, int position) {
        if (convertView == null) {
            convertView = this.mInflater.inflate(R.layout.play_drawer_profile_info, parent, false);
        }
        final PlayDrawerProfileInfoView playDrawerProfileInfoView = (PlayDrawerProfileInfoView) convertView;
        this.mProfileContainerPosition = position;
        final Account account = this.mCurrentAccount;
        final String str = account.name;
        playDrawerProfileInfoView.configure(account, this.mNonCurrentAccounts, this.mAccountDocV2s, this.mBitmapLoader, this.mAccountNameSanitizer);
        playDrawerProfileInfoView.setCurrentAvatarClickable(this.mCurrentAvatarClickable);
        if (!this.mDisableRpcRequests) {
            if (this.mUseUserProfileEndpoint) {
                this.mPlayDfeApiProvider.getPlayDfeApi(account).getUserProfile(new Response.Listener<UserProfile.UserProfileResponse>() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.5
                    @Override // com.android.volley.Response.Listener
                    public void onResponse(UserProfile.UserProfileResponse userProfileResponse) {
                        PlayDrawerListViewAdapter.this.onProfileResponse(userProfileResponse.userProfile, str, playDrawerProfileInfoView, account);
                    }
                }, new Response.ErrorListener(this) { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.6
                    @Override // com.android.volley.Response.ErrorListener
                    public void onErrorResponse(VolleyError error) {
                    }
                }, true);
            } else {
                this.mPlayDfeApiProvider.getPlayDfeApi(account).getPlusProfile(new Response.Listener<PlusProfileResponse>() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.7
                    @Override // com.android.volley.Response.Listener
                    public void onResponse(PlusProfileResponse plusProfileResponse) {
                        PlayDrawerListViewAdapter.this.onProfileResponse(plusProfileResponse.partialUserProfile, str, playDrawerProfileInfoView, account);
                    }
                }, new Response.ErrorListener(this) { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.8
                    @Override // com.android.volley.Response.ErrorListener
                    public void onErrorResponse(VolleyError error) {
                    }
                }, true);
            }
            loadAllSecondaryAccountDocV2sOnce();
        }
        playDrawerProfileInfoView.setAccountListExpanded(this.mAccountListExpanded);
        playDrawerProfileInfoView.setOnAvatarClickListener(new PlayDrawerProfileInfoView.OnAvatarClickedListener() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.9
            @Override // com.google.android.play.drawer.PlayDrawerProfileInfoView.OnAvatarClickedListener
            public void onAvatarClicked(Account account2) {
                if (account2.equals(PlayDrawerListViewAdapter.this.mCurrentAccount)) {
                    if (PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onCurrentAccountClicked(PlayDrawerListViewAdapter.this.mIsAccountDocLoaded.contains(PlayDrawerListViewAdapter.this.mCurrentAccount.name), (DocV2) PlayDrawerListViewAdapter.this.mAccountDocV2s.get(PlayDrawerListViewAdapter.this.mCurrentAccount.name))) {
                        PlayDrawerListViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                    }
                } else if (PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onSecondaryAccountClicked(account2.name)) {
                    PlayDrawerListViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        if (this.mNonCurrentAccounts.length > 0) {
            playDrawerProfileInfoView.setAccountListEnabled(true);
            playDrawerProfileInfoView.setOnClickListener(new View.OnClickListener(this) { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.10
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                }
            });
            playDrawerProfileInfoView.setAccountTogglerListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.11
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onAccountListToggleButtonClicked(!PlayDrawerListViewAdapter.this.mAccountListExpanded);
                    PlayDrawerListViewAdapter.this.toggleAccountsList();
                }
            });
        } else {
            playDrawerProfileInfoView.setAccountListEnabled(false);
            playDrawerProfileInfoView.setOnClickListener(null);
            playDrawerProfileInfoView.setAccountTogglerListener(null);
        }
        return playDrawerProfileInfoView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProfileResponse(DocV2 newDocV2, String finalCurrentAccountName, PlayDrawerProfileInfoView profileInfoView, Account finalCurrentAccount) {
        DocV2 docV2 = this.mAccountDocV2s.get(finalCurrentAccountName);
        this.mAccountDocV2s.put(finalCurrentAccountName, newDocV2);
        this.mIsAccountDocLoaded.add(finalCurrentAccountName);
        if (docV2 == null && newDocV2 != null && finalCurrentAccountName.equals(this.mCurrentAccount.name) && isProfileContainerVisible()) {
            profileInfoView.configure(finalCurrentAccount, this.mNonCurrentAccounts, this.mAccountDocV2s, this.mBitmapLoader, this.mAccountNameSanitizer);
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
                        this.mPlayDfeApiProvider.getPlayDfeApi(account).getUserProfile(new Response.Listener<UserProfile.UserProfileResponse>() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.12
                            @Override // com.android.volley.Response.Listener
                            public void onResponse(UserProfile.UserProfileResponse userProfileResponse) {
                                PlayDrawerListViewAdapter.this.onSecondaryProfilesResponse(userProfileResponse.userProfile, str);
                            }
                        }, new Response.ErrorListener(this) { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.13
                            @Override // com.android.volley.Response.ErrorListener
                            public void onErrorResponse(VolleyError error) {
                            }
                        }, true);
                    } else {
                        this.mPlayDfeApiProvider.getPlayDfeApi(account).getPlusProfile(new Response.Listener<PlusProfileResponse>() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.14
                            @Override // com.android.volley.Response.Listener
                            public void onResponse(PlusProfileResponse plusProfileResponse) {
                                PlayDrawerListViewAdapter.this.onSecondaryProfilesResponse(plusProfileResponse.partialUserProfile, str);
                            }
                        }, new Response.ErrorListener(this) { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.15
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
        this.mAccountDocV2s.put(accountName, userProfile);
        this.mIsAccountDocLoaded.add(accountName);
        boolean z = false;
        int i = 0;
        while (true) {
            Account[] accountArr = this.mNonCurrentAccounts;
            if (i >= accountArr.length) {
                z = true;
                break;
            }
            if (!this.mIsAccountDocLoaded.contains(accountArr[i].name)) {
                break;
            }
            i++;
        }
        if (z) {
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleAccountsList() {
        this.mAccountListExpanded = !this.mAccountListExpanded;
        notifyDataSetChanged();
    }

    private View getAccountView(View convertView, ViewGroup parent, Account account) {
        if (convertView == null) {
            convertView = this.mInflater.inflate(R.layout.play_drawer_account_row, parent, false);
        }
        PlayDrawerAccountRow playDrawerAccountRow = (PlayDrawerAccountRow) convertView;
        final String str = account.name;
        playDrawerAccountRow.bind(this.mAccountDocV2s.get(str), this.mAccountNameSanitizer.sanitize(account), this.mBitmapLoader);
        playDrawerAccountRow.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.16
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onSecondaryAccountClicked(str)) {
                    PlayDrawerListViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        return playDrawerAccountRow;
    }

    private View getMiniAccountView(View convertView, ViewGroup parent, Account account) {
        if (convertView == null) {
            convertView = this.mInflater.inflate(R.layout.play_drawer_mini_account_row, parent, false);
        }
        PlayDrawerMiniAccountRow playDrawerMiniAccountRow = (PlayDrawerMiniAccountRow) convertView;
        final String str = account.name;
        playDrawerMiniAccountRow.bind(this.mAccountNameSanitizer.sanitize(account));
        playDrawerMiniAccountRow.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.17
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onSecondaryAccountClicked(str)) {
                    PlayDrawerListViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        return playDrawerMiniAccountRow;
    }

    private View getSpacing(View convertView, ViewGroup parent) {
        if (convertView == null) {
            return this.mInflater.inflate(R.layout.play_drawer_primary_actions_top_spacing, parent, false);
        }
        return convertView;
    }

    private View getPlayLogo(View convertView, ViewGroup parent) {
        if (convertView == null) {
            View inflate = this.mInflater.inflate(this.mPlayLogoId, parent, false);
            inflate.setPadding(inflate.getPaddingLeft(), inflate.getPaddingTop() + PlayUtils.getStatusBarHeight(this.mContext, parent), inflate.getPaddingRight(), inflate.getPaddingBottom());
            return inflate;
        }
        return convertView;
    }

    private View getPrimaryActionView(View convertView, ViewGroup parent, final PlayDrawerLayout.PlayDrawerPrimaryAction primaryAction, boolean active, boolean disabled) {
        if (convertView == null) {
            convertView = this.mInflater.inflate(PlayDrawerPrimaryActionView.getLayoutId(active, disabled), parent, false);
        }
        PlayDrawerPrimaryActionView playDrawerPrimaryActionView = (PlayDrawerPrimaryActionView) convertView;
        playDrawerPrimaryActionView.init(parent, active, disabled);
        playDrawerPrimaryActionView.bindPrimaryAction(primaryAction, PlayUtils.useLtr(this.mContext));
        playDrawerPrimaryActionView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.18
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onPrimaryActionClicked(primaryAction)) {
                    PlayDrawerListViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        return playDrawerPrimaryActionView;
    }

    private View getSecondaryActionsTopSeparator(View convertView, ViewGroup parent) {
        if (convertView == null) {
            return this.mInflater.inflate(R.layout.play_drawer_secondary_actions_top_separator, parent, false);
        }
        return convertView;
    }

    private View getSecondaryActionView(TextView convertView, ViewGroup parent, final PlayDrawerLayout.PlayDrawerSecondaryAction secondaryAction, boolean explicitlyDisabled) {
        int i;
        if (convertView == null) {
            LayoutInflater layoutInflater = this.mInflater;
            if (explicitlyDisabled) {
                i = R.layout.play_drawer_secondary_action_disabled;
            } else {
                i = R.layout.play_drawer_secondary_action;
            }
            convertView = (TextView) layoutInflater.inflate(i, parent, false);
        }
        convertView.setText(secondaryAction.actionText);
        if (explicitlyDisabled) {
            convertView.setEnabled(false);
        }
        convertView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.19
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onSecondaryActionClicked(secondaryAction)) {
                    PlayDrawerListViewAdapter.this.mPlayDrawerLayout.closeDrawer();
                }
            }
        });
        PlayDrawerUtils.setTextAlignmentStart(convertView);
        return convertView;
    }

    private View getDownloadToggleView(View convertView, ViewGroup parent) {
        PlayDrawerDownloadSwitchRow playDrawerDownloadSwitchRow;
        if (convertView == null) {
            playDrawerDownloadSwitchRow = (PlayDrawerDownloadSwitchRow) this.mInflater.inflate(R.layout.play_drawer_download_toggle, parent, false);
            playDrawerDownloadSwitchRow.configure(this.mDownloadSwitchConfig);
            playDrawerDownloadSwitchRow.setOnCheckedChangeListener(new PlayDrawerDownloadSwitchRow.OnCheckedChangeListener() { // from class: com.google.android.play.drawer.PlayDrawerListViewAdapter.20
                @Override // com.google.android.play.drawer.PlayDrawerDownloadSwitchRow.OnCheckedChangeListener
                public void onCheckedChanged(PlayDrawerDownloadSwitchRow row, boolean checked) {
                    PlayDrawerListViewAdapter.this.mDownloadOnlyEnabled = checked;
                    PlayDrawerListViewAdapter.this.mPlayDrawerContentClickListener.onDownloadToggleClicked(checked);
                }
            });
        } else {
            playDrawerDownloadSwitchRow = (PlayDrawerDownloadSwitchRow) convertView;
        }
        playDrawerDownloadSwitchRow.setCheckedNoCallbacks(this.mDownloadOnlyEnabled);
        return playDrawerDownloadSwitchRow;
    }

    @Override // com.google.android.play.drawer.PlayDrawerAdapter
    public void setAccountNameSanitizer(PlayDrawerLayout.AccountNameSanitizer accountNameSanitizer) {
        this.mAccountNameSanitizer = accountNameSanitizer;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    private boolean isProfileContainerVisible() {
        int firstVisiblePosition = this.mListView.getFirstVisiblePosition();
        int childCount = (this.mListView.getChildCount() + firstVisiblePosition) - 1;
        int i = this.mProfileContainerPosition;
        return i >= firstVisiblePosition && i <= childCount;
    }

    @Override // com.google.android.play.drawer.PlayDrawerAdapter
    public void setDisableRpcRequests(boolean disable) {
        this.mDisableRpcRequests = disable;
    }
}
