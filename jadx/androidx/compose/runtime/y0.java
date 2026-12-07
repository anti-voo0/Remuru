package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a>\u0010\u001a\u001a\u00020\u00172\u001a\u0010\u0016\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00150\u0014\"\u0006\u0012\u0002\b\u00030\u00152\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0003¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a.\u0010\u001d\u001a\u00020\u00172\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00152\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0003¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a*\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00170\u0003¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b!\u0010\"\u001a5\u0010#\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00152\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0018H\u0087\b¢\u0006\u0004\b#\u0010$\u001aE\u0010%\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u001a\u0010\u0016\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00150\u0014\"\u0006\u0012\u0002\b\u00030\u00152\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0018H\u0087\b¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"T", "Landroidx/compose/runtime/r8;", "policy", "Lkotlin/Function0;", "defaultFactory", "Landroidx/compose/runtime/g6;", "k", "(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/g6;", "p", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/g6;", "Lkotlin/Function1;", "Landroidx/compose/runtime/s0;", "Lkotlin/ExtensionFunctionType;", "defaultComputation", "m", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/g6;", "Landroidx/compose/runtime/t2;", "key", "n", "(Landroidx/compose/runtime/t2;)Landroidx/compose/runtime/g6;", "", "Landroidx/compose/runtime/h6;", "values", "", "Landroidx/compose/runtime/q;", "content", "g", "([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "value", "f", "(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/runtime/t0;", "context", "e", "(Landroidx/compose/runtime/t0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "q", "(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "r", "([Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompositionLocal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocalKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n126#2:500\n153#2,3:501\n37#3:504\n36#3,3:505\n1#4:508\n*S KotlinDebug\n*F\n+ 1 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocalKt\n*L\n449#1:500\n449#1:501,3\n449#1:504\n449#1:505,3\n*E\n"})
public final class y0 {
    @androidx.compose.runtime.internal.k0(endOffset = 20350, key = -1162003659, startOffset = 20090)
    @r(scheme = "[0[0]]")
    @q
    public static final void e(@qd.l final t0 t0Var, @qd.l final Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(-1162003659);
        int i11 = (i10 & 6) == 0 ? (h0VarA0.M(t0Var) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (j0.G()) {
                j0.Q(-1162003659, i11, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:446)");
            }
            y5 y5VarA = t0Var.a();
            ArrayList arrayList = new ArrayList(y5VarA.size());
            for (Map.Entry<r0<Object>, r9<Object>> entry : y5VarA.entrySet()) {
                arrayList.add(entry.getValue().a(entry.getKey()));
            }
            h6[] h6VarArr = (h6[]) arrayList.toArray(new h6[0]);
            g((h6[]) Arrays.copyOf(h6VarArr, h6VarArr.length), function2, h0VarA0, i11 & org.objectweb.asm.w.Y1);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.runtime.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y0.j(t0Var, function2, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 19591, key = -149765515, startOffset = 19412)
    @r(scheme = "[0[0]]")
    @q
    public static final void f(@qd.l final h6<?> h6Var, @qd.l final Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(-149765515);
        if (j0.G()) {
            j0.Q(-149765515, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:425)");
        }
        h0VarA0.y0(h6Var);
        function2.invoke(h0VarA0, Integer.valueOf((i10 >> 3) & 14));
        h0VarA0.x();
        if (j0.G()) {
            j0.P();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.runtime.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y0.i(h6Var, function2, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 18851, key = 415205898, startOffset = 18650)
    @r(scheme = "[0[0]]")
    @q
    public static final void g(@qd.l final h6<?>[] h6VarArr, @qd.l final Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, final int i10) {
        h0 h0VarA0 = h0Var.a0(415205898);
        if (j0.G()) {
            j0.Q(415205898, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:405)");
        }
        h0VarA0.O(h6VarArr);
        function2.invoke(h0VarA0, Integer.valueOf((i10 >> 3) & 14));
        h0VarA0.B0();
        if (j0.G()) {
            j0.P();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.runtime.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return y0.h(h6VarArr, function2, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(h6[] h6VarArr, Function2 function2, int i10, h0 h0Var, int i11) {
        g(h6VarArr, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(h6 h6Var, Function2 function2, int i10, h0 h0Var, int i11) {
        f(h6Var, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(t0 t0Var, Function2 function2, int i10, h0 h0Var, int i11) {
        e(t0Var, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @qd.l
    public static final <T> g6<T> k(@qd.l r8<T> r8Var, @qd.l Function0<? extends T> function0) {
        return new v1(r8Var, function0);
    }

    public static g6 l(r8 r8Var, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            r8Var = x8.c();
        }
        return new v1(r8Var, function0);
    }

    @qd.l
    public static final <T> g6<T> m(@qd.l Function1<? super s0, ? extends T> function1) {
        return new h1(function1);
    }

    @qd.l
    public static final <T> g6<T> n(@qd.l final t2<T> t2Var) {
        return new h1(new Function1() { // from class: androidx.compose.runtime.x0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y0.o(t2Var, (s0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object o(t2 t2Var, s0 s0Var) {
        return ((u2) s0Var.T(w2.c())).a(t2Var);
    }

    @qd.l
    public static final <T> g6<T> p(@qd.l Function0<? extends T> function0) {
        return new e9(function0, null);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 21288, key = -2048339502, startOffset = 21086)
    @r(scheme = "[0[0]]")
    @q
    public static final <T> T q(@qd.l h6<?> h6Var, @qd.l Function2<? super h0, ? super Integer, ? extends T> function2, @qd.m h0 h0Var, int i10) {
        h0Var.y0(h6Var);
        T tInvoke = function2.invoke(h0Var, Integer.valueOf((i10 >> 3) & 14));
        h0Var.x();
        return tInvoke;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 22241, key = 1127393670, startOffset = 22028)
    @r(scheme = "[0[0]]")
    @q
    public static final <T> T r(@qd.l h6<?>[] h6VarArr, @qd.l Function2<? super h0, ? super Integer, ? extends T> function2, @qd.m h0 h0Var, int i10) {
        h0Var.O(h6VarArr);
        T tInvoke = function2.invoke(h0Var, Integer.valueOf((i10 >> 3) & 14));
        h0Var.x();
        return tInvoke;
    }
}