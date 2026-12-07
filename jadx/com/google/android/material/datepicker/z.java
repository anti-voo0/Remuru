package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.text.SpannableString;
import android.text.style.TtsSpan;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import k5.a;

/* JADX INFO: compiled from: UtcDates.java */
/* JADX INFO: loaded from: classes4.dex */
class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f79228a = "UTC";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static AtomicReference<y> f79229b = new AtomicReference<>();

    private z() {
    }

    @TargetApi(24)
    static DateFormat A(Locale locale) {
        return d("yMMMd", locale);
    }

    @TargetApi(24)
    static DateFormat B(Locale locale) {
        return d("yMMMM", locale);
    }

    @TargetApi(24)
    static DateFormat C(Locale locale) {
        return d("yMMMMEEEEd", locale);
    }

    @o0
    private static String D(@o0 String str) {
        int iB = b(str, "yY", 1, 0);
        if (iB >= str.length()) {
            return str;
        }
        int iB2 = b(str, "EMd", 1, iB);
        return str.replace(str.substring(b(str, iB2 < str.length() ? "EMd," : "EMd", -1, iB) + 1, iB2), " ").trim();
    }

    static void E(@q0 y yVar) {
        f79229b.set(yVar);
    }

    static long a(long j10) {
        Calendar calendarY = y(null);
        calendarY.setTimeInMillis(j10);
        return f(calendarY).getTimeInMillis();
    }

    private static int b(@o0 String str, @o0 String str2, int i10, int i11) {
        while (i11 >= 0 && i11 < str.length() && str2.indexOf(str.charAt(i11)) == -1) {
            if (str.charAt(i11) == '\'') {
                do {
                    i11 += i10;
                    if (i11 < 0 || i11 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i11) != '\'');
            }
            i11 += i10;
        }
        return i11;
    }

    @TargetApi(24)
    static DateFormat c(Locale locale) {
        return d("MMMd", locale);
    }

    @TargetApi(24)
    private static DateFormat d(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    @o0
    static String e(@o0 String str) {
        return str.replaceAll("[^dMy/\\-.]", "").replaceAll("d{1,2}", "dd").replaceAll("M{1,2}", "MM").replaceAll("y{1,4}", "yyyy").replaceAll("\\.$", "").replaceAll("My", "M/y");
    }

    static Calendar f(Calendar calendar) {
        Calendar calendarY = y(calendar);
        Calendar calendarY2 = y(null);
        calendarY2.set(calendarY.get(1), calendarY.get(2), calendarY.get(5));
        return calendarY2;
    }

    static SimpleDateFormat g() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(e(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern()), Locale.getDefault());
        simpleDateFormat.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    static String h(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(a.m.f105927u1);
        String string2 = resources.getString(a.m.f105924t1);
        String string3 = resources.getString(a.m.f105921s1);
        if (Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage())) {
            pattern = pattern.replaceAll("d+", "d").replaceAll("M+", "M").replaceAll("y+", "y");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    private static java.text.DateFormat i(int i10, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i10, locale);
        dateInstance.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return dateInstance;
    }

    static java.text.DateFormat j() {
        return i(0, Locale.getDefault());
    }

    static java.text.DateFormat k(Locale locale) {
        return i(0, locale);
    }

    static java.text.DateFormat l() {
        return i(2, Locale.getDefault());
    }

    static java.text.DateFormat m(Locale locale) {
        return i(2, locale);
    }

    static java.text.DateFormat n() {
        return o(Locale.getDefault());
    }

    static java.text.DateFormat o(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) i(2, locale);
        simpleDateFormat.applyPattern(D(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    @TargetApi(24)
    static DateFormat p(Locale locale) {
        return d("MMMMEEEEd", locale);
    }

    static java.text.DateFormat q(@o0 java.text.DateFormat dateFormat) {
        java.text.DateFormat dateFormat2 = (java.text.DateFormat) dateFormat.clone();
        dateFormat2.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return dateFormat2;
    }

    static SimpleDateFormat r(String str) {
        return s(str, Locale.getDefault());
    }

    private static SimpleDateFormat s(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return simpleDateFormat;
    }

    static y t() {
        y yVar = f79229b.get();
        return yVar == null ? y.e() : yVar;
    }

    private static java.util.TimeZone u() {
        return java.util.TimeZone.getTimeZone("UTC");
    }

    static Calendar v() {
        Calendar calendarC = t().c();
        calendarC.set(11, 0);
        calendarC.set(12, 0);
        calendarC.set(13, 0);
        calendarC.set(14, 0);
        calendarC.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return calendarC;
    }

    @TargetApi(24)
    private static TimeZone w() {
        return TimeZone.getTimeZone("UTC");
    }

    static Calendar x() {
        return y(null);
    }

    static Calendar y(@q0 Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    static SpannableString z(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new TtsSpan.Builder("android.type.verbatim").build(), 0, spannableString.length(), 33);
        return spannableString;
    }
}