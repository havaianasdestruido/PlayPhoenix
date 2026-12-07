package com.google.internal.play.music.identifiers.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class TrackIdV1Proto {

    /* loaded from: classes2.dex */
    public interface CatalogTrackIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface TrackIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface UploadedTrackIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class TrackId extends GeneratedMessageLite<TrackId, TrackId.Builder> implements TrackIdOrBuilder {
        private static final TrackId DEFAULT_INSTANCE;
        private static volatile Parser<TrackId> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private TrackId() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            CATALOG(1),
            UPLOADED(2),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 2) {
                            return UPLOADED;
                        }
                        return null;
                    }
                    return CATALOG;
                }
                return TYPE_NOT_SET;
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public CatalogTrackId getCatalog() {
            if (this.typeCase_ == 1) {
                return (CatalogTrackId) this.type_;
            }
            return CatalogTrackId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCatalog(CatalogTrackId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 1;
        }

        public UploadedTrackId getUploaded() {
            if (this.typeCase_ == 2) {
                return (UploadedTrackId) this.type_;
            }
            return UploadedTrackId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUploaded(UploadedTrackId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TrackId, TrackId.Builder> implements TrackIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(TrackId.DEFAULT_INSTANCE);
            }

            public Builder setCatalog(CatalogTrackId.Builder builderForValue) {
                copyOnWrite();
                ((TrackId) this.instance).setCatalog(builderForValue.build());
                return this;
            }

            public Builder setUploaded(UploadedTrackId.Builder builderForValue) {
                copyOnWrite();
                ((TrackId) this.instance).setUploaded(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new TrackId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"type_", "typeCase_", CatalogTrackId.class, UploadedTrackId.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TrackId> parser = PARSER;
                    if (parser == null) {
                        synchronized (TrackId.class) {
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
            TrackId trackId = new TrackId();
            DEFAULT_INSTANCE = trackId;
            GeneratedMessageLite.registerDefaultInstance(TrackId.class, trackId);
        }

        public static TrackId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.identifiers.v1.TrackIdV1Proto$1  reason: invalid class name */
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

    /* loaded from: classes2.dex */
    public static final class CatalogTrackId extends GeneratedMessageLite<CatalogTrackId, CatalogTrackId.Builder> implements CatalogTrackIdOrBuilder {
        private static final CatalogTrackId DEFAULT_INSTANCE;
        private static volatile Parser<CatalogTrackId> PARSER;
        private String metajamCompactKey_ = "";

        private CatalogTrackId() {
        }

        public String getMetajamCompactKey() {
            return this.metajamCompactKey_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetajamCompactKey(String value) {
            value.getClass();
            this.metajamCompactKey_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CatalogTrackId, CatalogTrackId.Builder> implements CatalogTrackIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CatalogTrackId.DEFAULT_INSTANCE);
            }

            public Builder setMetajamCompactKey(String value) {
                copyOnWrite();
                ((CatalogTrackId) this.instance).setMetajamCompactKey(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CatalogTrackId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"metajamCompactKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CatalogTrackId> parser = PARSER;
                    if (parser == null) {
                        synchronized (CatalogTrackId.class) {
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
            CatalogTrackId catalogTrackId = new CatalogTrackId();
            DEFAULT_INSTANCE = catalogTrackId;
            GeneratedMessageLite.registerDefaultInstance(CatalogTrackId.class, catalogTrackId);
        }

        public static CatalogTrackId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class UploadedTrackId extends GeneratedMessageLite<UploadedTrackId, UploadedTrackId.Builder> implements UploadedTrackIdOrBuilder {
        private static final UploadedTrackId DEFAULT_INSTANCE;
        private static volatile Parser<UploadedTrackId> PARSER;
        private String lockerId_ = "";

        private UploadedTrackId() {
        }

        public String getLockerId() {
            return this.lockerId_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLockerId(String value) {
            value.getClass();
            this.lockerId_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<UploadedTrackId, UploadedTrackId.Builder> implements UploadedTrackIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(UploadedTrackId.DEFAULT_INSTANCE);
            }

            public Builder setLockerId(String value) {
                copyOnWrite();
                ((UploadedTrackId) this.instance).setLockerId(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new UploadedTrackId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"lockerId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<UploadedTrackId> parser = PARSER;
                    if (parser == null) {
                        synchronized (UploadedTrackId.class) {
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
            UploadedTrackId uploadedTrackId = new UploadedTrackId();
            DEFAULT_INSTANCE = uploadedTrackId;
            GeneratedMessageLite.registerDefaultInstance(UploadedTrackId.class, uploadedTrackId);
        }

        public static UploadedTrackId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
