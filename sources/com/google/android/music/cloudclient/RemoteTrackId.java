package com.google.android.music.cloudclient;

import android.text.TextUtils;

/* loaded from: classes.dex */
public class RemoteTrackId {
    private final String mRemoteId;
    private final Type mType;

    /* loaded from: classes.dex */
    public enum Type {
        LOCKER,
        NAUTILUS
    }

    public RemoteTrackId(String remoteId, Type type) {
        this.mRemoteId = remoteId;
        this.mType = type;
    }

    public String getRemoteId() {
        return this.mRemoteId;
    }

    public Type getType() {
        return this.mType;
    }

    public String toString() {
        return "[" + this.mRemoteId + ", " + this.mType + "]";
    }

    public boolean equals(Object obj) {
        if (obj instanceof RemoteTrackId) {
            RemoteTrackId remoteTrackId = (RemoteTrackId) obj;
            return this.mRemoteId.equals(remoteTrackId.getRemoteId()) && this.mType.equals(remoteTrackId.getType());
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.mRemoteId.hashCode() + 0 + 0;
        return hashCode + (hashCode * 31) + this.mType.ordinal();
    }

    public static RemoteTrackId createTrackId(String remoteId, int sourceType) {
        Type type;
        if (TextUtils.isEmpty(remoteId)) {
            return null;
        }
        Type type2 = Type.LOCKER;
        if (sourceType == 2) {
            type = Type.LOCKER;
        } else if (sourceType != 3) {
            return null;
        } else {
            type = Type.NAUTILUS;
        }
        return new RemoteTrackId(remoteId, type);
    }

    /* renamed from: com.google.android.music.cloudclient.RemoteTrackId$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$cloudclient$RemoteTrackId$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$com$google$android$music$cloudclient$RemoteTrackId$Type = iArr;
            try {
                iArr[Type.LOCKER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$cloudclient$RemoteTrackId$Type[Type.NAUTILUS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public static int trackIdTypeToServerType(Type type) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$cloudclient$RemoteTrackId$Type[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return 1;
            }
            throw new IllegalStateException("Unhandled track id type");
        }
        return 0;
    }
}
