package androidx.compose.material3;

import java.time.Instant;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DatePicker.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u000b\u001a \u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a \u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0004\u001aC\u0010\u0012\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aO\u0010\u0017\u001a\u00020\u00112\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aM\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aY\u0010\u001e\u001a\u00020\u001b2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010\"\u001a\u00020!*\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0015\u0010$\u001a\u0004\u0018\u00010\u0007*\u00020\u0011H\u0007¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010'\u001a\u00020!*\u00020\u00112\u0006\u0010&\u001a\u00020\tH\u0007¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010)\u001a\u00020\t*\u00020\u0011H\u0007¢\u0006\u0004\b)\u0010*\u001a'\u0010-\u001a\u00020!*\u00020\u001b2\b\u0010+\u001a\u0004\u0018\u00010\u00072\b\u0010,\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b-\u0010.\u001a\u0015\u0010/\u001a\u0004\u0018\u00010\u0007*\u00020\u001bH\u0007¢\u0006\u0004\b/\u00100\u001a\u0015\u00101\u001a\u0004\u0018\u00010\u0007*\u00020\u001bH\u0007¢\u0006\u0004\b1\u00100\u001a\u001b\u00102\u001a\u00020!*\u00020\u001b2\u0006\u0010&\u001a\u00020\tH\u0007¢\u0006\u0004\b2\u00103\u001a\u0013\u00104\u001a\u00020\t*\u00020\u001bH\u0007¢\u0006\u0004\b4\u00105\u001a\u0017\u00108\u001a\u00020\t2\u0006\u00107\u001a\u000206H\u0003¢\u0006\u0004\b8\u00109\u001a\u0017\u0010:\u001a\u0002062\u0006\u0010&\u001a\u00020\tH\u0003¢\u0006\u0004\b:\u0010;\u001a\u001b\u0010=\u001a\u0004\u0018\u00010\u00072\b\u0010<\u001a\u0004\u0018\u000106H\u0003¢\u0006\u0004\b=\u0010>\u001a\u001b\u0010?\u001a\u0004\u0018\u0001062\b\u0010 \u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b?\u0010@¨\u0006A"}, d2 = {"", "template", "localizedYear", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "verboseDateDescription", "f", "Ljava/time/LocalDate;", "initialSelectedDate", "Ljava/time/YearMonth;", "initialDisplayedMonth", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/hd;", "initialDisplayMode", "Landroidx/compose/material3/xw;", "selectableDates", "Landroidx/compose/material3/ba;", "p", "(Ljava/time/LocalDate;Ljava/time/YearMonth;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/ba;", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "a", "(Ljava/util/Locale;Ljava/time/LocalDate;Ljava/time/YearMonth;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;)Landroidx/compose/material3/ba;", "initialSelectedStartDate", "initialSelectedEndDate", "Landroidx/compose/material3/kb;", "q", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/YearMonth;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/kb;", "c", "(Ljava/util/Locale;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/YearMonth;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;)Landroidx/compose/material3/kb;", "date", "", "t", "(Landroidx/compose/material3/ba;Ljava/time/LocalDate;)V", "k", "(Landroidx/compose/material3/ba;)Ljava/time/LocalDate;", "yearMonth", "r", "(Landroidx/compose/material3/ba;Ljava/time/YearMonth;)V", "g", "(Landroidx/compose/material3/ba;)Ljava/time/YearMonth;", "startDate", "endDate", "u", "(Landroidx/compose/material3/kb;Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "m", "(Landroidx/compose/material3/kb;)Ljava/time/LocalDate;", "l", "s", "(Landroidx/compose/material3/kb;Ljava/time/YearMonth;)V", "h", "(Landroidx/compose/material3/kb;)Ljava/time/YearMonth;", "", "millisUtcFirstOfMonth", "n", "(J)Ljava/time/YearMonth;", "o", "(Ljava/time/YearMonth;)J", "millisUtc", "i", "(Ljava/lang/Long;)Ljava/time/LocalDate;", "j", "(Ljava/time/LocalDate;)Ljava/lang/Long;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePicker.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.jvm.kt\nandroidx/compose/material3/DatePicker_jvmKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,430:1\n1#2:431\n*E\n"})
public final class fa {
    @qd.l
    @androidx.annotation.x0(26)
    @af
    public static final ba a(@qd.l Locale locale, @qd.m LocalDate localDate, @qd.m YearMonth yearMonth, @qd.l IntRange intRange, int i10, @qd.l xw xwVar) {
        return l9.X(locale, j(localDate), yearMonth != null ? Long.valueOf(o(yearMonth)) : null, intRange, i10, xwVar);
    }

    public static ba b(Locale locale, LocalDate localDate, YearMonth yearMonth, IntRange intRange, int i10, xw xwVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            yearMonth = localDate != null ? YearMonth.from(localDate) : null;
        }
        YearMonth yearMonth2 = yearMonth;
        if ((i11 & 8) != 0) {
            intRange = y7.f29124a.q();
        }
        IntRange intRange2 = intRange;
        if ((i11 & 16) != 0) {
            hd.f22490b.getClass();
            i10 = hd.f22491c;
        }
        int i12 = i10;
        if ((i11 & 32) != 0) {
            xwVar = y7.f29124a.m();
        }
        return a(locale, localDate, yearMonth2, intRange2, i12, xwVar);
    }

    @qd.l
    @androidx.annotation.x0(26)
    @af
    public static final kb c(@qd.l Locale locale, @qd.m LocalDate localDate, @qd.m LocalDate localDate2, @qd.m YearMonth yearMonth, @qd.l IntRange intRange, int i10, @qd.l xw xwVar) {
        return cb.m(locale, j(localDate), j(localDate2), yearMonth != null ? Long.valueOf(o(yearMonth)) : null, intRange, i10, xwVar);
    }

    public static kb d(Locale locale, LocalDate localDate, LocalDate localDate2, YearMonth yearMonth, IntRange intRange, int i10, xw xwVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            yearMonth = localDate != null ? YearMonth.from(localDate) : null;
        }
        YearMonth yearMonth2 = yearMonth;
        if ((i11 & 16) != 0) {
            intRange = y7.f29124a.q();
        }
        IntRange intRange2 = intRange;
        if ((i11 & 32) != 0) {
            hd.f22490b.getClass();
            i10 = hd.f22491c;
        }
        int i12 = i10;
        if ((i11 & 64) != 0) {
            xwVar = y7.f29124a.m();
        }
        return c(locale, localDate, localDate2, yearMonth2, intRange2, i12, xwVar);
    }

    @qd.l
    public static final String e(@qd.l String str, @qd.l String str2) {
        return String.format(str, Arrays.copyOf(new Object[]{str2}, 1));
    }

    @qd.l
    public static final String f(@qd.l String str, @qd.l String str2) {
        return String.format(str, Arrays.copyOf(new Object[]{str2}, 1));
    }

    @qd.l
    @androidx.annotation.x0(26)
    @af
    public static final YearMonth g(@qd.l ba baVar) {
        return n(baVar.f());
    }

    @qd.l
    @androidx.annotation.x0(26)
    @af
    public static final YearMonth h(@qd.l kb kbVar) {
        return n(kbVar.f());
    }

    @androidx.annotation.x0(26)
    private static final LocalDate i(Long l10) {
        if (l10 == null) {
            return null;
        }
        return Instant.ofEpochMilli(l10.longValue()).atZone(ZoneOffset.UTC).toLocalDate();
    }

    @androidx.annotation.x0(26)
    private static final Long j(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return Long.valueOf(localDate.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli());
    }

    @qd.m
    @androidx.annotation.x0(26)
    @af
    public static final LocalDate k(@qd.l ba baVar) {
        return i(baVar.j());
    }

    @qd.m
    @androidx.annotation.x0(26)
    @af
    public static final LocalDate l(@qd.l kb kbVar) {
        return i(kbVar.h());
    }

    @qd.m
    @androidx.annotation.x0(26)
    @af
    public static final LocalDate m(@qd.l kb kbVar) {
        return i(kbVar.k());
    }

    @androidx.annotation.x0(26)
    private static final YearMonth n(long j10) {
        return YearMonth.from(Instant.ofEpochMilli(j10).atZone(ZoneOffset.UTC));
    }

    @androidx.annotation.x0(26)
    private static final long o(YearMonth yearMonth) {
        return yearMonth.atDay(1).atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
    }

    @qd.l
    @af
    @androidx.compose.runtime.q
    @androidx.annotation.x0(26)
    public static final ba p(@qd.m LocalDate localDate, @qd.m YearMonth yearMonth, @qd.m IntRange intRange, int i10, @qd.m xw xwVar, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 2) != 0) {
            yearMonth = localDate != null ? YearMonth.from(localDate) : null;
        }
        if ((i12 & 4) != 0) {
            intRange = y7.f29124a.q();
        }
        IntRange intRange2 = intRange;
        if ((i12 & 8) != 0) {
            hd.f22490b.getClass();
            i10 = hd.f22491c;
        }
        int i13 = i10;
        xw xwVarM = (i12 & 16) != 0 ? y7.f29124a.m() : xwVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1802387829, i11, -1, "androidx.compose.material3.rememberDatePickerState (DatePicker.jvm.kt:70)");
        }
        ba baVarX0 = l9.X0(localDate != null ? j(localDate) : null, yearMonth != null ? Long.valueOf(o(yearMonth)) : null, intRange2, i13, xwVarM, h0Var, i11 & 65408, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return baVarX0;
    }

    @qd.l
    @af
    @androidx.compose.runtime.q
    @androidx.annotation.x0(26)
    public static final kb q(@qd.m LocalDate localDate, @qd.m LocalDate localDate2, @qd.m YearMonth yearMonth, @qd.m IntRange intRange, int i10, @qd.m xw xwVar, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        int i13;
        if ((i12 & 4) != 0) {
            yearMonth = localDate != null ? YearMonth.from(localDate) : null;
        }
        IntRange intRangeQ = (i12 & 8) != 0 ? y7.f29124a.q() : intRange;
        if ((i12 & 16) != 0) {
            hd.f22490b.getClass();
            i13 = hd.f22491c;
        } else {
            i13 = i10;
        }
        xw xwVarM = (i12 & 32) != 0 ? y7.f29124a.m() : xwVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1580705706, i11, -1, "androidx.compose.material3.rememberDateRangePickerState (DatePicker.jvm.kt:175)");
        }
        kb kbVarE = cb.E(localDate != null ? j(localDate) : null, localDate2 != null ? j(localDate2) : null, yearMonth != null ? Long.valueOf(o(yearMonth)) : null, intRangeQ, i13, xwVarM, h0Var, i11 & 523264, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kbVarE;
    }

    @androidx.annotation.x0(26)
    @af
    public static final void r(@qd.l ba baVar, @qd.l YearMonth yearMonth) {
        baVar.a(o(yearMonth));
    }

    @androidx.annotation.x0(26)
    @af
    public static final void s(@qd.l kb kbVar, @qd.l YearMonth yearMonth) {
        kbVar.a(o(yearMonth));
    }

    @androidx.annotation.x0(26)
    @af
    public static final void t(@qd.l ba baVar, @qd.m LocalDate localDate) {
        baVar.g(j(localDate));
    }

    @androidx.annotation.x0(26)
    @af
    public static final void u(@qd.l kb kbVar, @qd.m LocalDate localDate, @qd.m LocalDate localDate2) {
        kbVar.i(j(localDate), j(localDate2));
    }
}