package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazySaveableStateHolder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/runtime/saveable/n;", "", "Landroidx/compose/runtime/q;", "content", "d", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolderKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,97:1\n75#2:98\n1047#3,6:99\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolderKt\n*L\n41#1:98\n47#1:99,6\n*E\n"})
public final class u2 {
    @androidx.compose.runtime.internal.k0(endOffset = 2420, key = -709502251, startOffset = 1864)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void d(@qd.l final Function3<? super androidx.compose.runtime.saveable.n, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-709502251);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-709502251, i11, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider (LazySaveableStateHolder.kt:39)");
            }
            final androidx.compose.runtime.saveable.w wVar = (androidx.compose.runtime.saveable.w) h0VarA0.f0(androidx.compose.runtime.saveable.z.g());
            final androidx.compose.runtime.saveable.n nVarB = androidx.compose.runtime.saveable.v.b(h0VarA0, 0);
            Object[] objArr = {wVar};
            androidx.compose.runtime.saveable.d0<q2, Map<String, List<Object>>> d0VarC = q2.f11619d.c(wVar, nVarB);
            boolean zT0 = h0VarA0.t0(wVar) | h0VarA0.t0(nVarB);
            Object objR0 = h0VarA0.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.foundation.lazy.layout.r2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return u2.e(wVar, nVarB);
                    }
                };
                h0VarA0.h0(objR0);
            }
            final q2 q2Var = (q2) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR0, h0VarA0, 0);
            androidx.compose.runtime.y0.f(androidx.compose.runtime.saveable.z.g().e(q2Var), androidx.compose.runtime.internal.a0.e(-412824043, true, new Function2() { // from class: androidx.compose.foundation.lazy.layout.s2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return u2.f(function3, q2Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.layout.t2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return u2.g(function3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q2 e(androidx.compose.runtime.saveable.w wVar, androidx.compose.runtime.saveable.n nVar) {
        return new q2(wVar, MapsKt.z(), nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 2418, key = -412824043, startOffset = 2399)
    @androidx.compose.runtime.q
    public static final Unit f(Function3 function3, q2 q2Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-412824043, i10, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider.<anonymous> (LazySaveableStateHolder.kt:49)");
            }
            function3.r(q2Var, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function3 function3, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        d(function3, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }
}