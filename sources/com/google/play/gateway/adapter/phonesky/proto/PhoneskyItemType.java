package com.google.play.gateway.adapter.phonesky.proto;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public final class PhoneskyItemType {

    /* loaded from: classes2.dex */
    public enum ItemType implements Internal.EnumLite {
        UNKNOWN_ITEM_TYPE(0),
        ANDROID_APP(1),
        ANDROID_APP_DEVELOPER(2),
        ANDROID_IN_APP_ITEM(3),
        DYNAMIC_ANDROID_IN_APP_ITEM(4),
        ANDROID_APP_SUBSCRIPTION(5),
        DYNAMIC_ANDROID_APP_SUBSCRIPTION(6),
        MOVIE(7),
        TV_SHOW(8),
        TV_SEASON(9),
        TV_EPISODE(10),
        AUDIOBOOK(11),
        EBOOK(12),
        EBOOK_SERIES(13),
        BOOK_AUTHOR(14),
        ALBUM(15),
        SONG(16),
        MUSIC_ARTIST(17),
        MAGAZINE(18),
        MAGAZINE_ISSUE(19),
        NEWSPAPER(20),
        NEWS_ISSUE(21),
        VOUCHER(22);
        
        private static final Internal.EnumLiteMap<ItemType> internalValueMap = new Internal.EnumLiteMap<ItemType>() { // from class: com.google.play.gateway.adapter.phonesky.proto.PhoneskyItemType.ItemType.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ItemType findValueByNumber(int number) {
                return ItemType.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static ItemType forNumber(int value) {
            switch (value) {
                case 0:
                    return UNKNOWN_ITEM_TYPE;
                case 1:
                    return ANDROID_APP;
                case 2:
                    return ANDROID_APP_DEVELOPER;
                case 3:
                    return ANDROID_IN_APP_ITEM;
                case 4:
                    return DYNAMIC_ANDROID_IN_APP_ITEM;
                case 5:
                    return ANDROID_APP_SUBSCRIPTION;
                case 6:
                    return DYNAMIC_ANDROID_APP_SUBSCRIPTION;
                case 7:
                    return MOVIE;
                case 8:
                    return TV_SHOW;
                case 9:
                    return TV_SEASON;
                case 10:
                    return TV_EPISODE;
                case 11:
                    return AUDIOBOOK;
                case 12:
                    return EBOOK;
                case 13:
                    return EBOOK_SERIES;
                case 14:
                    return BOOK_AUTHOR;
                case 15:
                    return ALBUM;
                case 16:
                    return SONG;
                case 17:
                    return MUSIC_ARTIST;
                case 18:
                    return MAGAZINE;
                case 19:
                    return MAGAZINE_ISSUE;
                case 20:
                    return NEWSPAPER;
                case 21:
                    return NEWS_ISSUE;
                case 22:
                    return VOUCHER;
                default:
                    return null;
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        ItemType(int value) {
            this.value = value;
        }
    }
}
