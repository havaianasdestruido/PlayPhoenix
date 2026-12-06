package com.google.android.music.cloudclient;

import repackaged.com.google.api.client.json.GenericJson;
import repackaged.com.google.api.client.util.Key;

/* loaded from: classes.dex */
public class EntitlementStatusJson extends GenericJson {
    @Key("nautilusAccess")
    private int mNautilusServiceStatus;
    @Key("partridgeManagement")
    private int mPartridgeManagementStatus;
    @Key("partridgeAccess")
    private int mPartridgeServiceStatus;
    @Key("purchaseAccess")
    private int mPurchaseServiceStatus;
    @Key("uploadAccess")
    private int mUploadServiceStatus;
    @Key("wsAccess")
    private int mWoodstockServiceStatus;

    public static boolean isEnabledAndAvailable(int value) {
        return value == 4;
    }

    public static boolean isEnabled(int value) {
        return value == 3 || value == 4;
    }

    public static boolean isAvailable(int value) {
        return value == 2 || value == 4;
    }

    public EntitlementStatusJson() {
    }

    public EntitlementStatusJson(int woodstockServiceStatus, int purchaseServiceStatus, int uploadServiceStatus, int nautilusServiceStatus, int partridgeServiceStatus, int partridgeManagementStatus) {
        this.mWoodstockServiceStatus = woodstockServiceStatus;
        this.mPurchaseServiceStatus = purchaseServiceStatus;
        this.mUploadServiceStatus = uploadServiceStatus;
        this.mNautilusServiceStatus = nautilusServiceStatus;
        this.mPartridgeServiceStatus = partridgeServiceStatus;
        this.mPartridgeManagementStatus = partridgeManagementStatus;
    }

    public boolean isValidMusicAccount() {
        return this.mWoodstockServiceStatus > 1 || this.mPurchaseServiceStatus > 1 || this.mUploadServiceStatus > 1 || this.mNautilusServiceStatus > 1;
    }

    public boolean isSignedUpForNautilus() {
        return isEnabled(this.mNautilusServiceStatus);
    }

    public boolean isNautilusEnabledAndAvailable() {
        return isEnabledAndAvailable(this.mNautilusServiceStatus);
    }

    public boolean isSignedUpForLocker() {
        return isEnabled(this.mPurchaseServiceStatus) && isEnabled(this.mUploadServiceStatus);
    }

    public boolean isNautilusUpsellAvailable() {
        return isAvailable(this.mNautilusServiceStatus) || isAvailable(this.mPartridgeManagementStatus);
    }

    public boolean isWoodstockAvailable() {
        return this.mWoodstockServiceStatus > 1;
    }
}
