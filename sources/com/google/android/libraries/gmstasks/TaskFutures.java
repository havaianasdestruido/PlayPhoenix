package com.google.android.libraries.gmstasks;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes.dex */
public final class TaskFutures {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$toListenableFuture$0$TaskFutures(SettableFuture settableFuture, Task task) {
        if (task.isCanceled()) {
            settableFuture.cancel(false);
        } else if (task.isSuccessful()) {
            settableFuture.set(task.getResult());
        } else {
            Exception exception = task.getException();
            if (exception == null) {
                throw new IllegalStateException();
            }
            settableFuture.setException(exception);
        }
    }

    public static <V> ListenableFuture<V> toListenableFuture(Task<V> task) {
        final SettableFuture create = SettableFuture.create();
        task.addOnCompleteListener(MoreExecutors.directExecutor(), new OnCompleteListener(create) { // from class: com.google.android.libraries.gmstasks.TaskFutures$$Lambda$0
            private final SettableFuture arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = create;
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task task2) {
                TaskFutures.lambda$toListenableFuture$0$TaskFutures(this.arg$1, task2);
            }
        });
        return create;
    }
}
