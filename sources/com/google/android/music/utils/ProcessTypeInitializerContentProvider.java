package com.google.android.music.utils;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.google.android.music.ProcessTypeHolder;

/* loaded from: classes2.dex */
public abstract class ProcessTypeInitializerContentProvider extends ContentProvider {
    private final ProcessTypeHolder.ProcessType process;

    /* JADX INFO: Access modifiers changed from: protected */
    public ProcessTypeInitializerContentProvider(ProcessTypeHolder.ProcessType process) {
        this.process = process;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        MusicUtils.getProcessTypeHolder(getContext()).setProcessType(this.process);
        String simpleName = getClass().getSimpleName();
        String valueOf = String.valueOf(this.process);
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 38 + String.valueOf(valueOf).length());
        sb.append("Content provider ");
        sb.append(simpleName);
        sb.append(" created for process ");
        sb.append(valueOf);
        Log.d("ProcessNameProvider", sb.toString());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
