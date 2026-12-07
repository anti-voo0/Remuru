package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WideNavigationRailState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0080\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0018\u0010\n\u001a\u00020\u0007*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/yb0;", "initialValue", "Landroidx/compose/material3/rb0;", "d", "(Landroidx/compose/material3/yb0;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/rb0;", "c", "(Landroidx/compose/material3/yb0;)Landroidx/compose/material3/yb0;", "", "b", "(Landroidx/compose/material3/yb0;)Z", "isExpanded", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWideNavigationRailState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRailState.kt\nandroidx/compose/material3/WideNavigationRailStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,261:1\n1282#2,6:262\n*S KotlinDebug\n*F\n+ 1 WideNavigationRailState.kt\nandroidx/compose/material3/WideNavigationRailStateKt\n*L\n90#1:262,6\n*E\n"})
public final class xb0 {
    public static rb0 a(yb0 yb0Var, androidx.compose.animation.core.z0 z0Var) {
        return new vb0(yb0Var, z0Var);
    }

    public static final boolean b(@qd.l yb0 yb0Var) {
        return yb0Var == yb0.Expanded;
    }

    @qd.l
    public static final yb0 c(@qd.l yb0 yb0Var) {
        yb0 yb0Var2 = yb0.Collapsed;
        return yb0Var == yb0Var2 ? yb0.Expanded : yb0Var2;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final rb0 d(@qd.m final yb0 yb0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        boolean z10 = true;
        if ((i11 & 1) != 0) {
            yb0Var = yb0.Collapsed;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1595273472, i10, -1, "androidx.compose.material3.rememberWideNavigationRailState (WideNavigationRailState.kt:86)");
        }
        final androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.DefaultSpatial, h0Var, 6);
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<rb0, yb0> d0VarC = vb0.f28192f.c(z0VarB);
        if ((((i10 & 14) ^ 6) <= 4 || !h0Var.T(yb0Var.ordinal())) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zT0 = h0Var.t0(z0VarB) | z10;
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.material3.wb0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return new vb0(yb0Var, z0VarB);
                }
            };
            h0Var.h0(objR0);
        }
        rb0 rb0Var = (rb0) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return rb0Var;
    }

    private static final rb0 e(yb0 yb0Var, androidx.compose.animation.core.z0 z0Var) {
        return new vb0(yb0Var, z0Var);
    }
}