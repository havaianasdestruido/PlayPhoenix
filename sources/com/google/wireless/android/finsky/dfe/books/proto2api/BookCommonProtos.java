package com.google.wireless.android.finsky.dfe.books.proto2api;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public final class BookCommonProtos {

    /* loaded from: classes2.dex */
    public enum BookType implements Internal.EnumLite {
        UNKNOWN_BOOK_TYPE(0),
        SINGLE_ISSUE(1),
        SPECIAL_ISSUE(2),
        VOLUME(3),
        COLLECTION(4);
        
        private static final Internal.EnumLiteMap<BookType> internalValueMap = new Internal.EnumLiteMap<BookType>() { // from class: com.google.wireless.android.finsky.dfe.books.proto2api.BookCommonProtos.BookType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public BookType findValueByNumber(int number) {
                return BookType.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static BookType forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value != 3) {
                            if (value == 4) {
                                return COLLECTION;
                            }
                            return null;
                        }
                        return VOLUME;
                    }
                    return SPECIAL_ISSUE;
                }
                return SINGLE_ISSUE;
            }
            return UNKNOWN_BOOK_TYPE;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        BookType(int value) {
            this.value = value;
        }
    }
}
