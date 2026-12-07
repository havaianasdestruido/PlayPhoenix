package com.google.protobuf;

/* loaded from: classes2.dex */
public abstract class AbstractMutableMessageLite implements MutableMessageLite {
    @Override
    public MutableMessageLite clone() {
        throw new UnsupportedOperationException();
    }
    private boolean isMutable = true;
    protected int cachedSize = -1;

    // @Override // com.google.protobuf.MutableMessageLite
    /* renamed from: clone */
    public MutableMessageLite m9clone() {
        throw new UnsupportedOperationException("clone() should be implemented by subclasses.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UninitializedMessageException newUninitializedMessageException() {
        return new UninitializedMessageException(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isProto1Group() {
        return false;
    }
}
