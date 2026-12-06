package com.google.android.music.models;

import com.google.android.music.models.Coupon;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.music.models.$AutoValue_Coupon  reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C$AutoValue_Coupon extends Coupon {
    private final String code;
    private final String type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_Coupon(String code, String type) {
        if (code == null) {
            throw new NullPointerException("Null code");
        }
        this.code = code;
        if (type == null) {
            throw new NullPointerException("Null type");
        }
        this.type = type;
    }

    @Override // com.google.android.music.models.Coupon
    public String getCode() {
        return this.code;
    }

    @Override // com.google.android.music.models.Coupon
    public String getType() {
        return this.type;
    }

    public String toString() {
        String str = this.code;
        String str2 = this.type;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length());
        sb.append("Coupon{code=");
        sb.append(str);
        sb.append(", type=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Coupon) {
            Coupon coupon = (Coupon) o;
            return this.code.equals(coupon.getCode()) && this.type.equals(coupon.getType());
        }
        return false;
    }

    public int hashCode() {
        return ((this.code.hashCode() ^ 1000003) * 1000003) ^ this.type.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.models.$AutoValue_Coupon$Builder */
    /* loaded from: classes2.dex */
    public static class Builder extends Coupon.Builder {
        private String code;
        private String type;

        @Override // com.google.android.music.models.Coupon.Builder
        public Coupon.Builder setCode(String code) {
            if (code == null) {
                throw new NullPointerException("Null code");
            }
            this.code = code;
            return this;
        }

        @Override // com.google.android.music.models.Coupon.Builder
        public Coupon.Builder setType(String type) {
            if (type == null) {
                throw new NullPointerException("Null type");
            }
            this.type = type;
            return this;
        }

        @Override // com.google.android.music.models.Coupon.Builder
        Coupon autoBuild() {
            String concat = this.code == null ? String.valueOf("").concat(" code") : "";
            if (this.type == null) {
                concat = String.valueOf(concat).concat(" type");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_Coupon(this.code, this.type);
        }
    }
}
