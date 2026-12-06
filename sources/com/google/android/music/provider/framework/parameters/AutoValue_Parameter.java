package com.google.android.music.provider.framework.parameters;

import com.google.android.music.provider.framework.types.TypeAdapter;

/* loaded from: classes2.dex */
final class AutoValue_Parameter<T> extends Parameter<T> {
    private final boolean isRequired;
    private final String name;
    private final TypeAdapter<T> typeAdapter;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_Parameter(String name, boolean isRequired, TypeAdapter<T> typeAdapter) {
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        this.name = name;
        this.isRequired = isRequired;
        if (typeAdapter == null) {
            throw new NullPointerException("Null typeAdapter");
        }
        this.typeAdapter = typeAdapter;
    }

    @Override // com.google.android.music.provider.framework.parameters.Parameter
    public String name() {
        return this.name;
    }

    @Override // com.google.android.music.provider.framework.parameters.Parameter
    public boolean isRequired() {
        return this.isRequired;
    }

    @Override // com.google.android.music.provider.framework.parameters.Parameter
    public TypeAdapter<T> typeAdapter() {
        return this.typeAdapter;
    }

    public String toString() {
        String str = this.name;
        boolean z = this.isRequired;
        String valueOf = String.valueOf(this.typeAdapter);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48 + String.valueOf(valueOf).length());
        sb.append("Parameter{name=");
        sb.append(str);
        sb.append(", isRequired=");
        sb.append(z);
        sb.append(", typeAdapter=");
        sb.append(valueOf);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Parameter) {
            Parameter parameter = (Parameter) o;
            return this.name.equals(parameter.name()) && this.isRequired == parameter.isRequired() && this.typeAdapter.equals(parameter.typeAdapter());
        }
        return false;
    }

    public int hashCode() {
        return ((((this.name.hashCode() ^ 1000003) * 1000003) ^ (this.isRequired ? 1231 : 1237)) * 1000003) ^ this.typeAdapter.hashCode();
    }
}
