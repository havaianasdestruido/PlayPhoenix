package com.google.protobuf;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class ExtensionRegistryFactory {
    static final Class<?> EXTENSION_REGISTRY_CLASS = reflectExtensionRegistry();

    static Class<?> reflectExtensionRegistry() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException e) {
            return null;
        }
    }

    public static ExtensionRegistryLite createEmpty() {
        if (EXTENSION_REGISTRY_CLASS != null) {
            try {
                return invokeSubclassFactory("getEmptyRegistry");
            } catch (Exception e) {
            }
        }
        return ExtensionRegistryLite.EMPTY_REGISTRY_LITE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.protobuf.ExtensionRegistryLite loadGeneratedRegistry() {
        /*
            java.lang.Class<?> r0 = com.google.protobuf.ExtensionRegistryFactory.EXTENSION_REGISTRY_CLASS
            if (r0 == 0) goto Ld
            java.lang.String r0 = "loadGeneratedRegistry"
            com.google.protobuf.ExtensionRegistryLite r0 = invokeSubclassFactory(r0)     // Catch: java.lang.Exception -> Lc
            goto Le
        Lc:
            r0 = move-exception
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L14
            com.google.protobuf.ExtensionRegistryLite r0 = com.google.protobuf.ExtensionRegistryLite.loadGeneratedRegistry()
        L14:
            if (r0 != 0) goto L1a
            com.google.protobuf.ExtensionRegistryLite r0 = createEmpty()
        L1a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.ExtensionRegistryFactory.loadGeneratedRegistry():com.google.protobuf.ExtensionRegistryLite");
    }

    private static final ExtensionRegistryLite invokeSubclassFactory(String methodName) throws Exception {
        return (ExtensionRegistryLite) EXTENSION_REGISTRY_CLASS.getDeclaredMethod(methodName, new Class[0]).invoke(null, new Object[0]);
    }
}
