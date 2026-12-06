package com.google.android.music.ui.utils;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;

/* loaded from: classes2.dex */
public class FragmentUtils {
    public static void addFragment(FragmentActivity activity, Fragment fragment, Bundle args) {
        addFragment(activity.getSupportFragmentManager(), fragment, args, null);
    }

    public static void addFragment(FragmentManager fm, Fragment fragment, Bundle args, String tag) {
        FragmentTransaction beginTransaction = fm.beginTransaction();
        if (args != null) {
            fragment.setArguments(args);
        }
        beginTransaction.add(fragment, tag);
        beginTransaction.commitAllowingStateLoss();
    }

    public static boolean isFragmentViewValid(Fragment fragment) {
        return (fragment.getActivity() == null || fragment.getView() == null || !fragment.isAdded()) ? false : true;
    }

    public static void sendResult(Fragment sourceFragment, int resultCode, Intent data) {
        Fragment targetFragment = sourceFragment.getTargetFragment();
        if (targetFragment != null) {
            targetFragment.onActivityResult(sourceFragment.getTargetRequestCode(), resultCode, data);
        }
    }

    public static void copyTargetFragment(Fragment from, Fragment to) {
        Fragment targetFragment = from.getTargetFragment();
        if (targetFragment != null) {
            to.setTargetFragment(targetFragment, from.getTargetRequestCode());
        }
    }
}
