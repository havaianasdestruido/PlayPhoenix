package com.google.android.libraries.phenotype.client.stable;

import android.content.Context;
import android.net.Uri;
import com.google.android.libraries.phenotype.client.PhenotypeContext;
import com.google.android.libraries.phenotype.client.SafeHashMap;
import com.google.android.libraries.storage.file.backends.AndroidUri;
import com.google.android.libraries.storage.protostore.ProtoDataStore;
import com.google.android.libraries.storage.protostore.ProtoDataStoreConfig;
import com.google.android.libraries.storage.protostore.handlers.ReplaceFileIOExceptionHandler;
import com.google.common.base.Pair;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes.dex */
final class PhenotypeAccount {
    private static final SafeHashMap<Pair<String, String>, Supplier<ListenableFuture<Void>>> accountCommitterByPackage = SafeHashMap.newSafeHashMap();
    private static final ReplaceFileIOExceptionHandler<Accounts> exceptionHandler = new ReplaceFileIOExceptionHandler<>(Accounts.getDefaultInstance());

    private static ProtoDataStore<Accounts> getAccountsStore(PhenotypeContext phenotypeContext, String str) {
        return SnapshotHandler.getPdsFactory(phenotypeContext.getContext(), phenotypeContext.getExecutor()).getOrCreate(ProtoDataStoreConfig.builder().setUri(getUri(phenotypeContext.getContext(), str)).setSchema(Accounts.getDefaultInstance()).setHandler(exceptionHandler).setEnableTracing(false).build());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ListenableFuture<List<String>> getAllAccounts(PhenotypeContext phenotypeContext, String str) {
        return FluentFuture.from(getAccountsStore(phenotypeContext, str).getData()).transform(PhenotypeAccount$$Lambda$1.$instance, phenotypeContext.getExecutor());
    }

    private static Uri getUri(Context context, String str) {
        AndroidUri.Builder module = AndroidUri.builder(context).setModule("phenotype");
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf("_all_accounts.pb");
        return module.setRelativePath(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf)).build();
    }
}
