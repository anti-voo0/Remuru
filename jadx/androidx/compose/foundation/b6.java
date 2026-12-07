package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0010\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a9\u0010\u0012\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\r\u001aC\u0010\u0013\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0011\u001aQ\u0010\u0017\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "initial", "Landroidx/compose/foundation/m6;", "f", "(ILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/m6;", "Landroidx/compose/ui/g0;", "state", "", "enabled", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "reverseScrolling", "k", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;ZLandroidx/compose/foundation/gestures/y2;Z)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/f5;", "overscrollEffect", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Z)Landroidx/compose/ui/g0;", "c", "b", "isScrollable", "isVertical", "useLocalOverscrollFactory", "h", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;ZLandroidx/compose/foundation/gestures/y2;ZZZLandroidx/compose/foundation/f5;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,521:1\n1047#2,6:522\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n*L\n72#1:522,6\n*E\n"})
public final class b6 {
    public static m6 a(int i10) {
        return new m6(i10);
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l m6 m6Var, @qd.m f5 f5Var, boolean z10, @qd.m androidx.compose.foundation.gestures.y2 y2Var, boolean z11) {
        return h(g0Var, m6Var, z11, y2Var, z10, false, false, f5Var);
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l m6 m6Var, boolean z10, @qd.m androidx.compose.foundation.gestures.y2 y2Var, boolean z11) {
        return i(g0Var, m6Var, z11, y2Var, z10, false, true, null, 64, null);
    }

    public static androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, m6 m6Var, f5 f5Var, boolean z10, androidx.compose.foundation.gestures.y2 y2Var, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            y2Var = null;
        }
        androidx.compose.foundation.gestures.y2 y2Var2 = y2Var;
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        return h(g0Var, m6Var, z11, y2Var2, z12, false, false, f5Var);
    }

    public static /* synthetic */ androidx.compose.ui.g0 e(androidx.compose.ui.g0 g0Var, m6 m6Var, boolean z10, androidx.compose.foundation.gestures.y2 y2Var, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            y2Var = null;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return c(g0Var, m6Var, z10, y2Var, z11);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3382, key = -1464256199, startOffset = 3234)
    @qd.l
    @androidx.compose.runtime.q
    public static final m6 f(final int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        boolean z10 = true;
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1464256199, i11, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:70)");
        }
        Object[] objArr = new Object[0];
        m6.f12220k.getClass();
        androidx.compose.runtime.saveable.d0 d0Var = m6.f12222m;
        if ((((i11 & 14) ^ 6) <= 4 || !h0Var.T(i10)) && (i11 & 6) != 4) {
            z10 = false;
        }
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.a6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new m6(i10);
                }
            };
            h0Var.h0(objR0);
        }
        m6 m6Var = (m6) androidx.compose.runtime.saveable.j.l(objArr, d0Var, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return m6Var;
    }

    private static final m6 g(int i10) {
        return new m6(i10);
    }

    private static final androidx.compose.ui.g0 h(androidx.compose.ui.g0 g0Var, m6 m6Var, boolean z10, androidx.compose.foundation.gestures.y2 y2Var, boolean z11, boolean z12, boolean z13, f5 f5Var) {
        androidx.compose.foundation.gestures.u3 u3Var = z12 ? androidx.compose.foundation.gestures.u3.Vertical : androidx.compose.foundation.gestures.u3.Horizontal;
        return (z13 ? o6.d(g0Var, m6Var, u3Var, z11, z10, y2Var, m6Var.C(), null, 64, null) : o6.c(g0Var, m6Var, u3Var, f5Var, z11, z10, y2Var, m6Var.C(), null, 128, null)).w3(new r6(m6Var, z10, z12));
    }

    static /* synthetic */ androidx.compose.ui.g0 i(androidx.compose.ui.g0 g0Var, m6 m6Var, boolean z10, androidx.compose.foundation.gestures.y2 y2Var, boolean z11, boolean z12, boolean z13, f5 f5Var, int i10, Object obj) {
        return h(g0Var, m6Var, z10, y2Var, z11, z12, z13, (i10 & 64) != 0 ? null : f5Var);
    }

    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l m6 m6Var, @qd.m f5 f5Var, boolean z10, @qd.m androidx.compose.foundation.gestures.y2 y2Var, boolean z11) {
        return h(g0Var, m6Var, z11, y2Var, z10, true, false, f5Var);
    }

    @qd.l
    public static final androidx.compose.ui.g0 k(@qd.l androidx.compose.ui.g0 g0Var, @qd.l m6 m6Var, boolean z10, @qd.m androidx.compose.foundation.gestures.y2 y2Var, boolean z11) {
        return i(g0Var, m6Var, z11, y2Var, z10, true, true, null, 64, null);
    }

    public static androidx.compose.ui.g0 l(androidx.compose.ui.g0 g0Var, m6 m6Var, f5 f5Var, boolean z10, androidx.compose.foundation.gestures.y2 y2Var, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            y2Var = null;
        }
        androidx.compose.foundation.gestures.y2 y2Var2 = y2Var;
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        return h(g0Var, m6Var, z11, y2Var2, z12, true, false, f5Var);
    }

    public static /* synthetic */ androidx.compose.ui.g0 m(androidx.compose.ui.g0 g0Var, m6 m6Var, boolean z10, androidx.compose.foundation.gestures.y2 y2Var, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            y2Var = null;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return k(g0Var, m6Var, z10, y2Var, z11);
    }
}