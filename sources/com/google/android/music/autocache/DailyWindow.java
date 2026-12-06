package com.google.android.music.autocache;

import com.google.android.music.log.Log;
import java.util.Calendar;
import java.util.Random;

/* loaded from: classes.dex */
public class DailyWindow {
    private CalendarProvider mCalendarProvider;
    private final int mDurationInMillisec;
    private final long mFrequencyInMillisec;
    private Random mRandom;
    private final int mStartInMillisecSinceMidnight;
    private final int mVariableTriggerPercentage;
    private static final String TAG = AutoCacheLog.TAG;
    private static final boolean LOGV = AutoCacheLog.LOGV;

    /* loaded from: classes.dex */
    public interface CalendarProvider {
        Calendar getCalendar();
    }

    private DailyWindow(int startInMillisecSinceMidnight, int durationInMillisec, long periodInMillisec, int variableTriggerPercentage, Random random) {
        this.mCalendarProvider = new DefaultCalendarProvider();
        this.mStartInMillisecSinceMidnight = startInMillisecSinceMidnight;
        this.mDurationInMillisec = durationInMillisec;
        this.mFrequencyInMillisec = periodInMillisec;
        this.mVariableTriggerPercentage = variableTriggerPercentage;
        this.mRandom = random;
    }

    public String toString() {
        return "Start: " + this.mStartInMillisecSinceMidnight + ". Duration: " + this.mDurationInMillisec + ". Frequency: " + this.mFrequencyInMillisec + ". Trigger %: " + this.mVariableTriggerPercentage + ". ";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
        if (r10 < r0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long getTriggerTime(long r10) {
        /*
            r9 = this;
            com.google.android.music.utils.Clock r0 = com.google.android.music.Factory.getClock()
            java.util.Date r0 = r0.nowAsDate()
            long r0 = r0.getTime()
            r2 = 0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 <= 0) goto L24
            com.google.android.music.autocache.DailyWindow$CalendarProvider r2 = r9.mCalendarProvider
            java.util.Calendar r2 = r2.getCalendar()
            r2.setTimeInMillis(r10)
            long r10 = r9.moveByFrequency(r2)
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 >= 0) goto L25
        L24:
            r10 = r0
        L25:
            int r2 = r9.mStartInMillisecSinceMidnight
            java.util.Calendar r2 = r9.getMillsecSinceMidnight(r10, r2)
            long r3 = r2.getTimeInMillis()
            long r5 = r9.moveByDuration(r2)
            int r7 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r7 <= 0) goto L47
            r2.setTimeInMillis(r3)
            r3 = 6
            r4 = 1
            r2.add(r3, r4)
            long r3 = r2.getTimeInMillis()
            long r5 = r9.moveByDuration(r2)
        L47:
            int r2 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r2 <= 0) goto L57
            java.lang.String r2 = com.google.android.music.autocache.DailyWindow.TAG
            java.lang.Exception r7 = new java.lang.Exception
            r7.<init>()
            java.lang.String r8 = "Error in window calculation"
            com.google.android.music.log.Log.wtf(r2, r8, r7)
        L57:
            int r2 = r9.mVariableTriggerPercentage
            if (r2 <= 0) goto L6c
            long r5 = r5 - r3
            long r10 = (long) r2
            long r5 = r5 * r10
            r10 = 100
            long r5 = r5 / r10
            int r10 = (int) r5
            java.util.Random r11 = r9.mRandom
            int r10 = r11.nextInt(r10)
            long r10 = (long) r10
            long r3 = r3 + r10
            goto L72
        L6c:
            int r2 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r2 >= 0) goto L71
            goto L72
        L71:
            r3 = r10
        L72:
            int r10 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r10 >= 0) goto L77
            goto L78
        L77:
            r0 = r3
        L78:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.autocache.DailyWindow.getTriggerTime(long):long");
    }

    public boolean isInSameWindow(long time1, long time2) {
        if (time1 > time2) {
            time1 = time2;
            time2 = time1;
        }
        Calendar millsecSinceMidnight = getMillsecSinceMidnight(time1, this.mStartInMillisecSinceMidnight);
        long timeInMillis = millsecSinceMidnight.getTimeInMillis();
        long moveByDuration = moveByDuration(millsecSinceMidnight);
        return time1 >= timeInMillis && time1 <= moveByDuration && time2 >= timeInMillis && time2 <= moveByDuration;
    }

    public boolean isInWindow(long time) {
        Calendar millsecSinceMidnight = getMillsecSinceMidnight(time, this.mStartInMillisecSinceMidnight);
        return time >= millsecSinceMidnight.getTimeInMillis() && time <= moveByDuration(millsecSinceMidnight);
    }

    public long geFrequencyInMillisec() {
        return this.mFrequencyInMillisec;
    }

    private Calendar getMillsecSinceMidnight(long date, int millisec) {
        Calendar calendar = this.mCalendarProvider.getCalendar();
        calendar.setTimeInMillis(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, millisec);
        return calendar;
    }

    private long moveByDuration(Calendar cal) {
        return moveByDaysAndMillisec(cal, this.mDurationInMillisec);
    }

    private long moveByFrequency(Calendar cal) {
        return moveByDaysAndMillisec(cal, this.mFrequencyInMillisec);
    }

    private static long moveByDaysAndMillisec(Calendar cal, long millisec) {
        int i = (int) (millisec / 86400000);
        if (i > 0) {
            cal.add(6, i);
        }
        int i2 = (int) (millisec % 86400000);
        if (i2 > 0) {
            cal.add(14, i2);
        }
        return cal.getTimeInMillis();
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private final int mDurationInMillisec;
        private final int mStartInMillisecSinceMidnight;
        private long mFrequencyInMillisec = -1;
        private int mVariableTriggerPercentage = -1;
        private Random mRandom = new Random();

        public static Builder startBuildingInMinutes(int startInMinutesSinceMidnight, int durationInMinutes) {
            if (startInMinutesSinceMidnight < 0 || startInMinutesSinceMidnight > 1440) {
                StringBuilder sb = new StringBuilder(47);
                sb.append("Invalid startInMinutesSinceMidnight:");
                sb.append(startInMinutesSinceMidnight);
                throw new IllegalArgumentException(sb.toString());
            } else if (durationInMinutes < 0 || durationInMinutes > 1440) {
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Invalid durationInMinutes:");
                sb2.append(durationInMinutes);
                throw new IllegalArgumentException(sb2.toString());
            } else {
                return new Builder(startInMinutesSinceMidnight * 60000, durationInMinutes * 60000);
            }
        }

        private Builder(int startInMillisecSinceMidnight, int durationInMillisec) throws IllegalArgumentException {
            if (startInMillisecSinceMidnight < 0 || startInMillisecSinceMidnight > 86400000) {
                StringBuilder sb = new StringBuilder(48);
                sb.append("Invalid startInMillisecSinceMidnight:");
                sb.append(startInMillisecSinceMidnight);
                throw new IllegalArgumentException(sb.toString());
            } else if (durationInMillisec < 0 || durationInMillisec > 86400000) {
                StringBuilder sb2 = new StringBuilder(38);
                sb2.append("Invalid durationInMillisec:");
                sb2.append(durationInMillisec);
                throw new IllegalArgumentException(sb2.toString());
            } else {
                if (startInMillisecSinceMidnight + durationInMillisec > 86400000) {
                    String str = DailyWindow.TAG;
                    StringBuilder sb3 = new StringBuilder(126);
                    sb3.append("Combined start and duration are greater than a day. startInMillisecSinceMidnight: ");
                    sb3.append(startInMillisecSinceMidnight);
                    sb3.append(". durationInMillisec: ");
                    sb3.append(durationInMillisec);
                    Log.wtf(str, sb3.toString(), new Exception());
                    durationInMillisec = 86400000 - startInMillisecSinceMidnight;
                }
                this.mStartInMillisecSinceMidnight = startInMillisecSinceMidnight;
                this.mDurationInMillisec = durationInMillisec;
            }
        }

        public DailyWindow build() {
            if (this.mFrequencyInMillisec == -1) {
                this.mFrequencyInMillisec = 86400000L;
            }
            return new DailyWindow(this.mStartInMillisecSinceMidnight, this.mDurationInMillisec, this.mFrequencyInMillisec, this.mVariableTriggerPercentage, this.mRandom);
        }

        public Builder setFrequencyInMinutes(int frequencyInMinutes) {
            this.mFrequencyInMillisec = frequencyInMinutes * 60000;
            return this;
        }

        public Builder setVariableTriggerPercentage(int triggerPercentage) {
            if (triggerPercentage < 0 || triggerPercentage > 100) {
                String str = DailyWindow.TAG;
                StringBuilder sb = new StringBuilder(39);
                sb.append("Invalid trigger percentage: ");
                sb.append(triggerPercentage);
                Log.wtf(str, sb.toString(), new Exception());
            }
            this.mVariableTriggerPercentage = triggerPercentage;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class DefaultCalendarProvider implements CalendarProvider {
        @Override // com.google.android.music.autocache.DailyWindow.CalendarProvider
        public Calendar getCalendar() {
            return Calendar.getInstance();
        }
    }
}
