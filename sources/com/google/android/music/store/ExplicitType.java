package com.google.android.music.store;

/* loaded from: classes2.dex */
public enum ExplicitType {
    UNKNOWN(0, 0, 0, 0),
    EXPLICIT(1, 1, 1, 2),
    EDITED(3, 3, 3, 0),
    CLEAN(2, 2, 2, 0);
    
    private final int mCloudType;
    private final int mContentType;
    private final int mInnerjamType;
    private final int mSchemaType;

    ExplicitType(int contentType, int schemaType, int cloudType, int innerjamType) {
        this.mContentType = contentType;
        this.mSchemaType = schemaType;
        this.mCloudType = cloudType;
        this.mInnerjamType = innerjamType;
    }

    public static ExplicitType fromSchemaType(int schemaType) {
        if (schemaType != 1) {
            if (schemaType != 2) {
                if (schemaType == 3) {
                    return EDITED;
                }
                return UNKNOWN;
            }
            return CLEAN;
        }
        return EXPLICIT;
    }

    public static ExplicitType fromCloudType(int cloudType) {
        if (cloudType != 1) {
            if (cloudType != 2) {
                if (cloudType == 3) {
                    return EDITED;
                }
                return UNKNOWN;
            }
            return CLEAN;
        }
        return EXPLICIT;
    }

    public static ExplicitType fromContentType(int contentType) {
        if (contentType != 1) {
            if (contentType != 2) {
                if (contentType == 3) {
                    return EDITED;
                }
                return UNKNOWN;
            }
            return CLEAN;
        }
        return EXPLICIT;
    }

    public static ExplicitType fromInnerjam(int ijExplicitType) {
        if (ijExplicitType == 2) {
            return EXPLICIT;
        }
        return UNKNOWN;
    }

    public int getContentType() {
        return this.mContentType;
    }

    public int getSchemaType() {
        return this.mSchemaType;
    }

    public int getCloudType() {
        return this.mCloudType;
    }
}
