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
    @SuppressWarnings("unchecked")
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
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VisibilityProto.methodVisibility;
                    case 72295728:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) AnnotationsProto.http;
                    case 112199341:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) AuditingProto.methodAuditing;
                    case 140442103:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) ServiceAnnotations.frontendMethodType;
                    case 211030419:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.methodAsLite;
                    default:
                        return null;
                }
            case 1:
                switch (i) {
                    case 17702:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.ignore;
                    case 17703:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.jstype;
                    case 17704:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.mapKey;
                    case 17705:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.useBrokenJavaUnsignedSerializationBehavior;
                    case 17706:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.allowBrokenJavaUnsignedDeserializationBehavior;
                    case 1234001:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Options.bits;
                    case 21596320:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.notLoggedInSawmill;
                    case 21623477:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.tempLogsOnly;
                    case 21713708:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.idType;
                    case 23459630:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.isPrivateLog;
                    case 26652850:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.isEncrypted;
                    case 28140453:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) RulesProto.rules;
                    case 28140454:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) RulesProto.mutationRules;
                    case 30373523:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Options.include;
                    case 40075780:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.semanticType;
                    case 40093572:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.fieldDetails;
                    case 40221563:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.dataFormat;
                    case 40223876:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.retention;
                    case 40270992:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.qualifier;
                    case 53697879:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.maxRecursionDepth;
                    case 56871503:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.sawmillFilterOverrideApprovedByLogsAccess;
                    case 61530914:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) ChinaAnnotations.serializedData;
                    case 61533623:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) ChinaAnnotations.restricted;
                    case 69646961:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.locationQualifier;
                    case 72295727:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VisibilityProto.fieldVisibility;
                    case 85682708:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Routing.RoutingDestinationConfig.notOverridablePerEventCode;
                    case 112199341:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) AuditingProto.fieldAuditing;
                    case 119718449:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) AuthzProto.authz;
                    case 124901178:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) FinskyProtoOptions.serializedProtoType;
                    case 125798095:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) CachingAnnotations.traversable;
                    case 134096400:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VersionAnnotations.versionRange;
                    case 141473177:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VersionAnnotations.versionRangeList;
                    case 175365510:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) PlayTakeoutAnnotations.semanticType;
                    case 175365511:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) PlayTakeoutAnnotations.headerName;
                    case 175365512:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) PlayTakeoutAnnotations.userVisible;
                    case 179701954:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.generateAs;
                    case 183143139:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Options.ctype;
                    case 251314410:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) DataAnnotation.key;
                    default:
                        return null;
                }
            case 2:
                if (i != 72295727) {
                    return null;
                }
                return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VisibilityProto.apiVisibility;
            case 3:
                switch (i) {
                    case 17701:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.messageId;
                    case 17702:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.namespaceOnly;
                    case 21467048:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.msgDetails;
                    case 21596320:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.msgNotLoggedInSawmill;
                    case 21623477:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.msgTempLogsOnly;
                    case 21713708:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.msgIdType;
                    case 22366751:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.builder;
                    case 26652850:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.fieldEncryptionKeyName;
                    case 41149386:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.msgSemanticType;
                    case 41551199:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.msgQualifier;
                    case 41744383:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.msgDetails;
                    case 41909987:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.msgRetention;
                    case 66824334:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Routing.route;
                    case 69646961:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.msgLocationQualifier;
                    case 72295727:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VisibilityProto.messageVisibility;
                    case 78050980:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.generateXid;
                    case 81874859:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.generateFromObject;
                    case 100856842:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Routing.allowRouteOverrideInMappingConfig;
                    case 126228498:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) CachingAnnotations.timeToLiveSec;
                    case 126344408:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) CachingAnnotations.requiresMiddleware;
                    case 126826999:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) CachingAnnotations.windowScoped;
                    case 126938462:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) CachingAnnotations.identifiedByFields;
                    case 126961309:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) CachingAnnotations.identifiedByField;
                    case 134096400:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VersionAnnotations.latestVersion;
                    case 147618788:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.legacyOneof;
                    case 149418587:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.messageAsLite;
                    case 166113596:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) CachingAnnotations.identifiedByMarkedContents;
                    case 185706300:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VersionAnnotations.versionLog;
                    case 190288050:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.messageUnmungedFileDescriptorName;
                    case 255041413:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) DataAnnotation.injectable;
                    default:
                        return null;
                }
            case 4:
                switch (i) {
                    case 13371:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) JsEnum.generateJsEnum;
                    case 72295727:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VisibilityProto.enumVisibility;
                    case 149419467:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.enumAsLite;
                    case 163526403:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.legacyEnum;
                    case 190295313:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.enumUnmungedFileDescriptorName;
                    default:
                        return null;
                }
            case 5:
                switch (i) {
                    case 65484269:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Routing.routeEvent;
                    case 72295727:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) VisibilityProto.valueVisibility;
                    case 162702653:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.watermarkCompliant;
                    case 163486533:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.emeritus;
                    case 170261731:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.unmungedDepsCompliant;
                    case 175334817:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) PlayTakeoutAnnotations.publicValue;
                    case 179096040:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.whitelisted;
                    default:
                        return null;
                }
            case 6:
                switch (i) {
                    case 17701:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.responseProto;
                    case 17702:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.jsNamespace;
                    case 21596320:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.fileNotUsedForLoggingExceptEnums;
                    case 28993747:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LogsAnnotations.fileVettedForLogsAnnotations;
                    case 42383926:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Options.ccApiVersion;
                    case 43601160:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.fileVettedForDatapolAnnotations;
                    case 71304954:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) SemanticAnnotations.fileVettingStatus;
                    case 129271686:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Jspb.useBrokenProto2Semantics;
                    case 155465253:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.munger;
                    case 157245250:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.encodedMungee;
                    case 180648220:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) NanoDescriptor.fileAsLite;
                    default:
                        return null;
                }
            case 7:
                switch (i) {
                    case 43659597:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Common.TimePeriod.messageSetExtension;
                    case 66321687:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) ClientAnalytics.ClientInfo.messageSetExtension;
                    case 72933574:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) LibraryVoucher.messageSetExtension;
                    case 101242473:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Common.ContainerDetails.messageSetExtension;
                    case 143880971:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) GroupLicense.GroupLicenseInfo.messageSetExtension;
                    case 160975236:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) AndroidAppInstallReason.AndroidInstallRequestReason.messageSetExtension;
                    case 176184646:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Common.TestPurchaseInfo.messageSetExtension;
                    case 231990900:
                        return (GeneratedMessageLite.GeneratedExtension<CT, ?>) Bundle.messageSetExtension;
                    default:
                        return null;
                }
            default:
                return null;
        }
    }
}
