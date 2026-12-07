package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 :2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001dB \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\\\u0010\u0012\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004¢\u0006\u0002\b\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013Jµ\u0001\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\u001f\u0010\u000e\u001a\u001b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\r\u0018\u00010\u0019¢\u0006\u0002\b\u00062#\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000421\u0010\u001a\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010\u001d\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\"\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\u00020\u001f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\"\u00101\u001a\u00020+8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0011\u00109\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Landroidx/compose/foundation/lazy/grid/w;", "Landroidx/compose/foundation/lazy/grid/g1;", "Landroidx/compose/foundation/lazy/layout/d0;", "Landroidx/compose/foundation/lazy/grid/q;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "key", "Landroidx/compose/foundation/lazy/grid/i0;", "Landroidx/compose/foundation/lazy/grid/c;", "span", "contentType", "Landroidx/compose/foundation/lazy/grid/g0;", "Landroidx/compose/runtime/q;", "d", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "", "count", "Lkotlin/ParameterName;", "name", "index", "Lkotlin/Function2;", "itemContent", "m", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "a", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/foundation/lazy/grid/p1;", "b", "Landroidx/compose/foundation/lazy/grid/p1;", "Y", "()Landroidx/compose/foundation/lazy/grid/p1;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/layout/w2;", "c", "Landroidx/compose/foundation/lazy/layout/w2;", "X", "()Landroidx/compose/foundation/lazy/layout/w2;", "intervals", "", "Z", "V", "()Z", "d0", "(Z)V", "hasCustomSpans", "Landroidx/collection/y1;", "e", "Landroidx/collection/y1;", "_headerIndexes", "Landroidx/collection/m0;", "W", "()Landroidx/collection/m0;", "headerIndexes", "f", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridIntervalContent.kt\nandroidx/compose/foundation/lazy/grid/LazyGridIntervalContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntList.kt\nandroidx/collection/IntListKt\n*L\n1#1,103:1\n1#2:104\n905#3:105\n*S KotlinDebug\n*F\n+ 1 LazyGridIntervalContent.kt\nandroidx/compose/foundation/lazy/grid/LazyGridIntervalContent\n*L\n86#1:105\n*E\n"})
public final class w extends androidx.compose.foundation.lazy.layout.d0<q> implements g1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f11139g = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p1 f11141b = new p1(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final w2<q> f11142c = new w2<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.collection.y1 f11144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final a f11138f = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final Function2<i0, Integer, c> f11140h = new v();

    /* JADX INFO: compiled from: LazyGridIntervalContent.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\t\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0002\b\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/lazy/grid/w$a;", "", "<init>", "()V", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/grid/i0;", "", "Landroidx/compose/foundation/lazy/grid/c;", "Lkotlin/ExtensionFunctionType;", "DefaultSpan", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        @qd.l
        public final Function2<i0, Integer, c> a() {
            return w.f11140h;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public w(@qd.l Function1<? super g1, Unit> function1) {
        function1.invoke(this);
    }

    public static Object N(Object obj, int i10) {
        return obj;
    }

    public static c Q(Function1 function1, i0 i0Var, int i10) {
        return (c) function1.invoke(i0Var);
    }

    public static Object R(Object obj, int i10) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c T(i0 i0Var, int i10) {
        return c.a(n1.a(1));
    }

    private static final Object Z(Object obj, int i10) {
        return obj;
    }

    private static final c a0(Function1 function1, i0 i0Var, int i10) {
        return (c) function1.invoke(i0Var);
    }

    private static final Object b0(Object obj, int i10) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 1996, key = -291643851, startOffset = 1983)
    @androidx.compose.runtime.q
    public static final Unit c0(Function3 function3, g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= h0Var.M(g0Var) ? 4 : 2;
        }
        if (h0Var.r((i11 & 131) != 130, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-291643851, i11, -1, "androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.item.<anonymous> (LazyGridIntervalContent.kt:55)");
            }
            function3.r(g0Var, h0Var, Integer.valueOf(i11 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c e0(i0 i0Var) {
        return c.a(n1.a(i0Var.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3070, key = 46791243, startOffset = 3033)
    @androidx.compose.runtime.q
    public static final Unit f0(Function4 function4, int i10, g0 g0Var, androidx.compose.runtime.h0 h0Var, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= h0Var.M(g0Var) ? 4 : 2;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(46791243, i11, -1, "androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.stickyHeader.<anonymous> (LazyGridIntervalContent.kt:88)");
            }
            function4.H(g0Var, Integer.valueOf(i10), h0Var, Integer.valueOf(i11 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.d0
    public androidx.compose.foundation.lazy.layout.p I() {
        return this.f11142c;
    }

    public final boolean V() {
        return this.f11143d;
    }

    @qd.l
    public final androidx.collection.m0 W() {
        androidx.collection.y1 y1Var = this.f11144e;
        return y1Var != null ? y1Var : androidx.collection.n0.c();
    }

    @qd.l
    public w2<q> X() {
        return this.f11142c;
    }

    @qd.l
    public final p1 Y() {
        return this.f11141b;
    }

    @Override // androidx.compose.foundation.lazy.grid.g1
    public void a(@qd.m Object obj, @qd.m Object obj2, @qd.l final Function4<? super g0, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        androidx.collection.y1 y1Var = this.f11144e;
        if (y1Var == null) {
            y1Var = new androidx.collection.y1(0, 1, null);
            this.f11144e = y1Var;
        }
        final int iM = this.f11142c.m();
        y1Var.b0(iM);
        d(obj, new r(), obj2, new androidx.compose.runtime.internal.z(46791243, true, new Function3() { // from class: androidx.compose.foundation.lazy.grid.s
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj3, Object obj4, Object obj5) {
                return w.f0(function4, iM, (g0) obj3, (androidx.compose.runtime.h0) obj4, ((Integer) obj5).intValue());
            }
        }));
    }

    @Override // androidx.compose.foundation.lazy.grid.g1
    public void d(@qd.m Object obj, @qd.m final Function1<? super i0, c> function1, @qd.m Object obj2, @qd.l final Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f11142c.c(1, new q(obj != null ? new androidx.compose.foundation.lazy.t(obj) : null, function1 != null ? new Function2() { // from class: androidx.compose.foundation.lazy.grid.t
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj3, Object obj4) {
                ((Integer) obj4).intValue();
                return (c) function1.invoke((i0) obj3);
            }
        } : f11140h, new androidx.compose.foundation.lazy.t(obj2), new androidx.compose.runtime.internal.z(-291643851, true, new Function4() { // from class: androidx.compose.foundation.lazy.grid.u
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj3, Object obj4, Object obj5, Object obj6) {
                return w.c0(function3, (g0) obj3, ((Integer) obj4).intValue(), (androidx.compose.runtime.h0) obj5, ((Integer) obj6).intValue());
            }
        })));
        if (function1 != null) {
            this.f11143d = true;
        }
    }

    public final void d0(boolean z10) {
        this.f11143d = z10;
    }

    @Override // androidx.compose.foundation.lazy.grid.g1
    public void m(int i10, @qd.m Function1<? super Integer, ? extends Object> function1, @qd.m Function2<? super i0, ? super Integer, c> function2, @qd.l Function1<? super Integer, ? extends Object> function12, @qd.l Function4<? super g0, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f11142c.c(i10, new q(function1, function2 == null ? f11140h : function2, function12, function4));
        if (function2 != null) {
            this.f11143d = true;
        }
    }
}