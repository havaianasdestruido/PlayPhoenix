package com.google.android.music.features.models;

import android.content.Context;
import com.google.android.music.features.models.FeatureContext;

/* loaded from: classes2.dex */
final class AutoValue_FeatureContext extends FeatureContext {
    private final Context context;

    private AutoValue_FeatureContext(Context context) {
        this.context = context;
    }

    @Override // com.google.android.music.features.models.FeatureContext
    public Context context() {
        return this.context;
    }

    public String toString() {
        String valueOf = String.valueOf(this.context);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
        sb.append("FeatureContext{context=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof FeatureContext) {
            return this.context.equals(((FeatureContext) o).context());
        }
        return false;
    }

    public int hashCode() {
        return this.context.hashCode() ^ 1000003;
    }

    /* loaded from: classes2.dex */
    static final class Builder extends FeatureContext.Builder {
        private Context context;

        @Override // com.google.android.music.features.models.FeatureContext.Builder
        public FeatureContext.Builder context(Context context) {
            if (context == null) {
                throw new NullPointerException("Null context");
            }
            this.context = context;
            return this;
        }

        @Override // com.google.android.music.features.models.FeatureContext.Builder
        public FeatureContext build() {
            String concat = this.context == null ? String.valueOf("").concat(" context") : "";
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_FeatureContext(this.context);
        }
    }
}
