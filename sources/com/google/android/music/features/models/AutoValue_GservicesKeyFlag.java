package com.google.android.music.features.models;

/* loaded from: classes2.dex */
final class AutoValue_GservicesKeyFlag extends GservicesKeyFlag {
    private final boolean defaultValue;
    private final String name;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_GservicesKeyFlag(String name, boolean defaultValue) {
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        this.name = name;
        this.defaultValue = defaultValue;
    }

    @Override // com.google.android.music.features.models.GservicesKeyFlag
    public String name() {
        return this.name;
    }

    @Override // com.google.android.music.features.models.GservicesKeyFlag
    public boolean defaultValue() {
        return this.defaultValue;
    }

    public String toString() {
        String str = this.name;
        boolean z = this.defaultValue;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 43);
        sb.append("GservicesKeyFlag{name=");
        sb.append(str);
        sb.append(", defaultValue=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof GservicesKeyFlag) {
            GservicesKeyFlag gservicesKeyFlag = (GservicesKeyFlag) o;
            return this.name.equals(gservicesKeyFlag.name()) && this.defaultValue == gservicesKeyFlag.defaultValue();
        }
        return false;
    }

    public int hashCode() {
        return ((this.name.hashCode() ^ 1000003) * 1000003) ^ (this.defaultValue ? 1231 : 1237);
    }
}
