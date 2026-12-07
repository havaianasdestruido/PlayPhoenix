package com.google.android.music.firebase.appindex;

/* loaded from: classes2.dex */
final class AutoValue_IndexData extends IndexData {
    private final long id;
    private final int type;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_IndexData(long id, int type) {
        this.id = id;
        this.type = type;
    }

    @Override // com.google.android.music.firebase.appindex.IndexData
    public long getId() {
        return this.id;
    }

    @Override // com.google.android.music.firebase.appindex.IndexData
    public int getType() {
        return this.type;
    }

    public String toString() {
        long j = this.id;
        int i = this.type;
        StringBuilder sb = new StringBuilder(52);
        sb.append("IndexData{id=");
        sb.append(j);
        sb.append(", type=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IndexData) {
            IndexData indexData = (IndexData) o;
            return this.id == indexData.getId() && this.type == indexData.getType();
        }
        return false;
    }

    public int hashCode() {
        long j = this.id;
        return this.type ^ ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003);
    }
}
