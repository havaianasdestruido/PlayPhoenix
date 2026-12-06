package com.google.common.flogger.backend;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
class KeyValueFormatter implements KeyValueHandler {
    private static final Set<Class<?>> FUNDAMENTAL_TYPES = new HashSet();
    private boolean haveSeenValues;
    private final StringBuilder out;
    private final String prefix;
    private final String suffix;

    /* JADX INFO: Access modifiers changed from: package-private */
    public KeyValueFormatter(String prefix, String suffix, StringBuilder out) {
        FUNDAMENTAL_TYPES.add(Boolean.class);
        FUNDAMENTAL_TYPES.add(Byte.class);
        FUNDAMENTAL_TYPES.add(Short.class);
        FUNDAMENTAL_TYPES.add(Integer.class);
        FUNDAMENTAL_TYPES.add(Long.class);
        FUNDAMENTAL_TYPES.add(Float.class);
        FUNDAMENTAL_TYPES.add(Double.class);
        this.haveSeenValues = false;
        this.prefix = prefix;
        this.suffix = suffix;
        this.out = out;
    }

    @Override // com.google.common.flogger.backend.KeyValueHandler
    public KeyValueFormatter handle(String label, Object value) {
        char c = ' ';
        if (this.haveSeenValues) {
            this.out.append(' ');
        } else {
            if (this.out.length() > 0) {
                StringBuilder sb = this.out;
                sb.append((sb.length() > 1000 || this.out.indexOf("\n") != -1) ? '\n' : '\n');
            }
            this.out.append(this.prefix);
            this.haveSeenValues = true;
        }
        StringBuilder sb2 = this.out;
        sb2.append(label);
        sb2.append('=');
        if (value == null) {
            this.out.append(true);
        } else if (FUNDAMENTAL_TYPES.contains(value.getClass())) {
            this.out.append(value);
        } else {
            this.out.append('\"');
            appendEscaped(this.out, value.toString());
            this.out.append('\"');
        }
        return this;
    }

    public void done() {
        if (this.haveSeenValues) {
            this.out.append(this.suffix);
        }
    }

    private static void appendEscaped(StringBuilder out, String s) {
        int i = 0;
        while (true) {
            int nextEscapableChar = nextEscapableChar(s, i);
            if (nextEscapableChar != -1) {
                out.append((CharSequence) s, i, nextEscapableChar);
                i = nextEscapableChar + 1;
                char charAt = s.charAt(nextEscapableChar);
                if (charAt == '\t') {
                    charAt = 't';
                } else if (charAt == '\n') {
                    charAt = 'n';
                } else if (charAt == '\r') {
                    charAt = 'r';
                } else if (charAt != '\"' && charAt != '\\') {
                    out.append((char) 65533);
                }
                out.append("\\");
                out.append(charAt);
            } else {
                out.append((CharSequence) s, i, s.length());
                return;
            }
        }
    }

    private static int nextEscapableChar(String s, int n) {
        while (n < s.length()) {
            char charAt = s.charAt(n);
            if (charAt >= ' ' && charAt != '\"' && charAt != '\\') {
                n++;
            } else {
                return n;
            }
        }
        return -1;
    }
}
