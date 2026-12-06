package com.google.android.music.sync.google.model;

import android.util.Log;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.store.InvalidDataException;
import java.io.IOException;
import java.util.List;
import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class MagicPlaylistRequest extends GenericJson {
    @Key("name")
    public String mName;
    @Key("seed")
    public List<MagicPlaylistSeed> mSeeds;
    @Key("numRecommendations")
    public int mNumEntries = 25;
    @Key("includeAllEntries")
    public boolean mIncludeAllEntries = true;

    /* loaded from: classes2.dex */
    public static class Builder {
        private MagicPlaylistRequest mPlaylistRequest = new MagicPlaylistRequest();
    }

    /* loaded from: classes.dex */
    public static class MagicPlaylistSeed extends GenericJson {
        @Key("seedType")
        public int mSeedType;
        @Key("seed")
        public String mSeedValue;

        /* loaded from: classes2.dex */
        public static class Builder {
            private MagicPlaylistSeed mSeed = new MagicPlaylistSeed();
        }

        /* loaded from: classes2.dex */
        public enum SeedType {
            TRACK(0),
            ARTIST(1),
            ALBUM(2);
            
            private final int mOrdinal;

            SeedType(int ordinal) {
                this.mOrdinal = ordinal;
            }

            public static boolean isValidOrdinal(int ordinal) {
                return ordinal == 0 || ordinal == 1 || ordinal == 2;
            }
        }

        public static Builder newBuilder() {
            return new Builder();
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isValid() {
        /*
            r4 = this;
            java.lang.String r0 = r4.mName
            r1 = 0
            if (r0 == 0) goto L43
            int r0 = r0.length()
            if (r0 != 0) goto Lc
            goto L43
        Lc:
            java.util.List<com.google.android.music.sync.google.model.MagicPlaylistRequest$MagicPlaylistSeed> r0 = r4.mSeeds
            if (r0 == 0) goto L42
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L17
            goto L42
        L17:
            java.util.List<com.google.android.music.sync.google.model.MagicPlaylistRequest$MagicPlaylistSeed> r0 = r4.mSeeds
            java.util.Iterator r0 = r0.iterator()
        L1d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L40
            java.lang.Object r2 = r0.next()
            com.google.android.music.sync.google.model.MagicPlaylistRequest$MagicPlaylistSeed r2 = (com.google.android.music.sync.google.model.MagicPlaylistRequest.MagicPlaylistSeed) r2
            int r3 = r2.mSeedType
            boolean r3 = com.google.android.music.sync.google.model.MagicPlaylistRequest.MagicPlaylistSeed.SeedType.isValidOrdinal(r3)
            if (r3 == 0) goto L3f
            java.lang.String r3 = r2.mSeedValue
            if (r3 == 0) goto L3f
            java.lang.String r2 = r2.mSeedValue
            int r2 = r2.length()
            if (r2 != 0) goto L3e
            goto L3f
        L3e:
            goto L1d
        L3f:
            return r1
        L40:
            r0 = 1
            return r0
        L42:
            return r1
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.sync.google.model.MagicPlaylistRequest.isValid():boolean");
    }

    @Override // repackaged.com.google.api.client.json.GenericJson, java.util.AbstractMap
    public String toString() {
        String str = this.mName;
        int i = this.mNumEntries;
        boolean z = this.mIncludeAllEntries;
        String obj = this.mSeeds.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 70 + String.valueOf(obj).length());
        sb.append("name:");
        sb.append(str);
        sb.append("; numRecommendations:");
        sb.append(i);
        sb.append("; includeAllEntries:");
        sb.append(z);
        sb.append("; seeds:");
        sb.append(obj);
        return sb.toString();
    }

    public byte[] serializeAsJson() throws InvalidDataException {
        try {
            return LegacyJsonUtils.toJsonByteArray(this);
        } catch (IOException e) {
            String magicPlaylistRequest = toString();
            StringBuilder sb = new StringBuilder(String.valueOf(magicPlaylistRequest).length() + 56);
            sb.append("Unable to serialize a magic playlist request as JSON: ");
            sb.append(magicPlaylistRequest);
            sb.append(": ");
            Log.e("MusicSyncAdapter", sb.toString(), e);
            throw new InvalidDataException("Unable to serialize a magic playlist request.", e);
        }
    }
}
