package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.InstallDetails;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import com.google.play.gateway.adapter.phonesky.proto.PhoneskyAppEditorialSynopsis;
import com.google.play.gateway.adapter.phonesky.proto.PhoneskyAppHistoricalVersionInfo;
import com.google.play.gateway.adapter.phonesky.proto.PhoneskyInAppUpdateMetadata;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Parser;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.wireless.android.finsky.dfe.PurchasableSubscription;
import com.google.wireless.android.finsky.dfe.apps.proto2api.AppBundleModule;
import com.google.wireless.android.finsky.dfe.apps.proto2api.CertificateSet;
import com.google.wireless.android.finsky.dfe.apps.proto2api.EarlyAccess;
import com.google.wireless.android.finsky.dfe.apps.proto2api.FileMetadata;
import com.google.wireless.android.finsky.dfe.apps.proto2api.InAppProductModule;
import com.google.wireless.android.finsky.dfe.apps.proto2api.PlayPassMetadata;
import com.google.wireless.android.finsky.dfe.apps.proto2api.PreregistrationRewards;
import com.google.wireless.android.finsky.dfe.apps.proto2api.TestingProgram;
import com.google.wireless.android.finsky.dfe.apps.proto2api.UserSpecificData;
import com.google.wireless.android.vending.common.proto2api.SharedProtos;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AppDetails extends ExtendableMessageNano<AppDetails> {
    public com.google.wireless.android.finsky.dfe.PurchasableSubscription[] androidTvPurchasableSubscription;

    public java.lang.String appCategory_;

    public java.lang.String appType_;

    public com.google.android.finsky.protos.nano.AppsEditorialContent appsEditorialContent;

    public java.lang.String[] autoAcquireFreeAppIfHigherVersionAvailableTag;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.AppBundleModule[] bundleModule;

    public java.lang.String[] certificateHash;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.CertificateSet[] certificateSet;

    public java.lang.String developerAddress_;

    public java.lang.String developerEmail_;

    public java.lang.String developerName_;

    public com.google.android.finsky.protos.nano.Link developerPageLink;

    public java.lang.String developerWebsite_;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.EarlyAccess earlyAccess;

    public com.google.play.gateway.adapter.phonesky.proto.PhoneskyAppEditorialSynopsis.AppEditorialSynopsis editorialSynopsis;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.FileMetadata[] file;

    public com.google.play.gateway.adapter.phonesky.proto.PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo historicalVersion;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.InAppProductModule inAppProductModule;

    public com.google.play.gateway.adapter.phonesky.proto.PhoneskyInAppUpdateMetadata.InAppUpdateMetadata inAppUpdateMetadata;

    public com.google.wireless.android.finsky.proto2api.InstallDetails installDetails;

    public java.lang.Integer installLocation_;

    public java.lang.String installNotes_;

    public java.lang.String instantDefaultUrl_;

    public java.lang.String numDownloads_;

    public java.lang.String packageName_;

    public java.lang.String[] permission;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.PlayPassMetadata playPassMetadata;

    public java.lang.String preregistrationPromoCode_;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.PreregistrationRewards preregistrationRewards;

    public java.lang.String purchasableSubscriptionsUrl_;

    public java.lang.String recentChangesHtml_;

    public com.google.wireless.android.vending.common.proto2api.SharedProtos.SharedEnums.TrackId[] restrictedApkTrackId;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.TestingProgram testingProgram;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public java.lang.String uploadDate_;

    public com.google.wireless.android.finsky.dfe.apps.proto2api.UserSpecificData userSpecificData;

    public java.lang.String versionString_;






    public int bitField0_;


    public int cachedSize;



    public int contentRating_;

    public boolean declaresIab_;








    public boolean everExternallyHosted_;

    public boolean externallyHosted_;


    public boolean gamepadRequired_;







    public long installationSize_;

    public byte[] instantAppLaunchKey_;











    public long roundedDownloadCount_;

    public int targetSdkVersion_;





    public boolean variesByAccount_;

    public int versionCode_;





    public AppDetails() {
        clear();
    }

    public AppDetails clear() {
        this.bitField0_ = 0;
        this.developerName_ = "";
        this.versionCode_ = 0;
        this.versionString_ = "";
        this.contentRating_ = 0;
        this.installationSize_ = 0L;
        this.permission = WireFormatNano.EMPTY_STRING_ARRAY;
        this.developerEmail_ = "";
        this.developerWebsite_ = "";
        this.developerAddress_ = "";
        this.developerPageLink = null;
        this.numDownloads_ = "";
        this.roundedDownloadCount_ = 0L;
        this.packageName_ = "";
        this.recentChangesHtml_ = "";
        this.uploadDate_ = "";
        this.file = new FileMetadata[0];
        this.appType_ = "";
        this.appCategory_ = "";
        this.certificateSet = new CertificateSet[0];
        this.certificateHash = WireFormatNano.EMPTY_STRING_ARRAY;
        this.variesByAccount_ = true;
        this.autoAcquireFreeAppIfHigherVersionAvailableTag = WireFormatNano.EMPTY_STRING_ARRAY;
        this.declaresIab_ = false;
        this.gamepadRequired_ = false;
        this.externallyHosted_ = false;
        this.everExternallyHosted_ = false;
        this.installNotes_ = "";
        this.installLocation_ = SharedProtos.SharedEnums.ApkInstallLocation.UNKNOWN_INSTALL_LOCATION == null ? null : Integer.valueOf(SharedProtos.SharedEnums.ApkInstallLocation.UNKNOWN_INSTALL_LOCATION.getNumber());
        this.targetSdkVersion_ = 0;
        this.preregistrationPromoCode_ = "";
        this.installDetails = null;
        this.testingProgram = null;
        this.earlyAccess = null;
        this.userSpecificData = null;
        this.preregistrationRewards = null;
        this.appsEditorialContent = null;
        this.instantDefaultUrl_ = "";
        this.instantAppLaunchKey_ = WireFormatNano.EMPTY_BYTES;
        this.restrictedApkTrackId = new SharedProtos.SharedEnums.TrackId[0];
        this.bundleModule = new AppBundleModule[0];
        this.purchasableSubscriptionsUrl_ = "";
        this.inAppProductModule = null;
        this.playPassMetadata = null;
        this.androidTvPurchasableSubscription = new PurchasableSubscription[0];
        this.historicalVersion = null;
        this.editorialSynopsis = null;
        this.inAppUpdateMetadata = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof AppDetails) {
            AppDetails appDetails = (AppDetails) o;
            if ((this.bitField0_ & 1) == (appDetails.bitField0_ & 1) && this.developerName_.equals(appDetails.developerName_)) {
                int i = this.bitField0_;
                int i2 = i & 2;
                int i3 = appDetails.bitField0_;
                if (i2 == (i3 & 2) && this.versionCode_ == appDetails.versionCode_ && (i & 4) == (i3 & 4) && this.versionString_.equals(appDetails.versionString_)) {
                    int i4 = this.bitField0_;
                    int i5 = i4 & 8;
                    int i6 = appDetails.bitField0_;
                    if (i5 == (i6 & 8) && this.contentRating_ == appDetails.contentRating_ && (i4 & 16) == (i6 & 16) && this.installationSize_ == appDetails.installationSize_ && InternalNano.equals(this.permission, appDetails.permission) && (this.bitField0_ & 32) == (appDetails.bitField0_ & 32) && this.developerEmail_.equals(appDetails.developerEmail_) && (this.bitField0_ & 64) == (appDetails.bitField0_ & 64) && this.developerWebsite_.equals(appDetails.developerWebsite_) && (this.bitField0_ & 128) == (appDetails.bitField0_ & 128) && this.developerAddress_.equals(appDetails.developerAddress_)) {
                        Link link = this.developerPageLink;
                        if (link == null) {
                            if (appDetails.developerPageLink != null) {
                                return false;
                            }
                        } else if (!link.equals(appDetails.developerPageLink)) {
                            return false;
                        }
                        if ((this.bitField0_ & 256) == (appDetails.bitField0_ & 256) && this.numDownloads_.equals(appDetails.numDownloads_)) {
                            int i7 = this.bitField0_;
                            int i8 = i7 & NotificationCompat.FLAG_GROUP_SUMMARY;
                            int i9 = appDetails.bitField0_;
                            if (i8 == (i9 & NotificationCompat.FLAG_GROUP_SUMMARY) && this.roundedDownloadCount_ == appDetails.roundedDownloadCount_ && (i7 & 1024) == (i9 & 1024) && this.packageName_.equals(appDetails.packageName_) && (this.bitField0_ & 2048) == (appDetails.bitField0_ & 2048) && this.recentChangesHtml_.equals(appDetails.recentChangesHtml_) && (this.bitField0_ & 4096) == (appDetails.bitField0_ & 4096) && this.uploadDate_.equals(appDetails.uploadDate_) && InternalNano.equals(this.file, appDetails.file) && (this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) == (appDetails.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) && this.appType_.equals(appDetails.appType_) && (this.bitField0_ & 16384) == (appDetails.bitField0_ & 16384) && this.appCategory_.equals(appDetails.appCategory_) && InternalNano.equals(this.certificateSet, appDetails.certificateSet) && InternalNano.equals(this.certificateHash, appDetails.certificateHash) && (this.bitField0_ & 32768) == (32768 & appDetails.bitField0_) && this.variesByAccount_ == appDetails.variesByAccount_ && InternalNano.equals(this.autoAcquireFreeAppIfHigherVersionAvailableTag, appDetails.autoAcquireFreeAppIfHigherVersionAvailableTag)) {
                                int i10 = this.bitField0_;
                                int i11 = i10 & 65536;
                                int i12 = appDetails.bitField0_;
                                if (i11 == (65536 & i12) && this.declaresIab_ == appDetails.declaresIab_ && (i10 & 131072) == (131072 & i12) && this.gamepadRequired_ == appDetails.gamepadRequired_ && (i10 & 262144) == (262144 & i12) && this.externallyHosted_ == appDetails.externallyHosted_ && (i10 & 524288) == (524288 & i12) && this.everExternallyHosted_ == appDetails.everExternallyHosted_ && (i10 & 1048576) == (1048576 & i12) && this.installNotes_.equals(appDetails.installNotes_)) {
                                    int i13 = this.bitField0_;
                                    int i14 = 2097152 & i13;
                                    int i15 = appDetails.bitField0_;
                                    if (i14 == (2097152 & i15) && this.installLocation_ == appDetails.installLocation_ && (4194304 & i13) == (4194304 & i15) && this.targetSdkVersion_ == appDetails.targetSdkVersion_ && (i13 & 8388608) == (8388608 & i15) && this.preregistrationPromoCode_.equals(appDetails.preregistrationPromoCode_)) {
                                        InstallDetails installDetails = this.installDetails;
                                        if (installDetails == null) {
                                            if (appDetails.installDetails != null) {
                                                return false;
                                            }
                                        } else if (!installDetails.equals(appDetails.installDetails)) {
                                            return false;
                                        }
                                        TestingProgram testingProgram = this.testingProgram;
                                        if (testingProgram == null) {
                                            if (appDetails.testingProgram != null) {
                                                return false;
                                            }
                                        } else if (!testingProgram.equals(appDetails.testingProgram)) {
                                            return false;
                                        }
                                        EarlyAccess earlyAccess = this.earlyAccess;
                                        if (earlyAccess == null) {
                                            if (appDetails.earlyAccess != null) {
                                                return false;
                                            }
                                        } else if (!earlyAccess.equals(appDetails.earlyAccess)) {
                                            return false;
                                        }
                                        UserSpecificData userSpecificData = this.userSpecificData;
                                        if (userSpecificData == null) {
                                            if (appDetails.userSpecificData != null) {
                                                return false;
                                            }
                                        } else if (!userSpecificData.equals(appDetails.userSpecificData)) {
                                            return false;
                                        }
                                        PreregistrationRewards preregistrationRewards = this.preregistrationRewards;
                                        if (preregistrationRewards == null) {
                                            if (appDetails.preregistrationRewards != null) {
                                                return false;
                                            }
                                        } else if (!preregistrationRewards.equals(appDetails.preregistrationRewards)) {
                                            return false;
                                        }
                                        AppsEditorialContent appsEditorialContent = this.appsEditorialContent;
                                        if (appsEditorialContent == null) {
                                            if (appDetails.appsEditorialContent != null) {
                                                return false;
                                            }
                                        } else if (!appsEditorialContent.equals(appDetails.appsEditorialContent)) {
                                            return false;
                                        }
                                        if ((this.bitField0_ & 16777216) == (appDetails.bitField0_ & 16777216) && this.instantDefaultUrl_.equals(appDetails.instantDefaultUrl_) && (this.bitField0_ & 33554432) == (appDetails.bitField0_ & 33554432) && Arrays.equals(this.instantAppLaunchKey_, appDetails.instantAppLaunchKey_) && InternalNano.equals(this.restrictedApkTrackId, appDetails.restrictedApkTrackId) && InternalNano.equals(this.bundleModule, appDetails.bundleModule) && (this.bitField0_ & 67108864) == (appDetails.bitField0_ & 67108864) && this.purchasableSubscriptionsUrl_.equals(appDetails.purchasableSubscriptionsUrl_)) {
                                            InAppProductModule inAppProductModule = this.inAppProductModule;
                                            if (inAppProductModule == null) {
                                                if (appDetails.inAppProductModule != null) {
                                                    return false;
                                                }
                                            } else if (!inAppProductModule.equals(appDetails.inAppProductModule)) {
                                                return false;
                                            }
                                            PlayPassMetadata playPassMetadata = this.playPassMetadata;
                                            if (playPassMetadata == null) {
                                                if (appDetails.playPassMetadata != null) {
                                                    return false;
                                                }
                                            } else if (!playPassMetadata.equals(appDetails.playPassMetadata)) {
                                                return false;
                                            }
                                            if (InternalNano.equals(this.androidTvPurchasableSubscription, appDetails.androidTvPurchasableSubscription)) {
                                                PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo appHistoricalVersionInfo = this.historicalVersion;
                                                if (appHistoricalVersionInfo == null) {
                                                    if (appDetails.historicalVersion != null) {
                                                        return false;
                                                    }
                                                } else if (!appHistoricalVersionInfo.equals(appDetails.historicalVersion)) {
                                                    return false;
                                                }
                                                PhoneskyAppEditorialSynopsis.AppEditorialSynopsis appEditorialSynopsis = this.editorialSynopsis;
                                                if (appEditorialSynopsis == null) {
                                                    if (appDetails.editorialSynopsis != null) {
                                                        return false;
                                                    }
                                                } else if (!appEditorialSynopsis.equals(appDetails.editorialSynopsis)) {
                                                    return false;
                                                }
                                                PhoneskyInAppUpdateMetadata.InAppUpdateMetadata inAppUpdateMetadata = this.inAppUpdateMetadata;
                                                if (inAppUpdateMetadata == null) {
                                                    if (appDetails.inAppUpdateMetadata != null) {
                                                        return false;
                                                    }
                                                } else if (!inAppUpdateMetadata.equals(appDetails.inAppUpdateMetadata)) {
                                                    return false;
                                                }
                                                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                                    return appDetails.unknownFieldData == null || appDetails.unknownFieldData.isEmpty();
                                                }
                                                return this.unknownFieldData.equals(appDetails.unknownFieldData);
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.installationSize_;
        int hashCode = ((((((((((((((((((527 + getClass().getName().hashCode()) * 31) + this.developerName_.hashCode()) * 31) + this.versionCode_) * 31) + this.versionString_.hashCode()) * 31) + this.contentRating_) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + InternalNano.hashCode(this.permission)) * 31) + this.developerEmail_.hashCode()) * 31) + this.developerWebsite_.hashCode()) * 31) + this.developerAddress_.hashCode();
        Link link = this.developerPageLink;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (link == null ? 0 : link.hashCode());
        long j2 = this.roundedDownloadCount_;
        int hashCode3 = (((((((((((((((((((((((((((((((((hashCode2 * 31) + this.numDownloads_.hashCode()) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.packageName_.hashCode()) * 31) + this.recentChangesHtml_.hashCode()) * 31) + this.uploadDate_.hashCode()) * 31) + InternalNano.hashCode(this.file)) * 31) + this.appType_.hashCode()) * 31) + this.appCategory_.hashCode()) * 31) + InternalNano.hashCode(this.certificateSet)) * 31) + InternalNano.hashCode(this.certificateHash)) * 31) + (this.variesByAccount_ ? 1231 : 1237)) * 31) + InternalNano.hashCode(this.autoAcquireFreeAppIfHigherVersionAvailableTag)) * 31) + (this.declaresIab_ ? 1231 : 1237)) * 31) + (this.gamepadRequired_ ? 1231 : 1237)) * 31) + (this.externallyHosted_ ? 1231 : 1237)) * 31) + (this.everExternallyHosted_ ? 1231 : 1237)) * 31) + this.installNotes_.hashCode();
        Integer num = this.installLocation_;
        if (num != null) {
            hashCode3 = (hashCode3 * 31) + num.intValue();
        }
        int hashCode4 = (((hashCode3 * 31) + this.targetSdkVersion_) * 31) + this.preregistrationPromoCode_.hashCode();
        InstallDetails installDetails = this.installDetails;
        int hashCode5 = (hashCode4 * 31) + (installDetails == null ? 0 : installDetails.hashCode());
        TestingProgram testingProgram = this.testingProgram;
        int hashCode6 = (hashCode5 * 31) + (testingProgram == null ? 0 : testingProgram.hashCode());
        EarlyAccess earlyAccess = this.earlyAccess;
        int hashCode7 = (hashCode6 * 31) + (earlyAccess == null ? 0 : earlyAccess.hashCode());
        UserSpecificData userSpecificData = this.userSpecificData;
        int hashCode8 = (hashCode7 * 31) + (userSpecificData == null ? 0 : userSpecificData.hashCode());
        PreregistrationRewards preregistrationRewards = this.preregistrationRewards;
        int hashCode9 = (hashCode8 * 31) + (preregistrationRewards == null ? 0 : preregistrationRewards.hashCode());
        AppsEditorialContent appsEditorialContent = this.appsEditorialContent;
        int hashCode10 = (((((((((((hashCode9 * 31) + (appsEditorialContent == null ? 0 : appsEditorialContent.hashCode())) * 31) + this.instantDefaultUrl_.hashCode()) * 31) + Arrays.hashCode(this.instantAppLaunchKey_)) * 31) + InternalNano.hashCode(this.restrictedApkTrackId)) * 31) + InternalNano.hashCode(this.bundleModule)) * 31) + this.purchasableSubscriptionsUrl_.hashCode();
        InAppProductModule inAppProductModule = this.inAppProductModule;
        int hashCode11 = (hashCode10 * 31) + (inAppProductModule == null ? 0 : inAppProductModule.hashCode());
        PlayPassMetadata playPassMetadata = this.playPassMetadata;
        int hashCode12 = (((hashCode11 * 31) + (playPassMetadata == null ? 0 : playPassMetadata.hashCode())) * 31) + InternalNano.hashCode(this.androidTvPurchasableSubscription);
        PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo appHistoricalVersionInfo = this.historicalVersion;
        int hashCode13 = (hashCode12 * 31) + (appHistoricalVersionInfo == null ? 0 : appHistoricalVersionInfo.hashCode());
        PhoneskyAppEditorialSynopsis.AppEditorialSynopsis appEditorialSynopsis = this.editorialSynopsis;
        int hashCode14 = (hashCode13 * 31) + (appEditorialSynopsis == null ? 0 : appEditorialSynopsis.hashCode());
        PhoneskyInAppUpdateMetadata.InAppUpdateMetadata inAppUpdateMetadata = this.inAppUpdateMetadata;
        int hashCode15 = ((hashCode14 * 31) + (inAppUpdateMetadata == null ? 0 : inAppUpdateMetadata.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode15 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.developerName_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeInt32(3, this.versionCode_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(4, this.versionString_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeInt32(8, this.contentRating_);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeInt64(9, this.installationSize_);
        }
        String[] strArr = this.permission;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.permission;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    output.writeString(10, str);
                }
                i2++;
            }
        }
        if ((this.bitField0_ & 32) != 0) {
            output.writeString(11, this.developerEmail_);
        }
        if ((this.bitField0_ & 64) != 0) {
            output.writeString(12, this.developerWebsite_);
        }
        if ((this.bitField0_ & 256) != 0) {
            output.writeString(13, this.numDownloads_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            output.writeString(14, this.packageName_);
        }
        if ((this.bitField0_ & 2048) != 0) {
            output.writeString(15, this.recentChangesHtml_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            output.writeString(16, this.uploadDate_);
        }
        FileMetadata[] fileMetadataArr = this.file;
        if (fileMetadataArr != null && fileMetadataArr.length > 0) {
            int i3 = 0;
            while (true) {
                FileMetadata[] fileMetadataArr2 = this.file;
                if (i3 >= fileMetadataArr2.length) {
                    break;
                }
                FileMetadata fileMetadata = fileMetadataArr2[i3];
                if (fileMetadata != null) {
                    output.writeMessageLite(17, fileMetadata);
                }
                i3++;
            }
        }
        if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
            output.writeString(18, this.appType_);
        }
        String[] strArr3 = this.certificateHash;
        if (strArr3 != null && strArr3.length > 0) {
            int i4 = 0;
            while (true) {
                String[] strArr4 = this.certificateHash;
                if (i4 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i4];
                if (str2 != null) {
                    output.writeString(19, str2);
                }
                i4++;
            }
        }
        if ((this.bitField0_ & 32768) != 0) {
            output.writeBool(21, this.variesByAccount_);
        }
        CertificateSet[] certificateSetArr = this.certificateSet;
        if (certificateSetArr != null && certificateSetArr.length > 0) {
            int i5 = 0;
            while (true) {
                CertificateSet[] certificateSetArr2 = this.certificateSet;
                if (i5 >= certificateSetArr2.length) {
                    break;
                }
                CertificateSet certificateSet = certificateSetArr2[i5];
                if (certificateSet != null) {
                    output.writeMessageLite(22, certificateSet);
                }
                i5++;
            }
        }
        String[] strArr5 = this.autoAcquireFreeAppIfHigherVersionAvailableTag;
        if (strArr5 != null && strArr5.length > 0) {
            int i6 = 0;
            while (true) {
                String[] strArr6 = this.autoAcquireFreeAppIfHigherVersionAvailableTag;
                if (i6 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i6];
                if (str3 != null) {
                    output.writeString(23, str3);
                }
                i6++;
            }
        }
        if ((this.bitField0_ & 65536) != 0) {
            output.writeBool(24, this.declaresIab_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            output.writeBool(26, this.gamepadRequired_);
        }
        if ((this.bitField0_ & 262144) != 0) {
            output.writeBool(27, this.externallyHosted_);
        }
        if ((this.bitField0_ & 524288) != 0) {
            output.writeBool(28, this.everExternallyHosted_);
        }
        if ((this.bitField0_ & 1048576) != 0) {
            output.writeString(30, this.installNotes_);
        }
        if ((this.bitField0_ & 2097152) != 0 && (num = this.installLocation_) != null) {
            output.writeInt32(31, num.intValue());
        }
        if ((this.bitField0_ & 4194304) != 0) {
            output.writeInt32(32, this.targetSdkVersion_);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            output.writeString(33, this.preregistrationPromoCode_);
        }
        InstallDetails installDetails = this.installDetails;
        if (installDetails != null) {
            output.writeMessageLite(34, installDetails);
        }
        TestingProgram testingProgram = this.testingProgram;
        if (testingProgram != null) {
            output.writeMessageLite(35, testingProgram);
        }
        EarlyAccess earlyAccess = this.earlyAccess;
        if (earlyAccess != null) {
            output.writeMessageLite(36, earlyAccess);
        }
        UserSpecificData userSpecificData = this.userSpecificData;
        if (userSpecificData != null) {
            output.writeMessageLite(37, userSpecificData);
        }
        SharedProtos.SharedEnums.TrackId[] trackIdArr = this.restrictedApkTrackId;
        if (trackIdArr != null && trackIdArr.length > 0) {
            int i7 = 0;
            while (true) {
                SharedProtos.SharedEnums.TrackId[] trackIdArr2 = this.restrictedApkTrackId;
                if (i7 >= trackIdArr2.length) {
                    break;
                }
                if (trackIdArr2[i7] != null) {
                    output.writeInt32(38, trackIdArr2[i7].getNumber());
                }
                i7++;
            }
        }
        PreregistrationRewards preregistrationRewards = this.preregistrationRewards;
        if (preregistrationRewards != null) {
            output.writeMessageLite(40, preregistrationRewards);
        }
        AppsEditorialContent appsEditorialContent = this.appsEditorialContent;
        if (appsEditorialContent != null) {
            output.writeMessage(41, appsEditorialContent);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            output.writeString(43, this.instantDefaultUrl_);
        }
        if ((this.bitField0_ & 128) != 0) {
            output.writeString(45, this.developerAddress_);
        }
        Link link = this.developerPageLink;
        if (link != null) {
            output.writeMessage(46, link);
        }
        AppBundleModule[] appBundleModuleArr = this.bundleModule;
        if (appBundleModuleArr != null && appBundleModuleArr.length > 0) {
            int i8 = 0;
            while (true) {
                AppBundleModule[] appBundleModuleArr2 = this.bundleModule;
                if (i8 >= appBundleModuleArr2.length) {
                    break;
                }
                AppBundleModule appBundleModule = appBundleModuleArr2[i8];
                if (appBundleModule != null) {
                    output.writeMessageLite(47, appBundleModule);
                }
                i8++;
            }
        }
        if ((this.bitField0_ & 16384) != 0) {
            output.writeString(48, this.appCategory_);
        }
        if ((this.bitField0_ & 67108864) != 0) {
            output.writeString(49, this.purchasableSubscriptionsUrl_);
        }
        InAppProductModule inAppProductModule = this.inAppProductModule;
        if (inAppProductModule != null) {
            output.writeMessageLite(50, inAppProductModule);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            output.writeBytes(51, this.instantAppLaunchKey_);
        }
        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            output.writeInt64(53, this.roundedDownloadCount_);
        }
        PlayPassMetadata playPassMetadata = this.playPassMetadata;
        if (playPassMetadata != null) {
            output.writeMessageLite(54, playPassMetadata);
        }
        PurchasableSubscription[] purchasableSubscriptionArr = this.androidTvPurchasableSubscription;
        if (purchasableSubscriptionArr != null && purchasableSubscriptionArr.length > 0) {
            while (true) {
                PurchasableSubscription[] purchasableSubscriptionArr2 = this.androidTvPurchasableSubscription;
                if (i >= purchasableSubscriptionArr2.length) {
                    break;
                }
                PurchasableSubscription purchasableSubscription = purchasableSubscriptionArr2[i];
                if (purchasableSubscription != null) {
                    output.writeMessageLite(55, purchasableSubscription);
                }
                i++;
            }
        }
        PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo appHistoricalVersionInfo = this.historicalVersion;
        if (appHistoricalVersionInfo != null) {
            output.writeMessageLite(56, appHistoricalVersionInfo);
        }
        PhoneskyAppEditorialSynopsis.AppEditorialSynopsis appEditorialSynopsis = this.editorialSynopsis;
        if (appEditorialSynopsis != null) {
            output.writeMessageLite(57, appEditorialSynopsis);
        }
        PhoneskyInAppUpdateMetadata.InAppUpdateMetadata inAppUpdateMetadata = this.inAppUpdateMetadata;
        if (inAppUpdateMetadata != null) {
            output.writeMessageLite(58, inAppUpdateMetadata);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.developerName_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, this.versionCode_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.versionString_);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, this.contentRating_);
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(9, this.installationSize_);
        }
        String[] strArr = this.permission;
        int i = 0;
        if (strArr != null && strArr.length > 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.permission;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i2];
                if (str != null) {
                    i4++;
                    i3 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                }
                i2++;
            }
            computeSerializedSize = computeSerializedSize + i3 + (i4 * 1);
        }
        if ((this.bitField0_ & 32) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(11, this.developerEmail_);
        }
        if ((this.bitField0_ & 64) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(12, this.developerWebsite_);
        }
        if ((this.bitField0_ & 256) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(13, this.numDownloads_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(14, this.packageName_);
        }
        if ((this.bitField0_ & 2048) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(15, this.recentChangesHtml_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(16, this.uploadDate_);
        }
        FileMetadata[] fileMetadataArr = this.file;
        if (fileMetadataArr != null && fileMetadataArr.length > 0) {
            int i5 = computeSerializedSize;
            int i6 = 0;
            while (true) {
                FileMetadata[] fileMetadataArr2 = this.file;
                if (i6 >= fileMetadataArr2.length) {
                    break;
                }
                FileMetadata fileMetadata = fileMetadataArr2[i6];
                if (fileMetadata != null) {
                    i5 += CodedOutputStream.computeMessageSize(17, fileMetadata);
                }
                i6++;
            }
            computeSerializedSize = i5;
        }
        if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(18, this.appType_);
        }
        String[] strArr3 = this.certificateHash;
        if (strArr3 != null && strArr3.length > 0) {
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                String[] strArr4 = this.certificateHash;
                if (i7 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i7];
                if (str2 != null) {
                    i9++;
                    i8 += CodedOutputByteBufferNano.computeStringSizeNoTag(str2);
                }
                i7++;
            }
            computeSerializedSize = computeSerializedSize + i8 + (i9 * 2);
        }
        if ((this.bitField0_ & 32768) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(21, this.variesByAccount_);
        }
        CertificateSet[] certificateSetArr = this.certificateSet;
        if (certificateSetArr != null && certificateSetArr.length > 0) {
            int i10 = computeSerializedSize;
            int i11 = 0;
            while (true) {
                CertificateSet[] certificateSetArr2 = this.certificateSet;
                if (i11 >= certificateSetArr2.length) {
                    break;
                }
                CertificateSet certificateSet = certificateSetArr2[i11];
                if (certificateSet != null) {
                    i10 += CodedOutputStream.computeMessageSize(22, certificateSet);
                }
                i11++;
            }
            computeSerializedSize = i10;
        }
        String[] strArr5 = this.autoAcquireFreeAppIfHigherVersionAvailableTag;
        if (strArr5 != null && strArr5.length > 0) {
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            while (true) {
                String[] strArr6 = this.autoAcquireFreeAppIfHigherVersionAvailableTag;
                if (i12 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i12];
                if (str3 != null) {
                    i14++;
                    i13 += CodedOutputByteBufferNano.computeStringSizeNoTag(str3);
                }
                i12++;
            }
            computeSerializedSize = computeSerializedSize + i13 + (i14 * 2);
        }
        if ((this.bitField0_ & 65536) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(24, this.declaresIab_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(26, this.gamepadRequired_);
        }
        if ((this.bitField0_ & 262144) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(27, this.externallyHosted_);
        }
        if ((this.bitField0_ & 524288) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(28, this.everExternallyHosted_);
        }
        if ((this.bitField0_ & 1048576) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(30, this.installNotes_);
        }
        if ((this.bitField0_ & 2097152) != 0 && (num = this.installLocation_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(31, num.intValue());
        }
        if ((this.bitField0_ & 4194304) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(32, this.targetSdkVersion_);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(33, this.preregistrationPromoCode_);
        }
        InstallDetails installDetails = this.installDetails;
        if (installDetails != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(34, installDetails);
        }
        TestingProgram testingProgram = this.testingProgram;
        if (testingProgram != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(35, testingProgram);
        }
        EarlyAccess earlyAccess = this.earlyAccess;
        if (earlyAccess != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(36, earlyAccess);
        }
        UserSpecificData userSpecificData = this.userSpecificData;
        if (userSpecificData != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(37, userSpecificData);
        }
        SharedProtos.SharedEnums.TrackId[] trackIdArr = this.restrictedApkTrackId;
        if (trackIdArr != null && trackIdArr.length > 0) {
            int i15 = 0;
            int i16 = 0;
            while (true) {
                SharedProtos.SharedEnums.TrackId[] trackIdArr2 = this.restrictedApkTrackId;
                if (i15 >= trackIdArr2.length) {
                    break;
                }
                SharedProtos.SharedEnums.TrackId trackId = trackIdArr2[i15];
                if (trackId != null) {
                    i16 += CodedOutputByteBufferNano.computeInt32SizeNoTag(trackId.getNumber());
                }
                i15++;
            }
            int i17 = computeSerializedSize + i16;
            int i18 = 0;
            while (true) {
                SharedProtos.SharedEnums.TrackId[] trackIdArr3 = this.restrictedApkTrackId;
                if (i18 >= trackIdArr3.length) {
                    break;
                }
                if (trackIdArr3[i18] != null) {
                    i17 += 2;
                }
                i18++;
            }
            computeSerializedSize = i17;
        }
        PreregistrationRewards preregistrationRewards = this.preregistrationRewards;
        if (preregistrationRewards != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(40, preregistrationRewards);
        }
        AppsEditorialContent appsEditorialContent = this.appsEditorialContent;
        if (appsEditorialContent != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(41, appsEditorialContent);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(43, this.instantDefaultUrl_);
        }
        if ((this.bitField0_ & 128) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(45, this.developerAddress_);
        }
        Link link = this.developerPageLink;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(46, link);
        }
        AppBundleModule[] appBundleModuleArr = this.bundleModule;
        if (appBundleModuleArr != null && appBundleModuleArr.length > 0) {
            int i19 = computeSerializedSize;
            int i20 = 0;
            while (true) {
                AppBundleModule[] appBundleModuleArr2 = this.bundleModule;
                if (i20 >= appBundleModuleArr2.length) {
                    break;
                }
                AppBundleModule appBundleModule = appBundleModuleArr2[i20];
                if (appBundleModule != null) {
                    i19 += CodedOutputStream.computeMessageSize(47, appBundleModule);
                }
                i20++;
            }
            computeSerializedSize = i19;
        }
        if ((this.bitField0_ & 16384) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(48, this.appCategory_);
        }
        if ((this.bitField0_ & 67108864) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(49, this.purchasableSubscriptionsUrl_);
        }
        InAppProductModule inAppProductModule = this.inAppProductModule;
        if (inAppProductModule != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(50, inAppProductModule);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(51, this.instantAppLaunchKey_);
        }
        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(53, this.roundedDownloadCount_);
        }
        PlayPassMetadata playPassMetadata = this.playPassMetadata;
        if (playPassMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(54, playPassMetadata);
        }
        PurchasableSubscription[] purchasableSubscriptionArr = this.androidTvPurchasableSubscription;
        if (purchasableSubscriptionArr != null && purchasableSubscriptionArr.length > 0) {
            while (true) {
                PurchasableSubscription[] purchasableSubscriptionArr2 = this.androidTvPurchasableSubscription;
                if (i >= purchasableSubscriptionArr2.length) {
                    break;
                }
                PurchasableSubscription purchasableSubscription = purchasableSubscriptionArr2[i];
                if (purchasableSubscription != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(55, purchasableSubscription);
                }
                i++;
            }
        }
        PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo appHistoricalVersionInfo = this.historicalVersion;
        if (appHistoricalVersionInfo != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(56, appHistoricalVersionInfo);
        }
        PhoneskyAppEditorialSynopsis.AppEditorialSynopsis appEditorialSynopsis = this.editorialSynopsis;
        if (appEditorialSynopsis != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(57, appEditorialSynopsis);
        }
        PhoneskyInAppUpdateMetadata.InAppUpdateMetadata inAppUpdateMetadata = this.inAppUpdateMetadata;
        if (inAppUpdateMetadata != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(58, inAppUpdateMetadata);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public AppDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.developerName_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 24:
                    this.versionCode_ = input.readInt32();
                    this.bitField0_ |= 2;
                    break;
                case 34:
                    this.versionString_ = input.readString();
                    this.bitField0_ |= 4;
                    break;
                case 64:
                    this.contentRating_ = input.readInt32();
                    this.bitField0_ |= 8;
                    break;
                case 72:
                    this.installationSize_ = input.readInt64();
                    this.bitField0_ |= 16;
                    break;
                case 82:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 82);
                    String[] strArr = this.permission;
                    int length = strArr == null ? 0 : strArr.length;
                    int i = repeatedFieldArrayLength + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(this.permission, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = input.readString();
                        input.readTag();
                        length++;
                    }
                    strArr2[length] = input.readString();
                    this.permission = strArr2;
                    break;
                case 90:
                    this.developerEmail_ = input.readString();
                    this.bitField0_ |= 32;
                    break;
                case 98:
                    this.developerWebsite_ = input.readString();
                    this.bitField0_ |= 64;
                    break;
                case 106:
                    this.numDownloads_ = input.readString();
                    this.bitField0_ |= 256;
                    break;
                case 114:
                    this.packageName_ = input.readString();
                    this.bitField0_ |= 1024;
                    break;
                case 122:
                    this.recentChangesHtml_ = input.readString();
                    this.bitField0_ |= 2048;
                    break;
                case 130:
                    this.uploadDate_ = input.readString();
                    this.bitField0_ |= 4096;
                    break;
                case 138:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(input, 138);
                    FileMetadata[] fileMetadataArr = this.file;
                    int length2 = fileMetadataArr == null ? 0 : fileMetadataArr.length;
                    int i2 = repeatedFieldArrayLength2 + length2;
                    FileMetadata[] fileMetadataArr2 = new FileMetadata[i2];
                    if (length2 != 0) {
                        System.arraycopy(this.file, 0, fileMetadataArr2, 0, length2);
                    }
                    Parser<FileMetadata> parser = FileMetadata.parser();
                    while (length2 < i2 - 1) {
                        fileMetadataArr2[length2] = (FileMetadata) input.readMessageLite(parser);
                        input.readTag();
                        length2++;
                    }
                    fileMetadataArr2[length2] = (FileMetadata) input.readMessageLite(parser);
                    this.file = fileMetadataArr2;
                    break;
                case 146:
                    this.appType_ = input.readString();
                    this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
                    break;
                case 154:
                    int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(input, 154);
                    String[] strArr3 = this.certificateHash;
                    int length3 = strArr3 == null ? 0 : strArr3.length;
                    int i3 = repeatedFieldArrayLength3 + length3;
                    String[] strArr4 = new String[i3];
                    if (length3 != 0) {
                        System.arraycopy(this.certificateHash, 0, strArr4, 0, length3);
                    }
                    while (length3 < i3 - 1) {
                        strArr4[length3] = input.readString();
                        input.readTag();
                        length3++;
                    }
                    strArr4[length3] = input.readString();
                    this.certificateHash = strArr4;
                    break;
                case 168:
                    this.variesByAccount_ = input.readBool();
                    this.bitField0_ |= 32768;
                    break;
                case 178:
                    int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(input, 178);
                    CertificateSet[] certificateSetArr = this.certificateSet;
                    int length4 = certificateSetArr == null ? 0 : certificateSetArr.length;
                    int i4 = repeatedFieldArrayLength4 + length4;
                    CertificateSet[] certificateSetArr2 = new CertificateSet[i4];
                    if (length4 != 0) {
                        System.arraycopy(this.certificateSet, 0, certificateSetArr2, 0, length4);
                    }
                    Parser<CertificateSet> parser2 = CertificateSet.parser();
                    while (length4 < i4 - 1) {
                        certificateSetArr2[length4] = (CertificateSet) input.readMessageLite(parser2);
                        input.readTag();
                        length4++;
                    }
                    certificateSetArr2[length4] = (CertificateSet) input.readMessageLite(parser2);
                    this.certificateSet = certificateSetArr2;
                    break;
                case 186:
                    int repeatedFieldArrayLength5 = WireFormatNano.getRepeatedFieldArrayLength(input, 186);
                    String[] strArr5 = this.autoAcquireFreeAppIfHigherVersionAvailableTag;
                    int length5 = strArr5 == null ? 0 : strArr5.length;
                    int i5 = repeatedFieldArrayLength5 + length5;
                    String[] strArr6 = new String[i5];
                    if (length5 != 0) {
                        System.arraycopy(this.autoAcquireFreeAppIfHigherVersionAvailableTag, 0, strArr6, 0, length5);
                    }
                    while (length5 < i5 - 1) {
                        strArr6[length5] = input.readString();
                        input.readTag();
                        length5++;
                    }
                    strArr6[length5] = input.readString();
                    this.autoAcquireFreeAppIfHigherVersionAvailableTag = strArr6;
                    break;
                case 192:
                    this.declaresIab_ = input.readBool();
                    this.bitField0_ |= 65536;
                    break;
                case 208:
                    this.gamepadRequired_ = input.readBool();
                    this.bitField0_ |= 131072;
                    break;
                case 216:
                    this.externallyHosted_ = input.readBool();
                    this.bitField0_ |= 262144;
                    break;
                case 224:
                    this.everExternallyHosted_ = input.readBool();
                    this.bitField0_ |= 524288;
                    break;
                case 242:
                    this.installNotes_ = input.readString();
                    this.bitField0_ |= 1048576;
                    break;
                case 248:
                    this.bitField0_ |= 2097152;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                        this.installLocation_ = Integer.valueOf(readInt32);
                        this.bitField0_ |= 2097152;
                        break;
                    } else {
                        input.rewindToPosition(position);
                        storeUnknownField(input, readTag);
                        break;
                    }
                case 256:
                    this.targetSdkVersion_ = input.readInt32();
                    this.bitField0_ |= 4194304;
                    break;
                case 266:
                    this.preregistrationPromoCode_ = input.readString();
                    this.bitField0_ |= 8388608;
                    break;
                case 274:
                    InstallDetails installDetails = (InstallDetails) input.readMessageLite(InstallDetails.parser());
                    InstallDetails installDetails2 = this.installDetails;
                    if (installDetails2 != null) {
                        installDetails = installDetails2;
                    }
                    this.installDetails = installDetails;
                    break;
                case 282:
                    TestingProgram testingProgram = (TestingProgram) input.readMessageLite(TestingProgram.parser());
                    TestingProgram testingProgram2 = this.testingProgram;
                    if (testingProgram2 != null) {
                        testingProgram = testingProgram2;
                    }
                    this.testingProgram = testingProgram;
                    break;
                case 290:
                    EarlyAccess earlyAccess = (EarlyAccess) input.readMessageLite(EarlyAccess.parser());
                    EarlyAccess earlyAccess2 = this.earlyAccess;
                    if (earlyAccess2 != null) {
                        earlyAccess = earlyAccess2;
                    }
                    this.earlyAccess = earlyAccess;
                    break;
                case 298:
                    UserSpecificData userSpecificData = (UserSpecificData) input.readMessageLite(UserSpecificData.parser());
                    UserSpecificData userSpecificData2 = this.userSpecificData;
                    if (userSpecificData2 != null) {
                        userSpecificData = userSpecificData2;
                    }
                    this.userSpecificData = userSpecificData;
                    break;
                case 304:
                    int repeatedFieldArrayLength6 = WireFormatNano.getRepeatedFieldArrayLength(input, 304);
                    SharedProtos.SharedEnums.TrackId[] trackIdArr = new SharedProtos.SharedEnums.TrackId[repeatedFieldArrayLength6];
                    int i6 = 0;
                    for (int i7 = 0; i7 < repeatedFieldArrayLength6; i7++) {
                        if (i7 != 0) {
                            input.readTag();
                        }
                        int position2 = input.getPosition();
                        int readInt322 = input.readInt32();
                        if (readInt322 == 0 || readInt322 == 50 || readInt322 == 100 || readInt322 == 200 || readInt322 == 300) {
                            trackIdArr[i6] = SharedProtos.SharedEnums.TrackId.forNumber(readInt322);
                            i6++;
                        } else {
                            input.rewindToPosition(position2);
                            storeUnknownField(input, readTag);
                        }
                    }
                    if (i6 == 0) {
                        break;
                    } else {
                        SharedProtos.SharedEnums.TrackId[] trackIdArr2 = this.restrictedApkTrackId;
                        int length6 = trackIdArr2 == null ? 0 : trackIdArr2.length;
                        if (length6 == 0 && i6 == repeatedFieldArrayLength6) {
                            this.restrictedApkTrackId = trackIdArr;
                            break;
                        } else {
                            SharedProtos.SharedEnums.TrackId[] trackIdArr3 = new SharedProtos.SharedEnums.TrackId[length6 + i6];
                            if (length6 != 0) {
                                System.arraycopy(this.restrictedApkTrackId, 0, trackIdArr3, 0, length6);
                            }
                            System.arraycopy(trackIdArr, 0, trackIdArr3, length6, i6);
                            this.restrictedApkTrackId = trackIdArr3;
                            break;
                        }
                    }
                case 306:
                    int pushLimit = input.pushLimit(input.readRawVarint32());
                    int position3 = input.getPosition();
                    int i8 = 0;
                    while (input.getBytesUntilLimit() > 0) {
                        int readInt323 = input.readInt32();
                        if (readInt323 == 0 || readInt323 == 50 || readInt323 == 100 || readInt323 == 200 || readInt323 == 300) {
                            i8++;
                        }
                    }
                    if (i8 != 0) {
                        input.rewindToPosition(position3);
                        SharedProtos.SharedEnums.TrackId[] trackIdArr4 = this.restrictedApkTrackId;
                        int length7 = trackIdArr4 == null ? 0 : trackIdArr4.length;
                        SharedProtos.SharedEnums.TrackId[] trackIdArr5 = new SharedProtos.SharedEnums.TrackId[i8 + length7];
                        if (length7 != 0) {
                            System.arraycopy(this.restrictedApkTrackId, 0, trackIdArr5, 0, length7);
                        }
                        while (input.getBytesUntilLimit() > 0) {
                            int position4 = input.getPosition();
                            int readInt324 = input.readInt32();
                            if (readInt324 == 0 || readInt324 == 50 || readInt324 == 100 || readInt324 == 200 || readInt324 == 300) {
                                trackIdArr5[length7] = SharedProtos.SharedEnums.TrackId.forNumber(readInt324);
                                length7++;
                            } else {
                                input.rewindToPosition(position4);
                                storeUnknownField(input, 304);
                            }
                        }
                        this.restrictedApkTrackId = trackIdArr5;
                    }
                    input.popLimit(pushLimit);
                    break;
                case 322:
                    PreregistrationRewards preregistrationRewards = (PreregistrationRewards) input.readMessageLite(PreregistrationRewards.parser());
                    PreregistrationRewards preregistrationRewards2 = this.preregistrationRewards;
                    if (preregistrationRewards2 != null) {
                        preregistrationRewards = preregistrationRewards2;
                    }
                    this.preregistrationRewards = preregistrationRewards;
                    break;
                case 330:
                    if (this.appsEditorialContent == null) {
                        this.appsEditorialContent = new AppsEditorialContent();
                    }
                    input.readMessage(this.appsEditorialContent);
                    break;
                case 346:
                    this.instantDefaultUrl_ = input.readString();
                    this.bitField0_ |= 16777216;
                    break;
                case 362:
                    this.developerAddress_ = input.readString();
                    this.bitField0_ |= 128;
                    break;
                case 370:
                    if (this.developerPageLink == null) {
                        this.developerPageLink = new Link();
                    }
                    input.readMessage(this.developerPageLink);
                    break;
                case 378:
                    int repeatedFieldArrayLength7 = WireFormatNano.getRepeatedFieldArrayLength(input, 378);
                    AppBundleModule[] appBundleModuleArr = this.bundleModule;
                    int length8 = appBundleModuleArr == null ? 0 : appBundleModuleArr.length;
                    int i9 = repeatedFieldArrayLength7 + length8;
                    AppBundleModule[] appBundleModuleArr2 = new AppBundleModule[i9];
                    if (length8 != 0) {
                        System.arraycopy(this.bundleModule, 0, appBundleModuleArr2, 0, length8);
                    }
                    Parser<AppBundleModule> parser3 = AppBundleModule.parser();
                    while (length8 < i9 - 1) {
                        appBundleModuleArr2[length8] = (AppBundleModule) input.readMessageLite(parser3);
                        input.readTag();
                        length8++;
                    }
                    appBundleModuleArr2[length8] = (AppBundleModule) input.readMessageLite(parser3);
                    this.bundleModule = appBundleModuleArr2;
                    break;
                case 386:
                    this.appCategory_ = input.readString();
                    this.bitField0_ |= 16384;
                    break;
                case 394:
                    this.purchasableSubscriptionsUrl_ = input.readString();
                    this.bitField0_ |= 67108864;
                    break;
                case 402:
                    InAppProductModule inAppProductModule = (InAppProductModule) input.readMessageLite(InAppProductModule.parser());
                    InAppProductModule inAppProductModule2 = this.inAppProductModule;
                    if (inAppProductModule2 != null) {
                        inAppProductModule = inAppProductModule2;
                    }
                    this.inAppProductModule = inAppProductModule;
                    break;
                case 410:
                    this.instantAppLaunchKey_ = input.readBytes();
                    this.bitField0_ |= 33554432;
                    break;
                case 424:
                    this.roundedDownloadCount_ = input.readInt64();
                    this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                    break;
                case 434:
                    PlayPassMetadata playPassMetadata = (PlayPassMetadata) input.readMessageLite(PlayPassMetadata.parser());
                    PlayPassMetadata playPassMetadata2 = this.playPassMetadata;
                    if (playPassMetadata2 != null) {
                        playPassMetadata = playPassMetadata2;
                    }
                    this.playPassMetadata = playPassMetadata;
                    break;
                case 442:
                    int repeatedFieldArrayLength8 = WireFormatNano.getRepeatedFieldArrayLength(input, 442);
                    PurchasableSubscription[] purchasableSubscriptionArr = this.androidTvPurchasableSubscription;
                    int length9 = purchasableSubscriptionArr == null ? 0 : purchasableSubscriptionArr.length;
                    int i10 = repeatedFieldArrayLength8 + length9;
                    PurchasableSubscription[] purchasableSubscriptionArr2 = new PurchasableSubscription[i10];
                    if (length9 != 0) {
                        System.arraycopy(this.androidTvPurchasableSubscription, 0, purchasableSubscriptionArr2, 0, length9);
                    }
                    Parser<PurchasableSubscription> parser4 = PurchasableSubscription.parser();
                    while (length9 < i10 - 1) {
                        purchasableSubscriptionArr2[length9] = (PurchasableSubscription) input.readMessageLite(parser4);
                        input.readTag();
                        length9++;
                    }
                    purchasableSubscriptionArr2[length9] = (PurchasableSubscription) input.readMessageLite(parser4);
                    this.androidTvPurchasableSubscription = purchasableSubscriptionArr2;
                    break;
                case 450:
                    PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo appHistoricalVersionInfo = (PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo) input.readMessageLite(PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo.parser());
                    PhoneskyAppHistoricalVersionInfo.AppHistoricalVersionInfo appHistoricalVersionInfo2 = this.historicalVersion;
                    if (appHistoricalVersionInfo2 != null) {
                        appHistoricalVersionInfo = appHistoricalVersionInfo2;
                    }
                    this.historicalVersion = appHistoricalVersionInfo;
                    break;
                case 458:
                    PhoneskyAppEditorialSynopsis.AppEditorialSynopsis appEditorialSynopsis = (PhoneskyAppEditorialSynopsis.AppEditorialSynopsis) input.readMessageLite(PhoneskyAppEditorialSynopsis.AppEditorialSynopsis.parser());
                    PhoneskyAppEditorialSynopsis.AppEditorialSynopsis appEditorialSynopsis2 = this.editorialSynopsis;
                    if (appEditorialSynopsis2 != null) {
                        appEditorialSynopsis = appEditorialSynopsis2;
                    }
                    this.editorialSynopsis = appEditorialSynopsis;
                    break;
                case 466:
                    PhoneskyInAppUpdateMetadata.InAppUpdateMetadata inAppUpdateMetadata = (PhoneskyInAppUpdateMetadata.InAppUpdateMetadata) input.readMessageLite(PhoneskyInAppUpdateMetadata.InAppUpdateMetadata.parser());
                    PhoneskyInAppUpdateMetadata.InAppUpdateMetadata inAppUpdateMetadata2 = this.inAppUpdateMetadata;
                    if (inAppUpdateMetadata2 != null) {
                        inAppUpdateMetadata = inAppUpdateMetadata2;
                    }
                    this.inAppUpdateMetadata = inAppUpdateMetadata;
                    break;
                default:
                    if (super.storeUnknownField(input, readTag)) {
                        break;
                    } else {
                        return this;
                    }
            }
        }
    }
}
