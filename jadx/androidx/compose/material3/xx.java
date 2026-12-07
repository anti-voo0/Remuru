package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ShortNavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JU\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u00020\u0004*\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/xx;", "", "<init>", "()V", "Landroidx/compose/material3/xo;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/xo;", "Landroidx/compose/ui/graphics/h2;", "selectedIconColor", "selectedTextColor", "selectedIndicatorColor", "unselectedIconColor", "unselectedTextColor", "disabledIconColor", "disabledTextColor", "b", "(JJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/xo;", "Landroidx/compose/material3/o6;", "c", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/xo;", "defaultShortNavigationBarItemColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/ShortNavigationBarItemDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,541:1\n1#2:542\n*E\n"})
public final class xx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final xx f28988a = new xx();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f28989b = 0;

    private xx() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final xo a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(954437293, i10, -1, "androidx.compose.material3.ShortNavigationBarItemDefaults.colors (ShortNavigationBar.kt:287)");
        }
        xo xoVarC = c(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return xoVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final xo b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j17;
        long jW;
        long j18;
        long jW2;
        long j19;
        long jR = (i11 & 1) != 0 ? r6.r(c0.k1.f67383a.d(), h0Var, 6) : j10;
        long jR2 = (i11 & 2) != 0 ? r6.r(c0.k1.f67383a.h(), h0Var, 6) : j11;
        long jR3 = (i11 & 4) != 0 ? r6.r(c0.k1.f67383a.e(), h0Var, 6) : j12;
        long jR4 = (i11 & 8) != 0 ? r6.r(c0.k1.f67383a.j(), h0Var, 6) : j13;
        long jR5 = (i11 & 16) != 0 ? r6.r(c0.k1.f67383a.k(), h0Var, 6) : j14;
        if ((i11 & 32) != 0) {
            long j20 = jR4;
            jW = androidx.compose.ui.graphics.h2.w(j20, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            j17 = j20;
        } else {
            j17 = jR4;
            jW = j15;
        }
        if ((i11 & 64) != 0) {
            long j21 = jR5;
            jW2 = androidx.compose.ui.graphics.h2.w(j21, 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            j18 = j21;
        } else {
            j18 = jR5;
            jW2 = j16;
        }
        if (androidx.compose.runtime.j0.G()) {
            j19 = jR;
            androidx.compose.runtime.j0.Q(1801697574, i10, -1, "androidx.compose.material3.ShortNavigationBarItemDefaults.colors (ShortNavigationBar.kt:312)");
        } else {
            j19 = jR;
        }
        xo xoVarA = c(qj.f26453a.a(h0Var, 6)).a(j19, jR2, jR3, j17, j18, jW, jW2);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return xoVarA;
    }

    @qd.l
    public final xo c(@qd.l o6 o6Var) {
        xo xoVarS = o6Var.S();
        if (xoVarS != null) {
            return xoVarS;
        }
        c0.k1 k1Var = c0.k1.f67383a;
        xo xoVar = new xo(r6.o(o6Var, k1Var.d()), r6.o(o6Var, k1Var.h()), r6.o(o6Var, k1Var.e()), r6.o(o6Var, k1Var.j()), r6.o(o6Var, k1Var.k()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, k1Var.j()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, k1Var.k()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.J1(xoVar);
        return xoVar;
    }
}