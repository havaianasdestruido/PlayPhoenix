package com.google.android.music;

import com.google.android.music.StartupTimestamps;

/* loaded from: classes.dex */
final class AutoValue_StartupTimestamps extends StartupTimestamps {
    private final long adaptiveHomeOnCreateViewBeginTime;
    private final long adaptiveHomeOnResumeEndTime;
    private final long adaptiveHomeRenderedTime;
    private final long homeActivityOnCreateBeginTime;
    private final long homeActivityOnResumeEndTime;
    private final long materialMainstageOnCreateViewBeginTime;
    private final long materialMainstageOnResumeEndTime;
    private final long materialMainstageSituationsRenderedTime;
    private final long musicApplicationOnCreateBeginTime;
    private final long musicApplicationOnCreateEndTime;
    private final int startupType;

    private AutoValue_StartupTimestamps(int startupType, long musicApplicationOnCreateBeginTime, long musicApplicationOnCreateEndTime, long homeActivityOnCreateBeginTime, long homeActivityOnResumeEndTime, long materialMainstageOnCreateViewBeginTime, long materialMainstageOnResumeEndTime, long materialMainstageSituationsRenderedTime, long adaptiveHomeOnCreateViewBeginTime, long adaptiveHomeOnResumeEndTime, long adaptiveHomeRenderedTime) {
        this.startupType = startupType;
        this.musicApplicationOnCreateBeginTime = musicApplicationOnCreateBeginTime;
        this.musicApplicationOnCreateEndTime = musicApplicationOnCreateEndTime;
        this.homeActivityOnCreateBeginTime = homeActivityOnCreateBeginTime;
        this.homeActivityOnResumeEndTime = homeActivityOnResumeEndTime;
        this.materialMainstageOnCreateViewBeginTime = materialMainstageOnCreateViewBeginTime;
        this.materialMainstageOnResumeEndTime = materialMainstageOnResumeEndTime;
        this.materialMainstageSituationsRenderedTime = materialMainstageSituationsRenderedTime;
        this.adaptiveHomeOnCreateViewBeginTime = adaptiveHomeOnCreateViewBeginTime;
        this.adaptiveHomeOnResumeEndTime = adaptiveHomeOnResumeEndTime;
        this.adaptiveHomeRenderedTime = adaptiveHomeRenderedTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public int startupType() {
        return this.startupType;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long musicApplicationOnCreateBeginTime() {
        return this.musicApplicationOnCreateBeginTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long musicApplicationOnCreateEndTime() {
        return this.musicApplicationOnCreateEndTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long homeActivityOnCreateBeginTime() {
        return this.homeActivityOnCreateBeginTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long homeActivityOnResumeEndTime() {
        return this.homeActivityOnResumeEndTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long materialMainstageOnCreateViewBeginTime() {
        return this.materialMainstageOnCreateViewBeginTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long materialMainstageOnResumeEndTime() {
        return this.materialMainstageOnResumeEndTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long materialMainstageSituationsRenderedTime() {
        return this.materialMainstageSituationsRenderedTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long adaptiveHomeOnCreateViewBeginTime() {
        return this.adaptiveHomeOnCreateViewBeginTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long adaptiveHomeOnResumeEndTime() {
        return this.adaptiveHomeOnResumeEndTime;
    }

    @Override // com.google.android.music.StartupTimestamps
    public long adaptiveHomeRenderedTime() {
        return this.adaptiveHomeRenderedTime;
    }

    public String toString() {
        int i = this.startupType;
        long j = this.musicApplicationOnCreateBeginTime;
        long j2 = this.musicApplicationOnCreateEndTime;
        long j3 = this.homeActivityOnCreateBeginTime;
        long j4 = this.homeActivityOnResumeEndTime;
        long j5 = this.materialMainstageOnCreateViewBeginTime;
        long j6 = this.materialMainstageOnResumeEndTime;
        long j7 = this.materialMainstageSituationsRenderedTime;
        long j8 = this.adaptiveHomeOnCreateViewBeginTime;
        long j9 = this.adaptiveHomeOnResumeEndTime;
        long j10 = this.adaptiveHomeRenderedTime;
        StringBuilder sb = new StringBuilder(585);
        sb.append("StartupTimestamps{startupType=");
        sb.append(i);
        sb.append(", musicApplicationOnCreateBeginTime=");
        sb.append(j);
        sb.append(", musicApplicationOnCreateEndTime=");
        sb.append(j2);
        sb.append(", homeActivityOnCreateBeginTime=");
        sb.append(j3);
        sb.append(", homeActivityOnResumeEndTime=");
        sb.append(j4);
        sb.append(", materialMainstageOnCreateViewBeginTime=");
        sb.append(j5);
        sb.append(", materialMainstageOnResumeEndTime=");
        sb.append(j6);
        sb.append(", materialMainstageSituationsRenderedTime=");
        sb.append(j7);
        sb.append(", adaptiveHomeOnCreateViewBeginTime=");
        sb.append(j8);
        sb.append(", adaptiveHomeOnResumeEndTime=");
        sb.append(j9);
        sb.append(", adaptiveHomeRenderedTime=");
        sb.append(j10);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof StartupTimestamps) {
            StartupTimestamps startupTimestamps = (StartupTimestamps) o;
            return this.startupType == startupTimestamps.startupType() && this.musicApplicationOnCreateBeginTime == startupTimestamps.musicApplicationOnCreateBeginTime() && this.musicApplicationOnCreateEndTime == startupTimestamps.musicApplicationOnCreateEndTime() && this.homeActivityOnCreateBeginTime == startupTimestamps.homeActivityOnCreateBeginTime() && this.homeActivityOnResumeEndTime == startupTimestamps.homeActivityOnResumeEndTime() && this.materialMainstageOnCreateViewBeginTime == startupTimestamps.materialMainstageOnCreateViewBeginTime() && this.materialMainstageOnResumeEndTime == startupTimestamps.materialMainstageOnResumeEndTime() && this.materialMainstageSituationsRenderedTime == startupTimestamps.materialMainstageSituationsRenderedTime() && this.adaptiveHomeOnCreateViewBeginTime == startupTimestamps.adaptiveHomeOnCreateViewBeginTime() && this.adaptiveHomeOnResumeEndTime == startupTimestamps.adaptiveHomeOnResumeEndTime() && this.adaptiveHomeRenderedTime == startupTimestamps.adaptiveHomeRenderedTime();
        }
        return false;
    }

    public int hashCode() {
        long j = this.musicApplicationOnCreateBeginTime;
        long j2 = this.musicApplicationOnCreateEndTime;
        long j3 = this.homeActivityOnCreateBeginTime;
        long j4 = this.homeActivityOnResumeEndTime;
        long j5 = this.materialMainstageOnCreateViewBeginTime;
        long j6 = this.materialMainstageOnResumeEndTime;
        long j7 = this.materialMainstageSituationsRenderedTime;
        long j8 = this.adaptiveHomeOnCreateViewBeginTime;
        long j9 = this.adaptiveHomeOnResumeEndTime;
        long j10 = this.adaptiveHomeRenderedTime;
        return ((((((((((((((((((((this.startupType ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ ((int) (j5 ^ (j5 >>> 32)))) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ ((int) (j8 ^ (j8 >>> 32)))) * 1000003) ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    /* loaded from: classes.dex */
    static final class Builder extends StartupTimestamps.Builder {
        private Long adaptiveHomeOnCreateViewBeginTime;
        private Long adaptiveHomeOnResumeEndTime;
        private Long adaptiveHomeRenderedTime;
        private Long homeActivityOnCreateBeginTime;
        private Long homeActivityOnResumeEndTime;
        private Long materialMainstageOnCreateViewBeginTime;
        private Long materialMainstageOnResumeEndTime;
        private Long materialMainstageSituationsRenderedTime;
        private Long musicApplicationOnCreateBeginTime;
        private Long musicApplicationOnCreateEndTime;
        private Integer startupType;

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder startupType(int startupType) {
            this.startupType = Integer.valueOf(startupType);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder musicApplicationOnCreateBeginTime(long musicApplicationOnCreateBeginTime) {
            this.musicApplicationOnCreateBeginTime = Long.valueOf(musicApplicationOnCreateBeginTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder musicApplicationOnCreateEndTime(long musicApplicationOnCreateEndTime) {
            this.musicApplicationOnCreateEndTime = Long.valueOf(musicApplicationOnCreateEndTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder homeActivityOnCreateBeginTime(long homeActivityOnCreateBeginTime) {
            this.homeActivityOnCreateBeginTime = Long.valueOf(homeActivityOnCreateBeginTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder homeActivityOnResumeEndTime(long homeActivityOnResumeEndTime) {
            this.homeActivityOnResumeEndTime = Long.valueOf(homeActivityOnResumeEndTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder materialMainstageOnCreateViewBeginTime(long materialMainstageOnCreateViewBeginTime) {
            this.materialMainstageOnCreateViewBeginTime = Long.valueOf(materialMainstageOnCreateViewBeginTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder materialMainstageOnResumeEndTime(long materialMainstageOnResumeEndTime) {
            this.materialMainstageOnResumeEndTime = Long.valueOf(materialMainstageOnResumeEndTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder materialMainstageSituationsRenderedTime(long materialMainstageSituationsRenderedTime) {
            this.materialMainstageSituationsRenderedTime = Long.valueOf(materialMainstageSituationsRenderedTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder adaptiveHomeOnCreateViewBeginTime(long adaptiveHomeOnCreateViewBeginTime) {
            this.adaptiveHomeOnCreateViewBeginTime = Long.valueOf(adaptiveHomeOnCreateViewBeginTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder adaptiveHomeOnResumeEndTime(long adaptiveHomeOnResumeEndTime) {
            this.adaptiveHomeOnResumeEndTime = Long.valueOf(adaptiveHomeOnResumeEndTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps.Builder adaptiveHomeRenderedTime(long adaptiveHomeRenderedTime) {
            this.adaptiveHomeRenderedTime = Long.valueOf(adaptiveHomeRenderedTime);
            return this;
        }

        @Override // com.google.android.music.StartupTimestamps.Builder
        public StartupTimestamps build() {
            String concat = this.startupType == null ? String.valueOf("").concat(" startupType") : "";
            if (this.musicApplicationOnCreateBeginTime == null) {
                concat = String.valueOf(concat).concat(" musicApplicationOnCreateBeginTime");
            }
            if (this.musicApplicationOnCreateEndTime == null) {
                concat = String.valueOf(concat).concat(" musicApplicationOnCreateEndTime");
            }
            if (this.homeActivityOnCreateBeginTime == null) {
                concat = String.valueOf(concat).concat(" homeActivityOnCreateBeginTime");
            }
            if (this.homeActivityOnResumeEndTime == null) {
                concat = String.valueOf(concat).concat(" homeActivityOnResumeEndTime");
            }
            if (this.materialMainstageOnCreateViewBeginTime == null) {
                concat = String.valueOf(concat).concat(" materialMainstageOnCreateViewBeginTime");
            }
            if (this.materialMainstageOnResumeEndTime == null) {
                concat = String.valueOf(concat).concat(" materialMainstageOnResumeEndTime");
            }
            if (this.materialMainstageSituationsRenderedTime == null) {
                concat = String.valueOf(concat).concat(" materialMainstageSituationsRenderedTime");
            }
            if (this.adaptiveHomeOnCreateViewBeginTime == null) {
                concat = String.valueOf(concat).concat(" adaptiveHomeOnCreateViewBeginTime");
            }
            if (this.adaptiveHomeOnResumeEndTime == null) {
                concat = String.valueOf(concat).concat(" adaptiveHomeOnResumeEndTime");
            }
            if (this.adaptiveHomeRenderedTime == null) {
                concat = String.valueOf(concat).concat(" adaptiveHomeRenderedTime");
            }
            if (!concat.isEmpty()) {
                String valueOf = String.valueOf(concat);
                throw new IllegalStateException(valueOf.length() != 0 ? "Missing required properties:".concat(valueOf) : new String("Missing required properties:"));
            }
            return new AutoValue_StartupTimestamps(this.startupType.intValue(), this.musicApplicationOnCreateBeginTime.longValue(), this.musicApplicationOnCreateEndTime.longValue(), this.homeActivityOnCreateBeginTime.longValue(), this.homeActivityOnResumeEndTime.longValue(), this.materialMainstageOnCreateViewBeginTime.longValue(), this.materialMainstageOnResumeEndTime.longValue(), this.materialMainstageSituationsRenderedTime.longValue(), this.adaptiveHomeOnCreateViewBeginTime.longValue(), this.adaptiveHomeOnResumeEndTime.longValue(), this.adaptiveHomeRenderedTime.longValue());
        }
    }
}
