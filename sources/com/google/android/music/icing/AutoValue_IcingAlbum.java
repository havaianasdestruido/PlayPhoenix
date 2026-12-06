package com.google.android.music.icing;

import com.google.android.music.icing.IcingAlbum;

/* loaded from: classes2.dex */
final class AutoValue_IcingAlbum extends IcingAlbum {
    private final String artistName;
    private final String id;
    private final String name;
    private final String url;
    private final int version;

    private AutoValue_IcingAlbum(String id, String name, String artistName, String url, int version) {
        this.id = id;
        this.name = name;
        this.artistName = artistName;
        this.url = url;
        this.version = version;
    }

    @Override // com.google.android.music.icing.IcingAlbum
    public String getId() {
        return this.id;
    }

    @Override // com.google.android.music.icing.IcingAlbum
    public String getName() {
        return this.name;
    }

    @Override // com.google.android.music.icing.IcingAlbum
    public String getArtistName() {
        return this.artistName;
    }

    @Override // com.google.android.music.icing.IcingAlbum
    public String getUrl() {
        return this.url;
    }

    @Override // com.google.android.music.icing.IcingAlbum
    public int getVersion() {
        return this.version;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.artistName;
        String str4 = this.url;
        int i = this.version;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 62 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
        sb.append("IcingAlbum{id=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", artistName=");
        sb.append(str3);
        sb.append(", url=");
        sb.append(str4);
        sb.append(", version=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IcingAlbum) {
            IcingAlbum icingAlbum = (IcingAlbum) o;
            return this.id.equals(icingAlbum.getId()) && this.name.equals(icingAlbum.getName()) && this.artistName.equals(icingAlbum.getArtistName()) && this.url.equals(icingAlbum.getUrl()) && this.version == icingAlbum.getVersion();
        }
        return false;
    }

    public int hashCode() {
        return ((((((((this.id.hashCode() ^ 1000003) * 1000003) ^ this.name.hashCode()) * 1000003) ^ this.artistName.hashCode()) * 1000003) ^ this.url.hashCode()) * 1000003) ^ this.version;
    }

    /* loaded from: classes2.dex */
    static final class Builder extends IcingAlbum.Builder {
        private String artistName;
        private String id;
        private String name;
        private String url;
        private Integer version;

        @Override // com.google.android.music.icing.IcingAlbum.Builder
        public IcingAlbum.Builder setId(String id) {
            if (id == null) {
                throw new NullPointerException("Null id");
            }
            this.id = id;
            return this;
        }

        @Override // com.google.android.music.icing.IcingAlbum.Builder
        public IcingAlbum.Builder setName(String name) {
            if (name == null) {
                throw new NullPointerException("Null name");
            }
            this.name = name;
            return this;
        }

        @Override // com.google.android.music.icing.IcingAlbum.Builder
        public IcingAlbum.Builder setArtistName(String artistName) {
            if (artistName == null) {
                throw new NullPointerException("Null artistName");
            }
            this.artistName = artistName;
            return this;
        }

        @Override // com.google.android.music.icing.IcingAlbum.Builder
        public IcingAlbum.Builder setUrl(String url) {
            if (url == null) {
                throw new NullPointerException("Null url");
            }
            this.url = url;
            return this;
        }

        @Override // com.google.android.music.icing.IcingAlbum.Builder
        public IcingAlbum.Builder setVersion(int version) {
            this.version = Integer.valueOf(version);
            return this;
        }

        @Override // com.google.android.music.icing.IcingAlbum.Builder
        public IcingAlbum build() {
            String concat = this.id == null ? String.valueOf("").concat(" id") : "";
            if (this.name == null) {
                concat = String.valueOf(concat).concat(" name");
            }
            if (this.artistName == null) {
                concat = String.valueOf(concat).concat(" artistName");
            }
            if (this.url == null) {
                concat = String.valueOf(concat).concat(" url");
            }
            if (this.version == null) {
                concat = String.valueOf(concat).concat(" version");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_IcingAlbum(this.id, this.name, this.artistName, this.url, this.version.intValue());
        }
    }
}
