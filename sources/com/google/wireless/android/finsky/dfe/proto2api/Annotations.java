package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.billing.proto2api.PurchaseHistoryDetails;
import com.google.wireless.android.finsky.dfe.video.proto2api.VideoAnnotations;

/* loaded from: classes2.dex */
public final class Annotations extends GeneratedMessageLite<Annotations, Annotations.Builder> implements AnnotationsOrBuilder {
    private static final Annotations DEFAULT_INSTANCE;
    private static volatile Parser<Annotations> PARSER;
    private Badge badgeForContentRating_;
    private int bitField0_;
    private int bitField1_;
    private int bitField2_;
    private ComparableAppLinkingInfo comparableAppLinkingInfo_;
    private DocV2 creatorDoc_;
    private Link externalAppLink_;
    private IapData iapData_;
    private InlineVideoCardMetadata inlineVideoCardMetadata_;
    private ImmersiveVideoRowMetadata ivrMetadata_;
    private Link link_;
    private LiveOpsV2Event liveOpsClusterCardData_;
    private MembershipPromotion membershipPromotion_;
    private ModuloCardMetadata moduloCardMetadata_;
    private MoviesMdpDetails moviesMdpDetails_;
    private MyRewardDetails myRewardDetails_;
    private MySubscriptionDetails mySubscriptionDetails_;
    private Warning optimalDeviceClassWarning_;
    private PlayPassSpecialClusterCardMetadata playPassSpecialClusterCardMetadata_;
    private PlusOneData plusOneData_;
    private PurchaseHistoryDetails purchaseHistoryDetails_;
    private ReEngagementInfo reEngagementInfo_;
    private Review review_;
    private ScreenshotsCardMetadata screenshotsCardMetadata_;
    private Template template_;
    private TopChartRankingInfo topChartRankingInfo_;
    private VideoAnnotations videoAnnotations_;
    private WideMediaMetadata wideMediaMetadata_;
    private byte memoizedIsInitialized = 2;
    private Internal.ProtobufList<DocV2> subscription_ = emptyProtobufList();
    private Internal.ProtobufList<VoucherInfo> voucherInfo_ = emptyProtobufList();

    private Annotations() {
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<Annotations, Annotations.Builder> implements AnnotationsOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(Annotations.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.proto2api.Annotations$1  reason: invalid class name */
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
                return new Annotations();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u001b\u0000\u0003\u0003\\\u001b\u0000\u0002\u001b\u0003Љ\u0003\u0007Љ\u0006\nЉ\u0005\u0010Л\u0014Љ\u0004\u001aЉ\u000e\u001cЉ\u0010\u001dЉ\t\u001eЛ#Љ\u0014%Љ\u0011&Љ\u0012.Љ\u001a7Љ ?Љ&AЉ(CЉ*FЉ,IЉ-KЉ\u0007MЉ/OЉ1WЉ;YЉ<ZЉ=[Љ>\\Љ?", new Object[]{"bitField0_", "bitField1_", "bitField2_", "plusOneData_", "template_", "link_", "subscription_", DocV2.class, "optimalDeviceClassWarning_", "creatorDoc_", "purchaseHistoryDetails_", "badgeForContentRating_", "voucherInfo_", VoucherInfo.class, "videoAnnotations_", "mySubscriptionDetails_", "myRewardDetails_", "moviesMdpDetails_", "iapData_", "screenshotsCardMetadata_", "topChartRankingInfo_", "reEngagementInfo_", "comparableAppLinkingInfo_", "membershipPromotion_", "externalAppLink_", "inlineVideoCardMetadata_", "liveOpsClusterCardData_", "playPassSpecialClusterCardMetadata_", "review_", "ivrMetadata_", "moduloCardMetadata_", "wideMediaMetadata_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Annotations> parser = PARSER;
                if (parser == null) {
                    synchronized (Annotations.class) {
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
        Annotations annotations = new Annotations();
        DEFAULT_INSTANCE = annotations;
        GeneratedMessageLite.registerDefaultInstance(Annotations.class, annotations);
    }
}
