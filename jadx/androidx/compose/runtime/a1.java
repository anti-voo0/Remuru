package androidx.compose.runtime;

import androidx.compose.runtime.external.kotlinx.collections.immutable.h;
import androidx.compose.runtime.internal.s0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CompositionLocalMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aD\u0010\b\u001a\u00020\u0000*\u00020\u00002.\u0010\u0007\u001a*\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00050\u0002\u0012\u0004\u0012\u00020\u00060\u0001H\u0080\b¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\n*\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n*\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0013\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/runtime/y5;", "Lkotlin/Function1;", "", "Landroidx/compose/runtime/r0;", "", "Landroidx/compose/runtime/r9;", "", "mutator", "b", "(Landroidx/compose/runtime/y5;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/y5;", "T", "key", "", "a", "(Landroidx/compose/runtime/y5;Landroidx/compose/runtime/r0;)Z", "c", "(Landroidx/compose/runtime/y5;Landroidx/compose/runtime/r0;)Ljava/lang/Object;", "", "Landroidx/compose/runtime/h6;", "values", "parentScope", "previous", "d", "([Landroidx/compose/runtime/h6;Landroidx/compose/runtime/y5;Landroidx/compose/runtime/y5;)Landroidx/compose/runtime/y5;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompositionLocalMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class a1 {
    public static final <T> boolean a(@qd.l y5 y5Var, @qd.l r0<T> r0Var) {
        Intrinsics.n(r0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return y5Var.containsKey(r0Var);
    }

    @qd.l
    public static final y5 b(@qd.l y5 y5Var, @qd.l Function1<? super Map<r0<Object>, r9<Object>>, Unit> function1) {
        h.a<r0<Object>, r9<Object>> aVarBuilder = y5Var.builder();
        function1.invoke(aVarBuilder);
        return ((s0.a) aVarBuilder).build();
    }

    public static final <T> T c(@qd.l y5 y5Var, @qd.l r0<T> r0Var) {
        Intrinsics.n(r0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        r9 r9VarC = y5Var.get(r0Var);
        if (r9VarC == null) {
            r9VarC = r0Var.c();
        }
        return (T) r9VarC.b(y5Var);
    }

    @qd.l
    public static final y5 d(@qd.l h6<?>[] h6VarArr, @qd.l y5 y5Var, @qd.l y5 y5Var2) {
        androidx.compose.runtime.internal.s0 s0VarB = androidx.compose.runtime.internal.t0.b();
        s0VarB.getClass();
        s0.a aVar = new s0.a(s0VarB);
        for (h6<?> h6Var : h6VarArr) {
            r0<?> r0VarB = h6Var.b();
            Intrinsics.n(r0VarB, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            g6 g6Var = (g6) r0VarB;
            if (h6Var.a() || !a(y5Var, g6Var)) {
                aVar.put(g6Var, g6Var.d(h6Var, (r9) y5Var2.get(g6Var)));
            }
        }
        return aVar.build();
    }

    public static /* synthetic */ y5 e(h6[] h6VarArr, y5 y5Var, y5 y5Var2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            y5Var2 = androidx.compose.runtime.internal.t0.b();
        }
        return d(h6VarArr, y5Var, y5Var2);
    }
}