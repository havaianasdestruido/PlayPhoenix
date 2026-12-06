package com.google.protobuf;

import java.io.InputStream;

/* loaded from: classes2.dex */
public interface Parser<MessageType> {
    MessageType parseDelimitedFrom(InputStream input) throws InvalidProtocolBufferException;

    MessageType parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException;

    MessageType parseFrom(InputStream input) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] data) throws InvalidProtocolBufferException;

    MessageType parseFrom(byte[] data, int off, int len) throws InvalidProtocolBufferException;

    MessageType parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException;
}
