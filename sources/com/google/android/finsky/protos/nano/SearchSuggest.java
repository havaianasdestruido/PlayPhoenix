package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.SearchSuggest;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.play.gateway.adapter.phonesky.proto.PhoneskyBackend;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class SearchSuggest {
    private static volatile Suggestion[] _emptyArray;

    /* loaded from: classes.dex */
    public static final class Suggestion extends ExtendableMessageNano<Suggestion> {

        public java.lang.Integer backend_;

        public java.lang.String displayText_;

        public com.google.android.finsky.protos.nano.DocV2 document;

        public com.google.wireless.android.finsky.proto2api.Common.Image image;

        public com.google.android.finsky.protos.nano.Link link;

        public SearchSuggest.NavSuggestion navSuggestion;

        public java.lang.Integer searchBackend_;

        public java.lang.String subtext_;

        public java.lang.String suggestedQuery_;

        public java.lang.Integer type_;

        public com.google.protobuf.nano.FieldArray unknownFieldData;



        public int bitField0_;

        public int cachedSize;



        public boolean excludeFromSearchHistory_;





        public byte[] serverLogsCookie_;








        public static Suggestion[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    if (_emptyArray == null) {
                        _emptyArray = new Suggestion[0];
                    }
                }
            }
        }

        public Suggestion() {
            clear();
        }

        public Suggestion clear() {
            this.bitField0_ = 0;
            this.type_ = SearchSuggest.SuggestType.Id.UNKNOWN == null ? null : Integer.valueOf(SearchSuggest.SuggestType.Id.UNKNOWN.getNumber());
            this.displayText_ = "";
            this.image = null;
            this.link = null;
            this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
            this.document = null;
            this.searchBackend_ = Common.Backend.Id.MULTI_CONTAINER == null ? null : Integer.valueOf(Common.Backend.Id.MULTI_CONTAINER.getNumber());
            this.backend_ = PhoneskyBackend.Backend.UNKNOWN_BACKEND == null ? null : Integer.valueOf(PhoneskyBackend.Backend.UNKNOWN_BACKEND.getNumber());
            this.suggestedQuery_ = "";
            this.navSuggestion = null;
            this.excludeFromSearchHistory_ = false;
            this.subtext_ = "";
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof Suggestion) {
                Suggestion suggestion = (Suggestion) o;
                int i = this.bitField0_;
                int i2 = i & 1;
                int i3 = suggestion.bitField0_;
                if (i2 == (i3 & 1) && this.type_ == suggestion.type_ && (i & 2) == (i3 & 2) && this.displayText_.equals(suggestion.displayText_)) {
                    Common.Image image = this.image;
                    if (image == null) {
                        if (suggestion.image != null) {
                            return false;
                        }
                    } else if (!image.equals(suggestion.image)) {
                        return false;
                    }
                    Link link = this.link;
                    if (link == null) {
                        if (suggestion.link != null) {
                            return false;
                        }
                    } else if (!link.equals(suggestion.link)) {
                        return false;
                    }
                    if ((this.bitField0_ & 4) == (suggestion.bitField0_ & 4) && Arrays.equals(this.serverLogsCookie_, suggestion.serverLogsCookie_)) {
                        DocV2 docV2 = this.document;
                        if (docV2 == null) {
                            if (suggestion.document != null) {
                                return false;
                            }
                        } else if (!docV2.equals(suggestion.document)) {
                            return false;
                        }
                        int i4 = this.bitField0_;
                        int i5 = i4 & 8;
                        int i6 = suggestion.bitField0_;
                        if (i5 == (i6 & 8) && this.searchBackend_ == suggestion.searchBackend_ && (i4 & 16) == (i6 & 16) && this.backend_ == suggestion.backend_ && (i4 & 32) == (i6 & 32) && this.suggestedQuery_.equals(suggestion.suggestedQuery_)) {
                            SearchSuggest.NavSuggestion navSuggestion = this.navSuggestion;
                            if (navSuggestion == null) {
                                if (suggestion.navSuggestion != null) {
                                    return false;
                                }
                            } else if (!navSuggestion.equals(suggestion.navSuggestion)) {
                                return false;
                            }
                            int i7 = this.bitField0_;
                            int i8 = i7 & 64;
                            int i9 = suggestion.bitField0_;
                            if (i8 == (i9 & 64) && this.excludeFromSearchHistory_ == suggestion.excludeFromSearchHistory_ && (i7 & 128) == (i9 & 128) && this.subtext_.equals(suggestion.subtext_)) {
                                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                    return suggestion.unknownFieldData == null || suggestion.unknownFieldData.isEmpty();
                                }
                                return this.unknownFieldData.equals(suggestion.unknownFieldData);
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
            Integer num = this.type_;
            if (num != null) {
                hashCode = (hashCode * 31) + num.intValue();
            }
            int hashCode2 = (hashCode * 31) + this.displayText_.hashCode();
            Common.Image image = this.image;
            int i = 0;
            int hashCode3 = (hashCode2 * 31) + (image == null ? 0 : image.hashCode());
            Link link = this.link;
            int hashCode4 = (((hashCode3 * 31) + (link == null ? 0 : link.hashCode())) * 31) + Arrays.hashCode(this.serverLogsCookie_);
            DocV2 docV2 = this.document;
            int hashCode5 = (hashCode4 * 31) + (docV2 == null ? 0 : docV2.hashCode());
            Integer num2 = this.searchBackend_;
            if (num2 != null) {
                hashCode5 = (hashCode5 * 31) + num2.intValue();
            }
            Integer num3 = this.backend_;
            if (num3 != null) {
                hashCode5 = (hashCode5 * 31) + num3.intValue();
            }
            int hashCode6 = (hashCode5 * 31) + this.suggestedQuery_.hashCode();
            SearchSuggest.NavSuggestion navSuggestion = this.navSuggestion;
            int hashCode7 = ((((((hashCode6 * 31) + (navSuggestion == null ? 0 : navSuggestion.hashCode())) * 31) + (this.excludeFromSearchHistory_ ? 1231 : 1237)) * 31) + this.subtext_.hashCode()) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode7 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Integer num;
            Integer num2;
            Integer num3;
            if ((this.bitField0_ & 1) != 0 && (num3 = this.type_) != null) {
                output.writeInt32(1, num3.intValue());
            }
            if ((this.bitField0_ & 32) != 0) {
                output.writeString(2, this.suggestedQuery_);
            }
            SearchSuggest.NavSuggestion navSuggestion = this.navSuggestion;
            if (navSuggestion != null) {
                output.writeMessageLite(3, navSuggestion);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeBytes(4, this.serverLogsCookie_);
            }
            Common.Image image = this.image;
            if (image != null) {
                output.writeMessageLite(5, image);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeString(6, this.displayText_);
            }
            Link link = this.link;
            if (link != null) {
                output.writeMessage(7, link);
            }
            DocV2 docV2 = this.document;
            if (docV2 != null) {
                output.writeMessage(8, docV2);
            }
            if ((this.bitField0_ & 8) != 0 && (num2 = this.searchBackend_) != null) {
                output.writeInt32(9, num2.intValue());
            }
            if ((this.bitField0_ & 64) != 0) {
                output.writeBool(10, this.excludeFromSearchHistory_);
            }
            if ((this.bitField0_ & 128) != 0) {
                output.writeString(11, this.subtext_);
            }
            if ((this.bitField0_ & 16) != 0 && (num = this.backend_) != null) {
                output.writeInt32(12, num.intValue());
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            Integer num;
            Integer num2;
            Integer num3;
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0 && (num3 = this.type_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, num3.intValue());
            }
            if ((this.bitField0_ & 32) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.suggestedQuery_);
            }
            SearchSuggest.NavSuggestion navSuggestion = this.navSuggestion;
            if (navSuggestion != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(3, navSuggestion);
            }
            if ((this.bitField0_ & 4) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(4, this.serverLogsCookie_);
            }
            Common.Image image = this.image;
            if (image != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(5, image);
            }
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.displayText_);
            }
            Link link = this.link;
            if (link != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, link);
            }
            DocV2 docV2 = this.document;
            if (docV2 != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(8, docV2);
            }
            if ((this.bitField0_ & 8) != 0 && (num2 = this.searchBackend_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(9, num2.intValue());
            }
            if ((this.bitField0_ & 64) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(10, this.excludeFromSearchHistory_);
            }
            if ((this.bitField0_ & 128) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(11, this.subtext_);
            }
            if ((this.bitField0_ & 16) != 0 && (num = this.backend_) != null) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(12, num.intValue());
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public Suggestion mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.bitField0_ |= 1;
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        if (readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4) {
                            this.type_ = Integer.valueOf(readInt32);
                            this.bitField0_ |= 1;
                            break;
                        } else {
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                            break;
                        }
                    case 18:
                        this.suggestedQuery_ = input.readString();
                        this.bitField0_ |= 32;
                        break;
                    case 26:
                        SearchSuggest.NavSuggestion navSuggestion = (SearchSuggest.NavSuggestion) input.readMessageLite(SearchSuggest.NavSuggestion.parser());
                        SearchSuggest.NavSuggestion navSuggestion2 = this.navSuggestion;
                        if (navSuggestion2 != null) {
                            navSuggestion = navSuggestion2;
                        }
                        this.navSuggestion = navSuggestion;
                        break;
                    case 34:
                        this.serverLogsCookie_ = input.readBytes();
                        this.bitField0_ |= 4;
                        break;
                    case 42:
                        Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                        Common.Image image2 = this.image;
                        if (image2 != null) {
                            image = image2;
                        }
                        this.image = image;
                        break;
                    case 50:
                        this.displayText_ = input.readString();
                        this.bitField0_ |= 2;
                        break;
                    case 58:
                        if (this.link == null) {
                            this.link = new Link();
                        }
                        input.readMessage(this.link);
                        break;
                    case 66:
                        if (this.document == null) {
                            this.document = new DocV2();
                        }
                        input.readMessage(this.document);
                        break;
                    case 72:
                        this.bitField0_ |= 8;
                        int position2 = input.getPosition();
                        int readInt322 = input.readInt32();
                        switch (readInt322) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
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
                                this.searchBackend_ = Integer.valueOf(readInt322);
                                this.bitField0_ |= 8;
                                continue;
                            case 8:
                            default:
                                input.rewindToPosition(position2);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    case 80:
                        this.excludeFromSearchHistory_ = input.readBool();
                        this.bitField0_ |= 64;
                        break;
                    case 90:
                        this.subtext_ = input.readString();
                        this.bitField0_ |= 128;
                        break;
                    case 96:
                        this.bitField0_ |= 16;
                        int position3 = input.getPosition();
                        int readInt323 = input.readInt32();
                        switch (readInt323) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                this.backend_ = Integer.valueOf(readInt323);
                                this.bitField0_ |= 16;
                                continue;
                            default:
                                input.rewindToPosition(position3);
                                storeUnknownField(input, readTag);
                                continue;
                        }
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

    /* loaded from: classes.dex */
    public static final class SearchSuggestResponse extends ExtendableMessageNano<SearchSuggestResponse> {
        public SearchSuggest.Suggestion[] suggestion;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public int bitField0_;

        public int cachedSize;

        public byte[] serverLogsCookie_;






        public SearchSuggestResponse() {
            clear();
        }

        public SearchSuggestResponse clear() {
            this.bitField0_ = 0;
            this.suggestion = Suggestion.emptyArray();
            this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof SearchSuggestResponse) {
                SearchSuggestResponse searchSuggestResponse = (SearchSuggestResponse) o;
                if (InternalNano.equals(this.suggestion, searchSuggestResponse.suggestion) && (this.bitField0_ & 1) == (searchSuggestResponse.bitField0_ & 1) && Arrays.equals(this.serverLogsCookie_, searchSuggestResponse.serverLogsCookie_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return searchSuggestResponse.unknownFieldData == null || searchSuggestResponse.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(searchSuggestResponse.unknownFieldData);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int hashCode = (((((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.suggestion)) * 31) + Arrays.hashCode(this.serverLogsCookie_)) * 31;
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                i = 0;
            } else {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Suggestion[] suggestionArr = this.suggestion;
            if (suggestionArr != null && suggestionArr.length > 0) {
                int i = 0;
                while (true) {
                    Suggestion[] suggestionArr2 = this.suggestion;
                    if (i >= suggestionArr2.length) {
                        break;
                    }
                    Suggestion suggestion = suggestionArr2[i];
                    if (suggestion != null) {
                        output.writeMessage(1, suggestion);
                    }
                    i++;
                }
            }
            if ((this.bitField0_ & 1) != 0) {
                output.writeBytes(2, this.serverLogsCookie_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            Suggestion[] suggestionArr = this.suggestion;
            if (suggestionArr != null && suggestionArr.length > 0) {
                int i = 0;
                while (true) {
                    Suggestion[] suggestionArr2 = this.suggestion;
                    if (i >= suggestionArr2.length) {
                        break;
                    }
                    Suggestion suggestion = suggestionArr2[i];
                    if (suggestion != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, suggestion);
                    }
                    i++;
                }
            }
            if ((this.bitField0_ & 1) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.serverLogsCookie_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public SearchSuggestResponse mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                    Suggestion[] suggestionArr = this.suggestion;
                    int length = suggestionArr == null ? 0 : suggestionArr.length;
                    int i = repeatedFieldArrayLength + length;
                    Suggestion[] suggestionArr2 = new Suggestion[i];
                    if (length != 0) {
                        System.arraycopy(this.suggestion, 0, suggestionArr2, 0, length);
                    }
                    while (length < i - 1) {
                        suggestionArr2[length] = new Suggestion();
                        input.readMessage(suggestionArr2[length]);
                        input.readTag();
                        length++;
                    }
                    suggestionArr2[length] = new Suggestion();
                    input.readMessage(suggestionArr2[length]);
                    this.suggestion = suggestionArr2;
                } else if (readTag != 18) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    this.serverLogsCookie_ = input.readBytes();
                    this.bitField0_ |= 1;
                }
            }
        }
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class NavSuggestion extends ExtendableMessageNano<NavSuggestion> {
        public NavSuggestion clear() {
            return this;
        }

        @Override
        public NavSuggestion mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    public static final class SuggestType {
        public static final class Id {
            public static final Id UNKNOWN = new Id();
            public int getNumber() {
                return 0;
            }
        }
    }
}
