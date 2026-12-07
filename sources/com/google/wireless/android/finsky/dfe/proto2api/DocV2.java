package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.proto2api.Containers;
import com.google.wireless.android.finsky.dfe.proto2api.DocDetails;
import com.google.wireless.android.finsky.proto2api.FilterRules;
import com.google.wireless.android.finsky.proto2api.Rating;

/* loaded from: classes2.dex */
public final class DocV2 extends GeneratedMessageLite<DocV2, DocV2.Builder> implements DocV2OrBuilder {
    private static final DocV2 DEFAULT_INSTANCE;
    private static volatile Parser<DocV2> PARSER;
    private Rating.AggregateRating aggregateRating_;
    private Link allReviewsLink_;
    private Annotations annotations_;
    private FilterRules.Availability availability_;
    private int bitField0_;
    private int bitField1_;
    private Containers.ContainerMetadata containerMetadata_;
    private CrossSellBundles crossSellBundles_;
    private DocDetails.DocumentDetails details_;
    private KidsQualityStatus kidsQualityStatus_;
    private PlayPassRibbon playPassRibbon_;
    private DocDetails.ProductDetails productDetails_;
    private byte memoizedIsInitialized = 2;
    private Internal.ProtobufList<DocV2> child_ = emptyProtobufList();

    private DocV2() {
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<DocV2, DocV2.Builder> implements DocV2OrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(DocV2.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.proto2api.DocV2$1  reason: invalid class name */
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
                return new DocV2();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u000b\u0000\u0002\t.\u000b\u0000\u0001\u000b\tЉ\u000e\u000bЛ\fЉ\u000f\rЉ\u0010\u000eЉ\u0012\u000fЉ\u0013\u0019Љ\u0011(Љ#)Љ$*Љ%.Љ&", new Object[]{"bitField0_", "bitField1_", "availability_", "child_", DocV2.class, "containerMetadata_", "details_", "aggregateRating_", "annotations_", "productDetails_", "allReviewsLink_", "crossSellBundles_", "playPassRibbon_", "kidsQualityStatus_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DocV2> parser = PARSER;
                if (parser == null) {
                    synchronized (DocV2.class) {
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
        DocV2 docV2 = new DocV2();
        DEFAULT_INSTANCE = docV2;
        GeneratedMessageLite.registerDefaultInstance(DocV2.class, docV2);
    }
}
