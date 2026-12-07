package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.AllKnownExperiments;
import com.google.wireless.android.finsky.dfe.proto2api.ServerMetadata;

import com.google.android.finsky.protos.nano.SearchSuggest;
import com.google.android.finsky.protos.nano.UserProfile;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.wireless.android.finsky.dfe.api.proto2api.PlayPlusProfileResponse;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class PlayResponse {

    /* loaded from: classes.dex */
    public static final class PlayResponseWrapper extends ExtendableMessageNano<PlayResponseWrapper> {
        public com.google.android.finsky.protos.nano.ServerCommands commands;

        public com.google.android.finsky.protos.nano.PlayResponse.PlayPayload payload;

        public com.google.android.finsky.protos.nano.PreFetch[] preFetch;

        public com.google.wireless.android.finsky.dfe.proto2api.ServerMetadata serverMetadata;

        public com.google.protobuf.nano.FieldArray unknownFieldData;





        public int cachedSize;













        public PlayResponseWrapper() {
            clear();
        }

        public PlayResponseWrapper clear() {
            this.payload = null;
            this.commands = null;
            this.preFetch = PreFetch.emptyArray();
            this.serverMetadata = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof PlayResponseWrapper) {
                PlayResponseWrapper playResponseWrapper = (PlayResponseWrapper) o;
                PlayPayload playPayload = this.payload;
                if (playPayload == null) {
                    if (playResponseWrapper.payload != null) {
                        return false;
                    }
                } else if (!playPayload.equals(playResponseWrapper.payload)) {
                    return false;
                }
                ServerCommands serverCommands = this.commands;
                if (serverCommands == null) {
                    if (playResponseWrapper.commands != null) {
                        return false;
                    }
                } else if (!serverCommands.equals(playResponseWrapper.commands)) {
                    return false;
                }
                if (InternalNano.equals(this.preFetch, playResponseWrapper.preFetch)) {
                    ServerMetadata serverMetadata = this.serverMetadata;
                    if (serverMetadata == null) {
                        if (playResponseWrapper.serverMetadata != null) {
                            return false;
                        }
                    } else if (!serverMetadata.equals(playResponseWrapper.serverMetadata)) {
                        return false;
                    }
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return playResponseWrapper.unknownFieldData == null || playResponseWrapper.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(playResponseWrapper.unknownFieldData);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = 527 + getClass().getName().hashCode();
            PlayPayload playPayload = this.payload;
            int i = 0;
            int hashCode2 = (hashCode * 31) + (playPayload == null ? 0 : playPayload.hashCode());
            ServerCommands serverCommands = this.commands;
            int hashCode3 = (((hashCode2 * 31) + (serverCommands == null ? 0 : serverCommands.hashCode())) * 31) + InternalNano.hashCode(this.preFetch);
            ServerMetadata serverMetadata = this.serverMetadata;
            int hashCode4 = ((hashCode3 * 31) + (serverMetadata == null ? 0 : serverMetadata.hashCode())) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode4 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            PlayPayload playPayload = this.payload;
            if (playPayload != null) {
                output.writeMessage(1, playPayload);
            }
            ServerCommands serverCommands = this.commands;
            if (serverCommands != null) {
                output.writeMessage(2, serverCommands);
            }
            PreFetch[] preFetchArr = this.preFetch;
            if (preFetchArr != null && preFetchArr.length > 0) {
                int i = 0;
                while (true) {
                    PreFetch[] preFetchArr2 = this.preFetch;
                    if (i >= preFetchArr2.length) {
                        break;
                    }
                    PreFetch preFetch = preFetchArr2[i];
                    if (preFetch != null) {
                        output.writeMessage(3, preFetch);
                    }
                    i++;
                }
            }
            ServerMetadata serverMetadata = this.serverMetadata;
            if (serverMetadata != null) {
                output.writeMessageLite(4, serverMetadata);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            PlayPayload playPayload = this.payload;
            if (playPayload != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, playPayload);
            }
            ServerCommands serverCommands = this.commands;
            if (serverCommands != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, serverCommands);
            }
            PreFetch[] preFetchArr = this.preFetch;
            if (preFetchArr != null && preFetchArr.length > 0) {
                int i = 0;
                while (true) {
                    PreFetch[] preFetchArr2 = this.preFetch;
                    if (i >= preFetchArr2.length) {
                        break;
                    }
                    PreFetch preFetch = preFetchArr2[i];
                    if (preFetch != null) {
                        computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, preFetch);
                    }
                    i++;
                }
            }
            ServerMetadata serverMetadata = this.serverMetadata;
            if (serverMetadata != null) {
                return computeSerializedSize + CodedOutputStream.computeMessageSize(4, serverMetadata);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public PlayResponseWrapper mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    if (this.payload == null) {
                        this.payload = new PlayPayload();
                    }
                    input.readMessage(this.payload);
                } else if (readTag == 18) {
                    if (this.commands == null) {
                        this.commands = new ServerCommands();
                    }
                    input.readMessage(this.commands);
                } else if (readTag == 26) {
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 26);
                    PreFetch[] preFetchArr = this.preFetch;
                    int length = preFetchArr == null ? 0 : preFetchArr.length;
                    int i = repeatedFieldArrayLength + length;
                    PreFetch[] preFetchArr2 = new PreFetch[i];
                    if (length != 0) {
                        System.arraycopy(this.preFetch, 0, preFetchArr2, 0, length);
                    }
                    while (length < i - 1) {
                        preFetchArr2[length] = new PreFetch();
                        input.readMessage(preFetchArr2[length]);
                        input.readTag();
                        length++;
                    }
                    preFetchArr2[length] = new PreFetch();
                    input.readMessage(preFetchArr2[length]);
                    this.preFetch = preFetchArr2;
                } else if (readTag != 34) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    ServerMetadata serverMetadata = (ServerMetadata) input.readMessageLite(ServerMetadata.parser());
                    ServerMetadata serverMetadata2 = this.serverMetadata;
                    if (serverMetadata2 != null) {
                        serverMetadata = serverMetadata2;
                    }
                    this.serverMetadata = serverMetadata;
                }
            }
        }

        public static PlayResponseWrapper parseFrom(byte[] data) throws InvalidProtocolBufferNanoException {
            return (PlayResponseWrapper) MessageNano.mergeFrom(new PlayResponseWrapper(), data);
        }
    }

    /* loaded from: classes.dex */
    public static final class PlayPayload extends ExtendableMessageNano<PlayPayload> {
        public com.google.wireless.android.finsky.dfe.proto2api.AllKnownExperiments.AllKnownExperimentsResponse allKnownExperimentsResponse;

        public com.google.android.finsky.protos.nano.ExperimentsResponse experimentsResponse;

        public com.google.wireless.android.finsky.dfe.api.proto2api.PlayPlusProfileResponse oBSOLETEPlusProfileResponse;

        public com.google.android.finsky.protos.nano.PlusProfileResponse plusProfileResponse;

        public com.google.android.finsky.protos.nano.SearchSuggest.SearchSuggestResponse searchSuggestResponse;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public com.google.android.finsky.protos.nano.UserProfile.UserProfileResponse userProfileResponse;


        public int cachedSize;










        public PlayPayload() {
            clear();
        }

        public PlayPayload clear() {
            this.oBSOLETEPlusProfileResponse = null;
            this.plusProfileResponse = null;
            this.experimentsResponse = null;
            this.allKnownExperimentsResponse = null;
            this.userProfileResponse = null;
            this.searchSuggestResponse = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof PlayPayload) {
                PlayPayload playPayload = (PlayPayload) o;
                PlayPlusProfileResponse playPlusProfileResponse = this.oBSOLETEPlusProfileResponse;
                if (playPlusProfileResponse == null) {
                    if (playPayload.oBSOLETEPlusProfileResponse != null) {
                        return false;
                    }
                } else if (!playPlusProfileResponse.equals(playPayload.oBSOLETEPlusProfileResponse)) {
                    return false;
                }
                PlusProfileResponse plusProfileResponse = this.plusProfileResponse;
                if (plusProfileResponse == null) {
                    if (playPayload.plusProfileResponse != null) {
                        return false;
                    }
                } else if (!plusProfileResponse.equals(playPayload.plusProfileResponse)) {
                    return false;
                }
                ExperimentsResponse experimentsResponse = this.experimentsResponse;
                if (experimentsResponse == null) {
                    if (playPayload.experimentsResponse != null) {
                        return false;
                    }
                } else if (!experimentsResponse.equals(playPayload.experimentsResponse)) {
                    return false;
                }
                AllKnownExperiments.AllKnownExperimentsResponse allKnownExperimentsResponse = this.allKnownExperimentsResponse;
                if (allKnownExperimentsResponse == null) {
                    if (playPayload.allKnownExperimentsResponse != null) {
                        return false;
                    }
                } else if (!allKnownExperimentsResponse.equals(playPayload.allKnownExperimentsResponse)) {
                    return false;
                }
                UserProfile.UserProfileResponse userProfileResponse = this.userProfileResponse;
                if (userProfileResponse == null) {
                    if (playPayload.userProfileResponse != null) {
                        return false;
                    }
                } else if (!userProfileResponse.equals(playPayload.userProfileResponse)) {
                    return false;
                }
                SearchSuggest.SearchSuggestResponse searchSuggestResponse = this.searchSuggestResponse;
                if (searchSuggestResponse == null) {
                    if (playPayload.searchSuggestResponse != null) {
                        return false;
                    }
                } else if (!searchSuggestResponse.equals(playPayload.searchSuggestResponse)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return playPayload.unknownFieldData == null || playPayload.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(playPayload.unknownFieldData);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = 527 + getClass().getName().hashCode();
            PlayPlusProfileResponse playPlusProfileResponse = this.oBSOLETEPlusProfileResponse;
            int i = 0;
            int hashCode2 = (hashCode * 31) + (playPlusProfileResponse == null ? 0 : playPlusProfileResponse.hashCode());
            PlusProfileResponse plusProfileResponse = this.plusProfileResponse;
            int hashCode3 = (hashCode2 * 31) + (plusProfileResponse == null ? 0 : plusProfileResponse.hashCode());
            ExperimentsResponse experimentsResponse = this.experimentsResponse;
            int hashCode4 = (hashCode3 * 31) + (experimentsResponse == null ? 0 : experimentsResponse.hashCode());
            AllKnownExperiments.AllKnownExperimentsResponse allKnownExperimentsResponse = this.allKnownExperimentsResponse;
            int hashCode5 = (hashCode4 * 31) + (allKnownExperimentsResponse == null ? 0 : allKnownExperimentsResponse.hashCode());
            UserProfile.UserProfileResponse userProfileResponse = this.userProfileResponse;
            int hashCode6 = (hashCode5 * 31) + (userProfileResponse == null ? 0 : userProfileResponse.hashCode());
            SearchSuggest.SearchSuggestResponse searchSuggestResponse = this.searchSuggestResponse;
            int hashCode7 = ((hashCode6 * 31) + (searchSuggestResponse == null ? 0 : searchSuggestResponse.hashCode())) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode7 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            PlayPlusProfileResponse playPlusProfileResponse = this.oBSOLETEPlusProfileResponse;
            if (playPlusProfileResponse != null) {
                output.writeMessageLite(1, playPlusProfileResponse);
            }
            PlusProfileResponse plusProfileResponse = this.plusProfileResponse;
            if (plusProfileResponse != null) {
                output.writeMessage(2, plusProfileResponse);
            }
            ExperimentsResponse experimentsResponse = this.experimentsResponse;
            if (experimentsResponse != null) {
                output.writeMessage(3, experimentsResponse);
            }
            AllKnownExperiments.AllKnownExperimentsResponse allKnownExperimentsResponse = this.allKnownExperimentsResponse;
            if (allKnownExperimentsResponse != null) {
                output.writeMessageLite(4, allKnownExperimentsResponse);
            }
            UserProfile.UserProfileResponse userProfileResponse = this.userProfileResponse;
            if (userProfileResponse != null) {
                output.writeMessage(5, userProfileResponse);
            }
            SearchSuggest.SearchSuggestResponse searchSuggestResponse = this.searchSuggestResponse;
            if (searchSuggestResponse != null) {
                output.writeMessage(6, searchSuggestResponse);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            PlayPlusProfileResponse playPlusProfileResponse = this.oBSOLETEPlusProfileResponse;
            if (playPlusProfileResponse != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(1, playPlusProfileResponse);
            }
            PlusProfileResponse plusProfileResponse = this.plusProfileResponse;
            if (plusProfileResponse != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, plusProfileResponse);
            }
            ExperimentsResponse experimentsResponse = this.experimentsResponse;
            if (experimentsResponse != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, experimentsResponse);
            }
            AllKnownExperiments.AllKnownExperimentsResponse allKnownExperimentsResponse = this.allKnownExperimentsResponse;
            if (allKnownExperimentsResponse != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(4, allKnownExperimentsResponse);
            }
            UserProfile.UserProfileResponse userProfileResponse = this.userProfileResponse;
            if (userProfileResponse != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, userProfileResponse);
            }
            SearchSuggest.SearchSuggestResponse searchSuggestResponse = this.searchSuggestResponse;
            if (searchSuggestResponse != null) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(6, searchSuggestResponse);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public PlayPayload mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                if (readTag == 0) {
                    return this;
                }
                if (readTag == 10) {
                    PlayPlusProfileResponse playPlusProfileResponse = (PlayPlusProfileResponse) input.readMessageLite(PlayPlusProfileResponse.parser());
                    PlayPlusProfileResponse playPlusProfileResponse2 = this.oBSOLETEPlusProfileResponse;
                    if (playPlusProfileResponse2 != null) {
                        playPlusProfileResponse = playPlusProfileResponse2;
                    }
                    this.oBSOLETEPlusProfileResponse = playPlusProfileResponse;
                } else if (readTag == 18) {
                    if (this.plusProfileResponse == null) {
                        this.plusProfileResponse = new PlusProfileResponse();
                    }
                    input.readMessage(this.plusProfileResponse);
                } else if (readTag == 26) {
                    if (this.experimentsResponse == null) {
                        this.experimentsResponse = new ExperimentsResponse();
                    }
                    input.readMessage(this.experimentsResponse);
                } else if (readTag == 34) {
                    AllKnownExperiments.AllKnownExperimentsResponse allKnownExperimentsResponse = (AllKnownExperiments.AllKnownExperimentsResponse) input.readMessageLite(AllKnownExperiments.AllKnownExperimentsResponse.parser());
                    AllKnownExperiments.AllKnownExperimentsResponse allKnownExperimentsResponse2 = this.allKnownExperimentsResponse;
                    if (allKnownExperimentsResponse2 != null) {
                        allKnownExperimentsResponse = allKnownExperimentsResponse2;
                    }
                    this.allKnownExperimentsResponse = allKnownExperimentsResponse;
                } else if (readTag == 42) {
                    if (this.userProfileResponse == null) {
                        this.userProfileResponse = new UserProfile.UserProfileResponse();
                    }
                    input.readMessage(this.userProfileResponse);
                } else if (readTag != 50) {
                    if (!super.storeUnknownField(input, readTag)) {
                        return this;
                    }
                } else {
                    if (this.searchSuggestResponse == null) {
                        this.searchSuggestResponse = new SearchSuggest.SearchSuggestResponse();
                    }
                    input.readMessage(this.searchSuggestResponse);
                }
            }
        }
    }
}
