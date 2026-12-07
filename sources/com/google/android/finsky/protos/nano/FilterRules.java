package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;
import com.google.wireless.android.finsky.proto2api.FamilySharingState;
import com.google.wireless.android.finsky.proto2api.FilterRules;
import com.google.wireless.android.finsky.proto2api.Ownership;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Parser;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.protos.proto2.bridge.MessageSet;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class FilterRules {

    /* loaded from: classes.dex */
    public static final class Availability extends ExtendableMessageNano<Availability> {
        public com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[] availabilityProblem;

        public com.google.protos.proto2.bridge.MessageSet backendAvailability;

        public com.google.wireless.android.finsky.proto2api.Common.FamilyShareability familyShareability;

        public com.google.wireless.android.finsky.proto2api.FamilySharingState familySharingState;

        public com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo filterInfo;

        public com.google.wireless.android.finsky.proto2api.Common.Install[] install;

        public com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue issue;

        public java.lang.Integer offerType_;

        public com.google.wireless.android.finsky.proto2api.Ownership.OwnershipInfo ownershipInfo;

        public com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[] perDeviceAvailabilityRestriction;

        public java.lang.Integer restriction_;

        public com.google.wireless.android.finsky.proto2api.FilterRules.Rule rule;

        public com.google.protobuf.nano.FieldArray unknownFieldData;


        public boolean availableIfOwned_;


        public int bitField0_;

        public int cachedSize;




        public boolean hidden_;






        public long purchaseTimeMillis_;







        public Availability() {
            clear();
        }

        public Availability clear() {
            this.bitField0_ = 0;
            this.restriction_ = com.google.wireless.android.finsky.proto2api.FilterRules.Availability.AvailabilityRestriction.AVAILABLE == null ? null : Integer.valueOf(com.google.wireless.android.finsky.proto2api.FilterRules.Availability.AvailabilityRestriction.AVAILABLE.getNumber());
            this.availabilityProblem = new com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[0];
            this.availableIfOwned_ = false;
            this.issue = null;
            this.offerType_ = Common.OfferType.Id.PURCHASE == null ? null : Integer.valueOf(Common.OfferType.Id.PURCHASE.getNumber());
            this.ownershipInfo = null;
            this.hidden_ = false;
            this.install = new Common.Install[0];
            this.familySharingState = null;
            this.familyShareability = null;
            this.purchaseTimeMillis_ = 0L;
            this.rule = null;
            this.backendAvailability = null;
            this.perDeviceAvailabilityRestriction = new com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[0];
            this.filterInfo = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof Availability) {
                Availability availability = (Availability) o;
                if ((this.bitField0_ & 1) == (availability.bitField0_ & 1) && this.restriction_ == availability.restriction_ && InternalNano.equals(this.availabilityProblem, availability.availabilityProblem) && (this.bitField0_ & 2) == (availability.bitField0_ & 2) && this.availableIfOwned_ == availability.availableIfOwned_) {
                    com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue availabilityIssue = this.issue;
                    if (availabilityIssue == null) {
                        if (availability.issue != null) {
                            return false;
                        }
                    } else if (!availabilityIssue.equals(availability.issue)) {
                        return false;
                    }
                    if ((this.bitField0_ & 4) == (availability.bitField0_ & 4) && this.offerType_ == availability.offerType_) {
                        Ownership.OwnershipInfo ownershipInfo = this.ownershipInfo;
                        if (ownershipInfo == null) {
                            if (availability.ownershipInfo != null) {
                                return false;
                            }
                        } else if (!ownershipInfo.equals(availability.ownershipInfo)) {
                            return false;
                        }
                        if ((this.bitField0_ & 8) == (availability.bitField0_ & 8) && this.hidden_ == availability.hidden_ && InternalNano.equals(this.install, availability.install)) {
                            FamilySharingState familySharingState = this.familySharingState;
                            if (familySharingState == null) {
                                if (availability.familySharingState != null) {
                                    return false;
                                }
                            } else if (!familySharingState.equals(availability.familySharingState)) {
                                return false;
                            }
                            Common.FamilyShareability familyShareability = this.familyShareability;
                            if (familyShareability == null) {
                                if (availability.familyShareability != null) {
                                    return false;
                                }
                            } else if (!familyShareability.equals(availability.familyShareability)) {
                                return false;
                            }
                            if ((this.bitField0_ & 16) == (availability.bitField0_ & 16) && this.purchaseTimeMillis_ == availability.purchaseTimeMillis_) {
                                com.google.wireless.android.finsky.proto2api.FilterRules.Rule rule = this.rule;
                                if (rule == null) {
                                    if (availability.rule != null) {
                                        return false;
                                    }
                                } else if (!rule.equals(availability.rule)) {
                                    return false;
                                }
                                MessageSet messageSet = this.backendAvailability;
                                if (messageSet == null) {
                                    if (availability.backendAvailability != null) {
                                        return false;
                                    }
                                } else if (!messageSet.equals(availability.backendAvailability)) {
                                    return false;
                                }
                                if (InternalNano.equals(this.perDeviceAvailabilityRestriction, availability.perDeviceAvailabilityRestriction)) {
                                    com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo filterEvaluationInfo = this.filterInfo;
                                    if (filterEvaluationInfo == null) {
                                        if (availability.filterInfo != null) {
                                            return false;
                                        }
                                    } else if (!filterEvaluationInfo.equals(availability.filterInfo)) {
                                        return false;
                                    }
                                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                        return availability.unknownFieldData == null || availability.unknownFieldData.isEmpty();
                                    }
                                    return this.unknownFieldData.equals(availability.unknownFieldData);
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
            int hashCode = 527 + getClass().getName().hashCode();
            Integer num = this.restriction_;
            if (num != null) {
                hashCode = (hashCode * 31) + num.intValue();
            }
            int hashCode2 = (((hashCode * 31) + InternalNano.hashCode(this.availabilityProblem)) * 31) + (this.availableIfOwned_ ? 1231 : 1237);
            com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue availabilityIssue = this.issue;
            int i = 0;
            int hashCode3 = (hashCode2 * 31) + (availabilityIssue == null ? 0 : availabilityIssue.hashCode());
            Integer num2 = this.offerType_;
            if (num2 != null) {
                hashCode3 = (hashCode3 * 31) + num2.intValue();
            }
            Ownership.OwnershipInfo ownershipInfo = this.ownershipInfo;
            int hashCode4 = (((((hashCode3 * 31) + (ownershipInfo == null ? 0 : ownershipInfo.hashCode())) * 31) + (this.hidden_ ? 1231 : 1237)) * 31) + InternalNano.hashCode(this.install);
            FamilySharingState familySharingState = this.familySharingState;
            int hashCode5 = (hashCode4 * 31) + (familySharingState == null ? 0 : familySharingState.hashCode());
            Common.FamilyShareability familyShareability = this.familyShareability;
            int i2 = hashCode5 * 31;
            int hashCode6 = familyShareability == null ? 0 : familyShareability.hashCode();
            long j = this.purchaseTimeMillis_;
            int i3 = ((i2 + hashCode6) * 31) + ((int) (j ^ (j >>> 32)));
            com.google.wireless.android.finsky.proto2api.FilterRules.Rule rule = this.rule;
            int hashCode7 = (i3 * 31) + (rule == null ? 0 : rule.hashCode());
            MessageSet messageSet = this.backendAvailability;
            int hashCode8 = (((hashCode7 * 31) + (messageSet == null ? 0 : messageSet.hashCode())) * 31) + InternalNano.hashCode(this.perDeviceAvailabilityRestriction);
            com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo filterEvaluationInfo = this.filterInfo;
            int hashCode9 = ((hashCode8 * 31) + (filterEvaluationInfo == null ? 0 : filterEvaluationInfo.hashCode())) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode9 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Integer num;
            Integer num2;
            if ((this.bitField0_ & 1) != 0 && (num2 = this.restriction_) != null) {
                output.writeInt32(5, num2.intValue());
            }
            if ((this.bitField0_ & 4) != 0 && (num = this.offerType_) != null) {
                output.writeInt32(6, num.intValue());
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.Rule rule = this.rule;
            if (rule != null) {
                output.writeMessageLite(7, rule);
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[] perDeviceAvailabilityRestrictionArr = this.perDeviceAvailabilityRestriction;
            int i = 0;
            if (perDeviceAvailabilityRestrictionArr != null && perDeviceAvailabilityRestrictionArr.length > 0) {
                int i2 = 0;
                while (true) {
                    com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[] perDeviceAvailabilityRestrictionArr2 = this.perDeviceAvailabilityRestriction;
                    if (i2 >= perDeviceAvailabilityRestrictionArr2.length) {
                        break;
                    }
                    com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction perDeviceAvailabilityRestriction = perDeviceAvailabilityRestrictionArr2[i2];
                    if (perDeviceAvailabilityRestriction != null) {
                        output.writeGroupLite(9, perDeviceAvailabilityRestriction);
                    }
                    i2++;
                }
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeBool(13, this.availableIfOwned_);
            }
            Common.Install[] installArr = this.install;
            if (installArr != null && installArr.length > 0) {
                int i3 = 0;
                while (true) {
                    Common.Install[] installArr2 = this.install;
                    if (i3 >= installArr2.length) {
                        break;
                    }
                    Common.Install install = installArr2[i3];
                    if (install != null) {
                        output.writeMessageLite(14, install);
                    }
                    i3++;
                }
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo filterEvaluationInfo = this.filterInfo;
            if (filterEvaluationInfo != null) {
                output.writeMessageLite(16, filterEvaluationInfo);
            }
            Ownership.OwnershipInfo ownershipInfo = this.ownershipInfo;
            if (ownershipInfo != null) {
                output.writeMessageLite(17, ownershipInfo);
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[] availabilityProblemArr = this.availabilityProblem;
            if (availabilityProblemArr != null && availabilityProblemArr.length > 0) {
                while (true) {
                    com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[] availabilityProblemArr2 = this.availabilityProblem;
                    if (i >= availabilityProblemArr2.length) {
                        break;
                    }
                    com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem availabilityProblem = availabilityProblemArr2[i];
                    if (availabilityProblem != null) {
                        output.writeMessageLite(18, availabilityProblem);
                    }
                    i++;
                }
            }
            MessageSet messageSet = this.backendAvailability;
            if (messageSet != null) {
                output.writeMessageLite(19, messageSet);
            }
            if ((this.bitField0_ & 8) != 0) {
                output.writeBool(21, this.hidden_);
            }
            FamilySharingState familySharingState = this.familySharingState;
            if (familySharingState != null) {
                output.writeMessageLite(23, familySharingState);
            }
            Common.FamilyShareability familyShareability = this.familyShareability;
            if (familyShareability != null) {
                output.writeMessageLite(24, familyShareability);
            }
            if ((this.bitField0_ & 16) != 0) {
                output.writeInt64(25, this.purchaseTimeMillis_);
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue availabilityIssue = this.issue;
            if (availabilityIssue != null) {
                output.writeMessageLite(26, availabilityIssue);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            Integer num;
            Integer num2;
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0 && (num2 = this.restriction_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, num2.intValue());
            }
            if ((this.bitField0_ & 4) != 0 && (num = this.offerType_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, num.intValue());
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.Rule rule = this.rule;
            if (rule != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(7, rule);
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[] perDeviceAvailabilityRestrictionArr = this.perDeviceAvailabilityRestriction;
            int i = 0;
            if (perDeviceAvailabilityRestrictionArr != null && perDeviceAvailabilityRestrictionArr.length > 0) {
                int i2 = computeSerializedSize;
                int i3 = 0;
                while (true) {
                    com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[] perDeviceAvailabilityRestrictionArr2 = this.perDeviceAvailabilityRestriction;
                    if (i3 >= perDeviceAvailabilityRestrictionArr2.length) {
                        break;
                    }
                    com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction perDeviceAvailabilityRestriction = perDeviceAvailabilityRestrictionArr2[i3];
                    if (perDeviceAvailabilityRestriction != null) {
                        i2 += CodedOutputStream.computeGroupSize(9, perDeviceAvailabilityRestriction);
                    }
                    i3++;
                }
                computeSerializedSize = i2;
            }
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(13, this.availableIfOwned_);
            }
            Common.Install[] installArr = this.install;
            if (installArr != null && installArr.length > 0) {
                int i4 = computeSerializedSize;
                int i5 = 0;
                while (true) {
                    Common.Install[] installArr2 = this.install;
                    if (i5 >= installArr2.length) {
                        break;
                    }
                    Common.Install install = installArr2[i5];
                    if (install != null) {
                        i4 += CodedOutputStream.computeMessageSize(14, install);
                    }
                    i5++;
                }
                computeSerializedSize = i4;
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo filterEvaluationInfo = this.filterInfo;
            if (filterEvaluationInfo != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(16, filterEvaluationInfo);
            }
            Ownership.OwnershipInfo ownershipInfo = this.ownershipInfo;
            if (ownershipInfo != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(17, ownershipInfo);
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[] availabilityProblemArr = this.availabilityProblem;
            if (availabilityProblemArr != null && availabilityProblemArr.length > 0) {
                while (true) {
                    com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[] availabilityProblemArr2 = this.availabilityProblem;
                    if (i >= availabilityProblemArr2.length) {
                        break;
                    }
                    com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem availabilityProblem = availabilityProblemArr2[i];
                    if (availabilityProblem != null) {
                        computeSerializedSize += CodedOutputStream.computeMessageSize(18, availabilityProblem);
                    }
                    i++;
                }
            }
            MessageSet messageSet = this.backendAvailability;
            if (messageSet != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(19, messageSet);
            }
            if ((this.bitField0_ & 8) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(21, this.hidden_);
            }
            FamilySharingState familySharingState = this.familySharingState;
            if (familySharingState != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(23, familySharingState);
            }
            Common.FamilyShareability familyShareability = this.familyShareability;
            if (familyShareability != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(24, familyShareability);
            }
            if ((this.bitField0_ & 16) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(25, this.purchaseTimeMillis_);
            }
            com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue availabilityIssue = this.issue;
            if (availabilityIssue != null) {
                return computeSerializedSize + CodedOutputStream.computeMessageSize(26, availabilityIssue);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public Availability mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 40:
                        this.bitField0_ |= 1;
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        switch (readInt32) {
                            case 1:
                            case 2:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                                this.restriction_ = Integer.valueOf(readInt32);
                                this.bitField0_ |= 1;
                                continue;
                            case 3:
                            case 4:
                            case 5:
                            case 19:
                            default:
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    case 48:
                        this.bitField0_ |= 4;
                        int position2 = input.getPosition();
                        int readInt322 = input.readInt32();
                        switch (readInt322) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                                this.offerType_ = Integer.valueOf(readInt322);
                                this.bitField0_ |= 4;
                                continue;
                            case 5:
                            default:
                                input.rewindToPosition(position2);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    case 58:
                        com.google.wireless.android.finsky.proto2api.FilterRules.Rule rule = (com.google.wireless.android.finsky.proto2api.FilterRules.Rule) input.readMessageLite(com.google.wireless.android.finsky.proto2api.FilterRules.Rule.parser());
                        com.google.wireless.android.finsky.proto2api.FilterRules.Rule rule2 = this.rule;
                        if (rule2 != null) {
                            rule = rule2;
                        }
                        this.rule = rule;
                        break;
                    case 75:
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 75);
                        com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[] perDeviceAvailabilityRestrictionArr = this.perDeviceAvailabilityRestriction;
                        int length = perDeviceAvailabilityRestrictionArr == null ? 0 : perDeviceAvailabilityRestrictionArr.length;
                        int i = repeatedFieldArrayLength + length;
                        com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[] perDeviceAvailabilityRestrictionArr2 = new com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction[i];
                        if (length != 0) {
                            System.arraycopy(this.perDeviceAvailabilityRestriction, 0, perDeviceAvailabilityRestrictionArr2, 0, length);
                        }
                        Parser<com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction> parser = com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction.parser();
                        while (length < i - 1) {
                            perDeviceAvailabilityRestrictionArr2[length] = (com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction) input.readGroupLite(parser, 9);
                            input.readTag();
                            length++;
                        }
                        perDeviceAvailabilityRestrictionArr2[length] = (com.google.wireless.android.finsky.proto2api.FilterRules.Availability.PerDeviceAvailabilityRestriction) input.readGroupLite(parser, 9);
                        this.perDeviceAvailabilityRestriction = perDeviceAvailabilityRestrictionArr2;
                        break;
                    case 104:
                        this.availableIfOwned_ = input.readBool();
                        this.bitField0_ |= 2;
                        break;
                    case 114:
                        int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(input, 114);
                        Common.Install[] installArr = this.install;
                        int length2 = installArr == null ? 0 : installArr.length;
                        int i2 = repeatedFieldArrayLength2 + length2;
                        Common.Install[] installArr2 = new Common.Install[i2];
                        if (length2 != 0) {
                            System.arraycopy(this.install, 0, installArr2, 0, length2);
                        }
                        Parser<Common.Install> parser2 = Common.Install.parser();
                        while (length2 < i2 - 1) {
                            installArr2[length2] = (Common.Install) input.readMessageLite(parser2);
                            input.readTag();
                            length2++;
                        }
                        installArr2[length2] = (Common.Install) input.readMessageLite(parser2);
                        this.install = installArr2;
                        break;
                    case 130:
                        com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo filterEvaluationInfo = (com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo) input.readMessageLite(com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo.parser());
                        com.google.wireless.android.finsky.proto2api.FilterRules.FilterEvaluationInfo filterEvaluationInfo2 = this.filterInfo;
                        if (filterEvaluationInfo2 != null) {
                            filterEvaluationInfo = filterEvaluationInfo2;
                        }
                        this.filterInfo = filterEvaluationInfo;
                        break;
                    case 138:
                        Ownership.OwnershipInfo ownershipInfo = (Ownership.OwnershipInfo) input.readMessageLite(Ownership.OwnershipInfo.parser());
                        Ownership.OwnershipInfo ownershipInfo2 = this.ownershipInfo;
                        if (ownershipInfo2 != null) {
                            ownershipInfo = ownershipInfo2;
                        }
                        this.ownershipInfo = ownershipInfo;
                        break;
                    case 146:
                        int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(input, 146);
                        com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[] availabilityProblemArr = this.availabilityProblem;
                        int length3 = availabilityProblemArr == null ? 0 : availabilityProblemArr.length;
                        int i3 = repeatedFieldArrayLength3 + length3;
                        com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[] availabilityProblemArr2 = new com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem[i3];
                        if (length3 != 0) {
                            System.arraycopy(this.availabilityProblem, 0, availabilityProblemArr2, 0, length3);
                        }
                        Parser<com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem> parser3 = com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem.parser();
                        while (length3 < i3 - 1) {
                            availabilityProblemArr2[length3] = (com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem) input.readMessageLite(parser3);
                            input.readTag();
                            length3++;
                        }
                        availabilityProblemArr2[length3] = (com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityProblem) input.readMessageLite(parser3);
                        this.availabilityProblem = availabilityProblemArr2;
                        break;
                    case 154:
                        MessageSet messageSet = (MessageSet) input.readMessageLite(MessageSet.parser());
                        MessageSet messageSet2 = this.backendAvailability;
                        if (messageSet2 != null) {
                            messageSet = (MessageSet) ((MessageSet.Builder) ((MessageSet.Builder) messageSet2.toBuilder()).mergeFrom((MessageSet.Builder) messageSet)).build();
                        }
                        this.backendAvailability = messageSet;
                        break;
                    case 168:
                        this.hidden_ = input.readBool();
                        this.bitField0_ |= 8;
                        break;
                    case 186:
                        FamilySharingState familySharingState = (FamilySharingState) input.readMessageLite(FamilySharingState.parser());
                        FamilySharingState familySharingState2 = this.familySharingState;
                        if (familySharingState2 != null) {
                            familySharingState = familySharingState2;
                        }
                        this.familySharingState = familySharingState;
                        break;
                    case 194:
                        Common.FamilyShareability familyShareability = (Common.FamilyShareability) input.readMessageLite(Common.FamilyShareability.parser());
                        Common.FamilyShareability familyShareability2 = this.familyShareability;
                        if (familyShareability2 != null) {
                            familyShareability = familyShareability2;
                        }
                        this.familyShareability = familyShareability;
                        break;
                    case 200:
                        this.purchaseTimeMillis_ = input.readInt64();
                        this.bitField0_ |= 16;
                        break;
                    case 210:
                        com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue availabilityIssue = (com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue) input.readMessageLite(com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue.parser());
                        com.google.wireless.android.finsky.proto2api.FilterRules.AvailabilityIssue availabilityIssue2 = this.issue;
                        if (availabilityIssue2 != null) {
                            availabilityIssue = availabilityIssue2;
                        }
                        this.issue = availabilityIssue;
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
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class PerDeviceAvailabilityRestriction extends ExtendableMessageNano<PerDeviceAvailabilityRestriction> {
            public PerDeviceAvailabilityRestriction clear() {
                return this;
            }

            @Override
            public PerDeviceAvailabilityRestriction mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class Rule extends ExtendableMessageNano<Rule> {
        public Rule clear() {
            return this;
        }

        @Override
        public Rule mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class FilterEvaluationInfo extends ExtendableMessageNano<FilterEvaluationInfo> {
        public FilterEvaluationInfo clear() {
            return this;
        }

        @Override
        public FilterEvaluationInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class AvailabilityProblem extends ExtendableMessageNano<AvailabilityProblem> {
        public AvailabilityProblem clear() {
            return this;
        }

        @Override
        public AvailabilityProblem mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class AvailabilityIssue extends ExtendableMessageNano<AvailabilityIssue> {
        public AvailabilityIssue clear() {
            return this;
        }

        @Override
        public AvailabilityIssue mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
