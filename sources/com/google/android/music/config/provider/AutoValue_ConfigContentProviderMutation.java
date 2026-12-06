package com.google.android.music.config.provider;

/* loaded from: classes.dex */
final class AutoValue_ConfigContentProviderMutation extends ConfigContentProviderMutation {
    private final int mutationType;
    private final String name;
    private final int namespace;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ConfigContentProviderMutation(int mutationType, int namespace, String name) {
        this.mutationType = mutationType;
        this.namespace = namespace;
        this.name = name;
    }

    @Override // com.google.android.music.config.provider.ConfigContentProviderMutation
    public int getMutationType() {
        return this.mutationType;
    }

    @Override // com.google.android.music.config.provider.ConfigContentProviderMutation
    public int getNamespace() {
        return this.namespace;
    }

    @Override // com.google.android.music.config.provider.ConfigContentProviderMutation
    public String getName() {
        return this.name;
    }

    public String toString() {
        int i = this.mutationType;
        int i2 = this.namespace;
        String str = this.name;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 85);
        sb.append("ConfigContentProviderMutation{mutationType=");
        sb.append(i);
        sb.append(", namespace=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ConfigContentProviderMutation) {
            ConfigContentProviderMutation configContentProviderMutation = (ConfigContentProviderMutation) o;
            if (this.mutationType == configContentProviderMutation.getMutationType() && this.namespace == configContentProviderMutation.getNamespace()) {
                String str = this.name;
                if (str == null) {
                    if (configContentProviderMutation.getName() == null) {
                        return true;
                    }
                } else if (str.equals(configContentProviderMutation.getName())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i = (((this.mutationType ^ 1000003) * 1000003) ^ this.namespace) * 1000003;
        String str = this.name;
        return i ^ (str == null ? 0 : str.hashCode());
    }
}
