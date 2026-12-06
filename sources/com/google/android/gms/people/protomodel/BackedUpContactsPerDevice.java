package com.google.android.gms.people.protomodel;

import android.os.Parcelable;
import com.google.android.gms.common.data.Freezable;
import java.util.List;

/* loaded from: classes.dex */
public interface BackedUpContactsPerDevice extends Parcelable, Freezable<BackedUpContactsPerDevice> {
    String getDeviceDisplayName();

    String getDeviceId();

    Long getLastUpdatedTimestampMs();

    List<SourceStats> getSourceStats();
}
