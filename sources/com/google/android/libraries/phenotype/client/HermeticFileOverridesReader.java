package com.google.android.libraries.phenotype.client;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.libraries.directboot.DirectBootUtils;
import com.google.common.base.Optional;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class HermeticFileOverridesReader {
    public Optional<HermeticFileOverrides> readFromFileIfEligible(Context context) {
        if (!isEligible(Build.TYPE, Build.TAGS, Build.HARDWARE)) {
            return Optional.absent();
        }
        return readFromFile(DirectBootUtils.getDeviceProtectedStorageContextOrFallback(context));
    }

    boolean isEligible(String buildType, String buildTags, String hardware) {
        if (buildType.equals("eng") || buildType.equals("userdebug")) {
            if (hardware.equals("goldfish") || hardware.equals("ranchu") || hardware.equals("robolectric")) {
                return buildTags.contains("dev-keys") || buildTags.contains("test-keys");
            }
            return false;
        }
        return false;
    }

    Optional<HermeticFileOverrides> readFromFile(Context context) {
        Optional<File> findOverridesFile = findOverridesFile(context);
        if (findOverridesFile.isPresent()) {
            return Optional.of(parseFromFile(findOverridesFile.get()));
        }
        return Optional.absent();
    }

    private static Optional<File> findOverridesFile(Context context) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
            return file.exists() ? Optional.of(file) : Optional.absent();
        } catch (RuntimeException e) {
            Log.e("HermeticFileOverrides", "no data dir", e);
            return Optional.absent();
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    private static HermeticFileOverrides parseFromFile(File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
            HashMap hashMap = new HashMap();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    String[] split = readLine.split(" ", 3);
                    if (split.length != 3) {
                        String valueOf = String.valueOf(readLine);
                        Log.e("HermeticFileOverrides", valueOf.length() != 0 ? "Invalid: ".concat(valueOf) : new String("Invalid: "));
                    } else {
                        String str = split[0];
                        String decode = Uri.decode(split[1]);
                        String decode2 = Uri.decode(split[2]);
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, new HashMap());
                        }
                        ((Map) hashMap.get(str)).put(decode, decode2);
                    }
                } else {
                    String valueOf2 = String.valueOf(file);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 7);
                    sb.append("Parsed ");
                    sb.append(valueOf2);
                    Log.i("HermeticFileOverrides", sb.toString());
                    HermeticFileOverrides hermeticFileOverrides = new HermeticFileOverrides(hashMap);
                    bufferedReader.close();
                    return hermeticFileOverrides;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
