package com.google.wireless.android.finsky.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protos.proto2.bridge.MessageSet;
import com.google.wireless.android.finsky.proto2api.Common;
import com.google.wireless.android.finsky.proto2api.GroupLicense;

/* loaded from: classes2.dex */
public final class Ownership {

    /* loaded from: classes2.dex */
    public interface OwnershipInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class OwnershipInfo extends GeneratedMessageLite<OwnershipInfo, OwnershipInfo.Builder> implements OwnershipInfoOrBuilder {
        private static final OwnershipInfo DEFAULT_INSTANCE;
        private static volatile Parser<OwnershipInfo> PARSER;
        private MessageSet backendData_;
        private int bitField0_;
        private Common.Docid bundleDocid_;
        private Common.SignedData developerPurchaseInfo_;
        private GroupLicense.GroupLicenseInfo groupLicenseInfo_;
        private Common.LicensedDocumentInfo licensedDocumentInfo_;
        private byte memoizedIsInitialized = 2;

        private OwnershipInfo() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<OwnershipInfo, OwnershipInfo.Builder> implements OwnershipInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(OwnershipInfo.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new OwnershipInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0006\u0010\u0005\u0000\u0000\u0005\u0006Љ\b\nЉ\r\u000bЉ\u000e\rЉ\u0012\u0010Љ\u0010", new Object[]{"bitField0_", "developerPurchaseInfo_", "groupLicenseInfo_", "licensedDocumentInfo_", "backendData_", "bundleDocid_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OwnershipInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (OwnershipInfo.class) {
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
            OwnershipInfo ownershipInfo = new OwnershipInfo();
            DEFAULT_INSTANCE = ownershipInfo;
            GeneratedMessageLite.registerDefaultInstance(OwnershipInfo.class, ownershipInfo);
        }

        public static Parser<OwnershipInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* renamed from: com.google.wireless.android.finsky.proto2api.Ownership$1  reason: invalid class name */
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
