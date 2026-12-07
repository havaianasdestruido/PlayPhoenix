package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.elements.InnerJamIconV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.IconTextButtonV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ActionableTextV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class StackableEntitiesV1Proto {

    /* loaded from: classes2.dex */
    public interface StackableEntitiesOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface StackableEntitiesSupportedRenderersOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class StackableEntities extends GeneratedMessageLite<StackableEntities, StackableEntities.Builder> implements StackableEntitiesOrBuilder {
        private static final StackableEntities DEFAULT_INSTANCE;
        private static volatile Parser<StackableEntities> PARSER;
        private int direction_;
        private Internal.ProtobufList<StackableEntitiesSupportedRenderers> renderers_ = emptyProtobufList();

        private StackableEntities() {
        }

        /* loaded from: classes2.dex */
        public enum StackDirection implements Internal.EnumLite {
            STACK_DIRECTION_UNSPECIFIED(0),
            VERTICAL(1),
            HORIZONTAL(2),
            UNRECOGNIZED(-1);
            
            private static final Internal.EnumLiteMap<StackDirection> internalValueMap = new Internal.EnumLiteMap<StackDirection>() { // from class: com.google.internal.play.music.innerjam.v1.renderers.StackableEntitiesV1Proto.StackableEntities.StackDirection.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public StackDirection findValueByNumber(int number) {
                    return StackDirection.forNumber(number);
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

            public static StackDirection forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 2) {
                            return HORIZONTAL;
                        }
                        return null;
                    }
                    return VERTICAL;
                }
                return STACK_DIRECTION_UNSPECIFIED;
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

            StackDirection(int value) {
                this.value = value;
            }
        }

        public StackDirection getDirection() {
            StackDirection forNumber = StackDirection.forNumber(this.direction_);
            return forNumber == null ? StackDirection.UNRECOGNIZED : forNumber;
        }

        public List<StackableEntitiesSupportedRenderers> getRenderersList() {
            return this.renderers_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<StackableEntities, StackableEntities.Builder> implements StackableEntitiesOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(StackableEntities.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new StackableEntities();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"direction_", "renderers_", StackableEntitiesSupportedRenderers.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StackableEntities> parser = PARSER;
                    if (parser == null) {
                        synchronized (StackableEntities.class) {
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
            StackableEntities stackableEntities = new StackableEntities();
            DEFAULT_INSTANCE = stackableEntities;
            GeneratedMessageLite.registerDefaultInstance(StackableEntities.class, stackableEntities);
        }

        public static StackableEntities getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.StackableEntitiesV1Proto$1  reason: invalid class name */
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
    public static final class StackableEntitiesSupportedRenderers extends GeneratedMessageLite<StackableEntitiesSupportedRenderers, StackableEntitiesSupportedRenderers.Builder> implements StackableEntitiesSupportedRenderersOrBuilder {
        private static final StackableEntitiesSupportedRenderers DEFAULT_INSTANCE;
        private static volatile Parser<StackableEntitiesSupportedRenderers> PARSER;
        private int contentCase_;
        private Object content_;

        private StackableEntitiesSupportedRenderers() {
        }

        public boolean hasIcon() {
            return this.contentCase_ == 1;
        }

        public InnerJamIconV1Proto.Icon getIcon() {
            if (this.contentCase_ == 1) {
                return (InnerJamIconV1Proto.Icon) this.content_;
            }
            return InnerJamIconV1Proto.Icon.getDefaultInstance();
        }

        public boolean hasText() {
            return this.contentCase_ == 2;
        }

        public ActionableTextV1Proto.ActionableText getText() {
            if (this.contentCase_ == 2) {
                return (ActionableTextV1Proto.ActionableText) this.content_;
            }
            return ActionableTextV1Proto.ActionableText.getDefaultInstance();
        }

        public boolean hasTextButton() {
            return this.contentCase_ == 3;
        }

        public IconTextButtonV1Proto.IconTextButtonDescriptor getTextButton() {
            if (this.contentCase_ == 3) {
                return (IconTextButtonV1Proto.IconTextButtonDescriptor) this.content_;
            }
            return IconTextButtonV1Proto.IconTextButtonDescriptor.getDefaultInstance();
        }

        public boolean hasStackableEntity() {
            return this.contentCase_ == 4;
        }

        public StackableEntities getStackableEntity() {
            if (this.contentCase_ == 4) {
                return (StackableEntities) this.content_;
            }
            return StackableEntities.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<StackableEntitiesSupportedRenderers, StackableEntitiesSupportedRenderers.Builder> implements StackableEntitiesSupportedRenderersOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(StackableEntitiesSupportedRenderers.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new StackableEntitiesSupportedRenderers();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"content_", "contentCase_", InnerJamIconV1Proto.Icon.class, ActionableTextV1Proto.ActionableText.class, IconTextButtonV1Proto.IconTextButtonDescriptor.class, StackableEntities.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StackableEntitiesSupportedRenderers> parser = PARSER;
                    if (parser == null) {
                        synchronized (StackableEntitiesSupportedRenderers.class) {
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
            StackableEntitiesSupportedRenderers stackableEntitiesSupportedRenderers = new StackableEntitiesSupportedRenderers();
            DEFAULT_INSTANCE = stackableEntitiesSupportedRenderers;
            GeneratedMessageLite.registerDefaultInstance(StackableEntitiesSupportedRenderers.class, stackableEntitiesSupportedRenderers);
        }
    }
}
