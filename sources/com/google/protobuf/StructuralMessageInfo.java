package com.google.protobuf;

/* loaded from: classes2.dex */
final class StructuralMessageInfo implements MessageInfo {
    private int[] checkInitialized = null;
    private MessageLite defaultInstance = null;
    private FieldInfo[] fields = null;
    private boolean messageSetWireFormat = false;
    private ProtoSyntax syntax = null;

    @Override // com.google.protobuf.MessageInfo
    public ProtoSyntax getSyntax() {
        return this.syntax;
    }

    @Override // com.google.protobuf.MessageInfo
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    public FieldInfo[] getFields() {
        return this.fields;
    }

    @Override // com.google.protobuf.MessageInfo
    public MessageLite getDefaultInstance() {
        return this.defaultInstance;
    }
}
