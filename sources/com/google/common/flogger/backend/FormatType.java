package com.google.common.flogger.backend;

import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public enum FormatType {
    GENERAL(false, true) { // from class: com.google.common.flogger.backend.FormatType.1
        @Override // com.google.common.flogger.backend.FormatType
        public boolean canFormat(Object arg) {
            return true;
        }
    },
    BOOLEAN(false, false) { // from class: com.google.common.flogger.backend.FormatType.2
        @Override // com.google.common.flogger.backend.FormatType
        public boolean canFormat(Object arg) {
            return arg instanceof Boolean;
        }
    },
    CHARACTER(false, false) { // from class: com.google.common.flogger.backend.FormatType.3
        @Override // com.google.common.flogger.backend.FormatType
        public boolean canFormat(Object arg) {
            if (arg instanceof Character) {
                return true;
            }
            if ((arg instanceof Integer) || (arg instanceof Byte) || (arg instanceof Short)) {
                return Character.isValidCodePoint(((Number) arg).intValue());
            }
            return false;
        }
    },
    INTEGRAL(true, false) { // from class: com.google.common.flogger.backend.FormatType.4
        @Override // com.google.common.flogger.backend.FormatType
        public boolean canFormat(Object arg) {
            return (arg instanceof Integer) || (arg instanceof Long) || (arg instanceof Byte) || (arg instanceof Short) || (arg instanceof BigInteger);
        }
    },
    FLOAT(true, true) { // from class: com.google.common.flogger.backend.FormatType.5
        @Override // com.google.common.flogger.backend.FormatType
        public boolean canFormat(Object arg) {
            return (arg instanceof Double) || (arg instanceof Float) || (arg instanceof BigDecimal);
        }
    };
    
    private final boolean isNumeric;
    private final boolean supportsPrecision;

    public abstract boolean canFormat(Object arg);

    FormatType(boolean isNumeric, boolean supportsPrecision) {
        this.isNumeric = isNumeric;
        this.supportsPrecision = supportsPrecision;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean supportsPrecision() {
        return this.supportsPrecision;
    }
}
