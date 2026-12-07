package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.media3.exoplayer.i5;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001aR\u0010\u000e\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001d\u0010\f\u001a\u0019\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0011\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/t0;", "itemProvider", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/lazy/layout/t1;", "prefetchState", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/g1;", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "measurePolicy", "", "h", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/t1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/lazy/layout/f1;", "g", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/t1;Landroidx/compose/foundation/lazy/layout/f1;Landroidx/compose/runtime/h0;II)V", "", "a", "I", "MaxItemsToRetainForReuse", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,174:1\n68#2,5:175\n1#3:180\n1047#4,6:181\n1047#4,6:187\n1047#4,6:193\n1047#4,6:199\n*S KotlinDebug\n*F\n+ 1 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt\n*L\n127#1:175,5\n116#1:181,6\n119#1:187,6\n124#1:193,6\n138#1:199,6\n*E\n"})
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f11409a = 7;

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazyLayout.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutKt\n*L\n1#1,629:1\n129#2,3:630\n*E\n"})
    public static final class a implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t1 f11410a;

        public a(t1 t1Var) {
            this.f11410a = t1Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            d3 d3VarF = this.f11410a.f();
            if (d3VarF != null) {
                d3VarF.i();
            }
            this.f11410a.s(null);
        }
    }

    /* JADX INFO: compiled from: LazyLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements f1, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function2 f11411a;

        b(Function2 function2) {
            this.f11411a = function2;
        }

        @Override // androidx.compose.foundation.lazy.layout.f1
        public final /* synthetic */ androidx.compose.ui.layout.g1 a(g1 g1Var, long j10) {
            return (androidx.compose.ui.layout.g1) this.f11411a.invoke(g1Var, androidx.compose.ui.unit.c.a(j10));
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof f1) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f11411a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7261, key = 1055276397, startOffset = 5582)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void g(@qd.l final Function0<? extends t0> function0, @qd.m final androidx.compose.ui.g0 g0Var, @qd.m final t1 t1Var, @qd.l final f1 f1Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1055276397);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.M(t1Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= (i10 & 4096) == 0 ? h0VarA0.M(f1Var) : h0VarA0.t0(f1Var) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (i14 != 0) {
                t1Var = null;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1055276397, i12, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:111)");
            }
            final d9 d9VarW = t8.w(function0, h0VarA0, i12 & 14);
            u2.d(androidx.compose.runtime.internal.a0.e(-933153643, true, new Function3() { // from class: androidx.compose.foundation.lazy.layout.z0
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return e1.j(t1Var, g0Var, f1Var, d9VarW, (androidx.compose.runtime.saveable.n) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                }
            }, h0VarA0, 54), h0VarA0, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        final t1 t1Var2 = t1Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.layout.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e1.n(function0, g0Var2, t1Var2, f1Var, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3388, key = 2002163445, startOffset = 3070)
    @androidx.compose.foundation.w2
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Please use overload with LazyLayoutMeasurePolicy")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final /* synthetic */ void h(final Function0 function0, androidx.compose.ui.g0 g0Var, t1 t1Var, final Function2 function2, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.g0 g0Var2;
        final t1 t1Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2002163445);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.M(t1Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0Var3 = g0Var;
            t1 t1Var3 = i14 != 0 ? null : t1Var;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2002163445, i12, -1, "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:68)");
            }
            g(function0, g0Var3, t1Var3, new b(function2), h0VarA0, i12 & androidx.media3.exoplayer.analytics.b.f50371b0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var2 = g0Var3;
            t1Var2 = t1Var3;
        } else {
            h0VarA0.E();
            g0Var2 = g0Var;
            t1Var2 = t1Var;
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.layout.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e1.i(function0, g0Var2, t1Var2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function0 function0, androidx.compose.ui.g0 g0Var, t1 t1Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(function0, g0Var, t1Var, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7259, key = -933153643, startOffset = 5883)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit j(final t1 t1Var, androidx.compose.ui.g0 g0Var, final f1 f1Var, final d9 d9Var, androidx.compose.runtime.saveable.n nVar, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-933153643, i10, -1, "androidx.compose.foundation.lazy.layout.LazyLayout.<anonymous> (LazyLayout.kt:115)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = new p0(nVar, new Function0() { // from class: androidx.compose.foundation.lazy.layout.b1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return e1.k(d9Var);
                }
            });
            h0Var.h0(objR0);
        }
        final p0 p0Var = (p0) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            objR02 = new androidx.compose.ui.layout.m3(new v0(p0Var));
            h0Var.h0(objR02);
        }
        final androidx.compose.ui.layout.m3 m3Var = (androidx.compose.ui.layout.m3) objR02;
        if (t1Var != null) {
            h0Var.N(1743490539);
            final h3 h3VarH = t1Var.h();
            if (h3VarH == null) {
                h0Var.N(887527095);
                h3VarH = i3.b(h0Var, 0);
            } else {
                h0Var.N(887526010);
            }
            h0Var.J();
            Object[] objArr = {t1Var, p0Var, m3Var, h3VarH};
            boolean zM = h0Var.M(t1Var) | h0Var.t0(p0Var) | h0Var.t0(m3Var) | h0Var.t0(h3VarH);
            Object objR03 = h0Var.r0();
            if (zM || objR03 == aVar.a()) {
                objR03 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.c1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return e1.l(t1Var, p0Var, m3Var, h3VarH, (androidx.compose.runtime.s1) obj);
                    }
                };
                h0Var.h0(objR03);
            }
            androidx.compose.runtime.y1.f(objArr, (Function1) objR03, h0Var, 0);
            h0Var.J();
        } else {
            h0Var.N(1744076749);
            h0Var.J();
        }
        androidx.compose.ui.g0 g0VarA = u1.a(g0Var, t1Var);
        boolean zM2 = h0Var.M(p0Var) | h0Var.M(f1Var);
        Object objR04 = h0Var.r0();
        if (zM2 || objR04 == aVar.a()) {
            objR04 = new Function2() { // from class: androidx.compose.foundation.lazy.layout.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e1.m(p0Var, f1Var, (androidx.compose.ui.layout.n3) obj, (androidx.compose.ui.unit.c) obj2);
                }
            };
            h0Var.h0(objR04);
        }
        androidx.compose.ui.layout.k3.b(m3Var, g0VarA, (Function2) objR04, h0Var, androidx.compose.ui.layout.m3.f34227f, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 k(d9 d9Var) {
        return (t0) ((Function0) d9Var.getValue()).invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 l(t1 t1Var, p0 p0Var, androidx.compose.ui.layout.m3 m3Var, h3 h3Var, androidx.compose.runtime.s1 s1Var) {
        t1Var.s(new d3(p0Var, m3Var, h3Var));
        return new a(t1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 m(p0 p0Var, f1 f1Var, androidx.compose.ui.layout.n3 n3Var, androidx.compose.ui.unit.c cVar) {
        return f1Var.a(new i1(p0Var, n3Var), cVar.x());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, androidx.compose.ui.g0 g0Var, t1 t1Var, f1 f1Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(function0, g0Var, t1Var, f1Var, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}