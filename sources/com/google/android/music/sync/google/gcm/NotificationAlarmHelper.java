package com.google.android.music.sync.google.gcm;

import android.content.Context;
import android.support.v4.util.Pair;
import com.google.android.gsf.Gservices;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.cloudclient.GetNotificationResponse;
import com.google.common.base.Preconditions;
import java.util.GregorianCalendar;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
class NotificationAlarmHelper {
    private Date mEndDate;
    private Time mEndTime;
    private Date mStartDate;
    private Time mStartTime;

    NotificationAlarmHelper(Date startDate, Date endDate, Time startTime, Time endTime) {
        Preconditions.checkNotNull(startDate);
        Preconditions.checkNotNull(endDate);
        Preconditions.checkNotNull(startTime);
        Preconditions.checkNotNull(endTime);
        boolean z = true;
        Preconditions.checkArgument(!startTime.equals(endTime));
        if (!startDate.equals(endDate) && !startDate.isBefore(endDate)) {
            z = false;
        }
        Preconditions.checkArgument(z);
        this.mStartDate = startDate;
        this.mEndDate = endDate;
        this.mStartTime = startTime;
        this.mEndTime = endTime;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNextNotificationTime(Context context, boolean isTimeSensitive) {
        return getNextNotificationTime(context, new GregorianCalendar(), isTimeSensitive);
    }

    long getNextNotificationTime(Context context, GregorianCalendar now, boolean isTimeSensitive) {
        Pair<GregorianCalendar, GregorianCalendar> nextNotificationWindow = getNextNotificationWindow(now);
        if (nextNotificationWindow == null) {
            return -1L;
        }
        long timeInMillis = nextNotificationWindow.first.getTimeInMillis();
        long timeInMillis2 = nextNotificationWindow.second.getTimeInMillis();
        if (isTimeSensitive) {
            timeInMillis2 = Math.min(TimeUnit.SECONDS.toMillis(Gservices.getLong(context.getContentResolver(), "music_notification_details_time_sensitive_display_jitter_sec", MusicGservicesKeys.DEFAULT_NOTIFICATION_DETAILS_TIME_SENSITIVE_DISPLAY_JITTER_SEC)) + timeInMillis, timeInMillis2);
        }
        return (Math.abs(new Random().nextLong()) % ((timeInMillis2 - timeInMillis) + 1)) + timeInMillis;
    }

    Pair<GregorianCalendar, GregorianCalendar> getNextNotificationWindow(GregorianCalendar now) {
        Object gregorianCalendar;
        Object gregorianCalendar2;
        boolean isBefore = this.mStartTime.isBefore(this.mEndTime);
        if (isBefore) {
            gregorianCalendar = new GregorianCalendar(this.mStartDate.mYear, this.mStartDate.mMonth, this.mStartDate.mDay, this.mStartTime.mHour, this.mStartTime.mMinute, this.mStartTime.mSecond);
        } else {
            Time time = new Time(0, 0, 0);
            gregorianCalendar = new GregorianCalendar(this.mStartDate.mYear, this.mStartDate.mMonth, this.mStartDate.mDay, time.mHour, time.mMinute, time.mSecond);
        }
        GregorianCalendar gregorianCalendar3 = new GregorianCalendar(this.mStartDate.mYear, this.mStartDate.mMonth, this.mStartDate.mDay, this.mEndTime.mHour, this.mEndTime.mMinute, this.mEndTime.mSecond);
        if (now.before(gregorianCalendar)) {
            return new Pair<java.util.Calendar, java.util.Calendar>((java.util.Calendar) gregorianCalendar, gregorianCalendar3);
        }
        if (isBefore) {
            gregorianCalendar2 = new GregorianCalendar(this.mEndDate.mYear, this.mEndDate.mMonth, this.mEndDate.mDay, this.mEndTime.mHour, this.mEndTime.mMinute, this.mEndTime.mSecond);
        } else {
            Time time2 = new Time(23, 59, 59);
            gregorianCalendar2 = new GregorianCalendar(this.mEndDate.mYear, this.mEndDate.mMonth, this.mEndDate.mDay, time2.mHour, time2.mMinute, time2.mSecond);
        }
        if (now.after(gregorianCalendar2)) {
            return null;
        }
        GregorianCalendar gregorianCalendar4 = new GregorianCalendar(now.get(1), now.get(2), now.get(5), this.mStartTime.mHour, this.mStartTime.mMinute, this.mStartTime.mSecond);
        GregorianCalendar gregorianCalendar5 = new GregorianCalendar(now.get(1), now.get(2), now.get(5), this.mEndTime.mHour, this.mEndTime.mMinute, this.mEndTime.mSecond);
        if (isBefore) {
            if (now.after(gregorianCalendar5)) {
                gregorianCalendar4.add(5, 1);
                gregorianCalendar5.add(5, 1);
                if (gregorianCalendar4.after(new GregorianCalendar(this.mEndDate.mYear, this.mEndDate.mMonth, this.mEndDate.mDay, this.mEndTime.mHour, this.mEndTime.mMinute, this.mEndTime.mSecond))) {
                    return null;
                }
                return new Pair<>(gregorianCalendar4, gregorianCalendar5);
            } else if (now.after(gregorianCalendar4)) {
                return new Pair<>(now, gregorianCalendar5);
            } else {
                return new Pair<>(gregorianCalendar4, gregorianCalendar5);
            }
        }
        Time time3 = new Time(23, 59, 59);
        GregorianCalendar gregorianCalendar6 = new GregorianCalendar(this.mEndDate.mYear, this.mEndDate.mMonth, this.mEndDate.mDay, time3.mHour, time3.mMinute, time3.mSecond);
        if (now.after(gregorianCalendar4)) {
            gregorianCalendar5.add(5, 1);
            if (gregorianCalendar5.after(gregorianCalendar6)) {
                return new Pair<>(now, gregorianCalendar6);
            }
            return new Pair<>(now, gregorianCalendar5);
        } else if (now.after(gregorianCalendar5)) {
            gregorianCalendar5.add(5, 1);
            if (gregorianCalendar5.after(gregorianCalendar6)) {
                return new Pair<>(gregorianCalendar4, gregorianCalendar6);
            }
            return new Pair<>(gregorianCalendar4, gregorianCalendar5);
        } else {
            return new Pair<>(now, gregorianCalendar5);
        }
    }

    public static NotificationAlarmHelper fromFetchNotificationResponse(GetNotificationResponse response) {
        Time time;
        Date date;
        Time time2;
        Date date2 = null;
        if (!GetNotificationResponse.areCustomObjectFieldsSet(response)) {
            time = null;
            date = null;
            time2 = null;
        } else {
            GetNotificationResponse.Notification.NotificationDetails.DateTimeWindow.DateRange dateRange = response.mNotification.mNotificationDetails.mDateTimeWindow.mDateRange;
            date2 = Date.fromDateJson(dateRange.mStartDate);
            date = Date.fromDateJson(dateRange.mEndDate);
            GetNotificationResponse.Notification.NotificationDetails.DateTimeWindow.TimeRange timeRange = response.mNotification.mNotificationDetails.mDateTimeWindow.mTimeRange;
            time2 = Time.fromTimeJson(timeRange.mStartTime);
            time = Time.fromTimeJson(timeRange.mEndTime);
        }
        return new NotificationAlarmHelper(date2, date, time2, time);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class Date {
        private int mDay;
        private int mMonth;
        private int mYear;

        Date(int year, int month, int day) {
            Preconditions.checkArgument(year >= 2000);
            Preconditions.checkArgument(year <= 2500);
            Preconditions.checkArgument(month >= 0);
            Preconditions.checkArgument(month <= 11);
            Preconditions.checkArgument(day >= 1);
            Preconditions.checkArgument(day <= 31);
            this.mYear = year;
            this.mMonth = month;
            this.mDay = day;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Date fromDateJson(GetNotificationResponse.Notification.NotificationDetails.DateTimeWindow.Date dateJson) {
            Preconditions.checkNotNull(dateJson);
            return new Date(dateJson.mYear, dateJson.mMonth - 1, dateJson.mDay);
        }

        public boolean equals(Object o) {
            if (o instanceof Date) {
                Date date = (Date) o;
                return this.mYear == date.mYear && this.mMonth == date.mMonth && this.mDay == date.mDay;
            }
            return false;
        }

        public boolean isBefore(Date compare) {
            int i = this.mYear;
            int i2 = compare.mYear;
            return i < i2 || (i == i2 && this.mMonth < compare.mMonth) || (this.mYear == compare.mYear && this.mMonth == compare.mMonth && this.mDay < compare.mDay);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class Time {
        private int mHour;
        private int mMinute;
        private int mSecond;

        Time(int hour, int minute, int second) {
            Preconditions.checkArgument(hour >= 0);
            Preconditions.checkArgument(hour <= 23);
            Preconditions.checkArgument(minute >= 0);
            Preconditions.checkArgument(minute <= 59);
            Preconditions.checkArgument(second >= 0);
            Preconditions.checkArgument(second <= 59);
            this.mHour = hour;
            this.mMinute = minute;
            this.mSecond = second;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Time fromTimeJson(GetNotificationResponse.Notification.NotificationDetails.DateTimeWindow.Time timeJson) {
            Preconditions.checkNotNull(timeJson);
            return new Time(timeJson.mHour, timeJson.mMinute, timeJson.mSecond);
        }

        private int toSeconds() {
            return this.mSecond + (this.mMinute * 60) + (this.mHour * 60 * 60);
        }

        public boolean isBefore(Time compare) {
            return toSeconds() < compare.toSeconds();
        }

        public boolean equals(Object o) {
            if (o instanceof Time) {
                Time time = (Time) o;
                return this.mHour == time.mHour && this.mMinute == time.mMinute && this.mSecond == time.mSecond;
            }
            return false;
        }
    }
}
