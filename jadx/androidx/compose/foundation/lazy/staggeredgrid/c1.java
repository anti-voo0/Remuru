package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "b", "(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,687:1\n1047#2,6:688\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridStateKt\n*L\n85#1:688,6\n*E\n"})
public final class c1 {
    public static a1 a(int i10, int i11) {
        return new a1(i10, i11);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4287, key = 161145796, startOffset = 3966)
    @qd.l
    @androidx.compose.runtime.q
    public static final a1 b(final int i10, final int i11, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(161145796, i12, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState (LazyStaggeredGridState.kt:84)");
        }
        Object[] objArr = new Object[0];
        a1.f11857z.getClass();
        androidx.compose.runtime.saveable.d0 d0VarV = a1.v();
        boolean z10 = true;
        boolean z11 = (((i12 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i12 & 6) == 4;
        if ((((i12 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.T(i11)) && (i12 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.lazy.staggeredgrid.b1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new a1(i10, i11);
                }
            };
            h0Var.h0(objR0);
        }
        a1 a1Var = (a1) androidx.compose.runtime.saveable.j.l(objArr, d0VarV, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return a1Var;
    }

    private static final a1 c(int i10, int i11) {
        return new a1(i10, i11);
    }
}