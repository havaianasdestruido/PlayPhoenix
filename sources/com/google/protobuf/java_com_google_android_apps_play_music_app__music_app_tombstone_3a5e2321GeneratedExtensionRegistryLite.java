package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;

/* loaded from: classes.dex */
final class java_com_google_android_apps_play_music_app__music_app_tombstone_3a5e2321GeneratedExtensionRegistryLite extends ExtensionRegistryLite {

    /* loaded from: classes.dex */
    public class Loader extends GeneratedExtensionRegistryLoader {
        @Override // com.google.protobuf.GeneratedExtensionRegistryLoader
        protected final ExtensionRegistryLite getInstance() {
            return new java_com_google_android_apps_play_music_app__music_app_tombstone_3a5e2321GeneratedExtensionRegistryLite();
        }
    }

    private java_com_google_android_apps_play_music_app__music_app_tombstone_3a5e2321GeneratedExtensionRegistryLite() {
        super(true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.ExtensionRegistryLite
    public <CT extends MessageLite> GeneratedMessageLite.GeneratedExtension<CT, ?> findLiteExtensionByNumber(CT ct, int i) {
        String name = ct.getClass().getName();
        switch (name.hashCode()) {
            case -2075765246:
                name.equals("com.google.common.logging.VisualElementLite$VisualElementLiteProto");
                break;
            case -922627218:
                name.equals("com.google.protobuf.DescriptorProtos$EnumOptions");
                return null;
            case -771329763:
                name.equals("com.google.protobuf.DescriptorProtos$EnumValueOptions");
                return null;
            case -769276105:
                name.equals("com.google.protos.proto2.bridge.MessageSet");
                return null;
            case -396614073:
                name.equals("com.google.android.libraries.logging.ve.VeSnapshot");
                return null;
            case 91040304:
                name.equals("com.google.protobuf.DescriptorProtos$OneofOptions");
                return null;
            case 150746598:
                name.equals("com.google.protobuf.DescriptorProtos$MessageOptions");
                return null;
            case 213115842:
                name.equals("com.google.android.libraries.logging.ve.InteractionSnapshot");
                return null;
            case 586655602:
                name.equals("com.google.experiments.mobile.base.ApplicationProperties");
                return null;
            case 587596435:
                name.equals("com.google.protobuf.DescriptorProtos$FileOptions");
                return null;
            case 1260860755:
                name.equals("com.google.protobuf.DescriptorProtos$FieldOptions");
                return null;
            case 1763336973:
                name.equals("com.google.knowledge.graph.protomesh.Protomesh$StagingProto");
                return null;
            case 1968143182:
                name.equals("com.google.protobuf.DescriptorProtos$MethodOptions");
                return null;
        }
        return null;
    }
}
