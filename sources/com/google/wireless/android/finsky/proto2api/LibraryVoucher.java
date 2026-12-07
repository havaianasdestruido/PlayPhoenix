package com.google.wireless.android.finsky.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import com.google.protos.proto2.bridge.MessageSet;
import com.google.wireless.android.finsky.proto2api.Common;

/* loaded from: classes2.dex */
public final class LibraryVoucher extends GeneratedMessageLite<LibraryVoucher, LibraryVoucher.Builder> implements LibraryVoucherOrBuilder {
    private static final LibraryVoucher DEFAULT_INSTANCE;
    private static volatile Parser<LibraryVoucher> PARSER;
    public static final GeneratedMessageLite.GeneratedExtension<MessageSet, LibraryVoucher> messageSetExtension;
    private int bitField0_;
    private DynamicCampaignInfo dynamicCampaignInfo_;
    private byte memoizedIsInitialized = 2;

    /* loaded from: classes2.dex */
    public interface DynamicCampaignInfoOrBuilder extends MessageLiteOrBuilder {
    }

    private LibraryVoucher() {
    }

    /* loaded from: classes2.dex */
    public static final class DynamicCampaignInfo extends GeneratedMessageLite<DynamicCampaignInfo, DynamicCampaignInfo.Builder> implements DynamicCampaignInfoOrBuilder {
        private static final DynamicCampaignInfo DEFAULT_INSTANCE;
        private static volatile Parser<DynamicCampaignInfo> PARSER;
        private int bitField0_;
        private Common.Docid eligibleDocid_;
        private byte memoizedIsInitialized = 2;

        private DynamicCampaignInfo() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DynamicCampaignInfo, DynamicCampaignInfo.Builder> implements DynamicCampaignInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DynamicCampaignInfo.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DynamicCampaignInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001Љ\u0000", new Object[]{"bitField0_", "eligibleDocid_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DynamicCampaignInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (DynamicCampaignInfo.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            DynamicCampaignInfo dynamicCampaignInfo = new DynamicCampaignInfo();
            DEFAULT_INSTANCE = dynamicCampaignInfo;
            GeneratedMessageLite.registerDefaultInstance(DynamicCampaignInfo.class, dynamicCampaignInfo);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.proto2api.LibraryVoucher$1  reason: invalid class name */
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
    public static final class Builder extends GeneratedMessageLite.Builder<LibraryVoucher, LibraryVoucher.Builder> implements LibraryVoucherOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(LibraryVoucher.DEFAULT_INSTANCE);
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new LibraryVoucher();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0001\u0006Љ\u0003", new Object[]{"bitField0_", "dynamicCampaignInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LibraryVoucher> parser = PARSER;
                if (parser == null) {
                    synchronized (LibraryVoucher.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return Byte.valueOf(this.memoizedIsInitialized);
            case 7:
                this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        LibraryVoucher libraryVoucher = new LibraryVoucher();
        DEFAULT_INSTANCE = libraryVoucher;
        GeneratedMessageLite.registerDefaultInstance(LibraryVoucher.class, libraryVoucher);
        messageSetExtension = GeneratedMessageLite.newSingularGeneratedExtension(MessageSet.getDefaultInstance(), getDefaultInstance(), getDefaultInstance(), null, 72933574, WireFormat.FieldType.MESSAGE, LibraryVoucher.class);
    }

    public static LibraryVoucher getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }
}
