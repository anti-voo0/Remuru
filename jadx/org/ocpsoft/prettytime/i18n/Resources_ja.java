package org.ocpsoft.prettytime.i18n;

import android.support.v4.media.b;
import java.util.ListResourceBundle;
import java.util.ResourceBundle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.ocpsoft.prettytime.Duration;
import org.ocpsoft.prettytime.TimeFormat;
import org.ocpsoft.prettytime.TimeUnit;
import org.ocpsoft.prettytime.impl.c;
import org.ocpsoft.prettytime.units.Decade;
import org.ocpsoft.prettytime.units.Millennium;

/* JADX INFO: loaded from: classes7.dex */
public class Resources_ja extends ListResourceBundle implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object[][] f117871b = {new Object[]{"CenturyPattern", "%n%u"}, new Object[]{"CenturyFuturePrefix", "今から"}, new Object[]{"CenturyFutureSuffix", "後"}, new Object[]{"CenturyPastPrefix", ""}, new Object[]{"CenturyPastSuffix", "前"}, new Object[]{"CenturySingularName", "世紀"}, new Object[]{"CenturyPluralName", "世紀"}, new Object[]{"DayPattern", "%n%u"}, new Object[]{"DayFuturePrefix", "今から"}, new Object[]{"DayFutureSuffix", "後"}, new Object[]{"DayPastPrefix", ""}, new Object[]{"DayPastSuffix", "前"}, new Object[]{"DaySingularName", "日"}, new Object[]{"DayPluralName", "日"}, new Object[]{"DecadePattern", "%n%u"}, new Object[]{"DecadeFuturePrefix", "今から"}, new Object[]{"DecadeFutureSuffix", "後"}, new Object[]{"DecadePastPrefix", ""}, new Object[]{"DecadePastSuffix", "前"}, new Object[]{"DecadeSingularName", "年"}, new Object[]{"DecadePluralName", "年"}, new Object[]{"HourPattern", "%n%u"}, new Object[]{"HourFuturePrefix", "今から"}, new Object[]{"HourFutureSuffix", "後"}, new Object[]{"HourPastPrefix", ""}, new Object[]{"HourPastSuffix", "前"}, new Object[]{"HourSingularName", "時間"}, new Object[]{"HourPluralName", "時間"}, new Object[]{"JustNowPattern", "%u"}, new Object[]{"JustNowFuturePrefix", "今から"}, new Object[]{"JustNowFutureSuffix", "すぐ"}, new Object[]{"JustNowPastPrefix", ""}, new Object[]{"JustNowPastSuffix", "たった今"}, new Object[]{"JustNowSingularName", ""}, new Object[]{"JustNowPluralName", ""}, new Object[]{"MillenniumPattern", "%n%u"}, new Object[]{"MillenniumFuturePrefix", "今から"}, new Object[]{"MillenniumFutureSuffix", "後"}, new Object[]{"MillenniumPastPrefix", ""}, new Object[]{"MillenniumPastSuffix", "前"}, new Object[]{"MillenniumSingularName", "年"}, new Object[]{"MillenniumPluralName", "年"}, new Object[]{"MillisecondPattern", "%n%u"}, new Object[]{"MillisecondFuturePrefix", "今から"}, new Object[]{"MillisecondFutureSuffix", "後"}, new Object[]{"MillisecondPastPrefix", ""}, new Object[]{"MillisecondPastSuffix", "前"}, new Object[]{"MillisecondSingularName", "ミリ秒"}, new Object[]{"MillisecondPluralName", "ミリ秒"}, new Object[]{"MinutePattern", "%n%u"}, new Object[]{"MinuteFuturePrefix", "今から"}, new Object[]{"MinuteFutureSuffix", "後"}, new Object[]{"MinutePastPrefix", ""}, new Object[]{"MinutePastSuffix", "前"}, new Object[]{"MinuteSingularName", "分"}, new Object[]{"MinutePluralName", "分"}, new Object[]{"MonthPattern", "%n%u"}, new Object[]{"MonthFuturePrefix", "今から"}, new Object[]{"MonthFutureSuffix", "後"}, new Object[]{"MonthPastPrefix", ""}, new Object[]{"MonthPastSuffix", "前"}, new Object[]{"MonthSingularName", "ヶ月"}, new Object[]{"MonthPluralName", "ヶ月"}, new Object[]{"SecondPattern", "%n%u"}, new Object[]{"SecondFuturePrefix", "今から"}, new Object[]{"SecondFutureSuffix", "後"}, new Object[]{"SecondPastPrefix", ""}, new Object[]{"SecondPastSuffix", "前"}, new Object[]{"SecondSingularName", "秒"}, new Object[]{"SecondPluralName", "秒"}, new Object[]{"WeekPattern", "%n%u"}, new Object[]{"WeekFuturePrefix", "今から"}, new Object[]{"WeekFutureSuffix", "後"}, new Object[]{"WeekPastPrefix", ""}, new Object[]{"WeekPastSuffix", "前"}, new Object[]{"WeekSingularName", "週間"}, new Object[]{"WeekPluralName", "週間"}, new Object[]{"YearPattern", "%n%u"}, new Object[]{"YearFuturePrefix", "今から"}, new Object[]{"YearFutureSuffix", "後"}, new Object[]{"YearPastPrefix", ""}, new Object[]{"YearPastSuffix", "前"}, new Object[]{"YearSingularName", "年"}, new Object[]{"YearPluralName", "年"}, new Object[]{"AbstractTimeUnitPattern", ""}, new Object[]{"AbstractTimeUnitFuturePrefix", ""}, new Object[]{"AbstractTimeUnitFutureSuffix", ""}, new Object[]{"AbstractTimeUnitPastPrefix", ""}, new Object[]{"AbstractTimeUnitPastSuffix", ""}, new Object[]{"AbstractTimeUnitSingularName", ""}, new Object[]{"AbstractTimeUnitPluralName", ""}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ConcurrentMap<TimeUnit, TimeFormat> f117872a = new ConcurrentHashMap();

    private static class JaTimeFormat implements TimeFormat {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ResourceBundle f117877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f117878b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f117879c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f117880d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f117881e = "";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f117882f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f117883g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f117884h = "";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private String f117885i = "";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f117886j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f117887k = "";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f117888l = "";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f117889m = 50;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final String f117875p = "%n";

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final String f117876q = "%u";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f117873n = "-";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final String f117874o = "%s";

        public JaTimeFormat(ResourceBundle resourceBundle, TimeUnit timeUnit) {
            this.f117877a = resourceBundle;
            w(resourceBundle.getString(n(timeUnit).concat("Pattern")));
            p(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("FuturePrefix")));
            r(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("FutureSuffix")));
            t(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("PastPrefix")));
            v(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("PastSuffix")));
            z(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("SingularName")));
            x(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("PluralName")));
            try {
                o(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("FuturePluralName")));
            } catch (Exception unused) {
            }
            try {
                q(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("FutureSingularName")));
            } catch (Exception unused2) {
            }
            try {
                s(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("PastPluralName")));
            } catch (Exception unused3) {
            }
            try {
                u(resourceBundle.getString(timeUnit.getClass().getSimpleName().concat("PastSingularName")));
            } catch (Exception unused4) {
            }
        }

        private String e(String str, String str2, long j10) {
            return i(j10).replaceAll("%s", str).replaceAll("%n", String.valueOf(j10)).replaceAll("%u", str2);
        }

        private String f(Duration duration, boolean z10) {
            String strL = l(duration);
            String strG = g(duration, z10);
            long jK = k(duration, z10);
            if (duration.a() instanceof Decade) {
                jK *= 10;
            }
            if (duration.a() instanceof Millennium) {
                jK *= 1000;
            }
            return e(strL, strG, jK);
        }

        private String j(Duration duration) {
            return (!duration.b() || this.f117881e == null || this.f117880d.length() <= 0) ? (!duration.e() || this.f117883g == null || this.f117882f.length() <= 0) ? this.f117879c : this.f117883g : this.f117881e;
        }

        private String l(Duration duration) {
            return duration.f() < 0 ? "-" : "";
        }

        private String m(Duration duration) {
            String str;
            String str2;
            return (!duration.b() || (str2 = this.f117880d) == null || str2.length() <= 0) ? (!duration.e() || (str = this.f117882f) == null || str.length() <= 0) ? this.f117878b : this.f117882f : this.f117880d;
        }

        private String n(TimeUnit timeUnit) {
            return timeUnit.getClass().getSimpleName();
        }

        @Override // org.ocpsoft.prettytime.TimeFormat
        public String a(Duration duration, String str) {
            StringBuilder sb2 = new StringBuilder();
            if (duration.e()) {
                sb2.append(this.f117887k);
                sb2.append(str);
                sb2.append(this.f117888l);
            } else {
                sb2.append(this.f117885i);
                sb2.append(str);
                sb2.append(this.f117886j);
            }
            return sb2.toString().replaceAll("\\s+", " ").trim();
        }

        @Override // org.ocpsoft.prettytime.TimeFormat
        public String b(Duration duration) {
            return f(duration, true);
        }

        @Override // org.ocpsoft.prettytime.TimeFormat
        public String c(Duration duration, String str) {
            return a(duration, str);
        }

        @Override // org.ocpsoft.prettytime.TimeFormat
        public String d(Duration duration) {
            return f(duration, false);
        }

        protected String g(Duration duration, boolean z10) {
            return (Math.abs(k(duration, z10)) == 0 || Math.abs(k(duration, z10)) > 1) ? j(duration) : m(duration);
        }

        public String h() {
            return this.f117884h;
        }

        protected String i(long j10) {
            return this.f117884h;
        }

        protected long k(Duration duration, boolean z10) {
            return Math.abs(z10 ? duration.d(this.f117889m) : duration.f());
        }

        public JaTimeFormat o(String str) {
            this.f117881e = str;
            return this;
        }

        public JaTimeFormat p(String str) {
            this.f117885i = str.trim();
            return this;
        }

        public JaTimeFormat q(String str) {
            this.f117880d = str;
            return this;
        }

        public JaTimeFormat r(String str) {
            this.f117886j = str.trim();
            return this;
        }

        public JaTimeFormat s(String str) {
            this.f117883g = str;
            return this;
        }

        public JaTimeFormat t(String str) {
            this.f117887k = str.trim();
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("JaTimeFormat [pattern=");
            sb2.append(this.f117884h);
            sb2.append(", futurePrefix=");
            sb2.append(this.f117885i);
            sb2.append(", futureSuffix=");
            sb2.append(this.f117886j);
            sb2.append(", pastPrefix=");
            sb2.append(this.f117887k);
            sb2.append(", pastSuffix=");
            sb2.append(this.f117888l);
            sb2.append(", roundingTolerance=");
            return b.a(sb2, this.f117889m, "]");
        }

        public JaTimeFormat u(String str) {
            this.f117882f = str;
            return this;
        }

        public JaTimeFormat v(String str) {
            this.f117888l = str.trim();
            return this;
        }

        public JaTimeFormat w(String str) {
            this.f117884h = str;
            return this;
        }

        public JaTimeFormat x(String str) {
            this.f117879c = str;
            return this;
        }

        public JaTimeFormat y(int i10) {
            this.f117889m = i10;
            return this;
        }

        public JaTimeFormat z(String str) {
            this.f117878b = str;
            return this;
        }
    }

    @Override // org.ocpsoft.prettytime.impl.c
    public TimeFormat a(TimeUnit timeUnit) {
        if (!this.f117872a.containsKey(timeUnit)) {
            this.f117872a.putIfAbsent(timeUnit, new JaTimeFormat(this, timeUnit));
        }
        return this.f117872a.get(timeUnit);
    }

    @Override // java.util.ListResourceBundle
    public Object[][] getContents() {
        return f117871b;
    }
}