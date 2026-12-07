package com.google.android.music.log;

import com.google.android.music.log.LogFile;
import java.util.logging.Level;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class AutoValue_LogFile_LogData extends LogFile.LogData {
    private final Level level;
    private final String msg;
    private final Throwable throwable;
    private final Long timestamp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_LogFile_LogData(Level level, String msg, Long timestamp, Throwable throwable) {
        if (level == null) {
            throw new NullPointerException("Null level");
        }
        this.level = level;
        if (msg == null) {
            throw new NullPointerException("Null msg");
        }
        this.msg = msg;
        if (timestamp == null) {
            throw new NullPointerException("Null timestamp");
        }
        this.timestamp = timestamp;
        this.throwable = throwable;
    }

    @Override // com.google.android.music.log.LogFile.LogData
    public Level level() {
        return this.level;
    }

    @Override // com.google.android.music.log.LogFile.LogData
    public String msg() {
        return this.msg;
    }

    @Override // com.google.android.music.log.LogFile.LogData
    public Long timestamp() {
        return this.timestamp;
    }

    @Override // com.google.android.music.log.LogFile.LogData
    public Throwable throwable() {
        return this.throwable;
    }

    public String toString() {
        String valueOf = String.valueOf(this.level);
        String str = this.msg;
        String valueOf2 = String.valueOf(this.timestamp);
        String valueOf3 = String.valueOf(this.throwable);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 45 + String.valueOf(str).length() + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
        sb.append("LogData{level=");
        sb.append(valueOf);
        sb.append(", msg=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(valueOf2);
        sb.append(", throwable=");
        sb.append(valueOf3);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof LogFile.LogData) {
            LogFile.LogData logData = (LogFile.LogData) o;
            if (this.level.equals(logData.level()) && this.msg.equals(logData.msg()) && this.timestamp.equals(logData.timestamp())) {
                Throwable th = this.throwable;
                if (th == null) {
                    if (logData.throwable() == null) {
                        return true;
                    }
                } else if (th.equals(logData.throwable())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((((this.level.hashCode() ^ 1000003) * 1000003) ^ this.msg.hashCode()) * 1000003) ^ this.timestamp.hashCode()) * 1000003;
        Throwable th = this.throwable;
        return hashCode ^ (th == null ? 0 : th.hashCode());
    }
}
