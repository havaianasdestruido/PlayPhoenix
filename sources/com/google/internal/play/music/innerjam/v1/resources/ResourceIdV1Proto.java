package com.google.internal.play.music.innerjam.v1.resources;

import com.google.internal.play.music.innerjam.v1.resources.OfferFlowResourceIdV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class ResourceIdV1Proto {

    /* loaded from: classes2.dex */
    public interface ResourceIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class ResourceId extends GeneratedMessageLite<ResourceId, ResourceId.Builder> implements ResourceIdOrBuilder {
        private static final ResourceId DEFAULT_INSTANCE;
        private static volatile Parser<ResourceId> PARSER;
        private int resourceTypeIdCase_ = 0;
        private Object resourceTypeId_;

        private ResourceId() {
        }

        /* loaded from: classes2.dex */
        public enum ResourceTypeIdCase {
            RECENTS_RESOURCE_ID(1),
            BROWSE_CURATED_STATIONS_CATEGORY_RESOURCE_ID(2),
            BROWSE_CURATED_STATIONS_RESOURCE_ID(3),
            OFFER_FLOW_RESOURCE_ID(4),
            RESOURCETYPEID_NOT_SET(0);
            
            private final int value;

            ResourceTypeIdCase(int value) {
                this.value = value;
            }

            public static ResourceTypeIdCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value == 4) {
                                    return OFFER_FLOW_RESOURCE_ID;
                                }
                                return null;
                            }
                            return BROWSE_CURATED_STATIONS_RESOURCE_ID;
                        }
                        return BROWSE_CURATED_STATIONS_CATEGORY_RESOURCE_ID;
                    }
                    return RECENTS_RESOURCE_ID;
                }
                return RESOURCETYPEID_NOT_SET;
            }

            public int getNumber() {
                return this.value;
            }
        }

        public ResourceTypeIdCase getResourceTypeIdCase() {
            return ResourceTypeIdCase.forNumber(this.resourceTypeIdCase_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOfferFlowResourceId(OfferFlowResourceIdV1Proto.OfferFlowResourceId value) {
            value.getClass();
            this.resourceTypeId_ = value;
            this.resourceTypeIdCase_ = 4;
        }

        public static ResourceId parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return (ResourceId) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ResourceId, ResourceId.Builder> implements ResourceIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ResourceId.DEFAULT_INSTANCE);
            }

            public Builder setOfferFlowResourceId(OfferFlowResourceIdV1Proto.OfferFlowResourceId.Builder builderForValue) {
                copyOnWrite();
                ((ResourceId) this.instance).setOfferFlowResourceId(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ResourceId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0004\u0004\u0001\u0000\u0000\u0000\u0004<\u0000", new Object[]{"resourceTypeId_", "resourceTypeIdCase_", OfferFlowResourceIdV1Proto.OfferFlowResourceId.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ResourceId> parser = PARSER;
                    if (parser == null) {
                        synchronized (ResourceId.class) {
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
            ResourceId resourceId = new ResourceId();
            DEFAULT_INSTANCE = resourceId;
            GeneratedMessageLite.registerDefaultInstance(ResourceId.class, resourceId);
        }

        public static ResourceId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.resources.ResourceIdV1Proto$1  reason: invalid class name */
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
}
