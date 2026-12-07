package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.elements.ActionListV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class ContextMenuV1Proto {

    /* loaded from: classes2.dex */
    public interface ContextMenuDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ContextMenuItemDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class ContextMenuDescriptor extends GeneratedMessageLite<ContextMenuDescriptor, ContextMenuDescriptor.Builder> implements ContextMenuDescriptorOrBuilder {
        private static final ContextMenuDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<ContextMenuDescriptor> PARSER;
        private Internal.ProtobufList<ContextMenuItemDescriptor> items_ = emptyProtobufList();

        private ContextMenuDescriptor() {
        }

        public List<ContextMenuItemDescriptor> getItemsList() {
            return this.items_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ContextMenuDescriptor, ContextMenuDescriptor.Builder> implements ContextMenuDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ContextMenuDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ContextMenuDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{"items_", ContextMenuItemDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ContextMenuDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (ContextMenuDescriptor.class) {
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
            ContextMenuDescriptor contextMenuDescriptor = new ContextMenuDescriptor();
            DEFAULT_INSTANCE = contextMenuDescriptor;
            GeneratedMessageLite.registerDefaultInstance(ContextMenuDescriptor.class, contextMenuDescriptor);
        }

        public static ContextMenuDescriptor getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.ContextMenuV1Proto$1  reason: invalid class name */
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
    public static final class ContextMenuItemDescriptor extends GeneratedMessageLite<ContextMenuItemDescriptor, ContextMenuItemDescriptor.Builder> implements ContextMenuItemDescriptorOrBuilder {
        private static final ContextMenuItemDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<ContextMenuItemDescriptor> PARSER;
        private ActionListV1Proto.Action clickAction_;
        private RenderContextV1Proto.RenderContext renderContext_;
        private String displayText_ = "";
        private String a11YText_ = "";

        private ContextMenuItemDescriptor() {
        }

        public RenderContextV1Proto.RenderContext getRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.renderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        public String getDisplayText() {
            return this.displayText_;
        }

        public String getA11YText() {
            return this.a11YText_;
        }

        public boolean hasClickAction() {
            return this.clickAction_ != null;
        }

        public ActionListV1Proto.Action getClickAction() {
            ActionListV1Proto.Action action = this.clickAction_;
            return action == null ? ActionListV1Proto.Action.getDefaultInstance() : action;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ContextMenuItemDescriptor, ContextMenuItemDescriptor.Builder> implements ContextMenuItemDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ContextMenuItemDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ContextMenuItemDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002Ȉ\u0003Ȉ\u0004\t", new Object[]{"renderContext_", "displayText_", "a11YText_", "clickAction_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ContextMenuItemDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (ContextMenuItemDescriptor.class) {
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
            ContextMenuItemDescriptor contextMenuItemDescriptor = new ContextMenuItemDescriptor();
            DEFAULT_INSTANCE = contextMenuItemDescriptor;
            GeneratedMessageLite.registerDefaultInstance(ContextMenuItemDescriptor.class, contextMenuItemDescriptor);
        }
    }
}
