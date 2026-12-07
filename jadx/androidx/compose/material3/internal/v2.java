package androidx.compose.material3.internal;

import androidx.compose.material3.ob;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LegacyCalendarModelImpl.jvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u00012B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u000b*\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u000b*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0018\u001a\u00020\u00172\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\r2\u0006\u0010)\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010,J+\u00102\u001a\u0002002\u0006\u0010/\u001a\u00020\u001a2\u0006\u00101\u001a\u0002002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b2\u00103J-\u00104\u001a\u0004\u0018\u00010\u00122\u0006\u0010 \u001a\u0002002\u0006\u00101\u001a\u0002002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u000200H\u0016¢\u0006\u0004\b6\u00107R\u001a\u0010<\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R,\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002000>0=8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010F\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Landroidx/compose/material3/internal/v2;", "Landroidx/compose/material3/internal/h1;", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/util/Locale;)V", "", "day", "v", "(I)I", "Ljava/util/Calendar;", "firstDayCalendar", "Landroidx/compose/material3/internal/l1;", "w", "(Ljava/util/Calendar;)Landroidx/compose/material3/internal/l1;", "y", "(Landroidx/compose/material3/internal/l1;)Ljava/util/Calendar;", "Landroidx/compose/material3/internal/g1;", "Ljava/util/TimeZone;", "timeZone", "x", "(Landroidx/compose/material3/internal/g1;Ljava/util/TimeZone;)Ljava/util/Calendar;", "Landroidx/compose/material3/internal/t1;", "g", "(Ljava/util/Locale;)Landroidx/compose/material3/internal/t1;", "", "timeInMillis", "f", "(J)Landroidx/compose/material3/internal/g1;", "n", "(J)Landroidx/compose/material3/internal/l1;", "date", "o", "(Landroidx/compose/material3/internal/g1;)Landroidx/compose/material3/internal/l1;", "year", "month", "m", "(II)Landroidx/compose/material3/internal/l1;", "i", "(Landroidx/compose/material3/internal/g1;)I", "from", "addedMonthsCount", "t", "(Landroidx/compose/material3/internal/l1;I)Landroidx/compose/material3/internal/l1;", "subtractedMonthsCount", "r", "utcTimeMillis", "", "pattern", "a", "(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Landroidx/compose/material3/internal/g1;", "toString", "()Ljava/lang/String;", "d", "I", "j", "()I", "firstDayOfWeek", "", "Lkotlin/Pair;", "e", "Ljava/util/List;", "q", "()Ljava/util/List;", "weekdayNames", "p", "()Landroidx/compose/material3/internal/g1;", "today", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLegacyCalendarModelImpl.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyCalendarModelImpl.jvm.kt\nandroidx/compose/material3/internal/LegacyCalendarModelImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,241:1\n70#2,6:242\n*S KotlinDebug\n*F\n+ 1 LegacyCalendarModelImpl.jvm.kt\nandroidx/compose/material3/internal/LegacyCalendarModelImpl\n*L\n61#1:242,6\n*E\n"})
public final class v2 extends h1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23520g = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<Pair<String, String>> f23523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f23519f = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final TimeZone f23521h = TimeZone.getTimeZone("UTC");

    /* JADX INFO: compiled from: LegacyCalendarModelImpl.jvm.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/internal/v2$a;", "", "<init>", "()V", "", "pattern", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "", "cache", "Ljava/text/SimpleDateFormat;", "b", "(Ljava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/text/SimpleDateFormat;", "", "utcTimeMillis", "a", "(JLjava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;", "Ljava/util/TimeZone;", "utcTimeZone", "Ljava/util/TimeZone;", "c", "()Ljava/util/TimeZone;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLegacyCalendarModelImpl.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyCalendarModelImpl.jvm.kt\nandroidx/compose/material3/internal/LegacyCalendarModelImpl$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,241:1\n381#2,7:242\n*S KotlinDebug\n*F\n+ 1 LegacyCalendarModelImpl.jvm.kt\nandroidx/compose/material3/internal/LegacyCalendarModelImpl$Companion\n*L\n192#1:242,7\n*E\n"})
    public static final class a {
        private a() {
        }

        private final SimpleDateFormat b(String str, Locale locale, Map<String, Object> map) {
            StringBuilder sbA = ob.a(str);
            sbA.append(locale.toLanguageTag());
            String string = sbA.toString();
            Object obj = map.get(string);
            Object obj2 = obj;
            if (obj == null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
                v2.f23519f.getClass();
                simpleDateFormat.setTimeZone(v2.f23521h);
                map.put(string, simpleDateFormat);
                obj2 = simpleDateFormat;
            }
            return (SimpleDateFormat) obj2;
        }

        @qd.l
        public final String a(long j10, @qd.l String str, @qd.l Locale locale, @qd.l Map<String, Object> map) {
            SimpleDateFormat simpleDateFormatB = b(str, locale, map);
            Calendar calendar = Calendar.getInstance(v2.f23521h);
            calendar.setTimeInMillis(j10);
            return simpleDateFormatB.format(Long.valueOf(calendar.getTimeInMillis()));
        }

        @qd.l
        public final TimeZone c() {
            return v2.f23521h;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public v2(@qd.l Locale locale) {
        super(locale);
        this.f23522d = v(Calendar.getInstance(locale).getFirstDayOfWeek());
        List listJ = CollectionsKt.j();
        String[] weekdays = new DateFormatSymbols(locale).getWeekdays();
        String[] shortWeekdays = new DateFormatSymbols(locale).getShortWeekdays();
        List listD9 = ArraysKt.D9(weekdays, 2);
        int size = listD9.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((ListBuilder) listJ).add(new Pair((String) listD9.get(i10), shortWeekdays[i10 + 2]));
        }
        ((ListBuilder) listJ).add(new Pair(weekdays[1], shortWeekdays[1]));
        this.f23523e = CollectionsKt.b(listJ);
    }

    private final int v(int i10) {
        int i11 = (i10 + 6) % 7;
        if (i11 == 0) {
            return 7;
        }
        return i11;
    }

    private final l1 w(Calendar calendar) {
        int iV = v(calendar.get(7)) - this.f23522d;
        if (iV < 0) {
            iV += 7;
        }
        return new l1(calendar.get(1), calendar.get(2) + 1, calendar.getActualMaximum(5), iV, calendar.getTimeInMillis());
    }

    private final Calendar x(g1 g1Var, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.clear();
        calendar.set(1, g1Var.l());
        calendar.set(2, g1Var.j() - 1);
        calendar.set(5, g1Var.i());
        return calendar;
    }

    private final Calendar y(l1 l1Var) {
        Calendar calendar = Calendar.getInstance(f23521h);
        calendar.setTimeInMillis(l1Var.m());
        return calendar;
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public String a(long j10, @qd.l String str, @qd.l Locale locale) {
        return f23519f.a(j10, str, locale, k());
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public g1 f(long j10) {
        Calendar calendar = Calendar.getInstance(f23521h);
        calendar.setTimeInMillis(j10);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return new g1(calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.getTimeInMillis());
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public t1 g(@qd.l Locale locale) {
        DateFormat dateInstance = DateFormat.getDateInstance(3, locale);
        Intrinsics.n(dateInstance, "null cannot be cast to non-null type java.text.SimpleDateFormat");
        return j1.a(((SimpleDateFormat) dateInstance).toPattern());
    }

    @Override // androidx.compose.material3.internal.h1
    public int i(@qd.l g1 g1Var) {
        return v(x(g1Var, TimeZone.getDefault()).get(7));
    }

    @Override // androidx.compose.material3.internal.h1
    public int j() {
        return this.f23522d;
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 m(int i10, int i11) {
        Calendar calendar = Calendar.getInstance(f23521h);
        calendar.clear();
        calendar.set(1, i10);
        calendar.set(2, i11 - 1);
        calendar.set(5, 1);
        return w(calendar);
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 n(long j10) {
        Calendar calendar = Calendar.getInstance(f23521h);
        calendar.setTimeInMillis(j10);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return w(calendar);
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 o(@qd.l g1 g1Var) {
        return m(g1Var.l(), g1Var.j());
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public g1 p() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return new g1(calendar.get(1), calendar.get(2) + 1, calendar.get(5), ((long) (calendar.get(16) + calendar.get(15))) + calendar.getTimeInMillis());
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public List<Pair<String, String>> q() {
        return this.f23523e;
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 r(@qd.l l1 l1Var, int i10) {
        if (i10 <= 0) {
            return l1Var;
        }
        Calendar calendarY = y(l1Var);
        calendarY.add(2, -i10);
        return w(calendarY);
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.m
    public g1 s(@qd.l String str, @qd.l String str2, @qd.l Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
        TimeZone timeZone = f23521h;
        simpleDateFormat.setTimeZone(timeZone);
        simpleDateFormat.setLenient(false);
        try {
            Date date = simpleDateFormat.parse(str);
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance(timeZone);
            calendar.setTime(date);
            return new g1(calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.getTimeInMillis());
        } catch (ParseException unused) {
            return null;
        }
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 t(@qd.l l1 l1Var, int i10) {
        if (i10 <= 0) {
            return l1Var;
        }
        Calendar calendarY = y(l1Var);
        calendarY.add(2, i10);
        return w(calendarY);
    }

    @qd.l
    public String toString() {
        return "LegacyCalendarModel";
    }
}