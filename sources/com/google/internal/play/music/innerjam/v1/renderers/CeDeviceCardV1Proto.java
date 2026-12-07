package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.ads.v1.AdInfoV1Proto;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.TitleSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ImageReferenceV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class CeDeviceCardV1Proto {

    /* loaded from: classes2.dex */
    public interface CeDeviceCardDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface CeDeviceCardListOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class CeDeviceCardList extends GeneratedMessageLite<CeDeviceCardList, CeDeviceCardList.Builder> implements CeDeviceCardListOrBuilder {
        private static final CeDeviceCardList DEFAULT_INSTANCE;
        private static volatile Parser<CeDeviceCardList> PARSER;
        private Internal.ProtobufList<CeDeviceCardDescriptor> cards_ = emptyProtobufList();

        private CeDeviceCardList() {
        }

        public List<CeDeviceCardDescriptor> getCardsList() {
            return this.cards_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CeDeviceCardList, CeDeviceCardList.Builder> implements CeDeviceCardListOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CeDeviceCardList.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CeDeviceCardList();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"cards_", CeDeviceCardDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CeDeviceCardList> parser = PARSER;
                    if (parser == null) {
                        synchronized (CeDeviceCardList.class) {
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
            CeDeviceCardList ceDeviceCardList = new CeDeviceCardList();
            DEFAULT_INSTANCE = ceDeviceCardList;
            GeneratedMessageLite.registerDefaultInstance(CeDeviceCardList.class, ceDeviceCardList);
        }

        public static CeDeviceCardList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.CeDeviceCardV1Proto$1  reason: invalid class name */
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
    public static final class CeDeviceCardDescriptor extends GeneratedMessageLite<CeDeviceCardDescriptor, CeDeviceCardDescriptor.Builder> implements CeDeviceCardDescriptorOrBuilder {
        private static final CeDeviceCardDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<CeDeviceCardDescriptor> PARSER;
        private AdInfoV1Proto.AdInfo adInfo_;
        private ImageReferenceV1Proto.ImageReference imageReference_;
        private PlayableItemIdV1Proto.PlayableItemId itemId_;
        private String moduleToken_ = "";
        private TitleSectionV1Proto.TitleSection titleSection_;

        private CeDeviceCardDescriptor() {
        }

        public String getModuleToken() {
            return this.moduleToken_;
        }

        public boolean hasItemId() {
            return this.itemId_ != null;
        }

        public PlayableItemIdV1Proto.PlayableItemId getItemId() {
            PlayableItemIdV1Proto.PlayableItemId playableItemId = this.itemId_;
            return playableItemId == null ? PlayableItemIdV1Proto.PlayableItemId.getDefaultInstance() : playableItemId;
        }

        public boolean hasImageReference() {
            return this.imageReference_ != null;
        }

        public ImageReferenceV1Proto.ImageReference getImageReference() {
            ImageReferenceV1Proto.ImageReference imageReference = this.imageReference_;
            return imageReference == null ? ImageReferenceV1Proto.ImageReference.getDefaultInstance() : imageReference;
        }

        public boolean hasTitleSection() {
            return this.titleSection_ != null;
        }

        public TitleSectionV1Proto.TitleSection getTitleSection() {
            TitleSectionV1Proto.TitleSection titleSection = this.titleSection_;
            return titleSection == null ? TitleSectionV1Proto.TitleSection.getDefaultInstance() : titleSection;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CeDeviceCardDescriptor, CeDeviceCardDescriptor.Builder> implements CeDeviceCardDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CeDeviceCardDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CeDeviceCardDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0007\u0005\u0000\u0000\u0000\u0001Ȉ\u0002\t\u0003\t\u0004\t\u0007\t", new Object[]{"moduleToken_", "itemId_", "imageReference_", "titleSection_", "adInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CeDeviceCardDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (CeDeviceCardDescriptor.class) {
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
            CeDeviceCardDescriptor ceDeviceCardDescriptor = new CeDeviceCardDescriptor();
            DEFAULT_INSTANCE = ceDeviceCardDescriptor;
            GeneratedMessageLite.registerDefaultInstance(CeDeviceCardDescriptor.class, ceDeviceCardDescriptor);
        }
    }
}
