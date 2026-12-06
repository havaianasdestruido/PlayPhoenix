package com.google.android.gms.people.protomodel;

import android.os.Parcelable;
import com.google.android.gms.common.data.Freezable;

/* loaded from: classes.dex */
public interface SourceStats extends Parcelable, Freezable<SourceStats> {
    Integer getNumContacts();

    String getSource();
}
