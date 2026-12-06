package com.google.android.music.download;

import com.google.android.music.download.DownloadTask;
import java.util.Comparator;

/* loaded from: classes.dex */
final class DownloadTaskComparator<T extends DownloadTask> implements Comparator<T> {
    @Override // java.util.Comparator
    public int compare(T lhs, T rhs) {
        int priority = lhs.getDownloadRequest().getPriority() - rhs.getDownloadRequest().getPriority();
        if (priority != 0) {
            return priority;
        }
        return (int) (lhs.getTaskNumber() - rhs.getTaskNumber());
    }
}
