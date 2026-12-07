package com.google.play.music.entitybrowser.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class BatchGetRootEntitiesResponse extends GeneratedMessageLite<BatchGetRootEntitiesResponse, BatchGetRootEntitiesResponse.Builder> implements BatchGetRootEntitiesResponseOrBuilder {
    private static final BatchGetRootEntitiesResponse DEFAULT_INSTANCE;
    private static volatile Parser<BatchGetRootEntitiesResponse> PARSER;
    private Internal.ProtobufList<Entity> entities_ = emptyProtobufList();

    private BatchGetRootEntitiesResponse() {
    }

    public List<Entity> getEntitiesList() {
        return this.entities_;
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<BatchGetRootEntitiesResponse, BatchGetRootEntitiesResponse.Builder> implements BatchGetRootEntitiesResponseOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(BatchGetRootEntitiesResponse.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.play.music.entitybrowser.v1.BatchGetRootEntitiesResponse$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new BatchGetRootEntitiesResponse();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"entities_", Entity.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<BatchGetRootEntitiesResponse> parser = PARSER;
                if (parser == null) {
                    synchronized (BatchGetRootEntitiesResponse.class) {
                        parser = PARSER;
                        if (parser == null) {
                            parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                            PARSER = parser;
                        }
                    }
                }
                return parser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        BatchGetRootEntitiesResponse batchGetRootEntitiesResponse = new BatchGetRootEntitiesResponse();
        DEFAULT_INSTANCE = batchGetRootEntitiesResponse;
        GeneratedMessageLite.registerDefaultInstance(BatchGetRootEntitiesResponse.class, batchGetRootEntitiesResponse);
    }

    public static BatchGetRootEntitiesResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }
}
