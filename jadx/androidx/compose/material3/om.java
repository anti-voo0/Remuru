package androidx.compose.material3;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JU\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010JA\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u00020\u0004*\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/om;", "", "<init>", "()V", "Landroidx/compose/material3/nm;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/nm;", "Landroidx/compose/ui/graphics/h2;", "selectedIconColor", "selectedTextColor", "indicatorColor", "unselectedIconColor", "unselectedTextColor", "disabledIconColor", "disabledTextColor", "b", "(JJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/nm;", "c", "(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/nm;", "Landroidx/compose/material3/o6;", "d", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/nm;", "defaultNavigationBarItemColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarItemDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,815:1\n1#2:816\n*E\n"})
public final class om {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final om f25680a = new om();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f25681b = 0;

    private om() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final nm a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1018883954, i10, -1, "androidx.compose.material3.NavigationBarItemDefaults.colors (NavigationBar.kt:344)");
        }
        nm nmVarD = d(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return nmVarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final nm b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j22 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j22 = j15;
        }
        if ((i11 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j16;
        }
        if (androidx.compose.runtime.j0.G()) {
            j24 = j17;
            androidx.compose.runtime.j0.Q(-1618564327, i10, -1, "androidx.compose.material3.NavigationBarItemDefaults.colors (NavigationBar.kt:369)");
        } else {
            j24 = j17;
        }
        nm nmVarA = d(qj.f26453a.a(h0Var, 6)).a(j24, j18, j19, j20, j21, j22, j23);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return nmVarA;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use overload with disabledIconColor and disabledTextColor")
    @androidx.compose.runtime.q
    public final /* synthetic */ nm c(long j10, long j11, long j12, long j13, long j14, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jR = (i11 & 1) != 0 ? r6.r(c0.k1.f67383a.d(), h0Var, 6) : j10;
        long jR2 = (i11 & 2) != 0 ? r6.r(c0.k1.f67383a.h(), h0Var, 6) : j11;
        long jR3 = (i11 & 4) != 0 ? r6.r(c0.k1.f67383a.e(), h0Var, 6) : j12;
        long jR4 = (i11 & 8) != 0 ? r6.r(c0.k1.f67383a.j(), h0Var, 6) : j13;
        long jR5 = (i11 & 16) != 0 ? r6.r(c0.k1.f67383a.k(), h0Var, 6) : j14;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-213647161, i10, -1, "androidx.compose.material3.NavigationBarItemDefaults.colors (NavigationBar.kt:412)");
        }
        nm nmVar = new nm(jR, jR2, jR3, jR4, jR5, androidx.compose.ui.graphics.h2.w(jR4, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(jR5, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return nmVar;
    }

    @qd.l
    public final nm d(@qd.l o6 o6Var) {
        nm nmVarF = o6Var.F();
        if (nmVarF != null) {
            return nmVarF;
        }
        c0.k1 k1Var = c0.k1.f67383a;
        nm nmVar = new nm(r6.o(o6Var, k1Var.d()), r6.o(o6Var, k1Var.h()), r6.o(o6Var, k1Var.e()), r6.o(o6Var, k1Var.j()), r6.o(o6Var, k1Var.k()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, k1Var.j()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, k1Var.k()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.x1(nmVar);
        return nmVar;
    }
}