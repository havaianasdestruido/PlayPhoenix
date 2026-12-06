package com.google.android.music.content.providers;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.util.List;

/* loaded from: classes.dex */
public interface DelegatedContentProvider {
    Bundle call(String method, String arg, Bundle extras);

    int delete(Uri uri, String selection, String[] selectionArgs);

    List<String> getSupportedCallNamespaces();

    List<Pair<String, String>> getSupportedUris();

    String getType(Uri uri);

    Uri insert(Uri uri, ContentValues values);

    ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException;

    Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder);

    Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal);

    int update(Uri uri, ContentValues values, String selection, String[] selectionArgs);
}
