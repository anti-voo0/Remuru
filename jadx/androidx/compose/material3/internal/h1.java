package androidx.compose.material3.internal;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: CalendarModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\b\u001a\u00020\u00072\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\fH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0015H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0015H&¢\u0006\u0004\b!\u0010\u001fJ+\u0010$\u001a\u00020\"2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"2\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b&\u0010'J+\u0010*\u001a\u00020\"2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\"2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b,\u0010-R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b*\u0010.\u001a\u0004\b/\u00100R&\u00105\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0001018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u00102\u001a\u0004\b3\u00104R\u0014\u00108\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R&\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0=0<8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, d2 = {"Landroidx/compose/material3/internal/h1;", "", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/util/Locale;)V", "Landroidx/compose/material3/internal/t1;", "g", "(Ljava/util/Locale;)Landroidx/compose/material3/internal/t1;", "", "timeInMillis", "Landroidx/compose/material3/internal/g1;", "f", "(J)Landroidx/compose/material3/internal/g1;", "Landroidx/compose/material3/internal/l1;", "n", "(J)Landroidx/compose/material3/internal/l1;", "date", "o", "(Landroidx/compose/material3/internal/g1;)Landroidx/compose/material3/internal/l1;", "", "year", "month", "m", "(II)Landroidx/compose/material3/internal/l1;", "i", "(Landroidx/compose/material3/internal/g1;)I", "from", "addedMonthsCount", "t", "(Landroidx/compose/material3/internal/l1;I)Landroidx/compose/material3/internal/l1;", "subtractedMonthsCount", "r", "", "skeleton", "c", "(Landroidx/compose/material3/internal/l1;Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "b", "(Landroidx/compose/material3/internal/g1;Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "utcTimeMillis", "pattern", "a", "(JLjava/lang/String;Ljava/util/Locale;)Ljava/lang/String;", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;)Landroidx/compose/material3/internal/g1;", "Ljava/util/Locale;", "l", "()Ljava/util/Locale;", "", "Ljava/util/Map;", "k", "()Ljava/util/Map;", "formatterCache", "p", "()Landroidx/compose/material3/internal/g1;", "today", "j", "()I", "firstDayOfWeek", "", "Lkotlin/Pair;", "q", "()Ljava/util/List;", "weekdayNames", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class h1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f23282c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Locale f23283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, Object> f23284b = new LinkedHashMap();

    public h1(@qd.l Locale locale) {
        this.f23283a = locale;
    }

    public static /* synthetic */ String d(h1 h1Var, g1 g1Var, String str, Locale locale, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithSkeleton");
        }
        if ((i10 & 4) != 0) {
            locale = h1Var.f23283a;
        }
        return h1Var.b(g1Var, str, locale);
    }

    public static /* synthetic */ String e(h1 h1Var, l1 l1Var, String str, Locale locale, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: formatWithSkeleton");
        }
        if ((i10 & 4) != 0) {
            locale = h1Var.f23283a;
        }
        return h1Var.c(l1Var, str, locale);
    }

    public static /* synthetic */ t1 h(h1 h1Var, Locale locale, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDateInputFormat");
        }
        if ((i10 & 1) != 0) {
            locale = h1Var.f23283a;
        }
        return h1Var.g(locale);
    }

    @qd.l
    public abstract String a(long j10, @qd.l String str, @qd.l Locale locale);

    @qd.l
    public final String b(@qd.l g1 g1Var, @qd.l String str, @qd.l Locale locale) {
        return k1.b(g1Var.k(), str, locale, this.f23284b);
    }

    @qd.l
    public final String c(@qd.l l1 l1Var, @qd.l String str, @qd.l Locale locale) {
        return k1.b(l1Var.m(), str, locale, this.f23284b);
    }

    @qd.l
    public abstract g1 f(long j10);

    @qd.l
    public abstract t1 g(@qd.l Locale locale);

    public abstract int i(@qd.l g1 g1Var);

    public abstract int j();

    @qd.l
    public final Map<String, Object> k() {
        return this.f23284b;
    }

    @qd.l
    public final Locale l() {
        return this.f23283a;
    }

    @qd.l
    public abstract l1 m(int i10, int i11);

    @qd.l
    public abstract l1 n(long j10);

    @qd.l
    public abstract l1 o(@qd.l g1 g1Var);

    @qd.l
    public abstract g1 p();

    @qd.l
    public abstract List<Pair<String, String>> q();

    @qd.l
    public abstract l1 r(@qd.l l1 l1Var, int i10);

    @qd.m
    public abstract g1 s(@qd.l String str, @qd.l String str2, @qd.l Locale locale);

    @qd.l
    public abstract l1 t(@qd.l l1 l1Var, int i10);
}