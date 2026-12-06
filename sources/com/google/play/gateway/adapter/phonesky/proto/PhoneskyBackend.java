package com.google.play.gateway.adapter.phonesky.proto;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public final class PhoneskyBackend {

    /* loaded from: classes2.dex */
    public enum Backend implements Internal.EnumLite {
        UNKNOWN_BACKEND(0),
        BOOKS(1),
        MUSIC(2),
        ANDROID_APPS(3),
        MOVIES(4),
        MULTI_BACKEND(5),
        ENTERTAINMENT(6),
        NEWSSTAND(7);
        
        private static final Internal.EnumLiteMap<Backend> internalValueMap = new Internal.EnumLiteMap<Backend>() { // from class: com.google.play.gateway.adapter.phonesky.proto.PhoneskyBackend.Backend.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Backend findValueByNumber(int number) {
                return Backend.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static Backend forNumber(int value) {
            switch (value) {
                case 0:
                    return UNKNOWN_BACKEND;
                case 1:
                    return BOOKS;
                case 2:
                    return MUSIC;
                case 3:
                    return ANDROID_APPS;
                case 4:
                    return MOVIES;
                case 5:
                    return MULTI_BACKEND;
                case 6:
                    return ENTERTAINMENT;
                case 7:
                    return NEWSSTAND;
                default:
                    return null;
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        Backend(int value) {
            this.value = value;
        }
    }
}
