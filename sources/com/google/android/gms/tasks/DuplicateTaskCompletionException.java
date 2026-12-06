package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException of(Task<?> task) {
        String str;
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception != null) {
                str = "failure";
            } else if (task.isSuccessful()) {
                String valueOf = String.valueOf(task.getResult());
                str = new StringBuilder(String.valueOf(valueOf).length() + 7).append("result ").append(valueOf).toString();
            } else {
                str = task.isCanceled() ? "cancellation" : "unknown issue";
            }
            String valueOf2 = String.valueOf(str);
            return new DuplicateTaskCompletionException(valueOf2.length() != 0 ? "Complete with: ".concat(valueOf2) : new String("Complete with: "), exception);
        }
        return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
    }
}
