package com.google.android.music.config.provider;

import android.content.Intent;
import android.os.Bundle;

/* loaded from: classes.dex */
public abstract class ConfigContentProviderMutation {
    public abstract int getMutationType();

    public abstract String getName();

    public abstract int getNamespace();

    public static ConfigContentProviderMutation newMutation(int mutationType, int namespace) {
        return new AutoValue_ConfigContentProviderMutation(mutationType, namespace, null);
    }

    public static ConfigContentProviderMutation newMutationForKey(int mutationType, int namespace, String name) {
        return new AutoValue_ConfigContentProviderMutation(mutationType, namespace, name);
    }

    public static ConfigContentProviderMutation fromIntent(Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("mutation");
        if (bundleExtra == null) {
            return null;
        }
        return newMutationForKey(bundleExtra.getInt("mutationType", 0), bundleExtra.getInt("namespace", 0), bundleExtra.getString("name"));
    }

    public Intent toIntent() {
        Intent intent = new Intent("com.google.android.music.CONFIG_CONTENT_PROVIDER_MUTATION");
        intent.putExtra("mutation", toBundle());
        return intent;
    }

    private Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("mutationType", getMutationType());
        bundle.putInt("namespace", getNamespace());
        bundle.putString("name", getName());
        return bundle;
    }
}
