package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public enum UserVoteContainerState implements Internal.EnumLite {
    UNKNOWN_VOTE_CONTAINER_STATE(0),
    VOTING_ENABLED(1),
    VOTING_DISABLED(2);
    
    private static final Internal.EnumLiteMap<UserVoteContainerState> internalValueMap = new Internal.EnumLiteMap<UserVoteContainerState>() { // from class: com.google.wireless.android.finsky.dfe.proto2api.UserVoteContainerState.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public UserVoteContainerState findValueByNumber(int number) {
            return UserVoteContainerState.forNumber(number);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    public static UserVoteContainerState forNumber(int value) {
        if (value != 0) {
            if (value != 1) {
                if (value == 2) {
                    return VOTING_DISABLED;
                }
                return null;
            }
            return VOTING_ENABLED;
        }
        return UNKNOWN_VOTE_CONTAINER_STATE;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
    }

    UserVoteContainerState(int value) {
        this.value = value;
    }
}
