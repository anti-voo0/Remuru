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
import org.ocpsoft.prettytime.units.Minute;
import org.ocpsoft.prettytime.units.Month;
import org.ocpsoft.prettytime.units.Week;
import org.ocpsoft.prettytime.units.Year;

/* JADX INFO: loaded from: classes7.dex */
public class Resources_cs extends ListResourceBundle implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[][] f117830a = {new Object[]{"CenturyPattern", "%n %u"}, new Object[]{"CenturyFuturePrefix", "za "}, new Object[]{"CenturyFutureSuffix", ""}, new Object[]{"CenturyPastPrefix", "před "}, new Object[]{"CenturyPastSuffix", ""}, new Object[]{"CenturySingularName", "století"}, new Object[]{"CenturyPluralName", "století"}, new Object[]{"CenturyPastSingularName", "stoletím"}, new Object[]{"CenturyPastPluralName", "stoletími"}, new Object[]{"CenturyFutureSingularName", "století"}, new Object[]{"CenturyFuturePluralName", "století"}, new Object[]{"DayPattern", "%n %u"}, new Object[]{"DayFuturePrefix", "za "}, new Object[]{"DayFutureSuffix", ""}, new Object[]{"DayPastPrefix", "před "}, new Object[]{"DayPastSuffix", ""}, new Object[]{"DaySingularName", "den"}, new Object[]{"DayPluralName", "dny"}, new Object[]{"DecadePattern", "%n %u"}, new Object[]{"DecadeFuturePrefix", "za "}, new Object[]{"DecadeFutureSuffix", ""}, new Object[]{"DecadePastPrefix", "před "}, new Object[]{"DecadePastSuffix", ""}, new Object[]{"DecadeSingularName", "desetiletí"}, new Object[]{"DecadePluralName", "desetiletí"}, new Object[]{"DecadePastSingularName", "desetiletím"}, new Object[]{"DecadePastPluralName", "desetiletími"}, new Object[]{"DecadeFutureSingularName", "desetiletí"}, new Object[]{"DecadeFuturePluralName", "desetiletí"}, new Object[]{"HourPattern", "%n %u"}, new Object[]{"HourFuturePrefix", "za "}, new Object[]{"HourFutureSuffix", ""}, new Object[]{"HourPastPrefix", "před"}, new Object[]{"HourPastSuffix", ""}, new Object[]{"HourSingularName", "hodina"}, new Object[]{"HourPluralName", "hodiny"}, new Object[]{"JustNowPattern", "%u"}, new Object[]{"JustNowFuturePrefix", ""}, new Object[]{"JustNowFutureSuffix", "za chvíli"}, new Object[]{"JustNowPastPrefix", "před chvílí"}, new Object[]{"JustNowPastSuffix", ""}, new Object[]{"JustNowSingularName", ""}, new Object[]{"JustNowPluralName", ""}, new Object[]{"MillenniumPattern", "%n %u"}, new Object[]{"MillenniumFuturePrefix", "za "}, new Object[]{"MillenniumFutureSuffix", ""}, new Object[]{"MillenniumPastPrefix", "před "}, new Object[]{"MillenniumPastSuffix", ""}, new Object[]{"MillenniumSingularName", "tisíciletí"}, new Object[]{"MillenniumPluralName", "tisíciletí"}, new Object[]{"MillisecondPattern", "%n %u"}, new Object[]{"MillisecondFuturePrefix", "za "}, new Object[]{"MillisecondFutureSuffix", ""}, new Object[]{"MillisecondPastPrefix", "před "}, new Object[]{"MillisecondPastSuffix", ""}, new Object[]{"MillisecondSingularName", "milisekunda"}, new Object[]{"MillisecondPluralName", "milisekundy"}, new Object[]{"MillisecondPastSingularName", "milisekundou"}, new Object[]{"MillisecondPastPluralName", "milisekundami"}, new Object[]{"MillisecondFutureSingularName", "milisekundu"}, new Object[]{"MillisecondFuturePluralName", "milisekund"}, new Object[]{"MinutePattern", "%n %u"}, new Object[]{"MinuteFuturePrefix", "za "}, new Object[]{"MinuteFutureSuffix", ""}, new Object[]{"MinutePastPrefix", "před "}, new Object[]{"MinutePastSuffix", ""}, new Object[]{"MinuteSingularName", "minuta"}, new Object[]{"MinutePluralName", "minuty"}, new Object[]{"MonthPattern", "%n %u"}, new Object[]{"MonthFuturePrefix", "za "}, new Object[]{"MonthFutureSuffix", ""}, new Object[]{"MonthPastPrefix", "před "}, new Object[]{"MonthPastSuffix", ""}, new Object[]{"MonthSingularName", "měsíc"}, new Object[]{"MonthPluralName", "měsíce"}, new Object[]{"SecondPattern", "%n %u"}, new Object[]{"SecondFuturePrefix", "za "}, new Object[]{"SecondFutureSuffix", ""}, new Object[]{"SecondPastPrefix", "před "}, new Object[]{"SecondPastSuffix", ""}, new Object[]{"SecondSingularName", "sekunda"}, new Object[]{"SecondPluralName", "sekundy"}, new Object[]{"WeekPattern", "%n %u"}, new Object[]{"WeekFuturePrefix", "za "}, new Object[]{"WeekFutureSuffix", ""}, new Object[]{"WeekPastPrefix", "před "}, new Object[]{"WeekPastSuffix", ""}, new Object[]{"WeekSingularName", "týden"}, new Object[]{"WeekPluralName", "týdny"}, new Object[]{"YearPattern", "%n %u"}, new Object[]{"YearFuturePrefix", "za "}, new Object[]{"YearFutureSuffix", ""}, new Object[]{"YearPastPrefix", "před "}, new Object[]{"YearPastSuffix", ""}, new Object[]{"YearSingularName", "rok"}, new Object[]{"YearPluralName", "roky"}, new Object[]{"AbstractTimeUnitPattern", ""}, new Object[]{"AbstractTimeUnitFuturePrefix", ""}, new Object[]{"AbstractTimeUnitFutureSuffix", ""}, new Object[]{"AbstractTimeUnitPastPrefix", ""}, new Object[]{"AbstractTimeUnitPastSuffix", ""}, new Object[]{"AbstractTimeUnitSingularName", ""}, new Object[]{"AbstractTimeUnitPluralName", ""}};

    private static class CsName implements Comparable<CsName> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f117831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f117832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Long f117833c;

        public CsName(boolean z10, String str, Long l10) {
            this.f117831a = z10;
            this.f117832b = str;
            this.f117833c = l10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(CsName csName) {
            return this.f117833c.compareTo(Long.valueOf(csName.c()));
        }

        public String b() {
            return this.f117832b;
        }

        public long c() {
            return this.f117833c.longValue();
        }

        public boolean d() {
            return this.f117831a;
        }
    }

    private static class CsTimeFormat extends a implements TimeFormat {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final List<CsName> f117834r = new ArrayList();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final List<CsName> f117835s = new ArrayList();

        public CsTimeFormat(String str, ResourceBundle resourceBundle, Collection<CsName> collection) {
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
            for (CsName csName : collection) {
                if (csName.d()) {
                    this.f117834r.add(csName);
                } else {
                    this.f117835s.add(csName);
                }
            }
            Collections.sort(this.f117834r);
            Collections.sort(this.f117835s);
        }

        private String z(long j10, List<CsName> list) {
            for (CsName csName : list) {
                if (csName.c() >= j10) {
                    return csName.b();
                }
            }
            throw new IllegalStateException("Invalid resource bundle configuration");
        }

        @Override // org.ocpsoft.prettytime.format.a
        protected String g(Duration duration, boolean z10) {
            long jAbs = Math.abs(k(duration, z10));
            return duration.b() ? z(jAbs, this.f117834r) : z(jAbs, this.f117835s);
        }
    }

    private static class CsTimeFormatBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<CsName> f117836a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f117837b;

        CsTimeFormatBuilder(String str) {
            this.f117837b = str;
        }

        private CsTimeFormatBuilder b(boolean z10, String str, long j10) {
            if (str == null) {
                throw new IllegalArgumentException();
            }
            this.f117836a.add(new CsName(z10, str, Long.valueOf(j10)));
            return this;
        }

        CsTimeFormatBuilder a(String str, long j10) {
            b(true, str, j10);
            return this;
        }

        CsTimeFormatBuilder c(String str, long j10) {
            b(false, str, j10);
            return this;
        }

        CsTimeFormat d(ResourceBundle resourceBundle) {
            return new CsTimeFormat(this.f117837b, resourceBundle, this.f117836a);
        }
    }

    @Override // org.ocpsoft.prettytime.impl.c
    public TimeFormat a(TimeUnit timeUnit) {
        if (timeUnit instanceof Minute) {
            CsTimeFormatBuilder csTimeFormatBuilder = new CsTimeFormatBuilder("Minute");
            csTimeFormatBuilder.a("minutu", 1L);
            csTimeFormatBuilder.a("minuty", 4L);
            csTimeFormatBuilder.a("minut", Long.MAX_VALUE);
            csTimeFormatBuilder.c("minutou", 1L);
            csTimeFormatBuilder.c("minutami", Long.MAX_VALUE);
            return csTimeFormatBuilder.d(this);
        }
        if (timeUnit instanceof Hour) {
            CsTimeFormatBuilder csTimeFormatBuilder2 = new CsTimeFormatBuilder("Hour");
            csTimeFormatBuilder2.a("hodinu", 1L);
            csTimeFormatBuilder2.a("hodiny", 4L);
            csTimeFormatBuilder2.a("hodin", Long.MAX_VALUE);
            csTimeFormatBuilder2.c("hodinou", 1L);
            csTimeFormatBuilder2.c("hodinami", Long.MAX_VALUE);
            return csTimeFormatBuilder2.d(this);
        }
        if (timeUnit instanceof Day) {
            CsTimeFormatBuilder csTimeFormatBuilder3 = new CsTimeFormatBuilder("Day");
            csTimeFormatBuilder3.a("den", 1L);
            csTimeFormatBuilder3.a("dny", 4L);
            csTimeFormatBuilder3.a("dní", Long.MAX_VALUE);
            csTimeFormatBuilder3.c("dnem", 1L);
            csTimeFormatBuilder3.c("dny", Long.MAX_VALUE);
            return csTimeFormatBuilder3.d(this);
        }
        if (timeUnit instanceof Week) {
            CsTimeFormatBuilder csTimeFormatBuilder4 = new CsTimeFormatBuilder("Week");
            csTimeFormatBuilder4.a("týden", 1L);
            csTimeFormatBuilder4.a("týdny", 4L);
            csTimeFormatBuilder4.a("týdnů", Long.MAX_VALUE);
            csTimeFormatBuilder4.c("týdnem", 1L);
            csTimeFormatBuilder4.c("týdny", Long.MAX_VALUE);
            return csTimeFormatBuilder4.d(this);
        }
        if (timeUnit instanceof Month) {
            CsTimeFormatBuilder csTimeFormatBuilder5 = new CsTimeFormatBuilder("Month");
            csTimeFormatBuilder5.a("měsíc", 1L);
            csTimeFormatBuilder5.a("měsíce", 4L);
            csTimeFormatBuilder5.a("měsíců", Long.MAX_VALUE);
            csTimeFormatBuilder5.c("měsícem", 1L);
            csTimeFormatBuilder5.c("měsíci", Long.MAX_VALUE);
            return csTimeFormatBuilder5.d(this);
        }
        if (!(timeUnit instanceof Year)) {
            return null;
        }
        CsTimeFormatBuilder csTimeFormatBuilder6 = new CsTimeFormatBuilder("Year");
        csTimeFormatBuilder6.a("rok", 1L);
        csTimeFormatBuilder6.a("roky", 4L);
        csTimeFormatBuilder6.a("let", Long.MAX_VALUE);
        csTimeFormatBuilder6.c("rokem", 1L);
        csTimeFormatBuilder6.c("roky", Long.MAX_VALUE);
        return csTimeFormatBuilder6.d(this);
    }

    @Override // java.util.ListResourceBundle
    public Object[][] getContents() {
        return f117830a;
    }
}