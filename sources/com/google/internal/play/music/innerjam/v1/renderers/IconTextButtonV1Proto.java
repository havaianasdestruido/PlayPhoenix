package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.elements.ActionListV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.InnerJamIconV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ColorV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class IconTextButtonV1Proto {

    /* loaded from: classes2.dex */
    public interface IconTextButtonDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class IconTextButtonDescriptor extends GeneratedMessageLite<IconTextButtonDescriptor, IconTextButtonDescriptor.Builder> implements IconTextButtonDescriptorOrBuilder {
        private static final IconTextButtonDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<IconTextButtonDescriptor> PARSER;
        private ColorV1Proto.Color backgroundColor_;
        private AttributedTextV1Proto.AttributedText displayText_;
        private InnerJamIconV1Proto.Icon icon_;
        private RenderContextV1Proto.RenderContext renderContext_;
        private String a11YText_ = "";
        private Internal.ProtobufList<ActionListV1Proto.Action> clickActions_ = emptyProtobufList();

        private IconTextButtonDescriptor() {
        }

        public RenderContextV1Proto.RenderContext getRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.renderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        public AttributedTextV1Proto.AttributedText getDisplayText() {
            AttributedTextV1Proto.AttributedText attributedText = this.displayText_;
            return attributedText == null ? AttributedTextV1Proto.AttributedText.getDefaultInstance() : attributedText;
        }

        public String getA11YText() {
            return this.a11YText_;
        }

        public ColorV1Proto.Color getBackgroundColor() {
            ColorV1Proto.Color color = this.backgroundColor_;
            return color == null ? ColorV1Proto.Color.getDefaultInstance() : color;
        }

        public InnerJamIconV1Proto.Icon getIcon() {
            InnerJamIconV1Proto.Icon icon = this.icon_;
            return icon == null ? InnerJamIconV1Proto.Icon.getDefaultInstance() : icon;
        }

        public List<ActionListV1Proto.Action> getClickActionsList() {
            return this.clickActions_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<IconTextButtonDescriptor, IconTextButtonDescriptor.Builder> implements IconTextButtonDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(IconTextButtonDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new IconTextButtonDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0007\u0006\u0000\u0001\u0000\u0001\t\u0002\t\u0003Ȉ\u0005\t\u0006\t\u0007\u001b", new Object[]{"renderContext_", "displayText_", "a11YText_", "backgroundColor_", "icon_", "clickActions_", ActionListV1Proto.Action.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<IconTextButtonDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (IconTextButtonDescriptor.class) {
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
            IconTextButtonDescriptor iconTextButtonDescriptor = new IconTextButtonDescriptor();
            DEFAULT_INSTANCE = iconTextButtonDescriptor;
            GeneratedMessageLite.registerDefaultInstance(IconTextButtonDescriptor.class, iconTextButtonDescriptor);
        }

        public static IconTextButtonDescriptor getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.IconTextButtonV1Proto$1  reason: invalid class name */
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
