package com.google.protobuf;

import com.google.analytics.config.protoverifier.proto.RulesProto;
import com.google.api.AnnotationsProto;
import com.google.api.AuditingProto;
import com.google.api.AuthzProto;
import com.google.api.VisibilityProto;
import com.google.apps.framework.data.CachingAnnotations;
import com.google.apps.framework.data.ServiceAnnotations;
import com.google.apps.jspb.Jspb;
import com.google.assistant.api.annotations.VersionAnnotations;
import com.google.frameworks.client.data.DataAnnotation;
import com.google.play.takeout.PlayTakeoutAnnotations;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.nano.NanoDescriptor;
import com.google.protos.china.policy.ChinaAnnotations;
import com.google.protos.clearcut.Routing;
import com.google.protos.datapol.SemanticAnnotations;
import com.google.protos.frodo.Options;
import com.google.protos.logs_proto.LogsAnnotations;
import com.google.protos.protobuf.contrib.j2cl.options.JsEnum;
import com.google.wireless.android.finsky.dfe.proto2api.Bundle;
import com.google.wireless.android.finsky.proto2api.AndroidAppInstallReason;
import com.google.wireless.android.finsky.proto2api.Common;
import com.google.wireless.android.finsky.proto2api.FinskyProtoOptions;
import com.google.wireless.android.finsky.proto2api.GroupLicense;
import com.google.wireless.android.finsky.proto2api.LibraryVoucher;
import com.google.wireless.android.play.playlog.proto.ClientAnalytics;

/* loaded from: classes2.dex */
final class java_com_google_android_apps_play_music_app__music_app_a8a294bGeneratedExtensionRegistryLite extends ExtensionRegistryLite {
    private java_com_google_android_apps_play_music_app__music_app_a8a294bGeneratedExtensionRegistryLite() {
        super(true);
    }

    /* loaded from: classes2.dex */
    public static class Loader extends GeneratedExtensionRegistryLoader {
        @Override // com.google.protobuf.GeneratedExtensionRegistryLoader
        protected final ExtensionRegistryLite getInstance() {
            return new java_com_google_android_apps_play_music_app__music_app_a8a294bGeneratedExtensionRegistryLite();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.ExtensionRegistryLite
    public <CT extends MessageLite> GeneratedMessageLite.GeneratedExtension<CT, ?> findLiteExtensionByNumber(CT ct, int i) {
        char c;
        String name = ct.getClass().getName();
        switch (name.hashCode()) {
            case -922627218:
                if (name.equals("com.google.protobuf.DescriptorProtos$EnumOptions")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -771329763:
                if (name.equals("com.google.protobuf.DescriptorProtos$EnumValueOptions")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -769276105:
                if (name.equals("com.google.protos.proto2.bridge.MessageSet")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 150746598:
                if (name.equals("com.google.protobuf.DescriptorProtos$MessageOptions")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 587596435:
                if (name.equals("com.google.protobuf.DescriptorProtos$FileOptions")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 1260860755:
                if (name.equals("com.google.protobuf.DescriptorProtos$FieldOptions")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1550135160:
                if (name.equals("com.google.protobuf.DescriptorProtos$ServiceOptions")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1968143182:
                if (name.equals("com.google.protobuf.DescriptorProtos$MethodOptions")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                switch (i) {
                    case 72295727:
                        return VisibilityProto.methodVisibility;
                    case 72295728:
                        return AnnotationsProto.http;
                    case 112199341:
                        return AuditingProto.methodAuditing;
                    case 140442103:
                        return ServiceAnnotations.frontendMethodType;
                    case 211030419:
                        return NanoDescriptor.methodAsLite;
                    default:
                        return null;
                }
            case 1:
                switch (i) {
                    case 17702:
                        return Jspb.ignore;
                    case 17703:
                        return Jspb.jstype;
                    case 17704:
                        return Jspb.mapKey;
                    case 17705:
                        return Jspb.useBrokenJavaUnsignedSerializationBehavior;
                    case 17706:
                        return Jspb.allowBrokenJavaUnsignedDeserializationBehavior;
                    case 1234001:
                        return Options.bits;
                    case 21596320:
                        return LogsAnnotations.notLoggedInSawmill;
                    case 21623477:
                        return LogsAnnotations.tempLogsOnly;
                    case 21713708:
                        return LogsAnnotations.idType;
                    case 23459630:
                        return LogsAnnotations.isPrivateLog;
                    case 26652850:
                        return LogsAnnotations.isEncrypted;
                    case 28140453:
                        return RulesProto.rules;
                    case 28140454:
                        return RulesProto.mutationRules;
                    case 30373523:
                        return Options.include;
                    case 40075780:
                        return SemanticAnnotations.semanticType;
                    case 40093572:
                        return SemanticAnnotations.fieldDetails;
                    case 40221563:
                        return SemanticAnnotations.dataFormat;
                    case 40223876:
                        return SemanticAnnotations.retention;
                    case 40270992:
                        return SemanticAnnotations.qualifier;
                    case 53697879:
                        return LogsAnnotations.maxRecursionDepth;
                    case 56871503:
                        return LogsAnnotations.sawmillFilterOverrideApprovedByLogsAccess;
                    case 61530914:
                        return ChinaAnnotations.serializedData;
                    case 61533623:
                        return ChinaAnnotations.restricted;
                    case 69646961:
                        return SemanticAnnotations.locationQualifier;
                    case 72295727:
                        return VisibilityProto.fieldVisibility;
                    case 85682708:
                        return Routing.RoutingDestinationConfig.notOverridablePerEventCode;
                    case 112199341:
                        return AuditingProto.fieldAuditing;
                    case 119718449:
                        return AuthzProto.authz;
                    case 124901178:
                        return FinskyProtoOptions.serializedProtoType;
                    case 125798095:
                        return CachingAnnotations.traversable;
                    case 134096400:
                        return VersionAnnotations.versionRange;
                    case 141473177:
                        return VersionAnnotations.versionRangeList;
                    case 175365510:
                        return PlayTakeoutAnnotations.semanticType;
                    case 175365511:
                        return PlayTakeoutAnnotations.headerName;
                    case 175365512:
                        return PlayTakeoutAnnotations.userVisible;
                    case 179701954:
                        return NanoDescriptor.generateAs;
                    case 183143139:
                        return Options.ctype;
                    case 251314410:
                        return DataAnnotation.key;
                    default:
                        return null;
                }
            case 2:
                if (i != 72295727) {
                    return null;
                }
                return VisibilityProto.apiVisibility;
            case 3:
                switch (i) {
                    case 17701:
                        return Jspb.messageId;
                    case 17702:
                        return Jspb.namespaceOnly;
                    case 21467048:
                        return LogsAnnotations.msgDetails;
                    case 21596320:
                        return LogsAnnotations.msgNotLoggedInSawmill;
                    case 21623477:
                        return LogsAnnotations.msgTempLogsOnly;
                    case 21713708:
                        return LogsAnnotations.msgIdType;
                    case 22366751:
                        return Jspb.builder;
                    case 26652850:
                        return LogsAnnotations.fieldEncryptionKeyName;
                    case 41149386:
                        return SemanticAnnotations.msgSemanticType;
                    case 41551199:
                        return SemanticAnnotations.msgQualifier;
                    case 41744383:
                        return SemanticAnnotations.msgDetails;
                    case 41909987:
                        return SemanticAnnotations.msgRetention;
                    case 66824334:
                        return Routing.route;
                    case 69646961:
                        return SemanticAnnotations.msgLocationQualifier;
                    case 72295727:
                        return VisibilityProto.messageVisibility;
                    case 78050980:
                        return Jspb.generateXid;
                    case 81874859:
                        return Jspb.generateFromObject;
                    case 100856842:
                        return Routing.allowRouteOverrideInMappingConfig;
                    case 126228498:
                        return CachingAnnotations.timeToLiveSec;
                    case 126344408:
                        return CachingAnnotations.requiresMiddleware;
                    case 126826999:
                        return CachingAnnotations.windowScoped;
                    case 126938462:
                        return CachingAnnotations.identifiedByFields;
                    case 126961309:
                        return CachingAnnotations.identifiedByField;
                    case 134096400:
                        return VersionAnnotations.latestVersion;
                    case 147618788:
                        return NanoDescriptor.legacyOneof;
                    case 149418587:
                        return NanoDescriptor.messageAsLite;
                    case 166113596:
                        return CachingAnnotations.identifiedByMarkedContents;
                    case 185706300:
                        return VersionAnnotations.versionLog;
                    case 190288050:
                        return NanoDescriptor.messageUnmungedFileDescriptorName;
                    case 255041413:
                        return DataAnnotation.injectable;
                    default:
                        return null;
                }
            case 4:
                switch (i) {
                    case 13371:
                        return JsEnum.generateJsEnum;
                    case 72295727:
                        return VisibilityProto.enumVisibility;
                    case 149419467:
                        return NanoDescriptor.enumAsLite;
                    case 163526403:
                        return NanoDescriptor.legacyEnum;
                    case 190295313:
                        return NanoDescriptor.enumUnmungedFileDescriptorName;
                    default:
                        return null;
                }
            case 5:
                switch (i) {
                    case 65484269:
                        return Routing.routeEvent;
                    case 72295727:
                        return VisibilityProto.valueVisibility;
                    case 162702653:
                        return NanoDescriptor.watermarkCompliant;
                    case 163486533:
                        return NanoDescriptor.emeritus;
                    case 170261731:
                        return NanoDescriptor.unmungedDepsCompliant;
                    case 175334817:
                        return PlayTakeoutAnnotations.publicValue;
                    case 179096040:
                        return NanoDescriptor.whitelisted;
                    default:
                        return null;
                }
            case 6:
                switch (i) {
                    case 17701:
                        return Jspb.responseProto;
                    case 17702:
                        return Jspb.jsNamespace;
                    case 21596320:
                        return LogsAnnotations.fileNotUsedForLoggingExceptEnums;
                    case 28993747:
                        return LogsAnnotations.fileVettedForLogsAnnotations;
                    case 42383926:
                        return Options.ccApiVersion;
                    case 43601160:
                        return SemanticAnnotations.fileVettedForDatapolAnnotations;
                    case 71304954:
                        return SemanticAnnotations.fileVettingStatus;
                    case 129271686:
                        return Jspb.useBrokenProto2Semantics;
                    case 155465253:
                        return NanoDescriptor.munger;
                    case 157245250:
                        return NanoDescriptor.encodedMungee;
                    case 180648220:
                        return NanoDescriptor.fileAsLite;
                    default:
                        return null;
                }
            case 7:
                switch (i) {
                    case 43659597:
                        return Common.TimePeriod.messageSetExtension;
                    case 66321687:
                        return ClientAnalytics.ClientInfo.messageSetExtension;
                    case 72933574:
                        return LibraryVoucher.messageSetExtension;
                    case 101242473:
                        return Common.ContainerDetails.messageSetExtension;
                    case 143880971:
                        return GroupLicense.GroupLicenseInfo.messageSetExtension;
                    case 160975236:
                        return AndroidAppInstallReason.AndroidInstallRequestReason.messageSetExtension;
                    case 176184646:
                        return Common.TestPurchaseInfo.messageSetExtension;
                    case 231990900:
                        return Bundle.messageSetExtension;
                    default:
                        return null;
                }
            default:
                return null;
        }
    }
}
