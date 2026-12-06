package com.google.android.libraries.phenotype.client.api;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.phenotype.Configuration;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.gmstasks.TaskFutures;
import com.google.android.libraries.phenotype.client.api.Configurations;
import com.google.android.libraries.phenotype.client.api.Flag;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.protobuf.ByteString;

/* loaded from: classes.dex */
public final class ThinPhenotypeClient implements PhenotypeClient {
    private final com.google.android.gms.phenotype.PhenotypeClient client;

    public ThinPhenotypeClient(com.google.android.gms.phenotype.PhenotypeClient phenotypeClient) {
        Preconditions.checkNotNull(phenotypeClient);
        this.client = phenotypeClient;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: convertConfigurations */
    public Configurations bridge$lambda$0$ThinPhenotypeClient(Task<com.google.android.gms.phenotype.Configurations> task) {
        Configuration[] configurationArr;
        com.google.android.gms.phenotype.Configurations result = task.getResult();
        Configurations.Builder configurationVersion = Configurations.newBuilder().setSnapshotToken(result.snapshotToken).setServerToken(result.serverToken).setIsDelta(result.isDelta).setConfigurationVersion(result.configurationVersion);
        if (result.experimentToken != null) {
            configurationVersion.setExperimentToken(ByteString.copyFrom(result.experimentToken));
        }
        for (Configuration configuration : result.configurations) {
            for (com.google.android.gms.phenotype.Flag flag : configuration.flags) {
                configurationVersion.addFlag(convertFlag(flag));
            }
            if (configuration.deleteFlags != null) {
                for (String str : configuration.deleteFlags) {
                    configurationVersion.addDeleteFlag(str);
                }
            }
        }
        return configurationVersion.build();
    }

    private Flag convertFlag(com.google.android.gms.phenotype.Flag flag) {
        Flag.Builder longValue;
        switch (flag.flagValueType) {
            case 1:
                longValue = Flag.newBuilder().setName(flag.name).setLongValue(flag.getLong());
                break;
            case 2:
                longValue = Flag.newBuilder().setName(flag.name).setBoolValue(flag.getBoolean());
                break;
            case 3:
                longValue = Flag.newBuilder().setName(flag.name).setDoubleValue(flag.getDouble());
                break;
            case 4:
                longValue = Flag.newBuilder().setName(flag.name).setStringValue(flag.getString());
                break;
            case 5:
                longValue = Flag.newBuilder().setName(flag.name).setBytesValue(ByteString.copyFrom(flag.getBytesValue()));
                break;
            default:
                throw new IllegalArgumentException(new StringBuilder(35).append("Unrecognized flag type: ").append(flag.flagValueType).toString());
        }
        return longValue.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ListenableFuture lambda$toListenableFuture$0$ThinPhenotypeClient(ApiException apiException) {
        throw new PhenotypeRuntimeException(apiException.getStatusCode(), apiException.getMessage(), apiException);
    }

    private static <T> ListenableFuture<T> toListenableFuture(Task<T> task) {
        return Futures.catchingAsync(TaskFutures.toListenableFuture(task), ApiException.class, ThinPhenotypeClient$$Lambda$8.$instance, MoreExecutors.directExecutor());
    }

    @Override // com.google.android.libraries.phenotype.client.api.PhenotypeClient
    public ListenableFuture<Configurations> getConfigurationSnapshot(String str, String str2, String str3) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(str2);
        return toListenableFuture(this.client.getConfigurationSnapshot(str, str2, str3).continueWith(MoreExecutors.directExecutor(), new Continuation(this) { // from class: com.google.android.libraries.phenotype.client.api.ThinPhenotypeClient$$Lambda$0
            private final ThinPhenotypeClient arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // com.google.android.gms.tasks.Continuation
            public Object then(Task task) {
                return this.arg$1.bridge$lambda$0$ThinPhenotypeClient(task);
            }
        }));
    }
}
