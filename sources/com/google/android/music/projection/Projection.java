package com.google.android.music.projection;

import android.database.Cursor;
import com.google.android.music.projection.Projection.MappedField;
import java.lang.Enum;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class Projection<T extends Enum<T> & MappedField> {
    private String[] mFieldNames;
    protected Map<Integer, String> mOrdinalToField = new HashMap();
    protected Map<String, Integer> mCursorIndices = null;
    protected Map<String, Integer> mDefaultCursorIndices = new HashMap();
    private Cursor mMappedCursor = null;

    /* loaded from: classes2.dex */
    public interface MappedField {
        String getMappedField();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Projection(Class<T> clazz) {
        Enum[] enumArr;
        for (Enum r3 : (Enum[]) clazz.getEnumConstants()) {
            MappedField mappedField = (MappedField) r3;
            this.mOrdinalToField.put(Integer.valueOf(r3.ordinal()), mappedField.getMappedField());
            this.mDefaultCursorIndices.put(mappedField.getMappedField(), Integer.valueOf(r3.ordinal()));
        }
        this.mFieldNames = new String[this.mOrdinalToField.size()];
        for (int i = 0; i < this.mOrdinalToField.size(); i++) {
            this.mFieldNames[i] = this.mOrdinalToField.get(Integer.valueOf(i));
        }
    }

    public String[] getAsArray() {
        return this.mFieldNames;
    }

    public void mapCursorIndices(Cursor cursor) {
        if (cursor != this.mMappedCursor) {
            this.mMappedCursor = cursor;
            this.mCursorIndices = new HashMap();
            int i = 0;
            while (true) {
                String[] strArr = this.mFieldNames;
                if (i < strArr.length) {
                    this.mCursorIndices.put(strArr[i], Integer.valueOf(cursor.getColumnIndexOrThrow(strArr[i])));
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public void mapCursorIndicesToDefault() {
        this.mCursorIndices = this.mDefaultCursorIndices;
    }

    /* JADX WARN: Incorrect types in method signature: (Landroid/database/Cursor;TT;)Ljava/lang/String; */
    public String getNullableString(Cursor cursor, Enum field) {
        if (cursor.isNull(idx(field))) {
            return null;
        }
        return cursor.getString(idx(field));
    }

    /* JADX WARN: Incorrect types in method signature: (Landroid/database/Cursor;TT;I)I */
    public int getNullableInt(Cursor cursor, Enum field, int defaultvalue) {
        if (cursor.isNull(idx(field))) {
            return defaultvalue;
        }
        return cursor.getInt(idx(field));
    }

    /* JADX WARN: Incorrect types in method signature: (Landroid/database/Cursor;TT;J)J */
    public long getNullableLong(Cursor cursor, Enum field, long defaultvalue) {
        if (cursor.isNull(idx(field))) {
            return defaultvalue;
        }
        return cursor.getLong(idx(field));
    }

    /* JADX WARN: Incorrect types in method signature: (Landroid/database/Cursor;TT;Z)Z */
    public boolean getNullableBoolean(Cursor cursor, Enum field, boolean defaultvalue) {
        if (cursor.isNull(idx(field))) {
            return defaultvalue;
        }
        return cursor.getInt(idx(field)) == 1;
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)I */
    public int idx(Enum field) {
        Map<String, Integer> map = this.mCursorIndices;
        if (map == null) {
            throw new IllegalStateException("Must map cursor indices, or set to default, before retrieving a cursor index.");
        }
        return map.get(this.mOrdinalToField.get(Integer.valueOf(field.ordinal()))).intValue();
    }
}
