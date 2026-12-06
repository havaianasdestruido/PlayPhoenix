package com.google.common.flogger.parameter;

import com.google.common.flogger.backend.FormatChar;
import com.google.common.flogger.backend.FormatOptions;

/* loaded from: classes2.dex */
public interface ParameterVisitor {
    void visit(Object value, FormatChar format, FormatOptions options);

    void visitDateTime(Object value, DateTimeFormat format, FormatOptions options);

    void visitMissing();

    void visitNull();
}
