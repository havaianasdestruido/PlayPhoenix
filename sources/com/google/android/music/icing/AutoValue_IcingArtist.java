package com.google.android.music.icing;

import com.google.android.music.icing.IcingArtist;

/* loaded from: classes2.dex */
final class AutoValue_IcingArtist extends IcingArtist {
    private final String id;
    private final String name;
    private final String url;
    private final int version;

    private AutoValue_IcingArtist(String id, String name, String url, int version) {
        this.id = id;
        this.name = name;
        this.url = url;
        this.version = version;
    }

    @Override // com.google.android.music.icing.IcingArtist
    public String getId() {
        return this.id;
    }

    @Override // com.google.android.music.icing.IcingArtist
    public String getName() {
        return this.name;
    }

    @Override // com.google.android.music.icing.IcingArtist
    public String getUrl() {
        return this.url;
    }

    @Override // com.google.android.music.icing.IcingArtist
    public int getVersion() {
        return this.version;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.name;
        String str3 = this.url;
        int i = this.version;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append("IcingArtist{id=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", url=");
        sb.append(str3);
        sb.append(", version=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IcingArtist) {
            IcingArtist icingArtist = (IcingArtist) o;
            return this.id.equals(icingArtist.getId()) && this.name.equals(icingArtist.getName()) && this.url.equals(icingArtist.getUrl()) && this.version == icingArtist.getVersion();
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.id.hashCode() ^ 1000003) * 1000003) ^ this.name.hashCode()) * 1000003) ^ this.url.hashCode()) * 1000003) ^ this.version;
    }

    /* loaded from: classes2.dex */
    static final class Builder extends IcingArtist.Builder {
        private String id;
        private String name;
        private String url;
        private Integer version;

        @Override // com.google.android.music.icing.IcingArtist.Builder
        public IcingArtist.Builder setId(String id) {
            if (id == null) {
                throw new NullPointerException("Null id");
            }
            this.id = id;
            return this;
        }

        @Override // com.google.android.music.icing.IcingArtist.Builder
        public IcingArtist.Builder setName(String name) {
            if (name == null) {
                throw new NullPointerException("Null name");
            }
            this.name = name;
            return this;
        }

        @Override // com.google.android.music.icing.IcingArtist.Builder
        public IcingArtist.Builder setUrl(String url) {
            if (url == null) {
                throw new NullPointerException("Null url");
            }
            this.url = url;
            return this;
        }

        @Override // com.google.android.music.icing.IcingArtist.Builder
        public IcingArtist.Builder setVersion(int version) {
            this.version = Integer.valueOf(version);
            return this;
        }

        @Override // com.google.android.music.icing.IcingArtist.Builder
        public IcingArtist build() {
            String concat = this.id == null ? String.valueOf("").concat(" id") : "";
            if (this.name == null) {
                concat = String.valueOf(concat).concat(" name");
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
            return new AutoValue_IcingArtist(this.id, this.name, this.url, this.version.intValue());
        }
    }
}
