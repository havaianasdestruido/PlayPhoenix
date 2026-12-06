package com.google.android.music.provider.contracts;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.google.android.music.provider.contracts.ArtContractBase;
import com.google.android.music.store.MusicContent;
import java.io.FileNotFoundException;

/* loaded from: classes2.dex */
public final class AlbumArtContract extends ArtContractBase {
    public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "albumart");

    public static ParcelFileDescriptor openFileDescriptor(Context context, long albumId, ArtContractBase.DownloadMode mode, int width, int height) throws FileNotFoundException {
        Uri.Builder appendPath = CONTENT_URI.buildUpon().appendPath(String.valueOf(albumId));
        appendWidthAndHeightIfAvailable(appendPath, width, height);
        appendMode(appendPath, mode);
        return context.getContentResolver().openFileDescriptor(appendPath.build(), "r");
    }

    public static Uri getMediaStoreAlbumArt(long mediaAlbumId) {
        StringBuilder sb = new StringBuilder(60);
        sb.append("content://media/external/audio/albumart/");
        sb.append(mediaAlbumId);
        return Uri.parse(sb.toString());
    }

    public static Uri getFauxAlbumArtUri(long albumId, int width, int height) {
        Uri.Builder appendPath = MusicContent.CONTENT_URI.buildUpon().appendPath("albumfauxart").appendPath(String.valueOf(albumId));
        appendWidthAndHeightIfAvailable(appendPath, width, height);
        return appendPath.build();
    }

    public static Uri getAlbumArtUri(long albumId, boolean allowFaux, int width, int height) {
        Uri.Builder appendPath;
        if (allowFaux) {
            appendPath = MusicContent.CONTENT_URI.buildUpon().appendPath("albumorfauxart").appendPath(String.valueOf(albumId));
        } else {
            appendPath = CONTENT_URI.buildUpon().appendPath(String.valueOf(albumId));
        }
        appendWidthAndHeightIfAvailable(appendPath, width, height);
        return appendPath.build();
    }
}
