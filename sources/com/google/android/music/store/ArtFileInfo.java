package com.google.android.music.store;

import java.util.UUID;

/* loaded from: classes2.dex */
public class ArtFileInfo {
    public final int bucketedSize;
    public final String localLocation;
    public final int localLocationStorageType;
    public final UUID volumeUUID;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtFileInfo(String localLocation, int localLocationStorageType, int bucketedSize, UUID uuid) {
        this.localLocation = localLocation;
        this.localLocationStorageType = localLocationStorageType;
        this.bucketedSize = bucketedSize;
        this.volumeUUID = uuid;
    }
}
