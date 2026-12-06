package com.google.android.volley;

import com.android.volley.VolleyError;

/* loaded from: classes2.dex */
public abstract class DisplayMessageError extends VolleyError {
    String mDisplayErrorHtml;

    public DisplayMessageError(String str) {
        this.mDisplayErrorHtml = str;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "DisplayErrorMessage[" + this.mDisplayErrorHtml + "]";
    }
}
