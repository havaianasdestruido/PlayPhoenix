package com.google.android.music.features.models;

/* loaded from: classes2.dex */
final class AutoValue_ConfigKeyFlag extends ConfigKeyFlag {
    private final boolean defaultValue;
    private final String name;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ConfigKeyFlag(String name, boolean defaultValue) {
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        this.name = name;
        this.defaultValue = defaultValue;
    }

    @Override // com.google.android.music.features.models.ConfigKeyFlag
    public String name() {
        return this.name;
    }

    @Override // com.google.android.music.features.models.ConfigKeyFlag
    public boolean defaultValue() {
        return this.defaultValue;
    }

    public String toString() {
        String str = this.name;
        boolean z = this.defaultValue;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
        sb.append("ConfigKeyFlag{name=");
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
        if (o instanceof ConfigKeyFlag) {
            ConfigKeyFlag configKeyFlag = (ConfigKeyFlag) o;
            return this.name.equals(configKeyFlag.name()) && this.defaultValue == configKeyFlag.defaultValue();
        }
        return false;
    }

    public int hashCode() {
        return ((this.name.hashCode() ^ 1000003) * 1000003) ^ (this.defaultValue ? 1231 : 1237);
    }
}
