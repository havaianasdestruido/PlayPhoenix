package com.google.android.music.features.models;

import com.google.android.music.features.models.FeatureSpecification;

/* loaded from: classes2.dex */
final class AutoValue_FeatureSpecification extends FeatureSpecification {
    private final Boolean buildFlag;
    private final ConfigKeyFlag configKeyFlag;
    private final String displayName;
    private final FeatureSpecification.FeatureFunction featureFunction;
    private final GservicesKeyFlag gservicesKeyFlag;
    private final String id;

    private AutoValue_FeatureSpecification(String id, String displayName, Boolean buildFlag, ConfigKeyFlag configKeyFlag, GservicesKeyFlag gservicesKeyFlag, FeatureSpecification.FeatureFunction featureFunction) {
        this.id = id;
        this.displayName = displayName;
        this.buildFlag = buildFlag;
        this.configKeyFlag = configKeyFlag;
        this.gservicesKeyFlag = gservicesKeyFlag;
        this.featureFunction = featureFunction;
    }

    @Override // com.google.android.music.features.models.FeatureSpecification
    public String id() {
        return this.id;
    }

    @Override // com.google.android.music.features.models.FeatureSpecification
    public String displayName() {
        return this.displayName;
    }

    @Override // com.google.android.music.features.models.FeatureSpecification
    public Boolean buildFlag() {
        return this.buildFlag;
    }

    @Override // com.google.android.music.features.models.FeatureSpecification
    public ConfigKeyFlag configKeyFlag() {
        return this.configKeyFlag;
    }

    @Override // com.google.android.music.features.models.FeatureSpecification
    public GservicesKeyFlag gservicesKeyFlag() {
        return this.gservicesKeyFlag;
    }

    @Override // com.google.android.music.features.models.FeatureSpecification
    public FeatureSpecification.FeatureFunction featureFunction() {
        return this.featureFunction;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.displayName;
        String valueOf = String.valueOf(this.buildFlag);
        String valueOf2 = String.valueOf(this.configKeyFlag);
        String valueOf3 = String.valueOf(this.gservicesKeyFlag);
        String valueOf4 = String.valueOf(this.featureFunction);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 104 + String.valueOf(str2).length() + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length() + String.valueOf(valueOf4).length());
        sb.append("FeatureSpecification{id=");
        sb.append(str);
        sb.append(", displayName=");
        sb.append(str2);
        sb.append(", buildFlag=");
        sb.append(valueOf);
        sb.append(", configKeyFlag=");
        sb.append(valueOf2);
        sb.append(", gservicesKeyFlag=");
        sb.append(valueOf3);
        sb.append(", featureFunction=");
        sb.append(valueOf4);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        Boolean bool;
        ConfigKeyFlag configKeyFlag;
        GservicesKeyFlag gservicesKeyFlag;
        if (o == this) {
            return true;
        }
        if (o instanceof FeatureSpecification) {
            FeatureSpecification featureSpecification = (FeatureSpecification) o;
            if (this.id.equals(featureSpecification.id()) && this.displayName.equals(featureSpecification.displayName()) && ((bool = this.buildFlag) != null ? bool.equals(featureSpecification.buildFlag()) : featureSpecification.buildFlag() == null) && ((configKeyFlag = this.configKeyFlag) != null ? configKeyFlag.equals(featureSpecification.configKeyFlag()) : featureSpecification.configKeyFlag() == null) && ((gservicesKeyFlag = this.gservicesKeyFlag) != null ? gservicesKeyFlag.equals(featureSpecification.gservicesKeyFlag()) : featureSpecification.gservicesKeyFlag() == null)) {
                FeatureSpecification.FeatureFunction featureFunction = this.featureFunction;
                if (featureFunction == null) {
                    if (featureSpecification.featureFunction() == null) {
                        return true;
                    }
                } else if (featureFunction.equals(featureSpecification.featureFunction())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.id.hashCode() ^ 1000003) * 1000003) ^ this.displayName.hashCode()) * 1000003;
        Boolean bool = this.buildFlag;
        int hashCode2 = (hashCode ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        ConfigKeyFlag configKeyFlag = this.configKeyFlag;
        int hashCode3 = (hashCode2 ^ (configKeyFlag == null ? 0 : configKeyFlag.hashCode())) * 1000003;
        GservicesKeyFlag gservicesKeyFlag = this.gservicesKeyFlag;
        int hashCode4 = (hashCode3 ^ (gservicesKeyFlag == null ? 0 : gservicesKeyFlag.hashCode())) * 1000003;
        FeatureSpecification.FeatureFunction featureFunction = this.featureFunction;
        return hashCode4 ^ (featureFunction != null ? featureFunction.hashCode() : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Builder extends FeatureSpecification.Builder {
        private Boolean buildFlag;
        private ConfigKeyFlag configKeyFlag;
        private String displayName;
        private FeatureSpecification.FeatureFunction featureFunction;
        private GservicesKeyFlag gservicesKeyFlag;
        private String id;

        @Override // com.google.android.music.features.models.FeatureSpecification.Builder
        public FeatureSpecification.Builder id(String id) {
            if (id == null) {
                throw new NullPointerException("Null id");
            }
            this.id = id;
            return this;
        }

        @Override // com.google.android.music.features.models.FeatureSpecification.Builder
        public FeatureSpecification.Builder displayName(String displayName) {
            if (displayName == null) {
                throw new NullPointerException("Null displayName");
            }
            this.displayName = displayName;
            return this;
        }

        @Override // com.google.android.music.features.models.FeatureSpecification.Builder
        public FeatureSpecification.Builder buildFlag(Boolean buildFlag) {
            this.buildFlag = buildFlag;
            return this;
        }

        @Override // com.google.android.music.features.models.FeatureSpecification.Builder
        public FeatureSpecification.Builder configKeyFlag(ConfigKeyFlag configKeyFlag) {
            this.configKeyFlag = configKeyFlag;
            return this;
        }

        @Override // com.google.android.music.features.models.FeatureSpecification.Builder
        public FeatureSpecification.Builder gservicesKeyFlag(GservicesKeyFlag gservicesKeyFlag) {
            this.gservicesKeyFlag = gservicesKeyFlag;
            return this;
        }

        @Override // com.google.android.music.features.models.FeatureSpecification.Builder
        FeatureSpecification autoBuild() {
            String concat = this.id == null ? String.valueOf("").concat(" id") : "";
            if (this.displayName == null) {
                concat = String.valueOf(concat).concat(" displayName");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_FeatureSpecification(this.id, this.displayName, this.buildFlag, this.configKeyFlag, this.gservicesKeyFlag, this.featureFunction);
        }
    }
}
