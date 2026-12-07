package com.google.wireless.android.play.logging.proto;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class Metalog {

    /* loaded from: classes2.dex */
    public interface LogsUploadAttemptOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PlayMetalogOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class PlayMetalog extends GeneratedMessageLite<PlayMetalog, PlayMetalog.Builder> implements PlayMetalogOrBuilder {
        private static final PlayMetalog DEFAULT_INSTANCE;
        private static volatile Parser<PlayMetalog> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, Exception> exceptions_converter_ = new Internal.ListAdapter.Converter<Integer, Exception>() { // from class: com.google.wireless.android.play.logging.proto.Metalog.PlayMetalog.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public Exception convert(Integer from) {
                Exception forNumber = Exception.forNumber(from.intValue());
                return forNumber == null ? Exception.UNKNOWN_EXCEPTION : forNumber;
            }
        };

        private PlayMetalog() {
        }

        /* loaded from: classes2.dex */
        public enum Exception implements Internal.EnumLite {
            UNKNOWN_EXCEPTION(0),
            INVALID_DEVICE_ID(1),
            NULL_DEVICE_ID(2),
            FAILED_WRITE_LOGS_TO_LOCAL_FILE(3),
            FAILED_CREATE_FILE_FILE_NOT_FOUND_EXCEPTION(4),
            FAILED_CREATE_FILE_IO_EXCEPTION(5),
            FAILED_READ_LOGS_FROM_LOCAL_FILE(6),
            FAILED_SERIALIZE_LOG(7);
            
            private static final Internal.EnumLiteMap<Exception> internalValueMap = new Internal.EnumLiteMap<Exception>() { // from class: com.google.wireless.android.play.logging.proto.Metalog.PlayMetalog.Exception.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Exception findValueByNumber(int number) {
                    return Exception.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Exception forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN_EXCEPTION;
                    case 1:
                        return INVALID_DEVICE_ID;
                    case 2:
                        return NULL_DEVICE_ID;
                    case 3:
                        return FAILED_WRITE_LOGS_TO_LOCAL_FILE;
                    case 4:
                        return FAILED_CREATE_FILE_FILE_NOT_FOUND_EXCEPTION;
                    case 5:
                        return FAILED_CREATE_FILE_IO_EXCEPTION;
                    case 6:
                        return FAILED_READ_LOGS_FROM_LOCAL_FILE;
                    case 7:
                        return FAILED_SERIALIZE_LOG;
                    default:
                        return null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Exception(int value) {
                this.value = value;
            }
        }

        static {
            PlayMetalog playMetalog = new PlayMetalog();
            DEFAULT_INSTANCE = playMetalog;
            GeneratedMessageLite.registerDefaultInstance(PlayMetalog.class, playMetalog);
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PlayMetalog, PlayMetalog.Builder> implements PlayMetalogOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PlayMetalog.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PlayMetalog();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlayMetalog> parser = PARSER;
                    if (parser == null) {
                        synchronized (PlayMetalog.class) {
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
    }

    /* renamed from: com.google.wireless.android.play.logging.proto.Metalog$1  reason: invalid class name */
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

    /* loaded from: classes2.dex */
    public static final class LogsUploadAttempt extends GeneratedMessageLite<LogsUploadAttempt, LogsUploadAttempt.Builder> implements LogsUploadAttemptOrBuilder {
        private static final LogsUploadAttempt DEFAULT_INSTANCE;
        private static volatile Parser<LogsUploadAttempt> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, FlushReason> flushReasons_converter_ = new Internal.ListAdapter.Converter<Integer, FlushReason>() { // from class: com.google.wireless.android.play.logging.proto.Metalog.LogsUploadAttempt.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public FlushReason convert(Integer from) {
                FlushReason forNumber = FlushReason.forNumber(from.intValue());
                return forNumber == null ? FlushReason.UNKNOWN_REASON : forNumber;
            }
        };
        private static final Internal.ListAdapter.Converter<Integer, Exception> exceptions_converter_ = new Internal.ListAdapter.Converter<Integer, Exception>() { // from class: com.google.wireless.android.play.logging.proto.Metalog.LogsUploadAttempt.2
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public Exception convert(Integer from) {
                Exception forNumber = Exception.forNumber(from.intValue());
                return forNumber == null ? Exception.UNKNOWN_EXCEPTION : forNumber;
            }
        };

        private LogsUploadAttempt() {
        }

        /* loaded from: classes2.dex */
        public enum FlushReason implements Internal.EnumLite {
            UNKNOWN_REASON(0),
            APP_START(1),
            BUFFER_FULL(2),
            FLUSH_CALL(3),
            FLUSH_ON_NEXT_UPLOAD(4),
            ALWAYS_FLUSH_BEFORE_UPLOAD(5);
            
            private static final Internal.EnumLiteMap<FlushReason> internalValueMap = new Internal.EnumLiteMap<FlushReason>() { // from class: com.google.wireless.android.play.logging.proto.Metalog.LogsUploadAttempt.FlushReason.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public FlushReason findValueByNumber(int number) {
                    return FlushReason.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static FlushReason forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value != 4) {
                                    if (value == 5) {
                                        return ALWAYS_FLUSH_BEFORE_UPLOAD;
                                    }
                                    return null;
                                }
                                return FLUSH_ON_NEXT_UPLOAD;
                            }
                            return FLUSH_CALL;
                        }
                        return BUFFER_FULL;
                    }
                    return APP_START;
                }
                return UNKNOWN_REASON;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            FlushReason(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum Exception implements Internal.EnumLite {
            UNKNOWN_EXCEPTION(0),
            FAILED_READ_LOGS_FROM_LOCAL_FILE(1),
            FAILED_CONNECT_TO_ODYSSEY(2),
            FAILED_UPLOAD_LOGS_TO_ODYSSEY(3),
            INVALID_RETRY_AFTER_FIELD(4),
            FAILED_HANDLE_RESPONSE_INVALID_PROTO(5),
            FAILED_HANDLE_RESPONSE_ILLEGAL_STATE_EXCEPTION(6),
            FAILED_HANDLE_RESPONSE_IO_EXCEPTION(7),
            FAILED_GET_AUTH_TOKEN_OPERATION_CANCELLED_EXCEPTION(8),
            FAILED_GET_AUTH_TOKEN_AUTHENTICATOR_EXCEPTION(9),
            FAILED_GET_AUTH_TOKEN_IO_EXCEPTION(10),
            FAILED_GET_AUTH_TOKEN_ILLEGAL_ARGUMENT_EXCEPTION(11),
            FAILED_CLOSE_FILE_IO_EXCEPTION(12),
            NO_LOG_FILES_TO_UPLOAD(13);
            
            private static final Internal.EnumLiteMap<Exception> internalValueMap = new Internal.EnumLiteMap<Exception>() { // from class: com.google.wireless.android.play.logging.proto.Metalog.LogsUploadAttempt.Exception.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Exception findValueByNumber(int number) {
                    return Exception.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Exception forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN_EXCEPTION;
                    case 1:
                        return FAILED_READ_LOGS_FROM_LOCAL_FILE;
                    case 2:
                        return FAILED_CONNECT_TO_ODYSSEY;
                    case 3:
                        return FAILED_UPLOAD_LOGS_TO_ODYSSEY;
                    case 4:
                        return INVALID_RETRY_AFTER_FIELD;
                    case 5:
                        return FAILED_HANDLE_RESPONSE_INVALID_PROTO;
                    case 6:
                        return FAILED_HANDLE_RESPONSE_ILLEGAL_STATE_EXCEPTION;
                    case 7:
                        return FAILED_HANDLE_RESPONSE_IO_EXCEPTION;
                    case 8:
                        return FAILED_GET_AUTH_TOKEN_OPERATION_CANCELLED_EXCEPTION;
                    case 9:
                        return FAILED_GET_AUTH_TOKEN_AUTHENTICATOR_EXCEPTION;
                    case 10:
                        return FAILED_GET_AUTH_TOKEN_IO_EXCEPTION;
                    case 11:
                        return FAILED_GET_AUTH_TOKEN_ILLEGAL_ARGUMENT_EXCEPTION;
                    case 12:
                        return FAILED_CLOSE_FILE_IO_EXCEPTION;
                    case 13:
                        return NO_LOG_FILES_TO_UPLOAD;
                    default:
                        return null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Exception(int value) {
                this.value = value;
            }
        }

        static {
            LogsUploadAttempt logsUploadAttempt = new LogsUploadAttempt();
            DEFAULT_INSTANCE = logsUploadAttempt;
            GeneratedMessageLite.registerDefaultInstance(LogsUploadAttempt.class, logsUploadAttempt);
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<LogsUploadAttempt, LogsUploadAttempt.Builder> implements LogsUploadAttemptOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LogsUploadAttempt.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new LogsUploadAttempt();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LogsUploadAttempt> parser = PARSER;
                    if (parser == null) {
                        synchronized (LogsUploadAttempt.class) {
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
    }
}
