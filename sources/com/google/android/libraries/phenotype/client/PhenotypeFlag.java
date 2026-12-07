package com.google.android.libraries.phenotype.client;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class PhenotypeFlag<T> {
    private static Supplier<Optional<HermeticFileOverrides>> hermeticFileOverrides;
    private volatile T cachedValue;
    private volatile int cachedVersion;
    private final T defaultValue;
    final Factory factory;
    final String name;
    private static final Object setContextLock = new Object();
    private static Context context = null;
    private static boolean testMode = false;
    private static final AtomicInteger globalVersion = new AtomicInteger();

    abstract T convertValue(Object o);

    /* synthetic */ PhenotypeFlag(Factory factory, String str, Object obj, AnonymousClass1 anonymousClass1) {
        this(factory, str, obj);
    }

    public static void init(Context ctx) {
        if (testMode) {
            return;
        }
        synchronized (setContextLock) {
            Context applicationContext = ctx.getApplicationContext();
            if (applicationContext != null) {
                ctx = applicationContext;
            }
            if (context != ctx) {
                ConfigurationContentLoader.clearLoaderMap();
                SharedPreferencesLoader.clearLoaderMap();
                GservicesLoader.clearLoader();
                invalidateProcessCache();
                context = ctx;
                hermeticFileOverrides = Suppliers.memoize(PhenotypeFlag$$Lambda$0.$instance);
            }
        }
    }

    public static void maybeInit(Context ctx) {
        synchronized (setContextLock) {
            if (context == null && !testMode) {
                init(ctx);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Factory {
        final Function<Context, Boolean> allowGservicesFn;
        final boolean autoSubpackage;
        final Uri contentProviderUri;
        final boolean disableBypassPhenotypeForDebug;
        final String gservicesPrefix;
        final String phenotypePrefix;
        final boolean preferGservices;
        final String sharedPrefsName;
        final boolean skipGservices;

        public Factory(String sharedPrefsName) {
            this(sharedPrefsName, null, "", "", false, false, false, false, null);
        }

        private Factory(String sharedPrefsName, Uri contentProviderUri, String gservicesPrefix, String phenotypePrefix, boolean skipGservices, boolean preferGservices, boolean disableBypassPhenotypeForDebug, boolean autoSubpackage, Function<Context, Boolean> allowGservicesFn) {
            this.sharedPrefsName = sharedPrefsName;
            this.contentProviderUri = contentProviderUri;
            this.gservicesPrefix = gservicesPrefix;
            this.phenotypePrefix = phenotypePrefix;
            this.skipGservices = skipGservices;
            this.preferGservices = preferGservices;
            this.disableBypassPhenotypeForDebug = disableBypassPhenotypeForDebug;
            this.autoSubpackage = autoSubpackage;
            this.allowGservicesFn = allowGservicesFn;
        }

        public Factory withGservicePrefix(String gservicesPrefix) {
            if (this.skipGservices) {
                throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
            }
            return new Factory(this.sharedPrefsName, this.contentProviderUri, gservicesPrefix, this.phenotypePrefix, this.skipGservices, this.preferGservices, this.disableBypassPhenotypeForDebug, this.autoSubpackage, this.allowGservicesFn);
        }

        public Factory withPhenotypePrefix(String phenotypePrefix) {
            return new Factory(this.sharedPrefsName, this.contentProviderUri, this.gservicesPrefix, phenotypePrefix, this.skipGservices, this.preferGservices, this.disableBypassPhenotypeForDebug, this.autoSubpackage, this.allowGservicesFn);
        }

        public Factory preferGservices() {
            return new Factory(this.sharedPrefsName, this.contentProviderUri, this.gservicesPrefix, this.phenotypePrefix, this.skipGservices, true, this.disableBypassPhenotypeForDebug, this.autoSubpackage, this.allowGservicesFn);
        }

        public Factory disableBypassPhenotypeForDebug() {
            return new Factory(this.sharedPrefsName, this.contentProviderUri, this.gservicesPrefix, this.phenotypePrefix, this.skipGservices, this.preferGservices, true, this.autoSubpackage, this.allowGservicesFn);
        }

        public PhenotypeFlag<Boolean> createFlag(String name, boolean defaultValue) {
            return PhenotypeFlag.value(this, name, defaultValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void invalidateProcessCache() {
        globalVersion.incrementAndGet();
    }

    private PhenotypeFlag(Factory factory, String name, T defaultValue) {
        this.cachedVersion = -1;
        if (factory.sharedPrefsName == null && factory.contentProviderUri == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (factory.sharedPrefsName != null && factory.contentProviderUri != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.factory = factory;
        this.name = name;
        this.defaultValue = defaultValue;
    }

    private String getPrefixedName(String prefix) {
        if (prefix == null || !prefix.isEmpty()) {
            String valueOf = String.valueOf(prefix);
            String valueOf2 = String.valueOf(this.name);
            return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        return this.name;
    }

    public String getMendelFlagName() {
        return getPrefixedName(this.factory.phenotypePrefix);
    }

    public String getGservicesFlagName() {
        if (this.factory.skipGservices) {
            return null;
        }
        return getPrefixedName(this.factory.gservicesPrefix);
    }

    public T get() {
        int i = globalVersion.get();
        if (this.cachedVersion < i) {
            synchronized (this) {
                if (this.cachedVersion < i) {
                    this.cachedValue = getInternal();
                    this.cachedVersion = i;
                }
            }
        }
        return this.cachedValue;
    }

    private T getInternal() {
        if (testMode) {
            return this.defaultValue;
        }
        if (context == null) {
            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
        }
        Optional<HermeticFileOverrides> optional = hermeticFileOverrides.get();
        if (optional.isPresent()) {
            String str = optional.get().get(this.factory.contentProviderUri, this.factory.sharedPrefsName, this.factory.phenotypePrefix, this.name);
            return str == null ? this.defaultValue : convertValue(str);
        }
        if (this.factory.preferGservices) {
            T loadValueFromGservices = loadValueFromGservices();
            if (loadValueFromGservices != null) {
                return loadValueFromGservices;
            }
            T loadValueFromPhenotype = loadValueFromPhenotype();
            if (loadValueFromPhenotype != null) {
                return loadValueFromPhenotype;
            }
        } else {
            T loadValueFromPhenotype2 = loadValueFromPhenotype();
            if (loadValueFromPhenotype2 != null) {
                return loadValueFromPhenotype2;
            }
            T loadValueFromGservices2 = loadValueFromGservices();
            if (loadValueFromGservices2 != null) {
                return loadValueFromGservices2;
            }
        }
        return this.defaultValue;
    }

    private T loadValueFromPhenotype() {
        FlagLoader loader;
        Object flag;
        if (!shouldBypassPhenotypeForDebug()) {
            if (this.factory.contentProviderUri != null) {
                if (!PhenotypeClientHelper.validateContentProvider(context, this.factory.contentProviderUri)) {
                    loader = null;
                } else if (this.factory.autoSubpackage) {
                    ContentResolver contentResolver = context.getContentResolver();
                    String lastPathSegment = this.factory.contentProviderUri.getLastPathSegment();
                    String packageName = context.getPackageName();
                    StringBuilder sb = new StringBuilder(String.valueOf(lastPathSegment).length() + 1 + String.valueOf(packageName).length());
                    sb.append(lastPathSegment);
                    sb.append("#");
                    sb.append(packageName);
                    loader = ConfigurationContentLoader.getLoader(contentResolver, PhenotypeConstants.getContentProviderUri(sb.toString()));
                } else {
                    loader = ConfigurationContentLoader.getLoader(context.getContentResolver(), this.factory.contentProviderUri);
                }
            } else {
                loader = SharedPreferencesLoader.getLoader(context, this.factory.sharedPrefsName);
            }
            if (loader != null && (flag = loader.getFlag(getMendelFlagName())) != null) {
                return convertValue(flag);
            }
        } else if (Log.isLoggable("PhenotypeFlag", 3)) {
            String valueOf = String.valueOf(getMendelFlagName());
            Log.d("PhenotypeFlag", valueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(valueOf) : new String("Bypass reading Phenotype values for flag: "));
        }
        return null;
    }

    private T loadValueFromGservices() {
        Object flag;
        if (!this.factory.skipGservices) {
            if ((this.factory.allowGservicesFn == null || this.factory.allowGservicesFn.apply(context).booleanValue()) && (flag = GservicesLoader.getLoader(context).getFlag(getGservicesFlagName())) != null) {
                return convertValue(flag);
            }
            return null;
        }
        return null;
    }

    private boolean shouldBypassPhenotypeForDebug() {
        return !this.factory.disableBypassPhenotypeForDebug && GservicesLoader.getLoader(context).getBooleanFlagOrFalse("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
    }

    /* renamed from: com.google.android.libraries.phenotype.client.PhenotypeFlag$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 extends PhenotypeFlag<Long> {
        /* JADX INFO: Access modifiers changed from: package-private */
        public AnonymousClass1(Factory factory, String name, T defaultValue) {
            super(factory, name, defaultValue);
        }
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.android.libraries.phenotype.client.PhenotypeFlag
        public Long convertValue(Object o) {
            if (o instanceof Long) {
                return (Long) o;
            }
            if (o instanceof String) {
                try {
                    return Long.valueOf(Long.parseLong((String) o));
                } catch (NumberFormatException e) {
                }
            }
            String mendelFlagName = super.getMendelFlagName();
            String valueOf = String.valueOf(o);
            StringBuilder sb = new StringBuilder(String.valueOf(mendelFlagName).length() + 25 + String.valueOf(valueOf).length());
            sb.append("Invalid long value for ");
            sb.append(mendelFlagName);
            sb.append(": ");
            sb.append(valueOf);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PhenotypeFlag<Boolean> value(Factory factory, String name, final boolean defaultValue) {
        return new PhenotypeFlag<Boolean>(factory, name, Boolean.valueOf(defaultValue)) { // from class: com.google.android.libraries.phenotype.client.PhenotypeFlag.3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.libraries.phenotype.client.PhenotypeFlag
            public Boolean convertValue(Object o) {
                if (o instanceof Boolean) {
                    return (Boolean) o;
                }
                if (o instanceof String) {
                    String str = (String) o;
                    if (Gservices.TRUE_PATTERN.matcher(str).matches()) {
                        return true;
                    }
                    if (Gservices.FALSE_PATTERN.matcher(str).matches()) {
                        return false;
                    }
                }
                String mendelFlagName = super.getMendelFlagName();
                String valueOf = String.valueOf(o);
                StringBuilder sb = new StringBuilder(String.valueOf(mendelFlagName).length() + 28 + String.valueOf(valueOf).length());
                sb.append("Invalid boolean value for ");
                sb.append(mendelFlagName);
                sb.append(": ");
                sb.append(valueOf);
                Log.e("PhenotypeFlag", sb.toString());
                return null;
            }
        };
    }
}
