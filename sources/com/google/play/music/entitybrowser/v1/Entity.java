package com.google.play.music.entitybrowser.v1;

import com.google.protobuf.Any;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes2.dex */
public final class Entity extends GeneratedMessageLite<Entity, Entity.Builder> implements EntityOrBuilder {
    private static final Entity DEFAULT_INSTANCE;
    private static volatile Parser<Entity> PARSER;
    private int entityType_;
    private ImageUrlReference imageUrlReference_;
    private MapFieldLite<String, Any> metadata_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, EntityUrl> links_ = MapFieldLite.emptyMapField();
    private String title_ = "";
    private String subtitle_ = "";
    private String description_ = "";

    /* loaded from: classes2.dex */
    private static final class LinksDefaultEntryHolder {
        static final MapEntryLite<String, EntityUrl> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, EntityUrl.getDefaultInstance());
    }

    /* loaded from: classes2.dex */
    private static final class MetadataDefaultEntryHolder {
        static final MapEntryLite<String, Any> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Any.getDefaultInstance());
    }

    private Entity() {
    }

    /* loaded from: classes2.dex */
    public enum EntityType implements Internal.EnumLite {
        ENTITY_TYPE_UNSPECIFIED(0),
        NON_PLAYABLE_ENTITY(1),
        TRACK(2),
        CURATED_RADIO_STATION(3),
        ALBUM(4),
        ARTIST_RADIO_STATION(5),
        ARTIST_SHUFFLE_RADIO_STATION(6),
        TRACK_RADIO_STATION(7),
        PLAYLIST(8),
        LIBRARY_RADIO_STATION(9),
        ALBUM_RADIO_STATION(10),
        GENRE_RADIO_STATION(11),
        PLAYLIST_RADIO_STATION(12),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<EntityType> internalValueMap = new Internal.EnumLiteMap<EntityType>() { // from class: com.google.play.music.entitybrowser.v1.Entity.EntityType.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public EntityType findValueByNumber(int number) {
                return EntityType.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        public static EntityType forNumber(int value) {
            switch (value) {
                case 0:
                    return ENTITY_TYPE_UNSPECIFIED;
                case 1:
                    return NON_PLAYABLE_ENTITY;
                case 2:
                    return TRACK;
                case 3:
                    return CURATED_RADIO_STATION;
                case 4:
                    return ALBUM;
                case 5:
                    return ARTIST_RADIO_STATION;
                case 6:
                    return ARTIST_SHUFFLE_RADIO_STATION;
                case 7:
                    return TRACK_RADIO_STATION;
                case 8:
                    return PLAYLIST;
                case 9:
                    return LIBRARY_RADIO_STATION;
                case 10:
                    return ALBUM_RADIO_STATION;
                case 11:
                    return GENRE_RADIO_STATION;
                case 12:
                    return PLAYLIST_RADIO_STATION;
                default:
                    return null;
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(getClass().getName());
            sb.append('@');
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            if (this != UNRECOGNIZED) {
                sb.append(" number=");
                sb.append(getNumber());
            }
            sb.append(" name=");
            sb.append(name());
            sb.append('>');
            return sb.toString();
        }

        EntityType(int value) {
            this.value = value;
        }
    }

    public String getTitle() {
        return this.title_;
    }

    public String getSubtitle() {
        return this.subtitle_;
    }

    public ImageUrlReference getImageUrlReference() {
        ImageUrlReference imageUrlReference = this.imageUrlReference_;
        return imageUrlReference == null ? ImageUrlReference.getDefaultInstance() : imageUrlReference;
    }

    public String getDescription() {
        return this.description_;
    }

    public EntityType getEntityType() {
        EntityType forNumber = EntityType.forNumber(this.entityType_);
        return forNumber == null ? EntityType.UNRECOGNIZED : forNumber;
    }

    private MapFieldLite<String, Any> internalGetMetadata() {
        return this.metadata_;
    }

    public Map<String, Any> getMetadataMap() {
        return Collections.unmodifiableMap(internalGetMetadata());
    }

    private MapFieldLite<String, EntityUrl> internalGetLinks() {
        return this.links_;
    }

    public Map<String, EntityUrl> getLinksMap() {
        return Collections.unmodifiableMap(internalGetLinks());
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<Entity, Entity.Builder> implements EntityOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Entity.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.play.music.entitybrowser.v1.Entity$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new Entity();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0002\b\u0007\u0002\u0000\u0000\u0002Ȉ\u0003Ȉ\u0004\t\u0005Ȉ\u0006\f\u00072\b2", new Object[]{"title_", "subtitle_", "imageUrlReference_", "description_", "entityType_", "metadata_", MetadataDefaultEntryHolder.defaultEntry, "links_", LinksDefaultEntryHolder.defaultEntry});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Entity> parser = PARSER;
                if (parser == null) {
                    synchronized (Entity.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        Entity entity = new Entity();
        DEFAULT_INSTANCE = entity;
        GeneratedMessageLite.registerDefaultInstance(Entity.class, entity);
    }
}
