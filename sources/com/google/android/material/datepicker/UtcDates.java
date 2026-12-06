package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
class UtcDates {
    static TimeZone getTimeZone() {
        return TimeZone.getTimeZone("UTC");
    }

    private static android.icu.util.TimeZone getAndroidTimeZone() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Calendar getTodayCalendar() {
        return getDayCopy(Calendar.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Calendar getCalendar() {
        Calendar calendar = Calendar.getInstance(getTimeZone());
        calendar.clear();
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Calendar getDayCopy(Calendar rawCalendar) {
        Calendar calendar = getCalendar();
        calendar.set(rawCalendar.get(1), rawCalendar.get(2), rawCalendar.get(5));
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long canonicalYearMonthDay(long rawDate) {
        Calendar calendar = getCalendar();
        calendar.setTimeInMillis(rawDate);
        return getDayCopy(calendar).getTimeInMillis();
    }

    private static DateFormat getAndroidFormat(String pattern, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(pattern, locale);
        instanceForSkeleton.setTimeZone(getAndroidTimeZone());
        return instanceForSkeleton;
    }

    private static java.text.DateFormat getFormat(int style, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(style, locale);
        dateInstance.setTimeZone(getTimeZone());
        return dateInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SimpleDateFormat getSimpleFormat(String pattern) {
        return getSimpleFormat(pattern, Locale.getDefault());
    }

    private static SimpleDateFormat getSimpleFormat(String pattern, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, locale);
        simpleDateFormat.setTimeZone(getTimeZone());
        return simpleDateFormat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DateFormat getYearAbbrMonthDayFormat(Locale locale) {
        return getAndroidFormat("yMMMd", locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DateFormat getAbbrMonthDayFormat(Locale locale) {
        return getAndroidFormat("MMMd", locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DateFormat getAbbrMonthWeekdayDayFormat(Locale locale) {
        return getAndroidFormat("MMMEd", locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DateFormat getYearAbbrMonthWeekdayDayFormat(Locale locale) {
        return getAndroidFormat("yMMMEd", locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static java.text.DateFormat getMediumFormat(Locale locale) {
        return getFormat(2, locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static java.text.DateFormat getMediumNoYear(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) getMediumFormat(locale);
        simpleDateFormat.applyPattern(removeYearFromDateFormatPattern(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static java.text.DateFormat getFullFormat(Locale locale) {
        return getFormat(0, locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SimpleDateFormat getYearMonthFormat() {
        return getYearMonthFormat(Locale.getDefault());
    }

    private static SimpleDateFormat getYearMonthFormat(Locale locale) {
        return getSimpleFormat("MMMM, yyyy", locale);
    }

    private static String removeYearFromDateFormatPattern(String pattern) {
        int findCharactersInDateFormatPattern = findCharactersInDateFormatPattern(pattern, "yY", 1, 0);
        if (findCharactersInDateFormatPattern >= pattern.length()) {
            return pattern;
        }
        String str = "EMd";
        int findCharactersInDateFormatPattern2 = findCharactersInDateFormatPattern(pattern, "EMd", 1, findCharactersInDateFormatPattern);
        if (findCharactersInDateFormatPattern2 < pattern.length()) {
            str = String.valueOf("EMd").concat(",");
        }
        return pattern.replace(pattern.substring(findCharactersInDateFormatPattern(pattern, str, -1, findCharactersInDateFormatPattern) + 1, findCharactersInDateFormatPattern2), " ").trim();
    }

    private static int findCharactersInDateFormatPattern(String pattern, String characterSequence, int increment, int initialPosition) {
        while (initialPosition >= 0 && initialPosition < pattern.length() && characterSequence.indexOf(pattern.charAt(initialPosition)) == -1) {
            if (pattern.charAt(initialPosition) == '\'') {
                initialPosition += increment;
                while (initialPosition >= 0 && initialPosition < pattern.length() && pattern.charAt(initialPosition) != '\'') {
                    initialPosition += increment;
                }
            }
            initialPosition += increment;
        }
        return initialPosition;
    }
}
