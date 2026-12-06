package com.google.android.music.ui;

import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v7.app.AlertDialog;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.R;
import com.google.android.music.cast.CastNotificationLifecycle;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class CloudQueuePromptManager extends Handler {
    private static final IntentFilter INTENT_FILTER;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CAST);
    private final BroadcastReceiver mBroadcastReceiver;
    private final Context mContext;
    private final FragmentManager mFragmentManager;
    private final OnShowCallback mOnShowCallback;
    private boolean mShowRoutePrompt;

    /* loaded from: classes2.dex */
    public interface Callback {
        void onShow(DialogFragment dialogFragment);
    }

    static {
        IntentFilter intentFilter = new IntentFilter();
        INTENT_FILTER = intentFilter;
        intentFilter.addAction("com.google.android.music.routereconnectingprompt");
        INTENT_FILTER.addAction("com.google.android.music.routedisconnectedprompt");
        INTENT_FILTER.addAction("com.google.android.music.cancelrouteprompts");
    }

    /* loaded from: classes2.dex */
    private class PromptBroadcastReceiver extends LifecycleLoggedBroadcastReceiver {
        private PromptBroadcastReceiver() {
        }

        /* synthetic */ PromptBroadcastReceiver(CloudQueuePromptManager cloudQueuePromptManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str;
            super.onReceive(context, intent);
            String action = intent.getAction();
            if (!intent.hasExtra("remoteDeviceName")) {
                str = null;
            } else {
                str = intent.getStringExtra("remoteDeviceName");
            }
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if ("com.google.android.music.routereconnectingprompt".equals(action)) {
                CloudQueuePromptManager cloudQueuePromptManager = CloudQueuePromptManager.this;
                cloudQueuePromptManager.sendMessage(cloudQueuePromptManager.obtainMessage(1, str));
            } else if ("com.google.android.music.routedisconnectedprompt".equals(action)) {
                CloudQueuePromptManager cloudQueuePromptManager2 = CloudQueuePromptManager.this;
                cloudQueuePromptManager2.sendMessage(cloudQueuePromptManager2.obtainMessage(2, str));
            } else if ("com.google.android.music.cancelrouteprompts".equals(action)) {
                CloudQueuePromptManager.this.sendEmptyMessage(3);
            }
        }
    }

    public void displayCloudQueuePromptIfNecessary() {
        CastNotificationLifecycle.NotificationState notificationState = PlaybackClient.getInstance(this.mContext).getPlaybackState().mCastNotificationState;
        if (!notificationState.isAcknowledged() && notificationState.shouldShowNotification()) {
            int i = AnonymousClass1.$SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[notificationState.getState().ordinal()];
            if (i == 1) {
                sendMessage(obtainMessage(1, notificationState.getRouteName().get()));
            } else if (i == 2) {
                sendMessage(obtainMessage(2, notificationState.getRouteName().get()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.CloudQueuePromptManager$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State;

        static {
            int[] iArr = new int[CastNotificationLifecycle.State.values().length];
            $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State = iArr;
            try {
                iArr[CastNotificationLifecycle.State.RECONNECTING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$cast$CastNotificationLifecycle$State[CastNotificationLifecycle.State.DISCONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class AbstractDialogPrompt extends DialogFragment {
        private Callback mCallback;
        private boolean mIsCancelable;
        private String mMessage;
        private String mNegativeButton;
        private String mPositiveButton;

        protected abstract void onButtonSelected(int type);

        protected void initWithArgs(String message, boolean isCancelable, String positiveButton) {
            initWithArgs(message, isCancelable, positiveButton, null);
        }

        protected void initWithArgs(String message, boolean isCancelable, String positiveButton, String negativeButton) {
            Bundle bundle = new Bundle();
            bundle.putString("message", message);
            bundle.putBoolean("isCancelable", isCancelable);
            bundle.putString("positiveButton", positiveButton);
            if (!TextUtils.isEmpty(negativeButton)) {
                bundle.putString("negativeButton", negativeButton);
            }
            setArguments(bundle);
        }

        @Override // android.app.DialogFragment
        public Dialog onCreateDialog(Bundle savedInstanceState) {
            initFromArgs();
            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
            builder.setMessage(Html.fromHtml(this.mMessage)).setCancelable(this.mIsCancelable).setPositiveButton(this.mPositiveButton, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.CloudQueuePromptManager.AbstractDialogPrompt.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    AbstractDialogPrompt.this.onButtonSelected(-1);
                }
            });
            if (!TextUtils.isEmpty(this.mNegativeButton)) {
                builder.setNegativeButton(this.mNegativeButton, new DialogInterface.OnClickListener() { // from class: com.google.android.music.ui.CloudQueuePromptManager.AbstractDialogPrompt.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        AbstractDialogPrompt.this.onButtonSelected(-2);
                    }
                });
            }
            setCancelable(this.mIsCancelable);
            return builder.create();
        }

        private void initFromArgs() {
            Bundle arguments = getArguments();
            this.mMessage = arguments.getString("message");
            this.mIsCancelable = arguments.getBoolean("isCancelable");
            this.mPositiveButton = arguments.getString("positiveButton");
            if (arguments.containsKey("negativeButton")) {
                this.mNegativeButton = arguments.getString("negativeButton");
            }
        }

        @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialog) {
            onButtonSelected(-1);
        }

        @Override // android.app.DialogFragment, android.app.Fragment
        public void onStart() {
            super.onStart();
            Callback callback = this.mCallback;
            if (callback != null) {
                callback.onShow(this);
            }
        }

        public void setOnShowCallback(Callback callback) {
            this.mCallback = callback;
        }
    }

    /* loaded from: classes2.dex */
    public static class RouteReconnectingDialogPrompt extends AbstractDialogPrompt {
        public static RouteReconnectingDialogPrompt newInstance(Context context, String routeName) {
            RouteReconnectingDialogPrompt routeReconnectingDialogPrompt = new RouteReconnectingDialogPrompt();
            routeReconnectingDialogPrompt.initWithArgs(context.getString(R.string.cast_reconnecting_to, routeName), true, context.getString(R.string.positive_button_text), context.getString(R.string.cast_cancel_uppercase));
            return routeReconnectingDialogPrompt;
        }

        @Override // com.google.android.music.ui.CloudQueuePromptManager.AbstractDialogPrompt
        protected void onButtonSelected(int type) {
            Intent intent = new Intent("com.google.android.music.useractiononroutereconnectingprompt");
            intent.putExtra("clearCQPrompt", type == -2);
            getActivity().sendBroadcast(intent);
        }
    }

    /* loaded from: classes2.dex */
    public static class RouteDisconnectedDialogPrompt extends AbstractDialogPrompt {
        public static RouteDisconnectedDialogPrompt newInstance(Context context, String routeName) {
            RouteDisconnectedDialogPrompt routeDisconnectedDialogPrompt = new RouteDisconnectedDialogPrompt();
            routeDisconnectedDialogPrompt.initWithArgs(context.getString(R.string.cast_disconnected_from, routeName), true, context.getString(R.string.positive_button_text));
            return routeDisconnectedDialogPrompt;
        }

        @Override // com.google.android.music.ui.CloudQueuePromptManager.AbstractDialogPrompt
        protected void onButtonSelected(int type) {
            getActivity().sendBroadcast(new Intent("com.google.android.music.useractiononroutedisconnectedprompt"));
        }
    }

    public CloudQueuePromptManager(Context context, FragmentManager fragmentManager) {
        super(Looper.getMainLooper());
        this.mContext = context;
        this.mFragmentManager = fragmentManager;
        this.mBroadcastReceiver = new PromptBroadcastReceiver(this, null);
        this.mShowRoutePrompt = false;
        this.mOnShowCallback = new OnShowCallback(this, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class OnShowCallback implements Callback {
        private OnShowCallback() {
        }

        /* synthetic */ OnShowCallback(CloudQueuePromptManager cloudQueuePromptManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.android.music.ui.CloudQueuePromptManager.Callback
        public void onShow(DialogFragment dialogFragment) {
            if (!CloudQueuePromptManager.this.mShowRoutePrompt) {
                dialogFragment.dismiss();
            }
        }
    }

    @Override // android.os.Handler
    public synchronized void handleMessage(Message msg) {
        if (!MusicUtils.isContextValid(this.mContext)) {
            int i = msg.what;
            StringBuilder sb = new StringBuilder(58);
            sb.append("Context no longer valid, not handling message: ");
            sb.append(i);
            Log.d("CQPromptManager", sb.toString());
            return;
        }
        int i2 = msg.what;
        if (i2 == 1) {
            handleRouteReconnectingPrompt((String) msg.obj);
        } else if (i2 == 2) {
            handleRouteDisconnectedPrompt((String) msg.obj);
        } else if (i2 == 3) {
            handleCancelRoutePrompts();
        }
    }

    private void handleRouteReconnectingPrompt(String routeName) {
        if (LOGV) {
            String valueOf = String.valueOf(routeName);
            Log.d("CQPromptManager", valueOf.length() != 0 ? "handleRouteReconnectingPrompt: ".concat(valueOf) : new String("handleRouteReconnectingPrompt: "));
        }
        if (isDialogFragmentShowing("routeReconnectingPrompt")) {
            return;
        }
        dismissDialogFragment("routeDisconnectedPrompt");
        this.mShowRoutePrompt = true;
        RouteReconnectingDialogPrompt newInstance = RouteReconnectingDialogPrompt.newInstance(this.mContext, routeName);
        newInstance.setOnShowCallback(this.mOnShowCallback);
        newInstance.show(this.mFragmentManager, "routeReconnectingPrompt");
    }

    private void handleRouteDisconnectedPrompt(String routeName) {
        if (LOGV) {
            String valueOf = String.valueOf(routeName);
            Log.d("CQPromptManager", valueOf.length() != 0 ? "handleRouteDisconnectedPrompt: ".concat(valueOf) : new String("handleRouteDisconnectedPrompt: "));
        }
        if (isDialogFragmentShowing("routeDisconnectedPrompt")) {
            return;
        }
        dismissDialogFragment("routeReconnectingPrompt");
        this.mShowRoutePrompt = true;
        RouteDisconnectedDialogPrompt newInstance = RouteDisconnectedDialogPrompt.newInstance(this.mContext, routeName);
        newInstance.setOnShowCallback(this.mOnShowCallback);
        newInstance.show(this.mFragmentManager, "routeDisconnectedPrompt");
    }

    private void handleCancelRoutePrompts() {
        if (LOGV) {
            Log.d("CQPromptManager", "handleCancelRoutePrompts");
        }
        this.mShowRoutePrompt = false;
        dismissDialogFragment("routeReconnectingPrompt");
        dismissDialogFragment("routeDisconnectedPrompt");
    }

    private boolean isDialogFragmentShowing(String tag) {
        Dialog dialog;
        Fragment findFragmentByTag = this.mFragmentManager.findFragmentByTag(tag);
        return findFragmentByTag != null && (findFragmentByTag instanceof DialogFragment) && (dialog = ((DialogFragment) findFragmentByTag).getDialog()) != null && dialog.isShowing();
    }

    private void dismissDialogFragment(String tag) {
        Fragment findFragmentByTag = this.mFragmentManager.findFragmentByTag(tag);
        if (findFragmentByTag == null || !(findFragmentByTag instanceof DialogFragment)) {
            return;
        }
        ((DialogFragment) findFragmentByTag).dismiss();
    }

    public void registerReceiver() {
        this.mContext.registerReceiver(this.mBroadcastReceiver, INTENT_FILTER);
    }

    public void unregisterReceiver() {
        this.mContext.unregisterReceiver(this.mBroadcastReceiver);
        removeCallbacksAndMessages(null);
    }
}
