package androidx.compose.material3;

import androidx.compose.material3.nb;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: DateRangePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0003\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001,BI\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0016\u0010$\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010%\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010#R$\u0010&\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006-"}, d2 = {"Landroidx/compose/material3/nb;", "Landroidx/compose/material3/m2;", "Landroidx/compose/material3/kb;", "", "initialSelectedStartDateMillis", "initialSelectedEndDateMillis", "initialDisplayedMonthMillis", "Lkotlin/ranges/IntRange;", "yearRange", "Landroidx/compose/material3/hd;", "initialDisplayMode", "Landroidx/compose/material3/xw;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/xw;Ljava/util/Locale;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "dateMillis", "Landroidx/compose/material3/internal/g1;", "n", "(Ljava/lang/Long;)Landroidx/compose/material3/internal/g1;", "startDateMillis", "endDateMillis", "", "i", "(Ljava/lang/Long;Ljava/lang/Long;)V", "Landroidx/compose/runtime/e5;", "g", "Landroidx/compose/runtime/e5;", "_selectedStartDate", "h", "_selectedEndDate", "_displayMode", "k", "()Ljava/lang/Long;", "selectedStartDateMillis", "selectedEndDateMillis", "displayMode", "e", "()I", "d", "(I)V", "j", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class nb extends m2 implements kb {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final a f25156j = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.e5<androidx.compose.material3.internal.g1> f25157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.e5<androidx.compose.material3.internal.g1> f25158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.e5<hd> f25159i;

    /* JADX INFO: compiled from: DateRangePicker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/material3/nb$a;", "", "<init>", "()V", "Landroidx/compose/material3/xw;", "selectableDates", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/nb;", "c", "(Landroidx/compose/material3/xw;Ljava/util/Locale;)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(androidx.compose.runtime.saveable.h0 h0Var, nb nbVar) {
            return CollectionsKt.Q(nbVar.k(), nbVar.h(), Long.valueOf(nbVar.f()), Integer.valueOf(nbVar.c().j()), Integer.valueOf(nbVar.c().l()), Integer.valueOf(nbVar.e()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final nb e(xw xwVar, Locale locale, List list) {
            Long l10 = (Long) list.get(0);
            Long l11 = (Long) list.get(1);
            Long l12 = (Long) list.get(2);
            Object obj = list.get(3);
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = list.get(4);
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Int");
            IntRange intRange = new IntRange(iIntValue, ((Integer) obj2).intValue(), 1);
            Object obj3 = list.get(5);
            Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Int");
            return new nb(l10, l11, l12, intRange, ((Integer) obj3).intValue(), xwVar, locale, null);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<nb, Object> c(@qd.l final xw xwVar, @qd.l final Locale locale) {
            return androidx.compose.runtime.saveable.b.b(new lb(), new Function1() { // from class: androidx.compose.material3.mb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return nb.a.e(xwVar, locale, (List) obj);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ nb(Long l10, Long l11, Long l12, IntRange intRange, int i10, xw xwVar, Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(l10, l11, l12, intRange, i10, xwVar, locale);
    }

    private final androidx.compose.material3.internal.g1 n(Long l10) {
        if (l10 == null) {
            return null;
        }
        androidx.compose.material3.internal.g1 g1VarF = l().f(l10.longValue());
        if (c().q(g1VarF.l())) {
            return g1VarF;
        }
        return null;
    }

    @Override // androidx.compose.material3.kb
    public void d(int i10) {
        Long lK = k();
        if (lK != null) {
            a(l().n(lK.longValue()).m());
        }
        this.f25159i.setValue(hd.c(i10));
    }

    @Override // androidx.compose.material3.kb
    public int e() {
        return this.f25159i.getValue().i();
    }

    @Override // androidx.compose.material3.kb
    @qd.m
    public Long h() {
        androidx.compose.material3.internal.g1 value = this.f25158h.getValue();
        if (value != null) {
            return Long.valueOf(value.k());
        }
        return null;
    }

    @Override // androidx.compose.material3.kb
    public void i(@qd.m Long l10, @qd.m Long l11) {
        androidx.compose.material3.internal.g1 g1VarN = n(l10);
        androidx.compose.material3.internal.g1 g1VarN2 = n(l11);
        if (g1VarN == null || (g1VarN2 != null && g1VarN.k() > g1VarN2.k())) {
            this.f25157g.setValue(null);
            this.f25158h.setValue(null);
        } else {
            this.f25157g.setValue(g1VarN);
            this.f25158h.setValue(g1VarN2);
        }
    }

    @Override // androidx.compose.material3.kb
    @qd.m
    public Long k() {
        androidx.compose.material3.internal.g1 value = this.f25157g.getValue();
        if (value != null) {
            return Long.valueOf(value.k());
        }
        return null;
    }

    private nb(Long l10, Long l11, Long l12, IntRange intRange, int i10, xw xwVar, Locale locale) {
        super(l12, intRange, xwVar, locale);
        this.f25157g = androidx.compose.runtime.y8.g(null, null, 2, null);
        this.f25158h = androidx.compose.runtime.y8.g(null, null, 2, null);
        i(l10, l11);
        this.f25159i = androidx.compose.runtime.y8.g(hd.c(i10), null, 2, null);
    }
}