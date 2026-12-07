package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.CancellationDialog;
import com.google.wireless.android.finsky.dfe.proto2api.ManageDialog;
import com.google.wireless.android.finsky.dfe.proto2api.PriceChangeDialog;
import com.google.wireless.android.finsky.dfe.proto2api.ReactivationDialog;
import com.google.wireless.android.finsky.dfe.proto2api.SubscriptionAction;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SubscriptionAction extends ExtendableMessageNano<SubscriptionAction> {
    private static volatile SubscriptionAction[] _emptyArray;

    public java.lang.String actionLabel_;

    public com.google.wireless.android.finsky.dfe.proto2api.CancellationDialog cancellationDialog;

    public com.google.android.finsky.protos.nano.Link helpUrl;

    public com.google.wireless.android.finsky.dfe.proto2api.ManageDialog manageDialog;

    public com.google.wireless.android.finsky.dfe.proto2api.PriceChangeDialog priceChangeDialog;

    public com.google.wireless.android.finsky.dfe.proto2api.ReactivationDialog reactivationDialog;

    public java.lang.Integer type_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;



    public int bitField0_;

    public int cachedSize;











    public static SubscriptionAction[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new SubscriptionAction[0];
                }
            }
        }
    }

    public SubscriptionAction() {
        clear();
    }

    public SubscriptionAction clear() {
        this.bitField0_ = 0;
        this.type_ = SubscriptionAction.Type.UNKNOWN == null ? null : Integer.valueOf(SubscriptionAction.Type.UNKNOWN.getNumber());
        this.actionLabel_ = "";
        this.helpUrl = null;
        this.cancellationDialog = null;
        this.reactivationDialog = null;
        this.manageDialog = null;
        this.priceChangeDialog = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionAction) {
            SubscriptionAction subscriptionAction = (SubscriptionAction) o;
            int i = this.bitField0_;
            int i2 = i & 1;
            int i3 = subscriptionAction.bitField0_;
            if (i2 == (i3 & 1) && this.type_ == subscriptionAction.type_ && (i & 2) == (i3 & 2) && this.actionLabel_.equals(subscriptionAction.actionLabel_)) {
                Link link = this.helpUrl;
                if (link == null) {
                    if (subscriptionAction.helpUrl != null) {
                        return false;
                    }
                } else if (!link.equals(subscriptionAction.helpUrl)) {
                    return false;
                }
                CancellationDialog cancellationDialog = this.cancellationDialog;
                if (cancellationDialog == null) {
                    if (subscriptionAction.cancellationDialog != null) {
                        return false;
                    }
                } else if (!cancellationDialog.equals(subscriptionAction.cancellationDialog)) {
                    return false;
                }
                ReactivationDialog reactivationDialog = this.reactivationDialog;
                if (reactivationDialog == null) {
                    if (subscriptionAction.reactivationDialog != null) {
                        return false;
                    }
                } else if (!reactivationDialog.equals(subscriptionAction.reactivationDialog)) {
                    return false;
                }
                ManageDialog manageDialog = this.manageDialog;
                if (manageDialog == null) {
                    if (subscriptionAction.manageDialog != null) {
                        return false;
                    }
                } else if (!manageDialog.equals(subscriptionAction.manageDialog)) {
                    return false;
                }
                PriceChangeDialog priceChangeDialog = this.priceChangeDialog;
                if (priceChangeDialog == null) {
                    if (subscriptionAction.priceChangeDialog != null) {
                        return false;
                    }
                } else if (!priceChangeDialog.equals(subscriptionAction.priceChangeDialog)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return subscriptionAction.unknownFieldData == null || subscriptionAction.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(subscriptionAction.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Integer num = this.type_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        int hashCode2 = (hashCode * 31) + this.actionLabel_.hashCode();
        Link link = this.helpUrl;
        int i = 0;
        int hashCode3 = (hashCode2 * 31) + (link == null ? 0 : link.hashCode());
        CancellationDialog cancellationDialog = this.cancellationDialog;
        int hashCode4 = (hashCode3 * 31) + (cancellationDialog == null ? 0 : cancellationDialog.hashCode());
        ReactivationDialog reactivationDialog = this.reactivationDialog;
        int hashCode5 = (hashCode4 * 31) + (reactivationDialog == null ? 0 : reactivationDialog.hashCode());
        ManageDialog manageDialog = this.manageDialog;
        int hashCode6 = (hashCode5 * 31) + (manageDialog == null ? 0 : manageDialog.hashCode());
        PriceChangeDialog priceChangeDialog = this.priceChangeDialog;
        int hashCode7 = ((hashCode6 * 31) + (priceChangeDialog == null ? 0 : priceChangeDialog.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode7 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0 && (num = this.type_) != null) {
            output.writeInt32(1, num.intValue());
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.actionLabel_);
        }
        Link link = this.helpUrl;
        if (link != null) {
            output.writeMessage(3, link);
        }
        CancellationDialog cancellationDialog = this.cancellationDialog;
        if (cancellationDialog != null) {
            output.writeMessageLite(4, cancellationDialog);
        }
        ReactivationDialog reactivationDialog = this.reactivationDialog;
        if (reactivationDialog != null) {
            output.writeMessageLite(5, reactivationDialog);
        }
        ManageDialog manageDialog = this.manageDialog;
        if (manageDialog != null) {
            output.writeMessageLite(6, manageDialog);
        }
        PriceChangeDialog priceChangeDialog = this.priceChangeDialog;
        if (priceChangeDialog != null) {
            output.writeMessageLite(7, priceChangeDialog);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0 && (num = this.type_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num.intValue());
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.actionLabel_);
        }
        Link link = this.helpUrl;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, link);
        }
        CancellationDialog cancellationDialog = this.cancellationDialog;
        if (cancellationDialog != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(4, cancellationDialog);
        }
        ReactivationDialog reactivationDialog = this.reactivationDialog;
        if (reactivationDialog != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(5, reactivationDialog);
        }
        ManageDialog manageDialog = this.manageDialog;
        if (manageDialog != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(6, manageDialog);
        }
        PriceChangeDialog priceChangeDialog = this.priceChangeDialog;
        if (priceChangeDialog != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(7, priceChangeDialog);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionAction mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.bitField0_ |= 1;
                int position = input.getPosition();
                int readInt32 = input.readInt32();
                switch (readInt32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        this.type_ = Integer.valueOf(readInt32);
                        this.bitField0_ |= 1;
                        continue;
                    default:
                        input.rewindToPosition(position);
                        storeUnknownField(input, readTag);
                        continue;
                }
            } else if (readTag == 18) {
                this.actionLabel_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                if (this.helpUrl == null) {
                    this.helpUrl = new Link();
                }
                input.readMessage(this.helpUrl);
            } else if (readTag == 34) {
                CancellationDialog cancellationDialog = (CancellationDialog) input.readMessageLite(CancellationDialog.parser());
                CancellationDialog cancellationDialog2 = this.cancellationDialog;
                if (cancellationDialog2 != null) {
                    cancellationDialog = cancellationDialog2;
                }
                this.cancellationDialog = cancellationDialog;
            } else if (readTag == 42) {
                ReactivationDialog reactivationDialog = (ReactivationDialog) input.readMessageLite(ReactivationDialog.parser());
                ReactivationDialog reactivationDialog2 = this.reactivationDialog;
                if (reactivationDialog2 != null) {
                    reactivationDialog = reactivationDialog2;
                }
                this.reactivationDialog = reactivationDialog;
            } else if (readTag == 50) {
                ManageDialog manageDialog = (ManageDialog) input.readMessageLite(ManageDialog.parser());
                ManageDialog manageDialog2 = this.manageDialog;
                if (manageDialog2 != null) {
                    manageDialog = manageDialog2;
                }
                this.manageDialog = manageDialog;
            } else if (readTag != 58) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                PriceChangeDialog priceChangeDialog = (PriceChangeDialog) input.readMessageLite(PriceChangeDialog.parser());
                PriceChangeDialog priceChangeDialog2 = this.priceChangeDialog;
                if (priceChangeDialog2 != null) {
                    priceChangeDialog = priceChangeDialog2;
                }
                this.priceChangeDialog = priceChangeDialog;
            }
        }
    }
    public static final class Type {
        public static final Type UNKNOWN = new Type();
        public int getNumber() {
            return 0;
        }
    }
}
