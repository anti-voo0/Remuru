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
public class Resources_sk extends ListResourceBundle implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object[][] f117908a = {new Object[]{"CenturyPattern", "%n %u"}, new Object[]{"CenturyFuturePrefix", "o "}, new Object[]{"CenturyFutureSuffix", ""}, new Object[]{"CenturyPastPrefix", "pred "}, new Object[]{"CenturyPastSuffix", ""}, new Object[]{"CenturySingularName", "storočie"}, new Object[]{"CenturyPluralName", "storočia"}, new Object[]{"CenturyPastSingularName", "storočím"}, new Object[]{"CenturyPastPluralName", "storočiami"}, new Object[]{"CenturyFutureSingularName", "storočí"}, new Object[]{"CenturyFuturePluralName", "storočia"}, new Object[]{"DayPattern", "%n %u"}, new Object[]{"DayFuturePrefix", "o "}, new Object[]{"DayFutureSuffix", ""}, new Object[]{"DayPastPrefix", "pred "}, new Object[]{"DayPastSuffix", ""}, new Object[]{"DaySingularName", "deň"}, new Object[]{"DayPluralName", "dni"}, new Object[]{"DecadePattern", "%n %u"}, new Object[]{"DecadeFuturePrefix", "o "}, new Object[]{"DecadeFutureSuffix", ""}, new Object[]{"DecadePastPrefix", "pred "}, new Object[]{"DecadePastSuffix", ""}, new Object[]{"DecadeSingularName", "desaťročie"}, new Object[]{"DecadePluralName", "desaťročia"}, new Object[]{"DecadePastSingularName", "desaťročím"}, new Object[]{"DecadePastPluralName", "desaťročiami"}, new Object[]{"DecadeFutureSingularName", "desaťročí"}, new Object[]{"DecadeFuturePluralName", "desaťročia"}, new Object[]{"HourPattern", "%n %u"}, new Object[]{"HourFuturePrefix", "o "}, new Object[]{"HourFutureSuffix", ""}, new Object[]{"HourPastPrefix", "pred"}, new Object[]{"HourPastSuffix", ""}, new Object[]{"HourSingularName", "hodina"}, new Object[]{"HourPluralName", "hodiny"}, new Object[]{"JustNowPattern", "%u"}, new Object[]{"JustNowFuturePrefix", ""}, new Object[]{"JustNowFutureSuffix", "o chvíľu"}, new Object[]{"JustNowPastPrefix", "pred chvíľou"}, new Object[]{"JustNowPastSuffix", ""}, new Object[]{"JustNowSingularName", ""}, new Object[]{"JustNowPluralName", ""}, new Object[]{"MillenniumPattern", "%n %u"}, new Object[]{"MillenniumFuturePrefix", "o "}, new Object[]{"MillenniumFutureSuffix", ""}, new Object[]{"MillenniumPastPrefix", "pred "}, new Object[]{"MillenniumPastSuffix", ""}, new Object[]{"MillenniumSingularName", "tísícročie"}, new Object[]{"MillenniumPluralName", "tisícročia"}, new Object[]{"MillisecondPattern", "%n %u"}, new Object[]{"MillisecondFuturePrefix", "o "}, new Object[]{"MillisecondFutureSuffix", ""}, new Object[]{"MillisecondPastPrefix", "pred "}, new Object[]{"MillisecondPastSuffix", ""}, new Object[]{"MillisecondSingularName", "milisekunda"}, new Object[]{"MillisecondPluralName", "milisekundy"}, new Object[]{"MillisecondPastSingularName", "milisekundou"}, new Object[]{"MillisecondPastPluralName", "milisekundami"}, new Object[]{"MillisecondFutureSingularName", "milisekundu"}, new Object[]{"MillisecondFuturePluralName", "milisekúnd"}, new Object[]{"MinutePattern", "%n %u"}, new Object[]{"MinuteFuturePrefix", "o "}, new Object[]{"MinuteFutureSuffix", ""}, new Object[]{"MinutePastPrefix", "pred "}, new Object[]{"MinutePastSuffix", ""}, new Object[]{"MinuteSingularName", "minúta"}, new Object[]{"MinutePluralName", "minúty"}, new Object[]{"MonthPattern", "%n %u"}, new Object[]{"MonthFuturePrefix", "o "}, new Object[]{"MonthFutureSuffix", ""}, new Object[]{"MonthPastPrefix", "pred "}, new Object[]{"MonthPastSuffix", ""}, new Object[]{"MonthSingularName", "mesiac"}, new Object[]{"MonthPluralName", "mesiace"}, new Object[]{"SecondPattern", "%n %u"}, new Object[]{"SecondFuturePrefix", "o "}, new Object[]{"SecondFutureSuffix", ""}, new Object[]{"SecondPastPrefix", "pred "}, new Object[]{"SecondPastSuffix", ""}, new Object[]{"SecondSingularName", "sekunda"}, new Object[]{"SecondPluralName", "sekundy"}, new Object[]{"WeekPattern", "%n %u"}, new Object[]{"WeekFuturePrefix", "o "}, new Object[]{"WeekFutureSuffix", ""}, new Object[]{"WeekPastPrefix", "pred "}, new Object[]{"WeekPastSuffix", ""}, new Object[]{"WeekSingularName", "týždeň"}, new Object[]{"WeekPluralName", "týždne"}, new Object[]{"YearPattern", "%n %u"}, new Object[]{"YearFuturePrefix", "o "}, new Object[]{"YearFutureSuffix", ""}, new Object[]{"YearPastPrefix", "pred "}, new Object[]{"YearPastSuffix", ""}, new Object[]{"YearSingularName", "rok"}, new Object[]{"YearPluralName", "roky"}, new Object[]{"AbstractTimeUnitPattern", ""}, new Object[]{"AbstractTimeUnitFuturePrefix", ""}, new Object[]{"AbstractTimeUnitFutureSuffix", ""}, new Object[]{"AbstractTimeUnitPastPrefix", ""}, new Object[]{"AbstractTimeUnitPastSuffix", ""}, new Object[]{"AbstractTimeUnitSingularName", ""}, new Object[]{"AbstractTimeUnitPluralName", ""}};

    private static class CsName implements Comparable<CsName> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f117909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f117910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Long f117911c;

        public CsName(boolean z10, String str, Long l10) {
            this.f117909a = z10;
            this.f117910b = str;
            this.f117911c = l10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(CsName csName) {
            return this.f117911c.compareTo(Long.valueOf(csName.c()));
        }

        public String b() {
            return this.f117910b;
        }

        public long c() {
            return this.f117911c.longValue();
        }

        public boolean d() {
            return this.f117909a;
        }
    }

    private static class CsTimeFormat extends a implements TimeFormat {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final List<CsName> f117912r = new ArrayList();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final List<CsName> f117913s = new ArrayList();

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
                    this.f117912r.add(csName);
                } else {
                    this.f117913s.add(csName);
                }
            }
            Collections.sort(this.f117912r);
            Collections.sort(this.f117913s);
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
            return duration.b() ? z(jAbs, this.f117912r) : z(jAbs, this.f117913s);
        }
    }

    private static class CsTimeFormatBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<CsName> f117914a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f117915b;

        CsTimeFormatBuilder(String str) {
            this.f117915b = str;
        }

        private CsTimeFormatBuilder b(boolean z10, String str, long j10) {
            if (str == null) {
                throw new IllegalArgumentException();
            }
            this.f117914a.add(new CsName(z10, str, Long.valueOf(j10)));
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
            return new CsTimeFormat(this.f117915b, resourceBundle, this.f117914a);
        }
    }

    @Override // org.ocpsoft.prettytime.impl.c
    public TimeFormat a(TimeUnit timeUnit) {
        if (timeUnit instanceof Minute) {
            CsTimeFormatBuilder csTimeFormatBuilder = new CsTimeFormatBuilder("Minute");
            csTimeFormatBuilder.a("minútu", 1L);
            csTimeFormatBuilder.a("minúty", 4L);
            csTimeFormatBuilder.a("minút", Long.MAX_VALUE);
            csTimeFormatBuilder.c("minútou", 1L);
            csTimeFormatBuilder.c("minútami", Long.MAX_VALUE);
            return csTimeFormatBuilder.d(this);
        }
        if (timeUnit instanceof Hour) {
            CsTimeFormatBuilder csTimeFormatBuilder2 = new CsTimeFormatBuilder("Hour");
            csTimeFormatBuilder2.a("hodinu", 1L);
            csTimeFormatBuilder2.a("hodiny", 4L);
            csTimeFormatBuilder2.a("hodín", Long.MAX_VALUE);
            csTimeFormatBuilder2.c("hodinou", 1L);
            csTimeFormatBuilder2.c("hodinami", Long.MAX_VALUE);
            return csTimeFormatBuilder2.d(this);
        }
        if (timeUnit instanceof Day) {
            CsTimeFormatBuilder csTimeFormatBuilder3 = new CsTimeFormatBuilder("Day");
            csTimeFormatBuilder3.a("deň", 1L);
            csTimeFormatBuilder3.a("dni", 4L);
            csTimeFormatBuilder3.a("dní", Long.MAX_VALUE);
            csTimeFormatBuilder3.c("dňom", 1L);
            csTimeFormatBuilder3.c("dňami", Long.MAX_VALUE);
            return csTimeFormatBuilder3.d(this);
        }
        if (timeUnit instanceof Week) {
            CsTimeFormatBuilder csTimeFormatBuilder4 = new CsTimeFormatBuilder("Week");
            csTimeFormatBuilder4.a("týždeň", 1L);
            csTimeFormatBuilder4.a("týždne", 4L);
            csTimeFormatBuilder4.a("týždňov", Long.MAX_VALUE);
            csTimeFormatBuilder4.c("týždňom", 1L);
            csTimeFormatBuilder4.c("týždňami", Long.MAX_VALUE);
            return csTimeFormatBuilder4.d(this);
        }
        if (timeUnit instanceof Month) {
            CsTimeFormatBuilder csTimeFormatBuilder5 = new CsTimeFormatBuilder("Month");
            csTimeFormatBuilder5.a("mesiac", 1L);
            csTimeFormatBuilder5.a("mesiace", 4L);
            csTimeFormatBuilder5.a("mesiacov", Long.MAX_VALUE);
            csTimeFormatBuilder5.c("mesiacom", 1L);
            csTimeFormatBuilder5.c("mesiacmi", Long.MAX_VALUE);
            return csTimeFormatBuilder5.d(this);
        }
        if (!(timeUnit instanceof Year)) {
            return null;
        }
        CsTimeFormatBuilder csTimeFormatBuilder6 = new CsTimeFormatBuilder("Year");
        csTimeFormatBuilder6.a("rok", 1L);
        csTimeFormatBuilder6.a("roky", 4L);
        csTimeFormatBuilder6.a("rokov", Long.MAX_VALUE);
        csTimeFormatBuilder6.c("rokom", 1L);
        csTimeFormatBuilder6.c("rokmi", Long.MAX_VALUE);
        return csTimeFormatBuilder6.d(this);
    }

    @Override // java.util.ListResourceBundle
    public Object[][] getContents() {
        return f117908a;
    }
}