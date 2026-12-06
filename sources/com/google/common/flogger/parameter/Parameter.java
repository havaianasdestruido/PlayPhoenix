package com.google.common.flogger.parameter;

import com.google.common.flogger.backend.FormatOptions;

/* loaded from: classes2.dex */
public abstract class Parameter {
    private final int index;
    private final FormatOptions options;

    protected abstract void accept(ParameterVisitor visitor, Object value);

    /* JADX INFO: Access modifiers changed from: protected */
    public Parameter(FormatOptions options, int index) {
        if (options == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (index < 0) {
            StringBuilder sb = new StringBuilder(26);
            sb.append("invalid index: ");
            sb.append(index);
            throw new IllegalArgumentException(sb.toString());
        }
        this.index = index;
        this.options = options;
    }

    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final FormatOptions getFormatOptions() {
        return this.options;
    }

    public final void accept(ParameterVisitor visitor, Object[] args) {
        if (getIndex() < args.length) {
            Object obj = args[getIndex()];
            if (obj != null) {
                accept(visitor, obj);
                return;
            } else {
                visitor.visitNull();
                return;
            }
        }
        visitor.visitMissing();
    }
}
