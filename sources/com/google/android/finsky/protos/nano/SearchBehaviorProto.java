package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.ExtendableMessageNano;

/* loaded from: classes.dex */
public abstract class SearchBehaviorProto {

    /* loaded from: classes.dex */
    public static abstract class SearchBehavior extends ExtendableMessageNano<SearchBehavior> {
        public static int checkIdOrThrow(int value) {
            if (value >= 0 && value <= 8) {
                return value;
            }
            StringBuilder sb = new StringBuilder(34);
            sb.append(value);
            sb.append(" is not a valid enum Id");
            throw new IllegalArgumentException(sb.toString());
        }
    }
}
