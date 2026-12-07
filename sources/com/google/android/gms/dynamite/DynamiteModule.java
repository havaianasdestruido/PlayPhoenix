package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.zzd;
import com.google.android.gms.dynamite.zza;
import com.google.android.gms.dynamite.zzb;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class DynamiteModule {
    private static Boolean zzbiq;
    private static com.google.android.gms.dynamite.zza zzbir;
    private static com.google.android.gms.dynamite.zzb zzbis;
    private static String zzbiu;
    private final Context zzbiB;
    private static final HashMap<String, byte[]> zzbit = new HashMap<>();
    private static final zzb.zza zzbiv = new zzb.zza() { // from class: com.google.android.gms.dynamite.DynamiteModule.1
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
        public int zzJ(Context context, String str) {
            return DynamiteModule.zzJ(context, str);
        }

        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
        public int zzb(Context context, String str, boolean z) throws DynamiteModule.zza {
            return DynamiteModule.zzb(context, str, z);
        }
    };
    public static final zzb zzbiw = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.2
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0027zzb zza(Context context, String str, zzb.zza zzaVar) throws DynamiteModule.zza {
            zzb.C0027zzb c0027zzb = new zzb.C0027zzb();
            c0027zzb.zzbiE = zzaVar.zzb(context, str, true);
            if (c0027zzb.zzbiE != 0) {
                c0027zzb.zzbiF = 1;
            } else {
                c0027zzb.zzbiD = zzaVar.zzJ(context, str);
                if (c0027zzb.zzbiD != 0) {
                    c0027zzb.zzbiF = -1;
                }
            }
            return c0027zzb;
        }
    };
    public static final zzb zzbix = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.3
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0027zzb zza(Context context, String str, zzb.zza zzaVar) throws DynamiteModule.zza {
            zzb.C0027zzb c0027zzb = new zzb.C0027zzb();
            c0027zzb.zzbiD = zzaVar.zzJ(context, str);
            if (c0027zzb.zzbiD != 0) {
                c0027zzb.zzbiF = -1;
            } else {
                c0027zzb.zzbiE = zzaVar.zzb(context, str, true);
                if (c0027zzb.zzbiE != 0) {
                    c0027zzb.zzbiF = 1;
                }
            }
            return c0027zzb;
        }
    };
    public static final zzb zzbiy = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.4
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0027zzb zza(Context context, String str, zzb.zza zzaVar) throws DynamiteModule.zza {
            int i;
            zzb.C0027zzb c0027zzb = new zzb.C0027zzb();
            c0027zzb.zzbiD = zzaVar.zzJ(context, str);
            c0027zzb.zzbiE = zzaVar.zzb(context, str, true);
            if (c0027zzb.zzbiD == 0 && c0027zzb.zzbiE == 0) {
                i = 0;
            } else if (c0027zzb.zzbiD < c0027zzb.zzbiE) {
                c0027zzb.zzbiF = 1;
                return c0027zzb;
            } else {
                i = -1;
            }
            c0027zzb.zzbiF = i;
            return c0027zzb;
        }
    };
    public static final zzb zzbiz = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.5
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0027zzb zza(Context context, String str, zzb.zza zzaVar) throws DynamiteModule.zza {
            int i;
            zzb.C0027zzb c0027zzb = new zzb.C0027zzb();
            c0027zzb.zzbiD = zzaVar.zzJ(context, str);
            c0027zzb.zzbiE = zzaVar.zzb(context, str, true);
            if (c0027zzb.zzbiD == 0 && c0027zzb.zzbiE == 0) {
                i = 0;
            } else if (c0027zzb.zzbiE >= c0027zzb.zzbiD) {
                c0027zzb.zzbiF = 1;
                return c0027zzb;
            } else {
                i = -1;
            }
            c0027zzb.zzbiF = i;
            return c0027zzb;
        }
    };
    public static final zzb zzbiA = new zzb() { // from class: com.google.android.gms.dynamite.DynamiteModule.6
        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb
        public zzb.C0027zzb zza(Context context, String str, zzb.zza zzaVar) throws DynamiteModule.zza {
            zzb.C0027zzb c0027zzb = new zzb.C0027zzb();
            c0027zzb.zzbiD = zzaVar.zzJ(context, str);
            c0027zzb.zzbiE = c0027zzb.zzbiD != 0 ? zzaVar.zzb(context, str, false) : zzaVar.zzb(context, str, true);
            if (c0027zzb.zzbiD == 0 && c0027zzb.zzbiE == 0) {
                c0027zzb.zzbiF = 0;
            } else if (c0027zzb.zzbiE >= c0027zzb.zzbiD) {
                c0027zzb.zzbiF = 1;
            } else {
                c0027zzb.zzbiF = -1;
            }
            return c0027zzb;
        }
    };

    /* loaded from: classes.dex */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* loaded from: classes.dex */
    public static class zza extends Exception {
        private zza(String str) {
            super(str);
        }

        private zza(String str, Throwable th) {
            super(str, th);
        }
    }

    /* loaded from: classes.dex */
    public interface zzb {

        /* loaded from: classes.dex */
        public interface zza {
            int zzJ(Context context, String str);

            int zzb(Context context, String str, boolean z) throws DynamiteModule.zza;
        }

        /* renamed from: com.google.android.gms.dynamite.DynamiteModule$zzb$zzb  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0027zzb {
            public int zzbiD = 0;
            public int zzbiE = 0;
            public int zzbiF = 0;
        }

        C0027zzb zza(Context context, String str, zza zzaVar) throws DynamiteModule.zza;
    }

    private DynamiteModule(Context context) {
        this.zzbiB = (Context) zzac.zzC(context);
    }

    private static ClassLoader zzEX() {
        return new PathClassLoader(zzbiu, ClassLoader.getSystemClassLoader()) { // from class: com.google.android.gms.dynamite.DynamiteModule.8
            @Override // java.lang.ClassLoader
            protected Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
                if (!str.startsWith("java.") && !str.startsWith("android.")) {
                    try {
                        return findClass(str);
                    } catch (ClassNotFoundException e) {
                    }
                }
                return super.loadClass(str, z);
            }
        };
    }

    public static int zzJ(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            String valueOf = String.valueOf("com.google.android.gms.dynamite.descriptors.");
            String valueOf2 = String.valueOf("ModuleDescriptor");
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str).length() + String.valueOf(valueOf2).length());
            sb.append(valueOf);
            sb.append(str);
            sb.append(".");
            sb.append(valueOf2);
            Class<?> loadClass = classLoader.loadClass(sb.toString());
            Field declaredField = loadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = loadClass.getDeclaredField("MODULE_VERSION");
            if (declaredField.get(null).equals(str)) {
                return declaredField2.getInt(null);
            }
            String valueOf3 = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 51 + String.valueOf(str).length());
            sb2.append("Module descriptor id '");
            sb2.append(valueOf3);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException e) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            String valueOf4 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", valueOf4.length() != 0 ? "Failed to load module descriptor class: ".concat(valueOf4) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    private static DynamiteModule zzL(Context context, String str) {
        String valueOf = String.valueOf(str);
        Log.i("DynamiteModule", valueOf.length() != 0 ? "Selected local version of ".concat(valueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    private static Context zza(Context context, String str, byte[] bArr, com.google.android.gms.dynamite.zzb zzbVar) {
        try {
            return (Context) zzd.zzI(zzbVar.zza(zzd.zzJ(context), str, bArr));
        } catch (Exception e) {
            String valueOf = String.valueOf(e.toString());
            Log.e("DynamiteModule", valueOf.length() != 0 ? "Failed to load DynamiteLoader: ".concat(valueOf) : new String("Failed to load DynamiteLoader: "));
            return null;
        }
    }

    public static DynamiteModule zza(Context context, zzb zzbVar, String str) throws DynamiteModule.zza {
        zzb.C0027zzb zza2 = zzbVar.zza(context, str, zzbiv);
        int i = zza2.zzbiD;
        int i2 = zza2.zzbiE;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length());
        sb.append("Considering local module ");
        sb.append(str);
        sb.append(":");
        sb.append(i);
        sb.append(" and remote module ");
        sb.append(str);
        sb.append(":");
        sb.append(i2);
        Log.i("DynamiteModule", sb.toString());
        if (zza2.zzbiF == 0 || ((zza2.zzbiF == -1 && zza2.zzbiD == 0) || (zza2.zzbiF == 1 && zza2.zzbiE == 0))) {
            int i3 = zza2.zzbiD;
            int i4 = zza2.zzbiE;
            StringBuilder sb2 = new StringBuilder(91);
            sb2.append("No acceptable module found. Local version is ");
            sb2.append(i3);
            sb2.append(" and remote version is ");
            sb2.append(i4);
            sb2.append(".");
            throw new zza(sb2.toString());
        } else if (zza2.zzbiF == -1) {
            return zzL(context, str);
        } else {
            if (zza2.zzbiF != 1) {
                int i5 = zza2.zzbiF;
                StringBuilder sb3 = new StringBuilder(47);
                sb3.append("VersionPolicy returned invalid code:");
                sb3.append(i5);
                throw new zza(sb3.toString());
            }
            try {
                return zza(context, str, zza2.zzbiE);
            } catch (zza e) {
                String valueOf = String.valueOf(e.getMessage());
                Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to load remote module: ".concat(valueOf) : new String("Failed to load remote module: "));
                if (zza2.zzbiD != 0) {
                    final int i6 = zza2.zzbiD;
                    if (zzbVar.zza(context, str, new zzb.zza() { // from class: com.google.android.gms.dynamite.DynamiteModule.7
                        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
                        public int zzJ(Context context2, String str2) {
                            return i6;
                        }

                        @Override // com.google.android.gms.dynamite.DynamiteModule.zzb.zza
                        public int zzb(Context context2, String str2, boolean z) {
                            return 0;
                        }
                    }).zzbiF == -1) {
                        return zzL(context, str);
                    }
                }
                throw new zza("Remote load failed. No local fallback found.", e);
            }
        }
    }

    private static DynamiteModule zza(Context context, String str, int i) throws DynamiteModule.zza {
        Boolean bool;
        synchronized (DynamiteModule.class) {
            bool = zzbiq;
        }
        if (bool != null) {
            return bool.booleanValue() ? zzc(context, str, i) : zzb(context, str, i);
        }
        throw new zza("Failed to determine which loading route to use.");
    }

    private static void zza(ClassLoader classLoader) throws DynamiteModule.zza {
        try {
            zzbis = com.google.android.gms.dynamite.zzb.zza.zzeb((IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new zza("Failed to instantiate dynamite loader", e);
        }
    }

    public static int zzb(Context context, String str, boolean z) {
        Class<?> loadClass = null;
        Field declaredField = null;
        Boolean bool;
        synchronized (DynamiteModule.class) {
            Boolean bool2 = zzbiq;
            if (bool2 == null) {
                try {
                    loadClass = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName());
                    declaredField = loadClass.getDeclaredField("sClassLoader");
                    synchronized (loadClass) {
                        ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                        if (classLoader != null) {
                            if (classLoader != ClassLoader.getSystemClassLoader()) {
                                try {
                                    zza(classLoader);
                                } catch (zza e2) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                bool = Boolean.FALSE;
                            }
                        } else if ("com.google.android.gms".equals(context.getApplicationContext().getPackageName())) {
                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                            bool = Boolean.FALSE;
                        } else {
                            try {
                                int zzd = zzd(context, str, z);
                                if (zzbiu != null && !zzbiu.isEmpty()) {
                                    ClassLoader zzEX = zzEX();
                                    zza(zzEX);
                                    declaredField.set(null, zzEX);
                                    zzbiq = Boolean.TRUE;
                                    return zzd;
                                }
                                return zzd;
                            } catch (zza e3) {
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                bool = Boolean.FALSE;
                            }
                        }
                        bool2 = bool;
                        zzbiq = bool2;
                    }
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
                    String valueOf = String.valueOf(e);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                    sb.append("Failed to load module via V2: ");
                    sb.append(valueOf);
                    Log.w("DynamiteModule", sb.toString());
                    bool2 = Boolean.FALSE;
                    zzbiq = bool2;
                }
            }
            if (bool2.booleanValue()) {
                try {
                    return zzd(context, str, z);
                } catch (zza e4) {
                    String valueOf2 = String.valueOf(e4.getMessage());
                    Log.w("DynamiteModule", valueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf2) : new String("Failed to retrieve remote module version: "));
                    return 0;
                }
            }
            return zzc(context, str, z);
        }
    }

    private static DynamiteModule zzb(Context context, String str, int i) throws DynamiteModule.zza {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Selected remote version of ");
        sb.append(str);
        sb.append(", version >= ");
        sb.append(i);
        Log.i("DynamiteModule", sb.toString());
        com.google.android.gms.dynamite.zza zzbt = zzbt(context);
        if (zzbt != null) {
            try {
                IObjectWrapper zza2 = zzbt.zza(zzd.zzJ(context), str, i);
                if (zzd.zzI(zza2) != null) {
                    return new DynamiteModule((Context) zzd.zzI(zza2));
                }
                throw new zza("Failed to load remote module.");
            } catch (RemoteException e) {
                throw new zza("Failed to load remote module.", e);
            }
        }
        throw new zza("Failed to create IDynamiteLoader.");
    }

    private static com.google.android.gms.dynamite.zza zzbt(Context context) {
        synchronized (DynamiteModule.class) {
            if (zzbir != null) {
                return zzbir;
            } else if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context) != 0) {
                return null;
            } else {
                try {
                    com.google.android.gms.dynamite.zza zzea = com.google.android.gms.dynamite.zza.AbstractBinderC0028zza.zzea((IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance());
                    if (zzea != null) {
                        zzbir = zzea;
                        return zzea;
                    }
                } catch (Exception e) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.e("DynamiteModule", valueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(valueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
                }
                return null;
            }
        }
    }

    private static int zzc(Context context, String str, boolean z) {
        com.google.android.gms.dynamite.zza zzbt = zzbt(context);
        if (zzbt == null) {
            return 0;
        }
        try {
            return zzbt.zza(zzd.zzJ(context), str, z);
        } catch (RemoteException e) {
            String valueOf = String.valueOf(e.getMessage());
            Log.w("DynamiteModule", valueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(valueOf) : new String("Failed to retrieve remote module version: "));
            return 0;
        }
    }

    private static DynamiteModule zzc(Context context, String str, int i) throws DynamiteModule.zza {
        byte[] bArr;
        com.google.android.gms.dynamite.zzb zzbVar;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("Selected remote version of ");
        sb.append(str);
        sb.append(", version >= ");
        sb.append(i);
        Log.i("DynamiteModule", sb.toString());
        synchronized (DynamiteModule.class) {
            HashMap<String, byte[]> hashMap = zzbit;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 12);
            sb2.append(str);
            sb2.append(":");
            sb2.append(i);
            bArr = hashMap.get(sb2.toString());
            zzbVar = zzbis;
        }
        if (bArr != null) {
            if (zzbVar != null) {
                Context zza2 = zza(context.getApplicationContext(), str, bArr, zzbVar);
                if (zza2 != null) {
                    return new DynamiteModule(zza2);
                }
                throw new zza("Failed to get module context");
            }
            throw new zza("DynamiteLoaderV2 was not cached.");
        }
        throw new zza("Module implementation could not be found.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int zzd(android.content.Context r6, java.lang.String r7, boolean r8) throws com.google.android.gms.dynamite.DynamiteModule.zza {
        /*
            r0 = 0
            android.database.Cursor r6 = zze(r6, r7, r8)     // Catch: java.lang.Throwable -> L66 java.lang.Exception -> L69
            if (r6 == 0) goto L55
            boolean r8 = r6.moveToFirst()     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> L78
            if (r8 == 0) goto L55
            r8 = 0
            int r1 = r6.getInt(r8)     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> L78
            if (r1 <= 0) goto L4f
            java.lang.Class<com.google.android.gms.dynamite.DynamiteModule> r2 = com.google.android.gms.dynamite.DynamiteModule.class
            monitor-enter(r2)     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> L78
            r3 = 3
            java.lang.String r3 = r6.getString(r3)     // Catch: java.lang.Throwable -> L4c
            byte[] r8 = android.util.Base64.decode(r3, r8)     // Catch: java.lang.Throwable -> L4c
            java.util.HashMap<java.lang.String, byte[]> r3 = com.google.android.gms.dynamite.DynamiteModule.zzbit     // Catch: java.lang.Throwable -> L4c
            java.lang.String r4 = java.lang.String.valueOf(r7)     // Catch: java.lang.Throwable -> L4c
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L4c
            int r4 = r4 + 12
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4c
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L4c
            r5.append(r7)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r7 = ":"
            r5.append(r7)     // Catch: java.lang.Throwable -> L4c
            r5.append(r1)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r7 = r5.toString()     // Catch: java.lang.Throwable -> L4c
            r3.put(r7, r8)     // Catch: java.lang.Throwable -> L4c
            r7 = 2
            java.lang.String r7 = r6.getString(r7)     // Catch: java.lang.Throwable -> L4c
            com.google.android.gms.dynamite.DynamiteModule.zzbiu = r7     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4c
            goto L4f
        L4c:
            r7 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4c
            throw r7     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> L78
        L4f:
            if (r6 == 0) goto L54
            r6.close()
        L54:
            return r1
        L55:
            java.lang.String r7 = "DynamiteModule"
            java.lang.String r8 = "Failed to retrieve remote module version."
            android.util.Log.w(r7, r8)     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> L78
            com.google.android.gms.dynamite.DynamiteModule$zza r7 = new com.google.android.gms.dynamite.DynamiteModule$zza     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> L78
            java.lang.String r8 = "Failed to connect to dynamite module ContentResolver."
            r7.<init>(r8)     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> L78
            throw r7     // Catch: java.lang.Exception -> L64 java.lang.Throwable -> L78
        L64:
            r7 = move-exception
            goto L6b
        L66:
            r7 = move-exception
            r6 = r0
            goto L79
        L69:
            r7 = move-exception
            r6 = r0
        L6b:
            boolean r8 = r7 instanceof com.google.android.gms.dynamite.DynamiteModule.zza     // Catch: java.lang.Throwable -> L78
            if (r8 == 0) goto L70
            throw r7     // Catch: java.lang.Throwable -> L78
        L70:
            com.google.android.gms.dynamite.DynamiteModule$zza r8 = new com.google.android.gms.dynamite.DynamiteModule$zza     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = "V2 version check failed"
            r8.<init>(r1, r7)     // Catch: java.lang.Throwable -> L78
            throw r8     // Catch: java.lang.Throwable -> L78
        L78:
            r7 = move-exception
        L79:
            if (r6 == 0) goto L7e
            r6.close()
        L7e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.dynamite.DynamiteModule.zzd(android.content.Context, java.lang.String, boolean):int");
    }

    public static Cursor zze(Context context, String str, boolean z) {
        String str2 = z ? "api_force_staging" : "api";
        String valueOf = String.valueOf("content://com.google.android.gms.chimera/");
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str2).length() + String.valueOf(str).length());
        sb.append(valueOf);
        sb.append(str2);
        sb.append("/");
        sb.append(str);
        return context.getContentResolver().query(Uri.parse(sb.toString()), null, null, null, null);
    }

    public Context zzEW() {
        return this.zzbiB;
    }

    public IBinder zzdM(String str) throws DynamiteModule.zza {
        try {
            return (IBinder) this.zzbiB.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String valueOf = String.valueOf(str);
            throw new zza(valueOf.length() != 0 ? "Failed to instantiate module class: ".concat(valueOf) : new String("Failed to instantiate module class: "), e);
        }
    }
}
