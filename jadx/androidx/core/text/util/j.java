package androidx.core.text.util;

import android.icu.number.NumberFormatter;
import android.icu.number.UnlocalizedNumberFormatter;
import android.icu.text.DateFormat;
import android.icu.text.DateTimePatternGenerator;
import android.icu.util.Calendar;
import android.icu.util.MeasureUnit;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: LocalePreferences.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(21)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f43564a = "j";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f43565b = {"BS", "BZ", "KY", "PR", "PW", "US"};

    /* JADX INFO: compiled from: LocalePreferences.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f43566a;

        static {
            int[] iArr = new int[androidx.core.text.util.d.a().length];
            f43566a = iArr;
            try {
                iArr[androidx.core.text.util.f.a(androidx.core.text.util.e.a())] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43566a[androidx.core.text.util.f.a(androidx.core.text.util.g.a())] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43566a[androidx.core.text.util.f.a(h.a())] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43566a[androidx.core.text.util.f.a(i.a())] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: LocalePreferences.java */
    @x0(24)
    private static class b {
        private b() {
        }

        static String a(Locale locale) {
            return Calendar.getInstance(locale).getType();
        }

        static Locale b() {
            return Locale.getDefault(Locale.Category.FORMAT);
        }
    }

    /* JADX INFO: compiled from: LocalePreferences.java */
    @x0(33)
    private static class c {
        private c() {
        }

        static String a(Locale locale) {
            return b(DateTimePatternGenerator.getInstance(locale).getDefaultHourCycle());
        }

        private static String b(DateFormat.HourCycle hourCycle) {
            int i10 = a.f43566a[hourCycle.ordinal()];
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "" : "h24" : "h23" : "h12" : "h11";
        }

        static String c(Locale locale) {
            String identifier = ((UnlocalizedNumberFormatter) ((UnlocalizedNumberFormatter) NumberFormatter.with().usage("weather")).unit(MeasureUnit.CELSIUS)).locale(locale).format(1L).getOutputUnit().getIdentifier();
            return identifier.startsWith("fahrenhe") ? "fahrenhe" : identifier;
        }
    }

    /* JADX INFO: compiled from: LocalePreferences.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f43567a = "ca";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f43568b = "chinese";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f43569c = "dangi";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f43570d = "gregorian";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f43571e = "hebrew";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f43572f = "indian";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f43573g = "islamic";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f43574h = "islamic-civil";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f43575i = "islamic-rgsa";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final String f43576j = "islamic-tbla";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final String f43577k = "islamic-umalqura";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final String f43578l = "persian";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final String f43579m = "";

        /* JADX INFO: compiled from: LocalePreferences.java */
        @c1({c1.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private d() {
        }
    }

    /* JADX INFO: compiled from: LocalePreferences.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f43580a = "fw";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f43581b = "sun";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f43582c = "mon";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f43583d = "tue";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f43584e = "wed";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f43585f = "thu";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f43586g = "fri";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f43587h = "sat";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f43588i = "";

        /* JADX INFO: compiled from: LocalePreferences.java */
        @c1({c1.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private e() {
        }
    }

    /* JADX INFO: compiled from: LocalePreferences.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f43589a = "hc";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f43590b = "h11";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f43591c = "h12";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f43592d = "h23";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f43593e = "h24";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f43594f = "";

        /* JADX INFO: compiled from: LocalePreferences.java */
        @c1({c1.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private f() {
        }
    }

    /* JADX INFO: compiled from: LocalePreferences.java */
    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f43595a = "mu";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String f43596b = "celsius";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f43597c = "fahrenhe";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f43598d = "kelvin";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f43599e = "";

        /* JADX INFO: compiled from: LocalePreferences.java */
        @c1({c1.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private g() {
        }
    }

    private j() {
    }

    private static String a(Locale locale) {
        return p(java.util.Calendar.getInstance(locale).getFirstDayOfWeek());
    }

    private static String b(Locale locale) {
        return android.text.format.DateFormat.getBestDateTimePattern(locale, "jm").contains("H") ? "h23" : "h12";
    }

    public static String c() {
        return f(true);
    }

    public static String d(Locale locale) {
        return e(locale, true);
    }

    public static String e(Locale locale, boolean z10) {
        String strV = v("ca", "", locale, z10);
        return strV != null ? strV : b.a(locale);
    }

    public static String f(boolean z10) {
        return e(Locale.getDefault(Locale.Category.FORMAT), z10);
    }

    private static Locale g() {
        return Locale.getDefault();
    }

    public static String h() {
        return k(true);
    }

    public static String i(Locale locale) {
        return j(locale, true);
    }

    public static String j(Locale locale, boolean z10) {
        String strV = v("fw", "", locale, z10);
        return strV != null ? strV : a(locale);
    }

    public static String k(boolean z10) {
        return j(Locale.getDefault(Locale.Category.FORMAT), z10);
    }

    public static String l() {
        return o(true);
    }

    public static String m(Locale locale) {
        return n(locale, true);
    }

    public static String n(Locale locale, boolean z10) {
        String strV = v("hc", "", locale, z10);
        return strV != null ? strV : Build.VERSION.SDK_INT >= 33 ? c.a(locale) : b(locale);
    }

    public static String o(boolean z10) {
        return n(Locale.getDefault(Locale.Category.FORMAT), z10);
    }

    private static String p(int i10) {
        return (i10 < 1 || i10 > 7) ? "" : new String[]{"sun", "mon", "tue", "wed", "thu", "fri", "sat"}[i10 - 1];
    }

    private static String q(Locale locale) {
        return Arrays.binarySearch(f43565b, locale.getCountry()) >= 0 ? "fahrenhe" : "celsius";
    }

    public static String r() {
        return u(true);
    }

    public static String s(Locale locale) {
        return t(locale, true);
    }

    public static String t(Locale locale, boolean z10) {
        String strV = v("mu", "", locale, z10);
        return strV != null ? strV : Build.VERSION.SDK_INT >= 33 ? c.c(locale) : q(locale);
    }

    public static String u(boolean z10) {
        return t(Locale.getDefault(Locale.Category.FORMAT), z10);
    }

    private static String v(String str, String str2, Locale locale, boolean z10) {
        String unicodeLocaleType = locale.getUnicodeLocaleType(str);
        if (unicodeLocaleType != null) {
            return unicodeLocaleType;
        }
        if (z10) {
            return null;
        }
        return str2;
    }
}