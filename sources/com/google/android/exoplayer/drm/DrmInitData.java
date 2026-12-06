package com.google.android.exoplayer.drm;

import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.Util;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public interface DrmInitData {

    /* loaded from: classes.dex */
    public static final class Mapped implements DrmInitData {
        private final Map<UUID, SchemeInitData> schemeData = new HashMap();

        public void put(UUID schemeUuid, SchemeInitData schemeInitData) {
            this.schemeData.put(schemeUuid, schemeInitData);
        }

        public boolean equals(Object obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Mapped mapped = (Mapped) obj;
            if (this.schemeData.size() != mapped.schemeData.size()) {
                return false;
            }
            for (UUID uuid : this.schemeData.keySet()) {
                if (!Util.areEqual(this.schemeData.get(uuid), mapped.schemeData.get(uuid))) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return this.schemeData.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static final class Universal implements DrmInitData {
        private SchemeInitData data;

        public Universal(SchemeInitData data) {
            this.data = data;
        }

        public boolean equals(Object obj) {
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return Util.areEqual(this.data, ((Universal) obj).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public static final class SchemeInitData {
        public final byte[] data;
        public final String mimeType;

        public SchemeInitData(String mimeType, byte[] data) {
            this.mimeType = (String) Assertions.checkNotNull(mimeType);
            this.data = (byte[]) Assertions.checkNotNull(data);
        }

        public boolean equals(Object obj) {
            if (obj instanceof SchemeInitData) {
                if (obj == this) {
                    return true;
                }
                SchemeInitData schemeInitData = (SchemeInitData) obj;
                return this.mimeType.equals(schemeInitData.mimeType) && Arrays.equals(this.data, schemeInitData.data);
            }
            return false;
        }

        public int hashCode() {
            return this.mimeType.hashCode() + (Arrays.hashCode(this.data) * 31);
        }
    }
}
