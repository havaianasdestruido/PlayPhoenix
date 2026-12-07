package com.google.android.music.ui.utils;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.feedback.FeedbackOptions;
import com.google.android.gms.feedback.ThemeSettings;
import com.google.android.gms.googlehelp.GoogleHelp;
import com.google.android.gms.googlehelp.GoogleHelpLauncher;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.ui.navigation.AppNavigation;
import com.google.android.music.ui.settings.LicenseActivity;
import com.google.android.music.ui.settings.LmarkLicenseActivity;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes2.dex */
public class HelpFeedbackUtil {

    /* loaded from: classes2.dex */
    public interface HelpContext {
        String getHelpContext();
    }

    public static void launchHelpFeedback(final Activity activity) {
        if (MusicUtils.isContextValid(activity)) {
            FeedbackOptions.Builder screenshot = new FeedbackOptions.Builder().setScreenshot(GoogleHelp.getScreenshot(activity));
            if (Feature.get().isMusicFeedbackLoggingEnabled(activity) || Feature.get().isMusicDebugLogEnabled(activity)) {
                addMusicLogs(activity, screenshot);
            }
            Resources resources = activity.getResources();
            Uri.Builder buildUpon = Uri.parse(activity.getString(AppNavigation.getHelpLinkResId(activity))).buildUpon();
            buildUpon.appendQueryParameter("hl", resources.getConfiguration().locale.getLanguage());
            GoogleHelp addAdditionalOverflowMenuItem = new GoogleHelp(getHelpContext(activity)).setGoogleAccount(getAccount()).setThemeSettings(new ThemeSettings().setTheme(1).setPrimaryColor(resources.getColor(R.color.app_color))).setFallbackSupportUri(buildUpon.build()).setFeedbackOptions(screenshot.build(), activity.getCacheDir()).addAdditionalOverflowMenuItem(0, resources.getString(R.string.license_title), new Intent(activity, LicenseActivity.class));
            if (ConfigUtils.shouldShowLmark()) {
                addAdditionalOverflowMenuItem.addAdditionalOverflowMenuItem(1, resources.getString(R.string.other_license_title), new Intent(activity, LmarkLicenseActivity.class));
            }
            new GoogleHelpLauncher(activity).launch(addAdditionalOverflowMenuItem.buildHelpIntent());
        }
    }

    private static String getHelpContext(Activity activity) {
        if (activity instanceof HelpContext) {
            return ((HelpContext) activity).getHelpContext();
        }
        return "mobile_music_default";
    }

    private static void addMusicLogs(Context context, FeedbackOptions.Builder builder) {
        String[] list;
        File dir = context.getDir("music2_logs", 0);
        for (String str : dir.list()) {
            if (isValidLogFile(str)) {
                builder.addProductSpecificBinaryData(str, "text/plain", getFileAsString(dir.getAbsolutePath(), str).getBytes());
            }
        }
    }

    private static boolean isValidLogFile(String fileName) {
        return (TextUtils.isEmpty(fileName) || fileName.endsWith("lck") || (!fileName.startsWith("music_ui.log") && !fileName.startsWith("music_main.log"))) ? false : true;
    }

    private static String getFileAsString(String logDir, String fileName) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File(logDir, fileName));
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            String sb2 = sb.toString();
                            IOUtils.safeClose(fileInputStream);
                            return sb2;
                        }
                        sb.append(String.valueOf(readLine).concat("\n"));
                    }
                } catch (FileNotFoundException e) {
                    e = e;
                    fileInputStream2 = fileInputStream;
                    Log.e("HelpFeedbackUtil", "LogUtil: FileNotFoundException", e);
                    IOUtils.safeClose(fileInputStream2);
                    return "";
                } catch (IOException e2) {
                    fileInputStream2 = fileInputStream;
                    Log.e("HelpFeedbackUtil", "LogUtil: IOException", e2);
                    IOUtils.safeClose(fileInputStream2);
                    return "";
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(fileInputStream);
                    throw th;
                }
            } catch (FileNotFoundException e3) {
                /* JADX unused: e = e3; */
            } catch (IOException e4) {
                /* JADX unused: e = e4; */
            }
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            fileInputStream = null;
        }
        return null;
    }

    private static Account getAccount() {
        return UIStateManager.getInstance().getPrefs().getSyncAccount();
    }
}
