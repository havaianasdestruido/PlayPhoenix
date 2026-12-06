package com.google.android.music.config.framework;

import com.google.common.base.Optional;
import java.util.List;

/* loaded from: classes.dex */
public interface ConfigBackend {
    void delete(String name);

    void deleteAll();

    List<ConfigEntry> getAll();

    Optional<ConfigEntry> getEntry(String name);

    void setEntry(ConfigEntry configEntry);
}
