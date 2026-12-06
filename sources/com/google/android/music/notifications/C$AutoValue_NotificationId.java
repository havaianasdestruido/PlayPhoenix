package com.google.android.music.notifications;

/* renamed from: com.google.android.music.notifications.$AutoValue_NotificationId  reason: invalid class name */
/* loaded from: classes2.dex */
abstract class C$AutoValue_NotificationId extends NotificationId {
    private final int id;
    private final String tag;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C$AutoValue_NotificationId(int id, String tag) {
        this.id = id;
        this.tag = tag;
    }

    @Override // com.google.android.music.notifications.NotificationId
    public int id() {
        return this.id;
    }

    @Override // com.google.android.music.notifications.NotificationId
    public String tag() {
        return this.tag;
    }

    public String toString() {
        int i = this.id;
        String str = this.tag;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
        sb.append("NotificationId{id=");
        sb.append(i);
        sb.append(", tag=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof NotificationId) {
            NotificationId notificationId = (NotificationId) o;
            if (this.id == notificationId.id()) {
                String str = this.tag;
                if (str == null) {
                    if (notificationId.tag() == null) {
                        return true;
                    }
                } else if (str.equals(notificationId.tag())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i = (this.id ^ 1000003) * 1000003;
        String str = this.tag;
        return i ^ (str == null ? 0 : str.hashCode());
    }
}
