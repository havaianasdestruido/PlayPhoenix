package com.google.android.libraries.phenotype.client;

import android.content.Context;
import android.util.Log;
import com.google.android.libraries.phenotype.client.api.PhenotypeClient;
import com.google.apps.tiktok.inject.SingletonEntryPoints;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;

/* loaded from: classes.dex */
public final class PhenotypeContext {
    private final Supplier<PhenotypeClient> clientProvider;
    private final Context context;
    private final Supplier<ListeningScheduledExecutorService> executorProvider;
    private static final Object LOCK = new Object();
    private static PhenotypeContext instance = null;
    private static boolean testMode = false;
    private static volatile boolean contextRead = false;
    private static volatile Exception contextReadStackTrace = null;
    private static volatile boolean testModeRead = false;
    private static volatile Exception testModeReadStackTrace = null;
    private static final Supplier<ListeningScheduledExecutorService> EXECUTOR = Suppliers.memoize(PhenotypeContext$$Lambda$3.$instance);

    /* loaded from: classes.dex */
    public interface PhenotypeContextInterface {
        Optional<PhenotypeContext> getPhenotypeContext();
    }

    public PhenotypeContext(Context context, Supplier<ListeningScheduledExecutorService> supplier, Supplier<PhenotypeClient> supplier2) {
        Context applicationContext = context.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        Preconditions.checkNotNull(supplier);
        Preconditions.checkNotNull(supplier2);
        this.context = applicationContext.getApplicationContext();
        this.executorProvider = Suppliers.memoize(supplier);
        this.clientProvider = Suppliers.memoize(supplier2);
    }

    public static PhenotypeContext get() {
        contextRead = true;
        PhenotypeContext phenotypeContext = instance;
        if (phenotypeContext != null || testMode) {
            return phenotypeContext;
        }
        if (contextReadStackTrace == null) {
            contextReadStackTrace = new Exception();
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    public static PhenotypeContext getPhenotypeContextFrom(Context context) {
        PhenotypeContextInterface phenotypeContextInterface;
        try {
            phenotypeContextInterface = (PhenotypeContextInterface) SingletonEntryPoints.getEntryPoint(context, PhenotypeContextInterface.class);
        } catch (IllegalStateException e) {
            Log.i("PhenotypeContext", "Unable to retrieve PhenotypeContext. For Sting applications, we recommend writing a PhenotypeContext provider to be used by all Phenotype packages.");
            phenotypeContextInterface = null;
        }
        if (phenotypeContextInterface != null) {
            Optional<PhenotypeContext> phenotypeContext = phenotypeContextInterface.getPhenotypeContext();
            if (phenotypeContext.isPresent()) {
                return phenotypeContext.get();
            }
        }
        return get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Thread lambda$static$0$PhenotypeContext(Runnable runnable) {
        return new Thread(runnable, "ProcessStablePhenotypeFlag");
    }

    public Context getContext() {
        return this.context;
    }

    public ListeningScheduledExecutorService getExecutor() {
        return this.executorProvider.get();
    }

    public PhenotypeClient getPhenotypeClient() {
        return this.clientProvider.get();
    }
}
