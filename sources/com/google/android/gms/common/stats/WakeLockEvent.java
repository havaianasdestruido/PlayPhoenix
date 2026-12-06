package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

@Deprecated
/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new WakeLockEventCreator();
    private final boolean acquiredWithTimeout;
    private final float beginPowerPercentage;
    private final List<String> callingPackages;
    private final String codePackage;
    private int deviceState;
    private long durationMillis = -1;
    private final long elapsedRealtime;
    private final String eventKey;
    private int eventType;
    private final String hostPackageName;
    private final String secondaryWakeLockName;
    private final long timeMillis;
    private final long timeout;
    final int versionCode;
    private final String wakeLockName;
    private final int wakeLockType;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WakeLockEvent(int i, long j, int i2, String str, int i3, List<String> list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5, boolean z) {
        this.versionCode = i;
        this.timeMillis = j;
        this.eventType = i2;
        this.wakeLockName = str;
        this.secondaryWakeLockName = str3;
        this.codePackage = str5;
        this.wakeLockType = i3;
        this.callingPackages = list;
        this.eventKey = str2;
        this.elapsedRealtime = j2;
        this.deviceState = i4;
        this.hostPackageName = str4;
        this.beginPowerPercentage = f;
        this.timeout = j3;
        this.acquiredWithTimeout = z;
    }

    public boolean getAcquiredWithTimeout() {
        return this.acquiredWithTimeout;
    }

    public float getBeginPowerPercentage() {
        return this.beginPowerPercentage;
    }

    public List<String> getCallingPackages() {
        return this.callingPackages;
    }

    public String getCodePackage() {
        return this.codePackage;
    }

    public int getDeviceState() {
        return this.deviceState;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long getDurationMillis() {
        return this.durationMillis;
    }

    public long getElapsedRealtime() {
        return this.elapsedRealtime;
    }

    public String getEventKey() {
        return this.eventKey;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public int getEventType() {
        return this.eventType;
    }

    public String getHostPackage() {
        return this.hostPackageName;
    }

    public String getSecondaryWakeLockName() {
        return this.secondaryWakeLockName;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public String getSpecificString() {
        List<String> callingPackages = getCallingPackages();
        String wakeLockName = getWakeLockName();
        int wakeLockType = getWakeLockType();
        String join = callingPackages == null ? "" : TextUtils.join(",", callingPackages);
        int deviceState = getDeviceState();
        String secondaryWakeLockName = getSecondaryWakeLockName() == null ? "" : getSecondaryWakeLockName();
        String hostPackage = getHostPackage() == null ? "" : getHostPackage();
        float beginPowerPercentage = getBeginPowerPercentage();
        String codePackage = getCodePackage() != null ? getCodePackage() : "";
        boolean z = this.acquiredWithTimeout;
        int length = String.valueOf(wakeLockName).length();
        int length2 = String.valueOf(join).length();
        return new StringBuilder(length + 51 + length2 + String.valueOf(secondaryWakeLockName).length() + String.valueOf(hostPackage).length() + String.valueOf(codePackage).length()).append("\t").append(wakeLockName).append("\t").append(wakeLockType).append("\t").append(join).append("\t").append(deviceState).append("\t").append(secondaryWakeLockName).append("\t").append(hostPackage).append("\t").append(beginPowerPercentage).append("\t").append(codePackage).append("\t").append(z).toString();
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public long getTimeMillis() {
        return this.timeMillis;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public String getWakeLockName() {
        return this.wakeLockName;
    }

    public int getWakeLockType() {
        return this.wakeLockType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        WakeLockEventCreator.writeToParcel(this, parcel, i);
    }
}
