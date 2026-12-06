package com.google.android.gms.common;

import com.google.android.gms.common.internal.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class PackageCertificateInfo {
    private final long minimumStampedVersionNumber;
    private final ImmutableList<byte[]> orderedProdCerts;
    private final ImmutableList<byte[]> orderedTestCerts;
    private final String packageName;

    /* loaded from: classes.dex */
    class Builder {
        private String packageName = null;
        private long minimumStampedVersionNumber = -1;
        private ImmutableList<byte[]> orderedTestCerts = ImmutableList.of();
        private ImmutableList<byte[]> orderedProdCerts = ImmutableList.of();

        Builder() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public PackageCertificateInfo build() {
            if (this.packageName != null) {
                if (this.minimumStampedVersionNumber >= 0) {
                    if (this.orderedTestCerts.isEmpty() && this.orderedProdCerts.isEmpty()) {
                        throw new IllegalStateException("Either orderedTestCerts or orderedProdCerts must have at least one cert");
                    }
                    return new PackageCertificateInfo(this.packageName, this.minimumStampedVersionNumber, this.orderedTestCerts, this.orderedProdCerts);
                }
                throw new IllegalStateException("minimumStampedVersionNumber must be greater than or equal to 0");
            }
            throw new IllegalStateException("packageName must be defined");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setMinimumStampedVersionNumber(long j) {
            this.minimumStampedVersionNumber = j;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setOrderedProdCerts(List<byte[]> list) {
            Preconditions.checkNotNull(list);
            this.orderedProdCerts = ImmutableList.copyOf((Collection) list);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setOrderedTestCerts(List<byte[]> list) {
            Preconditions.checkNotNull(list);
            this.orderedTestCerts = ImmutableList.copyOf((Collection) list);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setPackageName(String str) {
            this.packageName = str;
            return this;
        }
    }

    private PackageCertificateInfo(String str, long j, ImmutableList<byte[]> immutableList, ImmutableList<byte[]> immutableList2) {
        this.packageName = str;
        this.minimumStampedVersionNumber = j;
        this.orderedTestCerts = immutableList;
        this.orderedProdCerts = immutableList2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getMinimumStampedVersionNumber() {
        return this.minimumStampedVersionNumber;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmutableList<byte[]> getOrderedProdCerts() {
        return this.orderedProdCerts;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmutableList<byte[]> getOrderedTestCerts() {
        return this.orderedTestCerts;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getPackageName() {
        return this.packageName;
    }
}
