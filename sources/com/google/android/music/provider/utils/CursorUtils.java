package com.google.android.music.provider.utils;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Parcelable;
import com.google.android.music.utils.ParcelUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class CursorUtils {
    public static Cursor newOptionalObjectCursor(Optional<? extends Parcelable> object) {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"object"});
        if (object.isPresent()) {
            matrixCursor.addRow(new Object[]{ParcelUtils.convertParcelableToBytes(object.get())});
        }
        return matrixCursor;
    }

    public static <T extends Parcelable> Optional<T> getOptionalObjectFromCursor(Cursor cursor) {
        if (cursor.getColumnCount() != 1 && !cursor.getColumnName(0).equals("object")) {
            throw new IllegalArgumentException("Cursor did not have expected schema.");
        }
        if (cursor == null || !cursor.moveToNext() || cursor.isNull(0)) {
            return Optional.absent();
        }
        return Optional.of(ParcelUtils.convertBytesToParcelable(cursor.getBlob(0)));
    }
}
