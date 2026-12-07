package com.google.android.music.ui.common;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.android.finsky.protos.nano.DocV2;
import com.google.android.finsky.protos.nano.PlusProfileResponse;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.dialogs.AccountSwitchWarningDialogFragment;
import com.google.android.music.ui.utils.FragmentUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.play.image.FifeImageView;
import com.google.android.play.utils.DocV2Utils;
import com.google.android.play.utils.PlayCommonNetworkStack;
import com.google.common.base.Preconditions;
import com.google.wireless.android.finsky.proto2api.Common;
import java.io.IOException;

/* loaded from: classes2.dex */
public class AccountPickerFragment extends Fragment implements AccountSwitchWarningDialogFragment.OnAccountSwitchListener {
    private AccountChangedCallback mAccountChangedCallback;
    private ListView mAccountList;
    private TextView mAccountName;
    private Account[] mAccounts;
    private AccountsAdapter mAccountsAdapter;
    private PopupWindow mAccountsPopup;
    PlayCommonNetworkStack mPlayCommonNetworkStack;
    private int mPosition;
    MusicPreferences mPrefs;
    private FifeImageView mProfileImage;
    private Account mSelectedAccount;

    /* loaded from: classes2.dex */
    public interface AccountChangedCallback {
        void onSelectedAccountChanged(Account selectedAccount);
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        validateAndSetCallback();
        this.mAccountsAdapter = new AccountsAdapter(context);
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        injectDependencies();
    }

    private void injectDependencies() {
        if (this.mPrefs == null) {
            this.mPrefs = Factory.getMusicPreferences(getContext());
        }
        if (this.mPlayCommonNetworkStack == null) {
            this.mPlayCommonNetworkStack = UIStateManager.getInstance().getPlayCommonNetworkStack();
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedState) {
        ViewGroup viewGroup = (ViewGroup) inflater.inflate(getViewResourceId(), container, false);
        this.mProfileImage = (FifeImageView) viewGroup.findViewById(R.id.profile_pic);
        this.mAccountName = (TextView) viewGroup.findViewById(R.id.account_name);
        initializePopup(inflater, container, viewGroup);
        return viewGroup;
    }

    private void validateAndSetCallback() {
        if (getParentFragment() != null) {
            Fragment parentFragment = getParentFragment();
            Preconditions.checkState(parentFragment instanceof AccountChangedCallback, "Parent fragment must implement AccountChangedCallback.");
            this.mAccountChangedCallback = (AccountChangedCallback) parentFragment;
            return;
        }
        Preconditions.checkState(getActivity() instanceof AccountChangedCallback, "Parent activity must implement AccountChangedCallback.");
        this.mAccountChangedCallback = (AccountChangedCallback) getActivity();
    }

    private void initializePopup(LayoutInflater inflater, ViewGroup container, final View view) {
        ViewGroup viewGroup = (ViewGroup) inflater.inflate(R.layout.tutorial_account_picker_popup, container, false);
        this.mAccountsPopup = new PopupWindow(viewGroup, getResources().getDimensionPixelSize(R.dimen.sign_up_account_picker_popup_width), -2);
        this.mAccountList = (ListView) viewGroup.findViewById(R.id.account_list);
        this.mAccountList.setAdapter((ListAdapter) this.mAccountsAdapter);
        ((Button) viewGroup.findViewById(R.id.add_account_button)).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.common.AccountPickerFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                AccountPickerFragment.this.addAccountClick();
            }
        });
        view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.common.AccountPickerFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                AccountPickerFragment.this.mAccountsPopup.showAtLocation(v, 8388661, 30, iArr[1]);
            }
        });
        this.mAccountsPopup.setOutsideTouchable(true);
        if (Build.VERSION.SDK_INT >= 21) {
            viewGroup.setClipToOutline(true);
            this.mAccountsPopup.setElevation(TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics()));
        }
        this.mAccountsPopup.setFocusable(true);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedState) {
        super.onActivityCreated(savedState);
        if (savedState != null) {
            setSelectedAccountByName(savedState.getString("selectedAccountName"));
        } else {
            setSelectedAccount(this.mPrefs.getSyncAccount());
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        refreshAccounts();
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle savedInstanceState) {
        Account account = this.mSelectedAccount;
        if (account != null) {
            savedInstanceState.putString("selectedAccountName", account.name);
        }
        super.onSaveInstanceState(savedInstanceState);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        PopupWindow popupWindow = this.mAccountsPopup;
        if (popupWindow != null && popupWindow.isShowing()) {
            this.mAccountsPopup.dismiss();
            this.mAccountsPopup = null;
        }
        super.onDestroyView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAccountAvatarAndName(Account account, final FifeImageView avatarImageView, final TextView nameTextView, final String defaultName) {
        this.mPlayCommonNetworkStack.getPlayDfeApiProvider().getPlayDfeApi(account).getPlusProfile(new Response.Listener<PlusProfileResponse>() { // from class: com.google.android.music.ui.common.AccountPickerFragment.3
            @Override // com.android.volley.Response.Listener
            public void onResponse(PlusProfileResponse plusProfileResponse) {
                if (!AccountPickerFragment.this.isContextValid()) {
                    return;
                }
                DocV2 docV2 = plusProfileResponse.partialUserProfile;
                if (docV2 != null) {
                    AccountPickerFragment.this.updateAccountAvatar(avatarImageView, DocV2Utils.getFirstImageOfType(docV2, Common.Image.ImageType.HIRES_PREVIEW));
                    AccountPickerFragment.this.updateAccountName(nameTextView, docV2.getTitle());
                    return;
                }
                AccountPickerFragment.this.updateAccountAvatar(avatarImageView, null);
                AccountPickerFragment.this.updateAccountName(nameTextView, defaultName);
            }
        }, new Response.ErrorListener() { // from class: com.google.android.music.ui.common.AccountPickerFragment.4
            @Override // com.android.volley.Response.ErrorListener
            public void onErrorResponse(VolleyError error) {
                if (AccountPickerFragment.this.isContextValid()) {
                    AccountPickerFragment.this.updateAccountAvatar(avatarImageView, null);
                    AccountPickerFragment.this.updateAccountName(nameTextView, defaultName);
                }
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isContextValid() {
        return getView() != null && MusicUtils.isContextValid(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAccountAvatar(FifeImageView imageView, Common.Image image) {
        if (image == null) {
            imageView.setLocalImageBitmap(BitmapFactory.decodeResource(getResources(), com.google.android.play.R.drawable.ic_profile_none));
            return;
        }
        imageView.clearCachedState();
        imageView.setImage(image.getImageUrl(), false, this.mPlayCommonNetworkStack.getBitmapLoader());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAccountName(TextView textView, String name) {
        if (textView != null) {
            if (TextUtils.isEmpty(name)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(name);
                textView.setContentDescription(getResources().getString(R.string.tutorial_select_account_prompt, name));
            }
        }
        View view = getView();
        if (view != null) {
            view.setContentDescription(getResources().getString(R.string.tutorial_select_account_prompt, name));
        }
    }

    public void setSelectedAccountByName(String accountName) {
        Account[] accountArr;
        refreshAccounts();
        for (Account account : this.mAccounts) {
            if (accountName.equals(account.name)) {
                setSelectedAccountInternal(account);
                return;
            }
        }
        setSelectedAccountInternal(null);
    }

    public void setSelectedAccount(Account account) {
        refreshAccounts();
        setSelectedAccountInternal(account);
    }

    public void refreshAccounts() {
        this.mAccounts = MusicUtils.getAvailableAccounts(getActivity());
        this.mAccountsAdapter.clear();
        this.mAccountsAdapter.addAll(this.mAccounts);
        double min = Math.min(3.4d, this.mAccountsAdapter.getCount());
        double dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sign_up_account_picker_list_item_height);
        Double.isNaN(dimensionPixelSize);
        this.mAccountList.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (min * dimensionPixelSize)));
    }

    private void setSelectedAccountInternal(Account account) {
        Account account2 = this.mSelectedAccount;
        if (account2 != null && (account == null || !account2.equals(account))) {
            this.mAccountChangedCallback.onSelectedAccountChanged(account);
        }
        this.mSelectedAccount = account;
        if (account != null) {
            updateAccountAvatarAndName(account, this.mProfileImage, this.mAccountName, account.name);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAccountClick() {
        FragmentActivity activity = (FragmentActivity) getActivity();
        Bundle bundle = new Bundle();
        bundle.putBoolean("allowSkip", true);
        AccountManager.get(activity).addAccount("com.google", "sj", null, bundle, activity, new AccountManagerCallback<Bundle>() { // from class: com.google.android.music.ui.common.AccountPickerFragment.5
            @Override // android.accounts.AccountManagerCallback
            public void run(AccountManagerFuture<Bundle> future) {
                if (future.isCancelled()) {
                    return;
                }
                try {
                    Bundle result = future.getResult();
                    String string = result.getString("authAccount");
                    if (!result.getBoolean("setupSkipped") && string != null) {
                        AccountPickerFragment.this.setSelectedAccountByName(string);
                        AccountPickerFragment.this.mAccountsPopup.dismiss();
                    }
                } catch (AuthenticatorException e) {
                } catch (OperationCanceledException e2) {
                } catch (IOException e3) {
                }
            }
        }, null);
    }

    @Override // com.google.android.music.ui.dialogs.AccountSwitchWarningDialogFragment.OnAccountSwitchListener
    public void onAccountSwitch() {
        switchAccounts();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AccountsAdapter extends ArrayAdapter<Account> {
        private final int mAccountPickerPositionTag;
        private final LayoutInflater mInflater;
        private final View.OnClickListener mListItemClickListener;

        public AccountsAdapter(Context context) {
            super(context, R.layout.tutorial_account_picker_item);
            this.mAccountPickerPositionTag = R.id.tutorial_account_picker_position_tag;
            this.mListItemClickListener = new View.OnClickListener() { // from class: com.google.android.music.ui.common.AccountPickerFragment.AccountsAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    AccountPickerFragment.this.mPosition = ((Integer) v.getTag(AccountsAdapter.this.mAccountPickerPositionTag)).intValue();
                    if (AccountPickerFragment.this.mAccounts[AccountPickerFragment.this.mPosition] == null || AccountPickerFragment.this.mSelectedAccount.equals(AccountPickerFragment.this.mAccounts[AccountPickerFragment.this.mPosition])) {
                        AccountPickerFragment.this.setSelectedAccount(AccountPickerFragment.this.mAccounts[AccountPickerFragment.this.mPosition]);
                        AccountPickerFragment.this.mAccountsPopup.dismiss();
                        return;
                    }
                    AccountsAdapter.this.showAccountSwitchWarning();
                }
            };
            this.mInflater = LayoutInflater.from(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void showAccountSwitchWarning() {
            FragmentUtils.addFragment(AccountPickerFragment.this.getChildFragmentManager(), new AccountSwitchWarningDialogFragment(), null, "AccountSwitchWarningDialogFragment");
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            int i;
            int i2;
            if (convertView == null) {
                convertView = this.mInflater.inflate(R.layout.tutorial_account_picker_item, parent, false);
                convertView.setOnClickListener(this.mListItemClickListener);
            }
            convertView.setTag(this.mAccountPickerPositionTag, Integer.valueOf(position));
            FifeImageView fifeImageView = (FifeImageView) convertView.findViewById(R.id.avatar);
            TextView textView = (TextView) convertView.findViewById(R.id.account_name);
            TextView textView2 = (TextView) convertView.findViewById(R.id.account_email);
            Account item = getItem(position);
            boolean equals = item.equals(AccountPickerFragment.this.mSelectedAccount);
            AccountPickerFragment.this.mAccountList.setItemChecked(position, equals);
            Context context = getContext();
            if (equals) {
                i = R.color.abc_primary_text_material_dark;
            } else {
                i = R.color.abc_primary_text_material_light;
            }
            textView.setTextColor(ContextCompat.getColor(context, i));
            Context context2 = getContext();
            if (equals) {
                i2 = R.color.abc_secondary_text_material_dark;
            } else {
                i2 = R.color.abc_secondary_text_material_light;
            }
            textView2.setTextColor(ContextCompat.getColor(context2, i2));
            textView2.setText(item.name);
            AccountPickerFragment.this.updateAccountAvatarAndName(item, fifeImageView, textView, null);
            return convertView;
        }
    }

    public void switchAccounts() {
        setSelectedAccount(this.mAccounts[this.mPosition]);
        this.mAccountsPopup.dismiss();
    }

    protected int getViewResourceId() {
        return R.layout.account_picker_view;
    }
}
