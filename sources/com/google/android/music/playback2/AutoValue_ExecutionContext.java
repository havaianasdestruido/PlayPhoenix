package com.google.android.music.playback2;

import android.content.Context;
import android.os.PowerManager;
import com.google.android.music.mix.PlayQueueFeeder;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.net.NetworkConnectivityManager;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.store.PlayQueue;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
final class AutoValue_ExecutionContext extends ExecutionContext {
    private final BackendManager backendManager;
    private final Context context;
    private final ExecutorService executorService;
    private final NetworkConnectivityManager networkConnectivityManager;
    private final NetworkPolicyMonitor networkPolicyMonitor;
    private final Offloader offloader;
    private final PlayQueue playQueue;
    private final PlayQueueFeeder playQueueFeeder;
    private final PowerManager.WakeLock wakeLock;
    private final WoodstockManager woodstockManager;

    private AutoValue_ExecutionContext(Context context, ExecutorService executorService, Offloader offloader, PowerManager.WakeLock wakeLock, PlayQueue playQueue, PlayQueueFeeder playQueueFeeder, WoodstockManager woodstockManager, BackendManager backendManager, NetworkPolicyMonitor networkPolicyMonitor, NetworkConnectivityManager networkConnectivityManager) {
        this.context = context;
        this.executorService = executorService;
        this.offloader = offloader;
        this.wakeLock = wakeLock;
        this.playQueue = playQueue;
        this.playQueueFeeder = playQueueFeeder;
        this.woodstockManager = woodstockManager;
        this.backendManager = backendManager;
        this.networkPolicyMonitor = networkPolicyMonitor;
        this.networkConnectivityManager = networkConnectivityManager;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public Context context() {
        return this.context;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public ExecutorService executorService() {
        return this.executorService;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public Offloader offloader() {
        return this.offloader;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public PowerManager.WakeLock wakeLock() {
        return this.wakeLock;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public PlayQueue playQueue() {
        return this.playQueue;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public PlayQueueFeeder playQueueFeeder() {
        return this.playQueueFeeder;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public WoodstockManager woodstockManager() {
        return this.woodstockManager;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public BackendManager backendManager() {
        return this.backendManager;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public NetworkPolicyMonitor networkPolicyMonitor() {
        return this.networkPolicyMonitor;
    }

    @Override // com.google.android.music.playback2.ExecutionContext
    public NetworkConnectivityManager networkConnectivityManager() {
        return this.networkConnectivityManager;
    }

    public String toString() {
        String valueOf = String.valueOf(this.context);
        String valueOf2 = String.valueOf(this.executorService);
        String valueOf3 = String.valueOf(this.offloader);
        String valueOf4 = String.valueOf(this.wakeLock);
        String valueOf5 = String.valueOf(this.playQueue);
        String valueOf6 = String.valueOf(this.playQueueFeeder);
        String valueOf7 = String.valueOf(this.woodstockManager);
        String valueOf8 = String.valueOf(this.backendManager);
        String valueOf9 = String.valueOf(this.networkPolicyMonitor);
        String valueOf10 = String.valueOf(this.networkConnectivityManager);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 185 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length() + String.valueOf(valueOf5).length() + String.valueOf(valueOf6).length() + String.valueOf(valueOf7).length() + String.valueOf(valueOf8).length() + String.valueOf(valueOf9).length() + String.valueOf(valueOf10).length());
        sb.append("ExecutionContext{context=");
        sb.append(valueOf);
        sb.append(", executorService=");
        sb.append(valueOf2);
        sb.append(", offloader=");
        sb.append(valueOf3);
        sb.append(", wakeLock=");
        sb.append(valueOf4);
        sb.append(", playQueue=");
        sb.append(valueOf5);
        sb.append(", playQueueFeeder=");
        sb.append(valueOf6);
        sb.append(", woodstockManager=");
        sb.append(valueOf7);
        sb.append(", backendManager=");
        sb.append(valueOf8);
        sb.append(", networkPolicyMonitor=");
        sb.append(valueOf9);
        sb.append(", networkConnectivityManager=");
        sb.append(valueOf10);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ExecutionContext) {
            ExecutionContext executionContext = (ExecutionContext) o;
            return this.context.equals(executionContext.context()) && this.executorService.equals(executionContext.executorService()) && this.offloader.equals(executionContext.offloader()) && this.wakeLock.equals(executionContext.wakeLock()) && this.playQueue.equals(executionContext.playQueue()) && this.playQueueFeeder.equals(executionContext.playQueueFeeder()) && this.woodstockManager.equals(executionContext.woodstockManager()) && this.backendManager.equals(executionContext.backendManager()) && this.networkPolicyMonitor.equals(executionContext.networkPolicyMonitor()) && this.networkConnectivityManager.equals(executionContext.networkConnectivityManager());
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((this.context.hashCode() ^ 1000003) * 1000003) ^ this.executorService.hashCode()) * 1000003) ^ this.offloader.hashCode()) * 1000003) ^ this.wakeLock.hashCode()) * 1000003) ^ this.playQueue.hashCode()) * 1000003) ^ this.playQueueFeeder.hashCode()) * 1000003) ^ this.woodstockManager.hashCode()) * 1000003) ^ this.backendManager.hashCode()) * 1000003) ^ this.networkPolicyMonitor.hashCode()) * 1000003) ^ this.networkConnectivityManager.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends ExecutionContext.Builder {
        private BackendManager backendManager;
        private Context context;
        private ExecutorService executorService;
        private NetworkConnectivityManager networkConnectivityManager;
        private NetworkPolicyMonitor networkPolicyMonitor;
        private Offloader offloader;
        private PlayQueue playQueue;
        private PlayQueueFeeder playQueueFeeder;
        private PowerManager.WakeLock wakeLock;
        private WoodstockManager woodstockManager;

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder context(Context context) {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            this.context = context;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder executorService(ExecutorService executorService) {
            if (executorService == null) {
                throw new NullPointerException("Null executorService");
            }
            this.executorService = executorService;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder offloader(Offloader offloader) {
            if (offloader == null) {
                throw new NullPointerException("Null offloader");
            }
            this.offloader = offloader;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder wakeLock(PowerManager.WakeLock wakeLock) {
            if (wakeLock == null) {
                throw new NullPointerException("Null wakeLock");
            }
            this.wakeLock = wakeLock;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder playQueue(PlayQueue playQueue) {
            if (playQueue == null) {
                throw new NullPointerException("Null playQueue");
            }
            this.playQueue = playQueue;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder playQueueFeeder(PlayQueueFeeder playQueueFeeder) {
            if (playQueueFeeder == null) {
                throw new NullPointerException("Null playQueueFeeder");
            }
            this.playQueueFeeder = playQueueFeeder;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder woodstockManager(WoodstockManager woodstockManager) {
            if (woodstockManager == null) {
                throw new NullPointerException("Null woodstockManager");
            }
            this.woodstockManager = woodstockManager;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder backendManager(BackendManager backendManager) {
            if (backendManager == null) {
                throw new NullPointerException("Null backendManager");
            }
            this.backendManager = backendManager;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder networkPolicyMonitor(NetworkPolicyMonitor networkPolicyMonitor) {
            if (networkPolicyMonitor == null) {
                throw new NullPointerException("Null networkPolicyMonitor");
            }
            this.networkPolicyMonitor = networkPolicyMonitor;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext.Builder networkConnectivityManager(NetworkConnectivityManager networkConnectivityManager) {
            if (networkConnectivityManager == null) {
                throw new NullPointerException("Null networkConnectivityManager");
            }
            this.networkConnectivityManager = networkConnectivityManager;
            return this;
        }

        @Override // com.google.android.music.playback2.ExecutionContext.Builder
        public ExecutionContext build() {
            String concat = this.context == null ? String.valueOf("").concat(" context") : "";
            if (this.executorService == null) {
                concat = String.valueOf(concat).concat(" executorService");
            }
            if (this.offloader == null) {
                concat = String.valueOf(concat).concat(" offloader");
            }
            if (this.wakeLock == null) {
                concat = String.valueOf(concat).concat(" wakeLock");
            }
            if (this.playQueue == null) {
                concat = String.valueOf(concat).concat(" playQueue");
            }
            if (this.playQueueFeeder == null) {
                concat = String.valueOf(concat).concat(" playQueueFeeder");
            }
            if (this.woodstockManager == null) {
                concat = String.valueOf(concat).concat(" woodstockManager");
            }
            if (this.backendManager == null) {
                concat = String.valueOf(concat).concat(" backendManager");
            }
            if (this.networkPolicyMonitor == null) {
                concat = String.valueOf(concat).concat(" networkPolicyMonitor");
            }
            if (this.networkConnectivityManager == null) {
                concat = String.valueOf(concat).concat(" networkConnectivityManager");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ExecutionContext(this.context, this.executorService, this.offloader, this.wakeLock, this.playQueue, this.playQueueFeeder, this.woodstockManager, this.backendManager, this.networkPolicyMonitor, this.networkConnectivityManager);
        }
    }
}
