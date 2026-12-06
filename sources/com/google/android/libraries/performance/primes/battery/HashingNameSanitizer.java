package com.google.android.libraries.performance.primes.battery;

import com.google.android.libraries.performance.primes.Hashing;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import logs.proto.wireless.performance.mobile.BatteryMetric;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class HashingNameSanitizer {
    private static final Pattern SYSTEM_TASK_PATTERN = Pattern.compile("^(\\*[a-z]+\\*).*");
    private static boolean disabledForTestOnly;
    final ConcurrentHashMap<Long, Long> hashHashMap = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum NameType {
        WAKELOCK,
        SYNC,
        JOB,
        PROCESS,
        SENSOR
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.libraries.performance.primes.battery.HashingNameSanitizer$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$libraries$performance$primes$battery$HashingNameSanitizer$NameType;

        static {
            int[] iArr = new int[NameType.values().length];
            $SwitchMap$com$google$android$libraries$performance$primes$battery$HashingNameSanitizer$NameType = iArr;
            try {
                iArr[NameType.WAKELOCK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$libraries$performance$primes$battery$HashingNameSanitizer$NameType[NameType.SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$libraries$performance$primes$battery$HashingNameSanitizer$NameType[NameType.JOB.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$libraries$performance$primes$battery$HashingNameSanitizer$NameType[NameType.PROCESS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$libraries$performance$primes$battery$HashingNameSanitizer$NameType[NameType.SENSOR.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    static String sanitizeName(String name, NameType type) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$libraries$performance$primes$battery$HashingNameSanitizer$NameType[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "--";
                }
                return name;
            }
            return sanitizeSyncName(name);
        }
        return sanitizeWakelockName(name);
    }

    static String sanitizeSyncName(String name) {
        String[] split = name.split("/");
        if (split == null || split.length != 3) {
            if (!disabledForTestOnly) {
                PrimesLog.d("HashingNameSanitizer", "malformed sync name: %s", name);
                return "MALFORMED";
            }
            return "MALFORMED";
        }
        return split[0];
    }

    static String sanitizeWakelockName(String name) {
        Matcher matcher = SYSTEM_TASK_PATTERN.matcher(name);
        if (matcher.matches()) {
            if (name.startsWith("*sync*/")) {
                String valueOf = String.valueOf("*sync*/");
                String valueOf2 = String.valueOf(sanitizeSyncName(name.substring("*sync*/".length())));
                return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
            }
            String group = matcher.group(1);
            if (!disabledForTestOnly) {
                PrimesLog.d("HashingNameSanitizer", "non-sync system task wakelock: %s", group);
            }
            return group;
        }
        if (!disabledForTestOnly) {
            PrimesLog.d("HashingNameSanitizer", "wakelock: %s", name);
        }
        return name;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BatteryMetric.Timer hashRawTimerName(NameType type, BatteryMetric.Timer timer) {
        if (timer.getName().hasUnhashedName()) {
            BatteryMetric.HashedString.Builder builder = timer.getName().toBuilder();
            return timer.toBuilder().setName(builder.setHash(rawHashFor(builder.getUnhashedName(), type)).clearUnhashedName()).build();
        }
        return timer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BatteryMetric.Timer sanitizeHashedTimerName(NameType type, BatteryMetric.Timer timer) {
        if (timer.getName().hasHash()) {
            BatteryMetric.HashedString.Builder builder = timer.getName().toBuilder();
            return timer.toBuilder().setName(builder.setHash(((Long) Preconditions.checkNotNull(this.hashHashMap.get(Long.valueOf(builder.getHash())))).longValue())).build();
        }
        return timer;
    }

    long rawHashFor(String name, NameType type) {
        long longValue = ((Long) Preconditions.checkNotNull(Hashing.hash(name))).longValue();
        if (!this.hashHashMap.containsKey(Long.valueOf(longValue))) {
            String sanitizeName = sanitizeName(name, type);
            Long hash = Hashing.hash(sanitizeName);
            if (!disabledForTestOnly) {
                PrimesLog.d("HashingNameSanitizer", "Sanitized Hash: [%s] %s -> %s", type, sanitizeName, hash);
                PrimesLog.v("HashingNameSanitizer", "Raw Hash: [%s] %s -> %s", type, name, Long.valueOf(longValue));
            }
            if (hash != null) {
                this.hashHashMap.putIfAbsent(Long.valueOf(longValue), hash);
            }
        }
        return longValue;
    }
}
