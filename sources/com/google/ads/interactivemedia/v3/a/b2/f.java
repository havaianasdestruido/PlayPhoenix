package com.google.ads.interactivemedia.v3.a.b2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.f reason: Phase01 Java package rename for package/type collision */

import java.math.BigDecimal;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class f extends Number {

    /* renamed from: a  reason: collision with root package name */
    private final String f76a;

    public f(String str) {
        this.f76a = str;
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            return Integer.parseInt(this.f76a);
        } catch (NumberFormatException e) {
            try {
                return (int) Long.parseLong(this.f76a);
            } catch (NumberFormatException e2) {
                return new BigDecimal(this.f76a).intValue();
            }
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f76a);
        } catch (NumberFormatException e) {
            return new BigDecimal(this.f76a).longValue();
        }
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f76a);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f76a);
    }

    public String toString() {
        return this.f76a;
    }

    public int hashCode() {
        return this.f76a.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            String str = this.f76a;
            String str2 = ((f) obj).f76a;
            return str == str2 || str.equals(str2);
        }
        return false;
    }
}
