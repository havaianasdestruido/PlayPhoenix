package com.google.protobuf;

import com.google.protobuf.ExtensionRegistryLite;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class GeneratedExtensionRegistryLoader<T extends ExtensionRegistryLite> {
    private static final Logger logger = Logger.getLogger(CodedOutputStream.class.getName());
    private static String LITE_CLASS_NAME = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";

    protected abstract T getInstance();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends ExtensionRegistryLite> T load(Class<T> extensionRegistryClass) {
        String format;
        ClassLoader classLoader = GeneratedExtensionRegistryLoader.class.getClassLoader();
        if (extensionRegistryClass.equals(ExtensionRegistryLite.class)) {
            format = LITE_CLASS_NAME;
        } else if (!extensionRegistryClass.getPackage().equals(GeneratedExtensionRegistryLoader.class.getPackage())) {
            throw new IllegalArgumentException(extensionRegistryClass.getName());
        } else {
            format = String.format("%s.BlazeGenerated%sLoader", extensionRegistryClass.getPackage().getName(), extensionRegistryClass.getSimpleName());
        }
        try {
            try {
                try {
                    try {
                        try {
                            return extensionRegistryClass.cast(((GeneratedExtensionRegistryLoader) Class.forName(format, true, classLoader).getConstructor(new Class[0]).newInstance(new Object[0])).getInstance());
                        } catch (InvocationTargetException e) {
                            throw new IllegalStateException(e);
                        }
                    } catch (InstantiationException e2) {
                        throw new IllegalStateException(e2);
                    }
                } catch (IllegalAccessException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (NoSuchMethodException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException e5) {
            Iterator it = ServiceLoader.load(GeneratedExtensionRegistryLoader.class, classLoader).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    arrayList.add(extensionRegistryClass.cast(((GeneratedExtensionRegistryLoader) it.next()).getInstance()));
                } catch (ServiceConfigurationError e6) {
                    Logger logger2 = logger;
                    Level level = Level.SEVERE;
                    String valueOf = String.valueOf(extensionRegistryClass.getSimpleName());
                    logger2.logp(level, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", valueOf.length() != 0 ? "Unable to load ".concat(valueOf) : new String("Unable to load "), (Throwable) e6);
                }
            }
            if (arrayList.size() == 1) {
                return (T) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (T) extensionRegistryClass.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (IllegalAccessException e7) {
                throw new IllegalStateException(e7);
            } catch (NoSuchMethodException e8) {
                throw new IllegalStateException(e8);
            } catch (InvocationTargetException e9) {
                throw new IllegalStateException(e9);
            }
        }
    }
}
