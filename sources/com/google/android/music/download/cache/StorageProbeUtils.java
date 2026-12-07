package com.google.android.music.download.cache;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import com.google.android.music.R;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class StorageProbeUtils {
    private static final boolean LOGV;

    static {
        LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CACHE) || DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.download.cache.StorageProbeUtils$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$download$cache$StorageProbeUtils$ProbeMethod;

        static {
            int[] iArr = new int[ProbeMethod.values().length];
            $SwitchMap$com$google$android$music$download$cache$StorageProbeUtils$ProbeMethod = iArr;
            try {
                iArr[ProbeMethod.KITKAT_API.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$download$cache$StorageProbeUtils$ProbeMethod[ProbeMethod.MOUNT_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum ProbeMethod {
        MOUNT_SERVICE,
        KITKAT_API,
        CONTEXT_APIS;

        public Set<DiscoveredLocation> getMountPoints(Context context) {
            return AnonymousClass1.$SwitchMap$com$google$android$music$download$cache$StorageProbeUtils$ProbeMethod[ordinal()] != 1 ? StorageProbeUtils.getLocationsWithMountService(context) : StorageProbeUtils.getLocationsWithKitKatApis(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class DiscoveredLocation {
        final String description;
        final int descriptionId;
        final ProbeMethod discoveryMethod;
        final boolean isEmulated;
        final boolean isRemovable;
        final boolean isUsable;
        final CacheLocation location;
        final File mountPoint;

        DiscoveredLocation(CacheLocation location, ProbeMethod discoveryMethod, File mountPoint, int descriptionId, String description, boolean isEmulated, boolean isUsable, boolean isRemovable) {
            this.location = location;
            this.discoveryMethod = discoveryMethod;
            this.mountPoint = mountPoint;
            this.descriptionId = descriptionId;
            this.description = description;
            this.isEmulated = isEmulated;
            this.isUsable = isUsable;
            this.isRemovable = isRemovable;
        }
    }

    private static boolean supportsMountServiceProbe() {
        return Build.VERSION.SDK_INT < 23;
    }

    private static boolean supportsKitkatApiProbe() {
        return Build.VERSION.SDK_INT >= 19;
    }

    private static EnumSet<ProbeMethod> getProbeMethods() {
        EnumSet<ProbeMethod> noneOf = EnumSet.noneOf(ProbeMethod.class);
        if (supportsKitkatApiProbe()) {
            noneOf.add(ProbeMethod.KITKAT_API);
        }
        if (supportsMountServiceProbe()) {
            noneOf.add(ProbeMethod.MOUNT_SERVICE);
        }
        return noneOf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Collection<DiscoveredLocation> findAllLocations(Context context) {
        HashSet hashSet = new HashSet();
        CacheLocation internal = CacheLocationManager.getInstance(context).getInternal(context);
        if (internal != null) {
            hashSet.add(new DiscoveredLocation(internal, ProbeMethod.CONTEXT_APIS, null, R.string.sdcard_internal_storage, null, false, true, false));
        }
        File externalCacheDirectory = CacheUtils.getExternalCacheDirectory(context, null);
        if (externalCacheDirectory != null) {
            hashSet.add(new DiscoveredLocation(new CacheLocation(externalCacheDirectory, CacheUtils.StorageType.EXTERNAL), ProbeMethod.CONTEXT_APIS, null, R.string.sdcard_external_storage, null, Environment.isExternalStorageEmulated(), true, isRemovable(externalCacheDirectory.getAbsoluteFile())));
        }
        Iterator it = getProbeMethods().iterator();
        while (it.hasNext()) {
            ProbeMethod probeMethod = (ProbeMethod) it.next();
            try {
                Set<DiscoveredLocation> mountPoints = probeMethod.getMountPoints(context);
                if (LOGV) {
                    Log.v("StorageProbeUtils", String.format(Locale.ENGLISH, "Method %s: %d locations found", probeMethod, Integer.valueOf(mountPoints.size())));
                }
                hashSet.addAll(mountPoints);
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(probeMethod);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 41);
                sb.append("Error getting mount points using method: ");
                sb.append(valueOf);
                Log.e("StorageProbeUtils", sb.toString(), e);
            }
        }
        return hashSet;
    }

    private static boolean isRemovable(File file) {
        return Build.VERSION.SDK_INT >= 23 && Environment.isExternalStorageRemovable(file);
    }

    private static Object invoke(Method method, Object receiver, Object... args) {
        try {
            return method.invoke(receiver, args);
        } catch (Exception e) {
            Log.e("StorageProbeUtils", "Exception", e);
            return null;
        }
    }

    private static Object getMountService() {
        try {
            Method method = Class.forName("android.os.ServiceManager").getMethod("getService", String.class);
            Method method2 = Class.forName("android.os.storage.IMountService$Stub").getMethod("asInterface", IBinder.class);
            Object invoke = invoke(method, null, "mount");
            if (invoke != null) {
                return invoke(method2, null, invoke);
            }
            Log.e("StorageProbeUtils", "Failed to get mount service");
            return null;
        } catch (Exception e) {
            Log.e("StorageProbeUtils", "Exception: ", e);
            return null;
        }
    }

    private static String getVolumeState(Object mountService, String path) {
        Method method = null;
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                return (String) invoke(Environment.class.getMethod("getStorageState", File.class), null, new File(path));
            } catch (NoSuchMethodException e) {
                return null;
            }
        }
        try {
            method = Class.forName("android.os.storage.IMountService").getMethod("getVolumeState", String.class);
        } catch (Exception e2) {
            Log.e("StorageProbeUtils", "Exception: ", e2);
        }
        return (String) invoke(method, mountService, path);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<DiscoveredLocation> getLocationsWithMountService(Context context) {
        int i = 0;
        Object mountService = null;
        Method method = null;
        Method method2 = null;
        Method method3 = null;
        Object invoke = null;
        Method method4;
        DiscoveredLocation discoveredLocation;
        Context context2 = context;
        HashSet hashSet = new HashSet();
        Object obj = new Object();
        try {
            boolean isTabletMusicExperience = MusicPreferences.getMusicPreferences(context2, obj).isTabletMusicExperience();
            MusicPreferences.releaseMusicPreferences(obj);
            if (Build.VERSION.SDK_INT < 19 && isTabletMusicExperience) {
                if (LOGV) {
                    Log.i("StorageProbeUtils", "Disabling mount service lookups for device");
                }
                return hashSet;
            }
            try {
                i = 0;
                Method method5 = Class.forName("android.os.storage.IMountService").getMethod("getVolumeList", new Class[0]);
                mountService = getMountService();
                Class<?> cls = Class.forName("android.os.storage.StorageVolume");
                method = cls.getMethod("getPath", new Class[0]);
                method2 = cls.getMethod("isEmulated", new Class[0]);
                method3 = cls.getMethod("getDescription", Context.class);
                invoke = invoke(method5, mountService, new Object[0]);
            } catch (ClassNotFoundException e) {
                Log.e("StorageProbeUtils", "(NOT A CRASH) Exception: ", e);
            } catch (NoSuchMethodException e2) {
                Log.e("StorageProbeUtils", String.valueOf(ProbeMethod.MOUNT_SERVICE.toString()).concat(" failed to run because the mount service does not contain required methods."));
                if (LOGV) {
                    Log.e("StorageProbeUtils", "(NOT A CRASH) Exception: ", e2);
                }
            }
            if (invoke == null) {
                return hashSet;
            }
            if (invoke.getClass().isArray()) {
                int length = Array.getLength(invoke);
                int i2 = 0;
                while (i2 < length) {
                    Object obj2 = Array.get(invoke, i2);
                    String str = (String) invoke(method, obj2, new Object[i]);
                    boolean booleanValue = ((Boolean) invoke(method2, obj2, new Object[i])).booleanValue();
                    boolean equals = "mounted".equals(getVolumeState(mountService, str));
                    Object obj3 = invoke;
                    String str2 = (String) invoke(method3, obj2, context2);
                    if (!LOGV) {
                        method4 = method3;
                    } else {
                        String valueOf = String.valueOf(obj2);
                        method4 = method3;
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
                        sb.append("arrayElement=");
                        sb.append(valueOf);
                        Log.v("StorageProbeUtils", sb.toString());
                        String valueOf2 = String.valueOf(getVolumeState(mountService, str));
                        Log.v("StorageProbeUtils", valueOf2.length() != 0 ? "state: ".concat(valueOf2) : new String("state: "));
                    }
                    File file = new File(str);
                    File cacheDirectoryForMountPoint = getCacheDirectoryForMountPoint(file, context2);
                    DiscoveredLocation discoveredLocation2 = new DiscoveredLocation(new CacheLocation(cacheDirectoryForMountPoint, CacheUtils.StorageType.EXTERNAL), ProbeMethod.MOUNT_SERVICE, file, 0, str2, booleanValue, equals, false);
                    if (equals) {
                        if (!((cacheDirectoryForMountPoint.exists() || cacheDirectoryForMountPoint.mkdirs()) && IOUtils.isWritableDirectory(cacheDirectoryForMountPoint))) {
                            discoveredLocation = new DiscoveredLocation(new CacheLocation(cacheDirectoryForMountPoint, CacheUtils.StorageType.EXTERNAL), ProbeMethod.MOUNT_SERVICE, file, 0, str2, booleanValue, false, false);
                            hashSet.add(discoveredLocation);
                            i2++;
                            i = 0;
                            context2 = context;
                            invoke = obj3;
                            method3 = method4;
                        }
                    }
                    discoveredLocation = discoveredLocation2;
                    hashSet.add(discoveredLocation);
                    i2++;
                    i = 0;
                    context2 = context;
                    invoke = obj3;
                    method3 = method4;
                }
            }
            return hashSet;
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Set<DiscoveredLocation> getLocationsWithKitKatApis(Context context) {
        boolean z;
        File file;
        String absolutePath;
        int indexOf;
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT >= 19) {
            File externalFilesDir = context.getExternalFilesDir(null);
            boolean isExternalStorageEmulated = Environment.isExternalStorageEmulated();
            File[] externalFilesDirs = context.getExternalFilesDirs(null);
            if (externalFilesDirs != null) {
                for (File file2 : externalFilesDirs) {
                    if (file2 != null) {
                        if (file2.equals(externalFilesDir) && isExternalStorageEmulated) {
                            if (LOGV) {
                                String valueOf = String.valueOf(externalFilesDir);
                                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
                                sb.append("Found emulated path: ");
                                sb.append(valueOf);
                                Log.v("StorageProbeUtils", sb.toString());
                            }
                            z = true;
                        } else {
                            if (LOGV) {
                                String valueOf2 = String.valueOf(file2.getAbsolutePath());
                                Log.v("StorageProbeUtils", valueOf2.length() != 0 ? "Found path: ".concat(valueOf2) : new String("Found path: "));
                            }
                            z = false;
                        }
                        boolean isRemovable = isRemovable(file2.getAbsoluteFile());
                        if (isRemovable && (indexOf = (absolutePath = file2.getAbsoluteFile().getAbsolutePath()).indexOf("Android/data/")) > -1) {
                            file = new File(absolutePath.substring(0, indexOf));
                        } else {
                            file = null;
                        }
                        hashSet.add(new DiscoveredLocation(new CacheLocation(file2, CacheUtils.StorageType.EXTERNAL), ProbeMethod.KITKAT_API, file, 0, null, z, true, isRemovable));
                    }
                }
            }
        }
        return hashSet;
    }

    private static File getCacheDirectoryForMountPoint(File mountPoint, Context context) {
        return new File(new File(new File(mountPoint, "Android/data/"), context.getPackageName()), "files");
    }
}
