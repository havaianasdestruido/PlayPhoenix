package com.google.android.music.cache;

import com.google.protobuf.MessageLite;
import java.util.UUID;

/* loaded from: classes.dex */
public class VersionedCache {
    private final Cache mDataCache;
    private final Cache mVersionCache;

    public VersionedCache(Cache versionCache, Cache dataCache) {
        this.mVersionCache = versionCache;
        this.mDataCache = dataCache;
    }

    public synchronized String putProtoLite(String key, MessageLite value, long expirationMillis) {
        String newVersionId;
        setExpirationForVersion(key, "latest", 0L);
        newVersionId = newVersionId();
        this.mDataCache.putProtoLite(getVersionedKey(key, newVersionId), value, expirationMillis);
        setLatestVersion(key, newVersionId);
        return newVersionId;
    }

    public synchronized boolean updateProtoLite(String key, String version, MessageLite value, long expirationMillis) {
        if (!version.equals(resolveVersion(key, "latest", ReadPolicy.ALLOW_EXPIRED_READ_POLICY))) {
            return false;
        }
        this.mDataCache.putProtoLite(getVersionedKey(key, version), value, expirationMillis);
        return true;
    }

    public synchronized <T extends MessageLite> VersionedEntry<T> getProtoLiteEntry(String key, String version, T defaultInstance, ReadPolicy readPolicy) {
        String resolveVersion = resolveVersion(key, version, readPolicy);
        if (resolveVersion == null) {
            return null;
        }
        Entry<T> protoLiteEntry = this.mDataCache.getProtoLiteEntry(getVersionedKey(key, resolveVersion), defaultInstance, readPolicy);
        if (protoLiteEntry == null) {
            return null;
        }
        return VersionedEntry.<T>newBuilder().entry(protoLiteEntry).version(resolveVersion).build();
    }

    public synchronized void setExpirationForVersion(String key, String version, long expirationMillis) {
        String resolveVersion = resolveVersion(key, version, ReadPolicy.getMostRestrictivePolicy());
        if (resolveVersion == null) {
            return;
        }
        this.mDataCache.setExpirationForKey(getVersionedKey(key, resolveVersion), expirationMillis);
    }

    public synchronized void removeAll() {
        this.mVersionCache.removeAll();
        this.mDataCache.removeAll();
    }

    private String newVersionId() {
        return UUID.randomUUID().toString();
    }

    private String getLatestVersionKey(String key) {
        return String.format("latest-version-%s", key);
    }

    private String getVersionedKey(String key, String version) {
        return String.format("data-version-%s-%s", version, key);
    }

    private void setLatestVersion(String key, String version) {
        this.mVersionCache.putString(getLatestVersionKey(key), version, -1L);
    }

    private String resolveVersion(String key, String version, ReadPolicy readPolicy) {
        if ("latest".equals(version)) {
            Entry<String> stringEntry = this.mVersionCache.getStringEntry(getLatestVersionKey(key), readPolicy);
            if (stringEntry == null) {
                return null;
            }
            return stringEntry.value();
        }
        return version;
    }
}
