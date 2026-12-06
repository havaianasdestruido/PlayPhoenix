package com.google.android.music.cloudclient.adaptivehome.common;

import com.google.android.music.cloudclient.adaptivehome.common.ULRFeatureStatus;
import com.google.internal.play.music.context.v1.ClientContextV1Proto;

/* loaded from: classes.dex */
final class AutoValue_ULRFeatureStatus extends ULRFeatureStatus {
    private final ClientContextV1Proto.CapabilityStatus locationHistoryStatus;
    private final ClientContextV1Proto.CapabilityStatus locationReportingStatus;

    private AutoValue_ULRFeatureStatus(ClientContextV1Proto.CapabilityStatus locationHistoryStatus, ClientContextV1Proto.CapabilityStatus locationReportingStatus) {
        this.locationHistoryStatus = locationHistoryStatus;
        this.locationReportingStatus = locationReportingStatus;
    }

    @Override // com.google.android.music.cloudclient.adaptivehome.common.ULRFeatureStatus
    public ClientContextV1Proto.CapabilityStatus locationHistoryStatus() {
        return this.locationHistoryStatus;
    }

    @Override // com.google.android.music.cloudclient.adaptivehome.common.ULRFeatureStatus
    public ClientContextV1Proto.CapabilityStatus locationReportingStatus() {
        return this.locationReportingStatus;
    }

    public String toString() {
        String valueOf = String.valueOf(this.locationHistoryStatus);
        String valueOf2 = String.valueOf(this.locationReportingStatus);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 66 + String.valueOf(valueOf2).length());
        sb.append("ULRFeatureStatus{locationHistoryStatus=");
        sb.append(valueOf);
        sb.append(", locationReportingStatus=");
        sb.append(valueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ULRFeatureStatus) {
            ULRFeatureStatus uLRFeatureStatus = (ULRFeatureStatus) o;
            return this.locationHistoryStatus.equals(uLRFeatureStatus.locationHistoryStatus()) && this.locationReportingStatus.equals(uLRFeatureStatus.locationReportingStatus());
        }
        return false;
    }

    public int hashCode() {
        return ((this.locationHistoryStatus.hashCode() ^ 1000003) * 1000003) ^ this.locationReportingStatus.hashCode();
    }

    /* loaded from: classes.dex */
    static final class Builder extends ULRFeatureStatus.Builder {
        private ClientContextV1Proto.CapabilityStatus locationHistoryStatus;
        private ClientContextV1Proto.CapabilityStatus locationReportingStatus;

        @Override // com.google.android.music.cloudclient.adaptivehome.common.ULRFeatureStatus.Builder
        public ULRFeatureStatus.Builder setLocationHistoryStatus(ClientContextV1Proto.CapabilityStatus locationHistoryStatus) {
            if (locationHistoryStatus == null) {
                throw new NullPointerException("Null locationHistoryStatus");
            }
            this.locationHistoryStatus = locationHistoryStatus;
            return this;
        }

        @Override // com.google.android.music.cloudclient.adaptivehome.common.ULRFeatureStatus.Builder
        public ULRFeatureStatus.Builder setLocationReportingStatus(ClientContextV1Proto.CapabilityStatus locationReportingStatus) {
            if (locationReportingStatus == null) {
                throw new NullPointerException("Null locationReportingStatus");
            }
            this.locationReportingStatus = locationReportingStatus;
            return this;
        }

        @Override // com.google.android.music.cloudclient.adaptivehome.common.ULRFeatureStatus.Builder
        public ULRFeatureStatus build() {
            String concat = this.locationHistoryStatus == null ? String.valueOf("").concat(" locationHistoryStatus") : "";
            if (this.locationReportingStatus == null) {
                concat = String.valueOf(concat).concat(" locationReportingStatus");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_ULRFeatureStatus(this.locationHistoryStatus, this.locationReportingStatus);
        }
    }
}
