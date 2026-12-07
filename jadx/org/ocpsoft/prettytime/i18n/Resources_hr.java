package org.ocpsoft.prettytime.i18n;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.ListResourceBundle;
import java.util.ResourceBundle;
import org.ocpsoft.prettytime.Duration;
import org.ocpsoft.prettytime.TimeFormat;
import org.ocpsoft.prettytime.TimeUnit;
import org.ocpsoft.prettytime.format.a;
import org.ocpsoft.prettytime.impl.c;
import org.ocpsoft.prettytime.units.Day;
import org.ocpsoft.prettytime.units.Hour;
import org.ocpsoft.prettytime.units.Millennium;
import org.ocpsoft.prettytime.units.Minute;
import org.ocpsoft.prettytime.units.Month;
import org.ocpsoft.prettytime.units.Week;
import org.ocpsoft.prettytime.units.Year;

/* JADX INFO: loaded from: classes7.dex */
public class Resources_hr extends ListResourceBundle implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[][] f117859a = {new Object[]{"CenturyPattern", "%n %u"}, new Object[]{"CenturyFuturePrefix", "za "}, new Object[]{"CenturyFutureSuffix", ""}, new Object[]{"CenturyPastPrefix", ""}, new Object[]{"CenturyPastSuffix", " unatrag"}, new Object[]{"CenturySingularName", "stoljeće"}, new Object[]{"CenturyPluralName", "stoljeća"}, new Object[]{"DayPattern", "%n %u"}, new Object[]{"DayFuturePrefix", "za "}, new Object[]{"DayFutureSuffix", ""}, new Object[]{"DayPastPrefix", "prije "}, new Object[]{"DayPastSuffix", ""}, new Object[]{"DaySingularName", "dan"}, new Object[]{"DayPluralName", "dana"}, new Object[]{"DecadePattern", "%n %u"}, new Object[]{"DecadeFuturePrefix", "za "}, new Object[]{"DecadeFutureSuffix", ""}, new Object[]{"DecadePastPrefix", "prije "}, new Object[]{"DecadePastSuffix", ""}, new Object[]{"DecadeSingularName", "desetljeće"}, new Object[]{"DecadePluralName", "desetljeća"}, new Object[]{"HourPattern", "%n %u"}, new Object[]{"HourFuturePrefix", "za "}, new Object[]{"HourFutureSuffix", ""}, new Object[]{"HourPastPrefix", "prije "}, new Object[]{"HourPastSuffix", ""}, new Object[]{"HourSingularName", "sat"}, new Object[]{"HourPluralName", "sati"}, new Object[]{"JustNowPattern", "%u"}, new Object[]{"JustNowFuturePrefix", "za nekoliko trenutaka"}, new Object[]{"JustNowFutureSuffix", ""}, new Object[]{"JustNowPastPrefix", "prije nekoliko trenutaka"}, new Object[]{"JustNowPastSuffix", ""}, new Object[]{"JustNowSingularName", ""}, new Object[]{"JustNowPluralName", ""}, new Object[]{"MillenniumPattern", "%n %u"}, new Object[]{"MillenniumFuturePrefix", "za "}, new Object[]{"MillenniumFutureSuffix", ""}, new Object[]{"MillenniumPastPrefix", "prije "}, new Object[]{"MillenniumPastSuffix", ""}, new Object[]{"MillenniumSingularName", "tisućljeće"}, new Object[]{"MillenniumPluralName", "tisućljeća"}, new Object[]{"MillisecondPattern", "%n %u"}, new Object[]{"MillisecondFuturePrefix", "za "}, new Object[]{"MillisecondFutureSuffix", ""}, new Object[]{"MillisecondPastPrefix", "prije "}, new Object[]{"MillisecondPastSuffix", ""}, new Object[]{"MillisecondSingularName", "milisekunda"}, new Object[]{"MillisecondPluralName", "milisekunda"}, new Object[]{"MinutePattern", "%n %u"}, new Object[]{"MinuteFuturePrefix", "za "}, new Object[]{"MinuteFutureSuffix", ""}, new Object[]{"MinutePastPrefix", "prije "}, new Object[]{"MinutePastSuffix", ""}, new Object[]{"MinuteSingularName", "minuta"}, new Object[]{"MinutePluralName", "minuta"}, new Object[]{"MonthPattern", "%n %u"}, new Object[]{"MonthFuturePrefix", "za "}, new Object[]{"MonthFutureSuffix", ""}, new Object[]{"MonthPastPrefix", "prije "}, new Object[]{"MonthPastSuffix", ""}, new Object[]{"MonthSingularName", "mjesec"}, new Object[]{"MonthPluralName", "mjeseca"}, new Object[]{"SecondPattern", "%n %u"}, new Object[]{"SecondFuturePrefix", "za "}, new Object[]{"SecondFutureSuffix", ""}, new Object[]{"SecondPastPrefix", "prije "}, new Object[]{"SecondPastSuffix", ""}, new Object[]{"SecondSingularName", "sekunda"}, new Object[]{"SecondPluralName", "sekundi"}, new Object[]{"WeekPattern", "%n %u"}, new Object[]{"WeekFuturePrefix", "za "}, new Object[]{"WeekFutureSuffix", ""}, new Object[]{"WeekPastPrefix", "prije "}, new Object[]{"WeekPastSuffix", ""}, new Object[]{"WeekSingularName", "tjedan"}, new Object[]{"WeekPluralName", "tjedna"}, new Object[]{"YearPattern", "%n %u"}, new Object[]{"YearFuturePrefix", "za "}, new Object[]{"YearFutureSuffix", ""}, new Object[]{"YearPastPrefix", "prije "}, new Object[]{"YearPastSuffix", ""}, new Object[]{"YearSingularName", "godina"}, new Object[]{"YearPluralName", "godina"}, new Object[]{"AbstractTimeUnitPattern", ""}, new Object[]{"AbstractTimeUnitFuturePrefix", ""}, new Object[]{"AbstractTimeUnitFutureSuffix", ""}, new Object[]{"AbstractTimeUnitPastPrefix", ""}, new Object[]{"AbstractTimeUnitPastSuffix", ""}, new Object[]{"AbstractTimeUnitSingularName", ""}, new Object[]{"AbstractTimeUnitPluralName", ""}};

    private static class HrName implements Comparable<HrName> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f117860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Long f117861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f117862c;

        public HrName(boolean z10, String str, Long l10) {
            this.f117860a = z10;
            this.f117862c = str;
            this.f117861b = l10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(HrName hrName) {
            return this.f117861b.compareTo(Long.valueOf(hrName.c()));
        }

        public String b() {
            return this.f117862c;
        }

        public long c() {
            return this.f117861b.longValue();
        }

        public boolean d() {
            return this.f117860a;
        }
    }

    private static class HrTimeFormat extends a implements TimeFormat {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final List<HrName> f117863r = new ArrayList();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final List<HrName> f117864s = new ArrayList();

        public HrTimeFormat(String str, ResourceBundle resourceBundle, Collection<HrName> collection) {
            v(resourceBundle.getString(str + "Pattern"));
            o(resourceBundle.getString(str + "FuturePrefix"));
            q(resourceBundle.getString(str + "FutureSuffix"));
            s(resourceBundle.getString(str + "PastPrefix"));
            u(resourceBundle.getString(str + "PastSuffix"));
            y(resourceBundle.getString(str + "SingularName"));
            w(resourceBundle.getString(str + "PluralName"));
            try {
                n(resourceBundle.getString(str + "FuturePluralName"));
            } catch (Exception unused) {
            }
            try {
                p(resourceBundle.getString(str + "FutureSingularName"));
            } catch (Exception unused2) {
            }
            try {
                r(resourceBundle.getString(str + "PastPluralName"));
            } catch (Exception unused3) {
            }
            try {
                t(resourceBundle.getString(str + "PastSingularName"));
            } catch (Exception unused4) {
            }
            for (HrName hrName : collection) {
                if (hrName.d()) {
                    this.f117863r.add(hrName);
                } else {
                    this.f117864s.add(hrName);
                }
            }
            Collections.sort(this.f117863r);
            Collections.sort(this.f117864s);
        }

        private String z(long j10, List<HrName> list) {
            for (HrName hrName : list) {
                if (hrName.c() >= j10) {
                    return hrName.b();
                }
            }
            throw new IllegalStateException("Invalid resource bundle configuration");
        }

        @Override // org.ocpsoft.prettytime.format.a
        protected String g(Duration duration, boolean z10) {
            long jAbs = Math.abs(k(duration, z10));
            return duration.b() ? z(jAbs, this.f117863r) : z(jAbs, this.f117864s);
        }
    }

    private static class HrTimeFormatBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<HrName> f117865a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f117866b;

        HrTimeFormatBuilder(String str) {
            this.f117866b = str;
        }

        private HrTimeFormatBuilder a(boolean z10, String str, long j10) {
            if (str == null) {
                throw new IllegalArgumentException();
            }
            this.f117865a.add(new HrName(z10, str, Long.valueOf(j10)));
            return this;
        }

        HrTimeFormatBuilder b(String str, long j10) {
            a(true, str, j10);
            a(false, str, j10);
            return this;
        }

        HrTimeFormat c(ResourceBundle resourceBundle) {
            return new HrTimeFormat(this.f117866b, resourceBundle, this.f117865a);
        }
    }

    @Override // org.ocpsoft.prettytime.impl.c
    public TimeFormat a(TimeUnit timeUnit) {
        if (timeUnit instanceof Minute) {
            HrTimeFormatBuilder hrTimeFormatBuilder = new HrTimeFormatBuilder("Minute");
            hrTimeFormatBuilder.b("minutu", 1L);
            hrTimeFormatBuilder.b("minute", 4L);
            hrTimeFormatBuilder.b("minuta", Long.MAX_VALUE);
            return hrTimeFormatBuilder.c(this);
        }
        if (timeUnit instanceof Hour) {
            HrTimeFormatBuilder hrTimeFormatBuilder2 = new HrTimeFormatBuilder("Hour");
            hrTimeFormatBuilder2.b("sat", 1L);
            hrTimeFormatBuilder2.b("sata", 4L);
            hrTimeFormatBuilder2.b("sati", Long.MAX_VALUE);
            return hrTimeFormatBuilder2.c(this);
        }
        if (timeUnit instanceof Day) {
            HrTimeFormatBuilder hrTimeFormatBuilder3 = new HrTimeFormatBuilder("Day");
            hrTimeFormatBuilder3.b("dan", 1L);
            hrTimeFormatBuilder3.b("dana", 4L);
            hrTimeFormatBuilder3.b("dana", Long.MAX_VALUE);
            return hrTimeFormatBuilder3.c(this);
        }
        if (timeUnit instanceof Week) {
            HrTimeFormatBuilder hrTimeFormatBuilder4 = new HrTimeFormatBuilder("Week");
            hrTimeFormatBuilder4.b("tjedan", 1L);
            hrTimeFormatBuilder4.b("tjedna", 4L);
            hrTimeFormatBuilder4.b("tjedana", Long.MAX_VALUE);
            return hrTimeFormatBuilder4.c(this);
        }
        if (timeUnit instanceof Month) {
            HrTimeFormatBuilder hrTimeFormatBuilder5 = new HrTimeFormatBuilder("Month");
            hrTimeFormatBuilder5.b("mjesec", 1L);
            hrTimeFormatBuilder5.b("mjeseca", 4L);
            hrTimeFormatBuilder5.b("mjeseci", Long.MAX_VALUE);
            return hrTimeFormatBuilder5.c(this);
        }
        if (timeUnit instanceof Year) {
            HrTimeFormatBuilder hrTimeFormatBuilder6 = new HrTimeFormatBuilder("Year");
            hrTimeFormatBuilder6.b("godinu", 1L);
            hrTimeFormatBuilder6.b("godine", 4L);
            hrTimeFormatBuilder6.b("godina", Long.MAX_VALUE);
            return hrTimeFormatBuilder6.c(this);
        }
        if (!(timeUnit instanceof Millennium)) {
            return null;
        }
        HrTimeFormatBuilder hrTimeFormatBuilder7 = new HrTimeFormatBuilder("Millennium");
        hrTimeFormatBuilder7.b("tisućljeće", 1L);
        hrTimeFormatBuilder7.b("tisućljeća", Long.MAX_VALUE);
        return hrTimeFormatBuilder7.c(this);
    }

    @Override // java.util.ListResourceBundle
    public Object[][] getContents() {
        return f117859a;
    }
}