package com.google.android.libraries.performance.primes.flags;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import com.google.android.libraries.performance.primes.PrimesExecutors;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.Shutdown;
import com.google.android.libraries.performance.primes.flags.PrimesShutdown;
import com.google.android.libraries.phenotype.client.PhenotypeFlag;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;

/* loaded from: classes.dex */
public final class PrimesShutdown {
    public static Shutdown createInstance() {
        return new GservicesDefaultShutdown();
    }

    /* loaded from: classes.dex */
    private static final class GservicesDefaultShutdown extends Shutdown {
        private GservicesDefaultShutdown() {
        }

        @Override // com.google.android.libraries.performance.primes.Shutdown
        public void init(Context context, Supplier<SharedPreferences> sharedPrefsSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
            GservicesShutdownFlag gservicesShutdownFlag = new GservicesShutdownFlag(context);
            updateShutdownFlag(gservicesShutdownFlag);
            if (!isShutdown()) {
                context.registerReceiver(new GServicesBroadcastReceiver(this, gservicesShutdownFlag, executorServiceSupplier), new IntentFilter("com.google.gservices.intent.action.GSERVICES_CHANGED"));
            }
        }
    }

    /* loaded from: classes.dex */
    static final class GservicesShutdownFlag implements Supplier<Boolean> {
        private static final PhenotypeFlag<Boolean> PRIMES_SHUTDOWN_FLAG = new PhenotypeFlag.Factory("primes-ph").withPhenotypePrefix("ShutdownFeature__").withGservicePrefix("primes::").disableBypassPhenotypeForDebug().preferGservices().createFlag("shutdown_primes", false);
        private final Context context;

        GservicesShutdownFlag(Context context) {
            this.context = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.base.Supplier
        public Boolean get() {
            PhenotypeFlag.maybeInit(this.context);
            return PRIMES_SHUTDOWN_FLAG.get();
        }
    }

    /* loaded from: classes.dex */
    private static final class GServicesBroadcastReceiver extends BroadcastReceiver {
        private final Supplier<ListeningScheduledExecutorService> executorServiceSupplier;
        private final Shutdown shutdown;
        private final Supplier<Boolean> shutdownFlag;

        GServicesBroadcastReceiver(Shutdown shutdown, Supplier<Boolean> shutdownFlag, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
            this.shutdown = shutdown;
            this.shutdownFlag = shutdownFlag;
            this.executorServiceSupplier = executorServiceSupplier;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            Supplier<ListeningScheduledExecutorService> supplier;
            ListeningScheduledExecutorService listeningScheduledExecutorService;
            PrimesLog.d("PrimesShutdown", "BroadcastReceiver: action = %s", intent.getAction());
            if (this.shutdown.isShutdown()) {
                context.unregisterReceiver(this);
            } else if ("com.google.gservices.intent.action.GSERVICES_CHANGED".equals(intent.getAction()) && (supplier = this.executorServiceSupplier) != null && (listeningScheduledExecutorService = supplier.get()) != null) {
                PrimesExecutors.handleFuture(listeningScheduledExecutorService.submit(new Runnable() { // from class: com.google.android.libraries.performance.primes.flags.PrimesShutdown$GServicesBroadcastReceiver$$Lambda$0
                    private final PrimesShutdown.GServicesBroadcastReceiver arg$1;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.arg$1 = PrimesShutdown.GServicesBroadcastReceiver.this;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        this.arg$1.lambda$onReceive$0$PrimesShutdown$GServicesBroadcastReceiver();
                    }
                }));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$onReceive$0$PrimesShutdown$GServicesBroadcastReceiver() {
            this.shutdown.updateShutdownFlag(this.shutdownFlag);
        }
    }
}
