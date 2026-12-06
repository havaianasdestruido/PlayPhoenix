package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public class TaskCompletionSource<TResult> {
    private final TaskImpl<TResult> mTask = new TaskImpl<>();

    public Task<TResult> getTask() {
        return this.mTask;
    }

    public void setException(Exception exc) {
        this.mTask.setException(exc);
    }

    public void setResult(TResult tresult) {
        this.mTask.setResult(tresult);
    }

    public boolean trySetException(Exception exc) {
        return this.mTask.trySetException(exc);
    }

    public boolean trySetResult(TResult tresult) {
        return this.mTask.trySetResult(tresult);
    }
}
