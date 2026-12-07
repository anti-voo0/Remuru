package androidx.compose.material3;

import androidx.compose.material3.ea;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DatePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0003\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B?\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R(\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u0013\u0010\u001bR$\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Landroidx/compose/material3/ea;", "Landroidx/compose/material3/m2;", "Landroidx/compose/material3/ba;", "", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/hd;", "initialDisplayMode", "Landroidx/compose/material3/xw;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/runtime/e5;", "Landroidx/compose/material3/internal/g1;", "g", "Landroidx/compose/runtime/e5;", "_selectedDate", "h", "_displayMode", "dateMillis", "j", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "selectedDateMillis", "displayMode", "e", "()I", "d", "(I)V", "i", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ea extends m2 implements ba {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f21672i = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.e5<androidx.compose.material3.internal.g1> f21673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.e5<hd> f21674h;

    /* JADX INFO: compiled from: DatePicker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/material3/ea$a;", "", "<init>", "()V", "Landroidx/compose/material3/xw;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/ea;", "c", "(Landroidx/compose/material3/xw;Ljava/util/Locale;)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(androidx.compose.runtime.saveable.h0 h0Var, ea eaVar) {
            return CollectionsKt.Q(eaVar.j(), Long.valueOf(eaVar.f()), Integer.valueOf(eaVar.c().j()), Integer.valueOf(eaVar.c().l()), Integer.valueOf(eaVar.e()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ea e(xw xwVar, Locale locale, List list) {
            Long l10 = (Long) list.get(0);
            Long l11 = (Long) list.get(1);
            Object obj = list.get(2);
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(3);
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Int");
            IntRange intRange = new IntRange(iIntValue, ((Integer) obj2).intValue(), 1);
            Object obj3 = list.get(4);
            Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Int");
            return new ea(l10, l11, intRange, ((Integer) obj3).intValue(), xwVar, locale, null);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<ea, Object> c(@qd.l final xw xwVar, @qd.l final Locale locale) {
            return androidx.compose.runtime.saveable.b.b(new ca(), new Function1() { // from class: androidx.compose.material3.da
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ea.a.e(xwVar, locale, (List) obj);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ ea(Long l10, Long l11, IntRange intRange, int i10, xw xwVar, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(l10, l11, intRange, i10, xwVar, locale);
    }

    @Override // androidx.compose.material3.ba
    public void d(int i10) {
        Long lJ = j();
        if (lJ != null) {
            a(l().n(lJ.longValue()).m());
        }
        this.f21674h.setValue(hd.c(i10));
    }

    @Override // androidx.compose.material3.ba
    public int e() {
        return this.f21674h.getValue().i();
    }

    @Override // androidx.compose.material3.ba
    public void g(@qd.m Long l10) {
        if (l10 == null) {
            this.f21673g.setValue(null);
        } else {
            androidx.compose.material3.internal.g1 g1VarF = l().f(l10.longValue());
            this.f21673g.setValue(c().q(g1VarF.l()) ? g1VarF : null);
        }
    }

    @Override // androidx.compose.material3.ba
    @qd.m
    public Long j() {
        androidx.compose.material3.internal.g1 value = this.f21673g.getValue();
        if (value != null) {
            return Long.valueOf(value.k());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ea(Long l10, Long l11, IntRange intRange, int i10, xw xwVar, Locale locale) {
        androidx.compose.material3.internal.g1 g1VarF;
        super(l11, intRange, xwVar, locale);
        if (l10 != null) {
            g1VarF = l().f(l10.longValue());
            g1VarF = intRange.q(g1VarF.l()) ? g1VarF : null;
        }
        this.f21673g = androidx.compose.runtime.y8.g(g1VarF, null, 2, null);
        this.f21674h = androidx.compose.runtime.y8.g(hd.c(i10), null, 2, null);
    }
}