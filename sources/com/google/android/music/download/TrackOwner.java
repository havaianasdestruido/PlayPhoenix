package com.google.android.music.download;

import com.google.android.music.download.DownloadRequest;

/* loaded from: classes.dex */
public enum TrackOwner implements DownloadRequest.Owner {
    MUSIC_PLAYBACK,
    KEEPON,
    AUTOCACHE;

    /* renamed from: com.google.android.music.download.TrackOwner$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$download$TrackOwner;

        static {
            int[] iArr = new int[TrackOwner.values().length];
            $SwitchMap$com$google$android$music$download$TrackOwner = iArr;
            try {
                iArr[TrackOwner.MUSIC_PLAYBACK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$download$TrackOwner[TrackOwner.KEEPON.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$download$TrackOwner[TrackOwner.AUTOCACHE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    @Override // com.google.android.music.download.DownloadRequest.Owner
    public String toFileSystemString() {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$download$TrackOwner[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "autocache";
                }
                String valueOf = String.valueOf(this);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
                sb.append("Missing file system string for owner: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            }
            return "keepon";
        }
        return "mplayback";
    }

    @Override // com.google.android.music.download.DownloadRequest.Owner
    public int toInt() {
        return ordinal();
    }

    @Override // com.google.android.music.download.DownloadRequest.Owner
    public boolean isAuto() {
        return equals(AUTOCACHE);
    }
}
