package com.google.common.flogger.parameter;

import com.google.common.flogger.backend.FormatOptions;

/* loaded from: classes.dex */
public abstract class Parameter {
    private final int index;
    private final FormatOptions options;

    /* JADX INFO: Access modifiers changed from: protected */
    public Parameter(FormatOptions formatOptions, int i) {
        if (formatOptions == null) {
            throw new IllegalArgumentException("format options cannot be null");
        }
        if (i < 0) {
            throw new IllegalArgumentException(new StringBuilder(26).append("invalid index: ").append(i).toString());
        }
        this.index = i;
        this.options = formatOptions;
    }

    protected abstract void accept(ParameterVisitor parameterVisitor, Object obj);

    public final void accept(ParameterVisitor parameterVisitor, Object[] objArr) {
        if (getIndex() >= objArr.length) {
            parameterVisitor.visitMissing();
            return;
        }
        Object obj = objArr[getIndex()];
        if (obj != null) {
            accept(parameterVisitor, obj);
        } else {
            parameterVisitor.visitNull();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final FormatOptions getFormatOptions() {
        return this.options;
    }

    public final int getIndex() {
        return this.index;
    }
}
