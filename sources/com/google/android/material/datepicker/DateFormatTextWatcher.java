package com.google.android.material.datepicker;
import com.google.android.music.R;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;

/* loaded from: classes.dex */
abstract class DateFormatTextWatcher implements TextWatcher {
    private final CalendarConstraints constraints;
    private final DateFormat dateFormat;
    private final String invalidFormat;
    private final String outOfRange;
    private final String pattern;
    private final TextInputLayout textInputLayout;

    abstract void onValidDate(Long day);

    /* JADX INFO: Access modifiers changed from: package-private */
    public DateFormatTextWatcher(String pattern, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints constraints) {
        this.pattern = pattern;
        this.dateFormat = dateFormat;
        this.textInputLayout = textInputLayout;
        this.constraints = constraints;
        this.invalidFormat = textInputLayout.getContext().getString(R.string.mtrl_picker_invalid_format);
        this.outOfRange = textInputLayout.getContext().getString(R.string.mtrl_picker_out_of_range);
    }

    void onInvalidDate() {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        if (TextUtils.isEmpty(s)) {
            this.textInputLayout.setError(null);
            onValidDate(null);
            return;
        }
        try {
            Date parse = this.dateFormat.parse(s.toString());
            this.textInputLayout.setError(null);
            long time = parse.getTime();
            if (this.constraints.getDateValidator().isValid(time) && this.constraints.isWithinBounds(time)) {
                onValidDate(Long.valueOf(parse.getTime()));
            } else {
                this.textInputLayout.setError(String.format(this.outOfRange, DateStrings.getDateString(time)));
                onInvalidDate();
            }
        } catch (ParseException e) {
            this.textInputLayout.setError(String.format(this.invalidFormat, this.pattern));
            onInvalidDate();
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
    }
}
