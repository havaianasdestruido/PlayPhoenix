package com.google.android.music.provider.utils;

import android.os.Parcelable;
import com.google.android.music.store.utils.Mapper;
import com.google.android.music.utils.ParcelUtils;

/* loaded from: classes2.dex */
public class ParcelableToCursorRowMapper implements Mapper<Parcelable, Object[]> {
    @Override // com.google.android.music.store.utils.Mapper
    public Object[] map(Parcelable input) {
        return input == null ? new Object[]{null} : new Object[]{ParcelUtils.convertParcelableToBytes(input)};
    }
}
