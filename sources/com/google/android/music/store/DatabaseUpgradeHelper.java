package com.google.android.music.store;

import com.google.android.music.log.Log;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class DatabaseUpgradeHelper {
    private static final Pattern sUpgradeNamePattern = Pattern.compile("^(.+)V(\\d+)$");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class VersionComparator implements Comparator<DatabaseUpgrade> {
        private VersionComparator() {
        }

        @Override // java.util.Comparator
        public int compare(DatabaseUpgrade lhs, DatabaseUpgrade rhs) {
            return Integer.valueOf(lhs.getVersion()).compareTo(Integer.valueOf(rhs.getVersion()));
        }
    }

    public static void runUpgrade(DatabaseWrapper database, int oldVersion, int newVersion, List<DatabaseUpgrade> databaseUpgrades) {
        UnmodifiableIterator<DatabaseUpgrade> it = verifyAndSortUpgrade(databaseUpgrades, newVersion).iterator();
        while (it.hasNext()) {
            DatabaseUpgrade next = it.next();
            if (next.getVersion() > oldVersion && next.getVersion() <= newVersion) {
                Log.d("DatabaseUpgradeHelper", String.format("Upgrading database: %s to version: %s", database.getPath(), Integer.valueOf(next.getVersion())));
                next.upgrade(database);
            }
        }
    }

    private static ImmutableList<DatabaseUpgrade> verifyAndSortUpgrade(List<DatabaseUpgrade> databaseUpgrades, int newVersion) {
        if (databaseUpgrades.size() == 0) {
            return ImmutableList.of();
        }
        ImmutableList<DatabaseUpgrade> immutableSortedCopy = Ordering.from(new VersionComparator()).immutableSortedCopy(databaseUpgrades);
        DatabaseUpgrade databaseUpgrade = immutableSortedCopy.get(0);
        String extractPrefix = extractPrefix(databaseUpgrade);
        UnmodifiableIterator<DatabaseUpgrade> it = immutableSortedCopy.iterator();
        while (it.hasNext()) {
            DatabaseUpgrade next = it.next();
            verifyDatabaseUpgrade(extractPrefix, databaseUpgrade.getClass().getPackage(), next);
            if (next.getVersion() > newVersion) {
                throw new IllegalArgumentException(String.format("%s corresponds to a database version that is newer than %d. Perhaps you forgot to increase the expected version of the database?", next, Integer.valueOf(newVersion)));
            }
        }
        return immutableSortedCopy;
    }

    private static String extractPrefix(DatabaseUpgrade databaseUpgrade) {
        String simpleName = databaseUpgrade.getClass().getSimpleName();
        Matcher matcher = sUpgradeNamePattern.matcher(simpleName);
        if (!matcher.matches()) {
            throw new IllegalArgumentException(String.format("%s does not match expected naming schema: %s", simpleName, sUpgradeNamePattern.pattern()));
        }
        return matcher.group(1);
    }

    private static void verifyDatabaseUpgrade(String expectedPrefix, Package expectedPackage, DatabaseUpgrade databaseUpgrade) {
        Class<?> cls = databaseUpgrade.getClass();
        Matcher matcher = sUpgradeNamePattern.matcher(cls.getSimpleName());
        if (!matcher.matches()) {
            throw new IllegalArgumentException(String.format("%s does not match expected naming schema: %s", cls, sUpgradeNamePattern.pattern()));
        }
        if (!cls.getPackage().equals(expectedPackage)) {
            throw new IllegalArgumentException(String.format("%s was not in expected package: %s", cls, expectedPackage));
        }
        if (!matcher.group(1).equals(expectedPrefix)) {
            throw new IllegalArgumentException(String.format("%s did not have expected class prefix: %s", cls, expectedPackage));
        }
        try {
            Integer valueOf = Integer.valueOf(Integer.parseInt(matcher.group(2)));
            if (valueOf.intValue() != databaseUpgrade.getVersion()) {
                throw new IllegalArgumentException(String.format("%s is misnamed. The name suggests that the upgrade is for version %d, but the actual upgrade is configured for version %d. These two should match.", databaseUpgrade, valueOf, Integer.valueOf(databaseUpgrade.getVersion())));
            }
        } catch (NumberFormatException e) {
            throw new IllegalStateException(String.format("Unable to verify database upgrade: %s. The base name parsed properly, but an exception was thrown converting the version number to an Integer", databaseUpgrade), e);
        }
    }
}
