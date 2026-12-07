package androidx.compose.material3.internal;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.DecimalStyle;
import java.time.format.FormatStyle;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CalendarModelImpl.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 \u00162\u00020\u0001:\u0001-B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0007*\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u0007*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010(\u001a\u00020\u001dH\u0016¢\u0006\u0004\b)\u0010'J+\u0010-\u001a\u00020+2\u0006\u0010*\u001a\u00020\u00142\u0006\u0010,\u001a\u00020+2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b-\u0010.J-\u0010/\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020+H\u0016¢\u0006\u0004\b1\u00102R\u001a\u00107\u001a\u00020\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R,\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020+09088\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Landroidx/compose/material3/internal/i1;", "Landroidx/compose/material3/internal/h1;", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/util/Locale;)V", "Ljava/time/LocalDate;", "firstDayLocalDate", "Landroidx/compose/material3/internal/l1;", "v", "(Ljava/time/LocalDate;)Landroidx/compose/material3/internal/l1;", "x", "(Landroidx/compose/material3/internal/l1;)Ljava/time/LocalDate;", "Landroidx/compose/material3/internal/g1;", "w", "(Landroidx/compose/material3/internal/g1;)Ljava/time/LocalDate;", "Landroidx/compose/material3/internal/t1;", "g", "(Ljava/util/Locale;)Landroidx/compose/material3/internal/t1;", "", "timeInMillis", "f", "(J)Landroidx/compose/material3/internal/g1;", "n", "(J)Landroidx/compose/material3/internal/l1;", "date", "o", "(Landroidx/compose/material3/internal/g1;)Landroidx/compose/material3/internal/l1;", "", "year", "month", "m", "(II)Landroidx/compose/material3/internal/l1;", "i", "(Landroidx/compose/material3/internal/g1;)I", "from", "addedMonthsCount", "t", "(Landroidx/compose/material3/internal/l1;I)Landroidx/compose/material3/internal/l1;", "subtractedMonthsCount", "r", "utcTimeMillis", "", "pattern", "a", "(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Landroidx/compose/material3/internal/g1;", "toString", "()Ljava/lang/String;", "d", "I", "j", "()I", "firstDayOfWeek", "", "Lkotlin/Pair;", "e", "Ljava/util/List;", "q", "()Ljava/util/List;", "weekdayNames", "p", "()Landroidx/compose/material3/internal/g1;", "today", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.x0(26)
@SourceDebugExtension({"SMAP\nCalendarModelImpl.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarModelImpl.android.kt\nandroidx/compose/material3/internal/CalendarModelImpl\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,232:1\n150#2,3:233\n34#2,6:236\n153#2:242\n*S KotlinDebug\n*F\n+ 1 CalendarModelImpl.android.kt\nandroidx/compose/material3/internal/CalendarModelImpl\n*L\n69#1:233,3\n69#1:236,6\n69#1:242\n*E\n"})
public final class i1 extends h1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23295g = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<Pair<String, String>> f23298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f23294f = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final ZoneId f23296h = ZoneId.of("UTC");

    /* JADX INFO: compiled from: CalendarModelImpl.android.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ=\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/internal/i1$a;", "", "<init>", "()V", "", "pattern", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "", "cache", "Ljava/time/format/DateTimeFormatter;", "c", "(Ljava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/time/format/DateTimeFormatter;", "", "utcTimeMillis", "b", "(JLjava/lang/String;Ljava/util/Locale;Ljava/util/Map;)Ljava/lang/String;", "Ljava/time/ZoneId;", "utcTimeZoneId", "Ljava/time/ZoneId;", "d", "()Ljava/time/ZoneId;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCalendarModelImpl.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarModelImpl.android.kt\nandroidx/compose/material3/internal/CalendarModelImpl$Companion\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,232:1\n381#2,7:233\n*S KotlinDebug\n*F\n+ 1 CalendarModelImpl.android.kt\nandroidx/compose/material3/internal/CalendarModelImpl$Companion\n*L\n194#1:233,7\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DateTimeFormatter c(String str, Locale locale, Map<String, Object> map) {
            String str2 = "P:" + str + locale.toLanguageTag();
            Object objWithDecimalStyle = map.get(str2);
            if (objWithDecimalStyle == null) {
                objWithDecimalStyle = DateTimeFormatter.ofPattern(str, locale).withDecimalStyle(DecimalStyle.of(locale));
                map.put(str2, objWithDecimalStyle);
            }
            Intrinsics.n(objWithDecimalStyle, "null cannot be cast to non-null type java.time.format.DateTimeFormatter");
            return (DateTimeFormatter) objWithDecimalStyle;
        }

        @qd.l
        public final String b(long j10, @qd.l String str, @qd.l Locale locale, @qd.l Map<String, Object> map) {
            return Instant.ofEpochMilli(j10).atZone(i1.f23296h).toLocalDate().format(c(str, locale, map));
        }

        @qd.l
        public final ZoneId d() {
            return i1.f23296h;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: CalendarModelImpl.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries<DayOfWeek> f23299a = EnumEntriesKt.c(DayOfWeek.values());
    }

    public i1(@qd.l Locale locale) {
        super(locale);
        this.f23297d = WeekFields.of(locale).getFirstDayOfWeek().getValue();
        EnumEntries<DayOfWeek> enumEntries = b.f23299a;
        ArrayList arrayList = new ArrayList(enumEntries.size());
        int size = enumEntries.size();
        for (int i10 = 0; i10 < size; i10++) {
            DayOfWeek dayOfWeek = enumEntries.get(i10);
            arrayList.add(new Pair(dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, locale), dayOfWeek.getDisplayName(TextStyle.NARROW_STANDALONE, locale)));
        }
        this.f23298e = arrayList;
    }

    private final l1 v(LocalDate localDate) {
        int value = localDate.getDayOfWeek().getValue() - this.f23297d;
        if (value < 0) {
            value += 7;
        }
        return new l1(localDate.getYear(), localDate.getMonthValue(), localDate.lengthOfMonth(), value, localDate.atTime(LocalTime.MIDNIGHT).atZone(f23296h).toInstant().toEpochMilli());
    }

    private final LocalDate w(g1 g1Var) {
        return LocalDate.of(g1Var.l(), g1Var.j(), g1Var.i());
    }

    private final LocalDate x(l1 l1Var) {
        return Instant.ofEpochMilli(l1Var.m()).atZone(f23296h).toLocalDate();
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public String a(long j10, @qd.l String str, @qd.l Locale locale) {
        return f23294f.b(j10, str, locale, k());
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public g1 f(long j10) {
        LocalDate localDate = Instant.ofEpochMilli(j10).atZone(f23296h).toLocalDate();
        return new g1(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth(), ((long) 1000) * localDate.atStartOfDay().toEpochSecond(ZoneOffset.UTC));
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public t1 g(@qd.l Locale locale) {
        return j1.a(DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(locale), locale));
    }

    @Override // androidx.compose.material3.internal.h1
    public int i(@qd.l g1 g1Var) {
        return w(g1Var).getDayOfWeek().getValue();
    }

    @Override // androidx.compose.material3.internal.h1
    public int j() {
        return this.f23297d;
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 m(int i10, int i11) {
        return v(LocalDate.of(i10, i11, 1));
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 n(long j10) {
        return v(Instant.ofEpochMilli(j10).atZone(f23296h).withDayOfMonth(1).toLocalDate());
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 o(@qd.l g1 g1Var) {
        return v(LocalDate.of(g1Var.l(), g1Var.j(), 1));
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public g1 p() {
        LocalDate localDateNow = LocalDate.now();
        return new g1(localDateNow.getYear(), localDateNow.getMonthValue(), localDateNow.getDayOfMonth(), localDateNow.atTime(LocalTime.MIDNIGHT).atZone(f23296h).toInstant().toEpochMilli());
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public List<Pair<String, String>> q() {
        return this.f23298e;
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 r(@qd.l l1 l1Var, int i10) {
        return i10 <= 0 ? l1Var : v(x(l1Var).minusMonths(i10));
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.m
    public g1 s(@qd.l String str, @qd.l String str2, @qd.l Locale locale) {
        try {
            LocalDate localDate = LocalDate.parse(str, f23294f.c(str2, locale, k()));
            return new g1(localDate.getYear(), localDate.getMonth().getValue(), localDate.getDayOfMonth(), localDate.atTime(LocalTime.MIDNIGHT).atZone(f23296h).toInstant().toEpochMilli());
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    @Override // androidx.compose.material3.internal.h1
    @qd.l
    public l1 t(@qd.l l1 l1Var, int i10) {
        return i10 <= 0 ? l1Var : v(x(l1Var).plusMonths(i10));
    }

    @qd.l
    public String toString() {
        return "CalendarModel";
    }
}