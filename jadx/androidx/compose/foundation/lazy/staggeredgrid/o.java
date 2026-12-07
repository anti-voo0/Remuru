package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJK\u0010\u0011\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J¹\u0001\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042#\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00042#\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\r\u0018\u00010\u000421\u0010\u0019\u001a-\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/o;", "Landroidx/compose/foundation/lazy/staggeredgrid/o0;", "Landroidx/compose/foundation/lazy/layout/d0;", "Landroidx/compose/foundation/lazy/staggeredgrid/l;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "key", "contentType", "Landroidx/compose/foundation/lazy/staggeredgrid/f1;", "span", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", "Landroidx/compose/runtime/q;", "C", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/staggeredgrid/f1;Lkotlin/jvm/functions/Function3;)V", "", "count", "Lkotlin/ParameterName;", "name", "index", "Lkotlin/Function2;", "itemContent", "j", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "Landroidx/compose/foundation/lazy/layout/w2;", "b", "Landroidx/compose/foundation/lazy/layout/w2;", "Q", "()Landroidx/compose/foundation/lazy/layout/w2;", "intervals", "Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "c", "Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "R", "()Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "spanProvider", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridIntervalContent.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridIntervalContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
public final class o extends androidx.compose.foundation.lazy.layout.d0<l> implements o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12129d = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final w2<l> f12130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final w0 f12131c;

    public o(@qd.l Function1<? super o0, Unit> function1) {
        w2<l> w2Var = new w2<>();
        this.f12130b = w2Var;
        this.f12131c = new w0(w2Var);
        function1.invoke(this);
    }

    public static Object N(Object obj, int i10) {
        return obj;
    }

    public static f1 O(f1 f1Var, int i10) {
        return f1Var;
    }

    public static Object P(Object obj, int i10) {
        return obj;
    }

    private static final Object S(Object obj, int i10) {
        return obj;
    }

    private static final Object T(Object obj, int i10) {
        return obj;
    }

    private static final f1 U(f1 f1Var, int i10) {
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 1608, key = 1062451479, startOffset = 1595)
    @androidx.compose.runtime.q
    public static final Unit V(Function3 function3, x xVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= h0Var.M(xVar) ? 4 : 2;
        }
        if (h0Var.r((i11 & 131) != 130, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1062451479, i11, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent.item.<anonymous> (LazyStaggeredGridIntervalContent.kt:44)");
            }
            function3.r(xVar, h0Var, Integer.valueOf(i11 & 14));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.o0
    public void C(@qd.m Object obj, @qd.m Object obj2, @qd.m final f1 f1Var, @qd.l final Function3<? super x, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        j(1, obj != null ? new androidx.compose.foundation.lazy.t(obj) : null, new androidx.compose.foundation.lazy.t(obj2), f1Var != null ? new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                f1 f1Var2 = f1Var;
                ((Integer) obj3).intValue();
                return f1Var2;
            }
        } : null, new androidx.compose.runtime.internal.z(1062451479, true, new Function4() { // from class: androidx.compose.foundation.lazy.staggeredgrid.n
            @Override // kotlin.jvm.functions.Function4
            public final Object H(Object obj3, Object obj4, Object obj5, Object obj6) {
                return o.V(function3, (x) obj3, ((Integer) obj4).intValue(), (androidx.compose.runtime.h0) obj5, ((Integer) obj6).intValue());
            }
        }));
    }

    @Override // androidx.compose.foundation.lazy.layout.d0
    public androidx.compose.foundation.lazy.layout.p I() {
        return this.f12130b;
    }

    @qd.l
    public w2<l> Q() {
        return this.f12130b;
    }

    @qd.l
    public final w0 R() {
        return this.f12131c;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.o0
    public void j(int i10, @qd.m Function1<? super Integer, ? extends Object> function1, @qd.l Function1<? super Integer, ? extends Object> function12, @qd.m Function1<? super Integer, f1> function13, @qd.l Function4<? super x, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f12130b.c(i10, new l(function1, function12, function13, function4));
    }
}