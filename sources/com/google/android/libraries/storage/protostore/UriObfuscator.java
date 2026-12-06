package com.google.android.libraries.storage.protostore;

import android.net.Uri;
import com.google.android.libraries.storage.salt.SaltPersister;
import com.google.common.base.Charsets;
import com.google.common.base.Function;
import com.google.common.hash.HashFunction;
import com.google.common.hash.Hashing;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class UriObfuscator {
    private final HashFunction hasher;
    private final SaltPersister salter;

    private UriObfuscator(SaltPersister saltPersister, HashFunction hashFunction) {
        this.salter = saltPersister;
        this.hasher = hashFunction;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static UriObfuscator create(SaltPersister saltPersister) {
        return new UriObfuscator(saltPersister, Hashing.murmur3_32());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String lambda$obfuscate$0$UriObfuscator(Uri uri, String str) {
        HashFunction hashFunction = this.hasher;
        String valueOf = String.valueOf(uri);
        return hashFunction.hashString(new StringBuilder(String.valueOf(valueOf).length() + String.valueOf(str).length()).append(valueOf).append(str).toString(), Charsets.UTF_8).toString();
    }

    public ListenableFuture<String> obfuscate(final Uri uri) {
        return Futures.transform(this.salter.get(), new Function(this, uri) { // from class: com.google.android.libraries.storage.protostore.UriObfuscator$$Lambda$0
            private final UriObfuscator arg$1;
            private final Uri arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = uri;
            }

            @Override // com.google.common.base.Function
            public Object apply(Object obj) {
                return this.arg$1.lambda$obfuscate$0$UriObfuscator(this.arg$2, (String) obj);
            }
        }, MoreExecutors.directExecutor());
    }
}
