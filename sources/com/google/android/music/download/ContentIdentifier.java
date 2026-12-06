package com.google.android.music.download;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ContentIdentifier implements Parcelable, Comparable<ContentIdentifier> {
    public static final Parcelable.Creator<ContentIdentifier> CREATOR = new Parcelable.Creator<ContentIdentifier>() { // from class: com.google.android.music.download.ContentIdentifier.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContentIdentifier createFromParcel(Parcel p) {
            return new ContentIdentifier(p);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ContentIdentifier[] newArray(int size) {
            return new ContentIdentifier[size];
        }
    };
    private final Domain mDomain;
    private final long mId;

    /* loaded from: classes.dex */
    public enum Domain {
        DEFAULT(0),
        SHARED(1),
        NAUTILUS(4),
        WOODSTOCK(5),
        PODCASTS(6);
        
        private final int mDbValue;

        public boolean isDefaultDomain() {
            return this == DEFAULT;
        }

        Domain(int dbValue) {
            this.mDbValue = dbValue;
        }

        public int getDBValue() {
            return this.mDbValue;
        }

        public static Domain fromDBValue(int value) {
            Domain[] values;
            for (Domain domain : values()) {
                if (domain.mDbValue == value) {
                    return domain;
                }
            }
            StringBuilder sb = new StringBuilder(26);
            sb.append("Unknown value: ");
            sb.append(value);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public ContentIdentifier(long id, Domain domain) {
        this.mId = id;
        this.mDomain = domain;
    }

    private ContentIdentifier(Parcel p) {
        this.mId = p.readLong();
        this.mDomain = Domain.values()[p.readInt()];
    }

    public long getId() {
        return this.mId;
    }

    public Domain getDomain() {
        return this.mDomain;
    }

    public boolean isDefaultDomain() {
        return this.mDomain == Domain.DEFAULT;
    }

    public boolean isSharedDomain() {
        return this.mDomain == Domain.SHARED;
    }

    public boolean isNautilusDomain() {
        return this.mDomain == Domain.NAUTILUS;
    }

    public boolean isWoodstockDomain() {
        return this.mDomain == Domain.WOODSTOCK;
    }

    public boolean isPodcastDomain() {
        return this.mDomain == Domain.PODCASTS;
    }

    public boolean isCacheable() {
        return this.mDomain == Domain.DEFAULT || this.mDomain == Domain.NAUTILUS || this.mDomain == Domain.WOODSTOCK || this.mDomain == Domain.PODCASTS;
    }

    public String toString() {
        return "[" + this.mId + ", " + this.mDomain + "]";
    }

    public String toUrlString() {
        return this.mDomain.ordinal() + "_" + this.mId;
    }

    public String toFileSystemString() {
        if (this.mDomain == Domain.DEFAULT) {
            return String.valueOf(this.mId);
        }
        return toUrlString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.mId);
        dest.writeInt(this.mDomain.ordinal());
    }

    public int hashCode() {
        return (int) ((this.mId * 10) + this.mDomain.ordinal());
    }

    public boolean equals(Object o) {
        if (o instanceof ContentIdentifier) {
            return this == o || equals((ContentIdentifier) o);
        }
        return false;
    }

    public boolean equals(ContentIdentifier id) {
        if (id == null) {
            return false;
        }
        if (this == id) {
            return true;
        }
        return id.mId == this.mId && id.mDomain == this.mDomain;
    }

    @Override // java.lang.Comparable
    public int compareTo(ContentIdentifier obj) {
        return Long.valueOf(this.mId).compareTo(Long.valueOf(obj.mId));
    }
}
