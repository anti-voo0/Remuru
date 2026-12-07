package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JU\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010JA\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u00020\u0004*\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/vp;", "", "<init>", "()V", "Landroidx/compose/material3/up;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/up;", "Landroidx/compose/ui/graphics/h2;", "selectedIconColor", "selectedTextColor", "indicatorColor", "unselectedIconColor", "unselectedTextColor", "disabledIconColor", "disabledTextColor", "b", "(JJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/up;", "c", "(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/up;", "Landroidx/compose/material3/o6;", "d", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/up;", "defaultNavigationRailItemColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailItemDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,838:1\n1#2:839\n*E\n"})
public final class vp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final vp f28259a = new vp();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f28260b = 0;

    private vp() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final up a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2014332261, i10, -1, "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:346)");
        }
        up upVarD = d(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return upVarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final up b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j17;
        long jW;
        long j18;
        long jW2;
        long j19;
        long jR = (i11 & 1) != 0 ? r6.r(c0.p1.f67664a.c(), h0Var, 6) : j10;
        long jR2 = (i11 & 2) != 0 ? r6.r(c0.p1.f67664a.e(), h0Var, 6) : j11;
        long jR3 = (i11 & 4) != 0 ? r6.r(c0.p1.f67664a.d(), h0Var, 6) : j12;
        long jR4 = (i11 & 8) != 0 ? r6.r(c0.p1.f67664a.i(), h0Var, 6) : j13;
        long jR5 = (i11 & 16) != 0 ? r6.r(c0.p1.f67664a.j(), h0Var, 6) : j14;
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
            androidx.compose.runtime.j0.Q(-2104358508, i10, -1, "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:371)");
        } else {
            j19 = jR;
        }
        up upVarA = d(qj.f26453a.a(h0Var, 6)).a(j19, jR2, jR3, j17, j18, jW, jW2);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return upVarA;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use overload with disabledIconColor and disabledTextColor")
    @androidx.compose.runtime.q
    public final /* synthetic */ up c(long j10, long j11, long j12, long j13, long j14, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jR = (i11 & 1) != 0 ? r6.r(c0.p1.f67664a.c(), h0Var, 6) : j10;
        long jR2 = (i11 & 2) != 0 ? r6.r(c0.p1.f67664a.e(), h0Var, 6) : j11;
        long jR3 = (i11 & 4) != 0 ? r6.r(c0.p1.f67664a.d(), h0Var, 6) : j12;
        long jR4 = (i11 & 8) != 0 ? r6.r(c0.p1.f67664a.i(), h0Var, 6) : j13;
        long jR5 = (i11 & 16) != 0 ? r6.r(c0.p1.f67664a.j(), h0Var, 6) : j14;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1621601574, i10, -1, "androidx.compose.material3.NavigationRailItemDefaults.colors (NavigationRail.kt:415)");
        }
        up upVar = new up(jR, jR2, jR3, jR4, jR5, androidx.compose.ui.graphics.h2.w(jR4, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(jR5, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return upVar;
    }

    @qd.l
    public final up d(@qd.l o6 o6Var) {
        up upVarG = o6Var.G();
        if (upVarG != null) {
            return upVarG;
        }
        c0.p1 p1Var = c0.p1.f67664a;
        up upVar = new up(r6.o(o6Var, p1Var.c()), r6.o(o6Var, p1Var.e()), r6.o(o6Var, p1Var.d()), r6.o(o6Var, p1Var.i()), r6.o(o6Var, p1Var.j()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, p1Var.i()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, p1Var.j()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.y1(upVar);
        return upVar;
    }
}