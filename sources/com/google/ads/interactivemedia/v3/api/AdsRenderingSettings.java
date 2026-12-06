package com.google.ads.interactivemedia.v3.api;

import java.util.List;
import java.util.Set;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public interface AdsRenderingSettings {
    int getBitrateKbps();

    boolean getEnablePreloading();

    List<String> getMimeTypes();

    boolean isRenderCompanions();

    void setBitrateKbps(int i);

    void setEnablePreloading(boolean z);

    void setMimeTypes(List<String> list);

    void setRenderCompanions(boolean z);

    void setUiElements(Set<UiElement> set);
}
