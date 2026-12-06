package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.support.v4.util.SimpleArrayMap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.base.R;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.internal.zzaca;

/* loaded from: classes.dex */
public final class zzh {
    private static final SimpleArrayMap<String, String> zzaRH = new SimpleArrayMap<>();

    private static String zzD(Context context, String str) {
        synchronized (zzaRH) {
            String str2 = zzaRH.get(str);
            if (str2 != null) {
                return str2;
            }
            Resources remoteResource = GooglePlayServicesUtil.getRemoteResource(context);
            if (remoteResource == null) {
                return null;
            }
            int identifier = remoteResource.getIdentifier(str, "string", "com.google.android.gms");
            if (identifier == 0) {
                String valueOf = String.valueOf(str);
                Log.w("GoogleApiAvailability", valueOf.length() != 0 ? "Missing resource: ".concat(valueOf) : new String("Missing resource: "));
                return null;
            }
            String string = remoteResource.getString(identifier);
            if (!TextUtils.isEmpty(string)) {
                zzaRH.put(str, string);
                return string;
            }
            String valueOf2 = String.valueOf(str);
            Log.w("GoogleApiAvailability", valueOf2.length() != 0 ? "Got empty resource: ".concat(valueOf2) : new String("Got empty resource: "));
            return null;
        }
    }

    public static String zzba(Context context) {
        String str = context.getApplicationInfo().name;
        if (TextUtils.isEmpty(str)) {
            String packageName = context.getPackageName();
            try {
                return zzaca.zzbp(context).zzdk(context.getPackageName()).toString();
            } catch (PackageManager.NameNotFoundException e) {
                return packageName;
            }
        }
        return str;
    }

    public static String zzg(Context context, int i) {
        String str;
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return zzD(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return zzD(context, "common_google_play_services_network_error_title");
            case 8:
                str = "Internal error occurred. Please see logs for detailed information";
                break;
            case 9:
                str = "Google Play services is invalid. Cannot recover.";
                break;
            case 10:
                str = "Developer error occurred. Please see logs for detailed information";
                break;
            case 11:
                str = "The application is not licensed to the user.";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unexpected error code ");
                sb.append(i);
                str = sb.toString();
                break;
            case 16:
                str = "One of the API components you attempted to connect to is not available.";
                break;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return zzD(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return zzD(context, "common_google_play_services_restricted_profile_title");
        }
        Log.e("GoogleApiAvailability", str);
        return null;
    }

    public static String zzh(Context context, int i) {
        String zzD = i == 6 ? zzD(context, "common_google_play_services_resolution_required_title") : zzg(context, i);
        return zzD == null ? context.getResources().getString(R.string.common_google_play_services_notification_ticker) : zzD;
    }

    public static String zzi(Context context, int i) {
        Resources resources = context.getResources();
        String zzba = zzba(context);
        if (i != 1) {
            if (i == 2) {
                return com.google.android.gms.common.util.zzi.zzbh(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, zzba);
            } else if (i != 3) {
                if (i != 5) {
                    if (i != 7) {
                        if (i != 9) {
                            if (i != 20) {
                                switch (i) {
                                    case 16:
                                        return zzo(context, "common_google_play_services_api_unavailable_text", zzba);
                                    case 17:
                                        return zzo(context, "common_google_play_services_sign_in_failed_text", zzba);
                                    case 18:
                                        return resources.getString(R.string.common_google_play_services_updating_text, zzba);
                                    default:
                                        return resources.getString(R.string.common_google_play_services_unknown_issue, zzba);
                                }
                            }
                            return zzo(context, "common_google_play_services_restricted_profile_text", zzba);
                        }
                        return resources.getString(R.string.common_google_play_services_unsupported_text, zzba);
                    }
                    return zzo(context, "common_google_play_services_network_error_text", zzba);
                }
                return zzo(context, "common_google_play_services_invalid_account_text", zzba);
            } else {
                return resources.getString(R.string.common_google_play_services_enable_text, zzba);
            }
        }
        return resources.getString(R.string.common_google_play_services_install_text, zzba);
    }

    public static String zzj(Context context, int i) {
        return i == 6 ? zzo(context, "common_google_play_services_resolution_required_text", zzba(context)) : zzi(context, i);
    }

    public static String zzk(Context context, int i) {
        return context.getResources().getString(i != 1 ? i != 2 ? i != 3 ? 17039370 : R.string.common_google_play_services_enable_button : R.string.common_google_play_services_update_button : R.string.common_google_play_services_install_button);
    }

    private static String zzo(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String zzD = zzD(context, str);
        if (zzD == null) {
            zzD = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, zzD, str2);
    }
}
