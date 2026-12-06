package com.google.common.flogger;

import com.google.common.flogger.util.Checks;

/* loaded from: classes2.dex */
public abstract class LogSite implements LogSiteKey {
    public static final LogSite INVALID = new LogSite() { // from class: com.google.common.flogger.LogSite.1
        @Override // com.google.common.flogger.LogSite
        public String getClassName() {
            return "<unknown class>";
        }

        @Override // com.google.common.flogger.LogSite
        public String getMethodName() {
            return "<unknown method>";
        }

        @Override // com.google.common.flogger.LogSite
        public int getLineNumber() {
            return 0;
        }

        @Override // com.google.common.flogger.LogSite
        public String getFileName() {
            return null;
        }
    };

    public abstract String getClassName();

    public abstract String getFileName();

    public abstract int getLineNumber();

    public abstract String getMethodName();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LogSite{ class=");
        sb.append(getClassName());
        sb.append(", method=");
        sb.append(getMethodName());
        sb.append(", line=");
        sb.append(getLineNumber());
        if (getFileName() != null) {
            sb.append(", file=");
            sb.append(getFileName());
        }
        sb.append(" }");
        return sb.toString();
    }

    @Deprecated
    public static LogSite injectedLogSite(String internalClassName, String methodName, int encodedLineNumber, String sourceFileName) {
        return new InjectedLogSite(internalClassName, methodName, encodedLineNumber, sourceFileName);
    }

    /* loaded from: classes2.dex */
    private static final class InjectedLogSite extends LogSite {
        private final int encodedLineNumber;
        private int hashcode;
        private final String internalClassName;
        private final String methodName;
        private final String sourceFileName;

        private InjectedLogSite(String internalClassName, String methodName, int encodedLineNumber, String sourceFileName) {
            this.hashcode = 0;
            this.internalClassName = (String) Checks.checkNotNull(internalClassName, "class name");
            this.methodName = (String) Checks.checkNotNull(methodName, "method name");
            this.encodedLineNumber = encodedLineNumber;
            this.sourceFileName = sourceFileName;
        }

        @Override // com.google.common.flogger.LogSite
        public String getClassName() {
            return this.internalClassName.replace('/', '.');
        }

        @Override // com.google.common.flogger.LogSite
        public String getMethodName() {
            return this.methodName;
        }

        @Override // com.google.common.flogger.LogSite
        public int getLineNumber() {
            return this.encodedLineNumber & 65535;
        }

        @Override // com.google.common.flogger.LogSite
        public String getFileName() {
            return this.sourceFileName;
        }

        public boolean equals(Object obj) {
            if (obj instanceof InjectedLogSite) {
                InjectedLogSite injectedLogSite = (InjectedLogSite) obj;
                return this.internalClassName.equals(injectedLogSite.internalClassName) && this.methodName.equals(injectedLogSite.methodName) && this.encodedLineNumber == injectedLogSite.encodedLineNumber;
            }
            return false;
        }

        public int hashCode() {
            if (this.hashcode == 0) {
                this.hashcode = ((((4867 + this.internalClassName.hashCode()) * 31) + this.methodName.hashCode()) * 31) + this.encodedLineNumber;
            }
            return this.hashcode;
        }
    }
}
