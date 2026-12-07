package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.LinkActionParams;
import com.google.wireless.android.finsky.dfe.proto2api.SetSubscriptionInstrumentActionParams;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class NotificationCenterMessageActionParams extends ExtendableMessageNano<NotificationCenterMessageActionParams> {
    public com.google.android.finsky.protos.nano.Link link;

    public com.google.wireless.android.finsky.dfe.proto2api.LinkActionParams linkActionParams;

    public com.google.wireless.android.finsky.dfe.proto2api.SetSubscriptionInstrumentActionParams setSubscriptionInstrumentActionParams;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;








    private int oneof_action_params_ = -1;

    public NotificationCenterMessageActionParams() {
        clear();
    }

    public NotificationCenterMessageActionParams clear() {
        this.oneof_action_params_ = -1;
        this.link = null;
        this.oneof_action_params_ = -1;
        this.setSubscriptionInstrumentActionParams = null;
        this.oneof_action_params_ = -1;
        this.linkActionParams = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NotificationCenterMessageActionParams) {
            NotificationCenterMessageActionParams notificationCenterMessageActionParams = (NotificationCenterMessageActionParams) o;
            Link link = this.link;
            if (link == null) {
                if (notificationCenterMessageActionParams.link != null) {
                    return false;
                }
            } else if (!link.equals(notificationCenterMessageActionParams.link)) {
                return false;
            }
            int i = this.oneof_action_params_;
            if (i != notificationCenterMessageActionParams.oneof_action_params_) {
                return false;
            }
            if (i == 1) {
                SetSubscriptionInstrumentActionParams setSubscriptionInstrumentActionParams = this.setSubscriptionInstrumentActionParams;
                if (setSubscriptionInstrumentActionParams == null) {
                    if (notificationCenterMessageActionParams.setSubscriptionInstrumentActionParams != null) {
                        return false;
                    }
                } else if (!setSubscriptionInstrumentActionParams.equals(notificationCenterMessageActionParams.setSubscriptionInstrumentActionParams)) {
                    return false;
                }
            }
            int i2 = this.oneof_action_params_;
            if (i2 != notificationCenterMessageActionParams.oneof_action_params_) {
                return false;
            }
            if (i2 == 2) {
                LinkActionParams linkActionParams = this.linkActionParams;
                if (linkActionParams == null) {
                    if (notificationCenterMessageActionParams.linkActionParams != null) {
                        return false;
                    }
                } else if (!linkActionParams.equals(notificationCenterMessageActionParams.linkActionParams)) {
                    return false;
                }
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return notificationCenterMessageActionParams.unknownFieldData == null || notificationCenterMessageActionParams.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(notificationCenterMessageActionParams.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Link link = this.link;
        if (this.oneof_action_params_ != 0) {
            link = null;
        }
        int i = 0;
        int hashCode2 = (hashCode * 31) + (link == null ? 0 : link.hashCode());
        SetSubscriptionInstrumentActionParams setSubscriptionInstrumentActionParams = this.setSubscriptionInstrumentActionParams;
        if (this.oneof_action_params_ != 1) {
            setSubscriptionInstrumentActionParams = null;
        }
        int hashCode3 = (hashCode2 * 31) + (setSubscriptionInstrumentActionParams == null ? 0 : setSubscriptionInstrumentActionParams.hashCode());
        LinkActionParams linkActionParams = this.linkActionParams;
        if (this.oneof_action_params_ != 2) {
            linkActionParams = null;
        }
        int hashCode4 = ((hashCode3 * 31) + (linkActionParams == null ? 0 : linkActionParams.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if (this.oneof_action_params_ == 0) {
            output.writeMessage(1, this.link);
        }
        if (this.oneof_action_params_ == 1) {
            output.writeMessageLite(2, this.setSubscriptionInstrumentActionParams);
        }
        if (this.oneof_action_params_ == 2) {
            output.writeMessageLite(3, this.linkActionParams);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if (this.oneof_action_params_ == 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, this.link);
        }
        if (this.oneof_action_params_ == 1) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(2, this.setSubscriptionInstrumentActionParams);
        }
        if (this.oneof_action_params_ == 2) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(3, this.linkActionParams);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public NotificationCenterMessageActionParams mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.link == null) {
                    this.link = new Link();
                }
                input.readMessage(this.link);
                this.oneof_action_params_ = 0;
            } else if (readTag == 18) {
                SetSubscriptionInstrumentActionParams setSubscriptionInstrumentActionParams = (SetSubscriptionInstrumentActionParams) input.readMessageLite(SetSubscriptionInstrumentActionParams.parser());
                SetSubscriptionInstrumentActionParams setSubscriptionInstrumentActionParams2 = this.setSubscriptionInstrumentActionParams;
                if (setSubscriptionInstrumentActionParams2 != null) {
                    setSubscriptionInstrumentActionParams = setSubscriptionInstrumentActionParams2;
                }
                this.setSubscriptionInstrumentActionParams = setSubscriptionInstrumentActionParams;
                this.oneof_action_params_ = 1;
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                LinkActionParams linkActionParams = (LinkActionParams) input.readMessageLite(LinkActionParams.parser());
                LinkActionParams linkActionParams2 = this.linkActionParams;
                if (linkActionParams2 != null) {
                    linkActionParams = linkActionParams2;
                }
                this.linkActionParams = linkActionParams;
                this.oneof_action_params_ = 2;
            }
        }
    }
}
