package com.google.android.music.features.models;

import com.google.android.music.features.FeatureManager;
import com.google.android.music.features.models.AutoValue_FeatureSpecification;

/* loaded from: classes2.dex */
public abstract class FeatureSpecification {

    /* loaded from: classes2.dex */
    public interface FeatureFunction {
        boolean isEnabled(FeatureContext featureContext);
    }

    public abstract Boolean buildFlag();

    public abstract ConfigKeyFlag configKeyFlag();

    public abstract String displayName();

    public abstract FeatureFunction featureFunction();

    public abstract GservicesKeyFlag gservicesKeyFlag();

    public abstract String id();

    /* loaded from: classes2.dex */
    public static abstract class Builder {
        abstract FeatureSpecification autoBuild();

        public abstract Builder buildFlag(Boolean buildFlag);

        public abstract Builder configKeyFlag(ConfigKeyFlag configKeyFlag);

        public abstract Builder displayName(String displayName);

        public abstract Builder gservicesKeyFlag(GservicesKeyFlag configKeyFlag);

        public abstract Builder id(String id);

        public FeatureSpecification buildAndRegister() {
            FeatureSpecification autoBuild = autoBuild();
            FeatureManager.registerFeatureSpecification(autoBuild);
            return autoBuild;
        }
    }

    public static Builder newBuilder() {
        return new AutoValue_FeatureSpecification.Builder();
    }
}
