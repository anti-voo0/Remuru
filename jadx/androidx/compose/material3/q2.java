package androidx.compose.material3;

import androidx.compose.foundation.layout.cc;
import androidx.compose.foundation.layout.t;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010!\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014R\u001a\u0010&\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010(\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b'\u0010%R\u0011\u0010+\u001a\u00020)8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010*R\u0011\u0010/\u001a\u00020,8G¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0011\u00100\u001a\u00020)8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010*¨\u00061"}, d2 = {"Landroidx/compose/material3/q2;", "", "<init>", "()V", "Landroidx/compose/material3/u2;", "state", "Lkotlin/Function0;", "", "canScroll", "Landroidx/compose/animation/core/n;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "Landroidx/compose/material3/r2;", "b", "(Landroidx/compose/material3/u2;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/r2;", "Landroidx/compose/ui/unit/i;", "F", "f", "()F", "ContainerElevation", "Landroidx/compose/foundation/layout/g8;", "c", "Landroidx/compose/foundation/layout/g8;", "g", "()Landroidx/compose/foundation/layout/g8;", "ContentPadding", "d", "i", "FlexibleContentPadding", "e", "h", "FlexibleBottomAppBarHeight", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/foundation/layout/t$e;", "k", "()Landroidx/compose/foundation/layout/t$e;", "FlexibleHorizontalArrangement", "j", "FlexibleFixedHorizontalArrangement", "Landroidx/compose/ui/graphics/h2;", "(Landroidx/compose/runtime/h0;I)J", "containerColor", "Landroidx/compose/foundation/layout/qa;", "l", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "windowInsets", "bottomAppBarFabColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/BottomAppBarDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,3517:1\n1282#2,6:3518\n1282#2,6:3524\n113#3:3530\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/BottomAppBarDefaults\n*L\n2204#1:3518,6\n2209#1:3524,6\n2132#1:3530\n*E\n"})
public final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final q2 f26280a = new q2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f26281b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f26282c = androidx.compose.foundation.layout.d8.j(p1.O0(), p1.W0(), p1.O0(), 0.0f, 8, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f26283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f26284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final t.e f26285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final t.e f26286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f26287h = 0;

    static {
        c0.a0 a0Var = c0.a0.f66623a;
        f26283d = androidx.compose.foundation.layout.d8.j(a0Var.c(), 0.0f, a0Var.g(), 0.0f, 10, null);
        f26284e = a0Var.b();
        androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
        f26285f = tVar.s();
        f26286g = tVar.H(a0Var.d(), androidx.compose.ui.e.f31990a.m());
    }

    private q2() {
    }

    public static /* synthetic */ boolean a() {
        return true;
    }

    private static final boolean c() {
        return true;
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public final r2 b(@qd.m u2 u2Var, @qd.m Function0<Boolean> function0, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.animation.core.g0<Float> g0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.runtime.h0 h0Var2;
        if ((i11 & 1) != 0) {
            h0Var2 = h0Var;
            u2Var = p1.c1(0.0f, 0.0f, 0.0f, h0Var2, 0, 7);
        } else {
            h0Var2 = h0Var;
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var2.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new p2();
                h0Var2.h0(objR0);
            }
            function0 = (Function0) objR0;
        }
        if ((i11 & 4) != 0) {
            nVar = jm.b(c0.h1.FastSpatial, h0Var2, 6);
        }
        if ((i11 & 8) != 0) {
            g0Var = androidx.compose.animation.v2.b(h0Var2, 0);
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(457144034, i10, -1, "androidx.compose.material3.BottomAppBarDefaults.exitAlwaysScrollBehavior (AppBar.kt:2208)");
        }
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var2.M(u2Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var2.M(function0)) || (i10 & 48) == 32) | h0Var2.M(nVar) | h0Var2.M(g0Var);
        Object objR02 = h0Var2.r0();
        if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new ye(u2Var, nVar, g0Var, function0);
            h0Var2.h0(objR02);
        }
        ye yeVar = (ye) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return yeVar;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getBottomAppBarFabColor")
    public final long d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1464561486, i10, -1, "androidx.compose.material3.BottomAppBarDefaults.<get-bottomAppBarFabColor> (AppBar.kt:2155)");
        }
        long jR = r6.r(c0.p0.f67653a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-368340078, i10, -1, "androidx.compose.material3.BottomAppBarDefaults.<get-containerColor> (AppBar.kt:2128)");
        }
        long jR = r6.r(c0.j.f67337a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final float f() {
        return f26281b;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 g() {
        return f26282c;
    }

    public final float h() {
        return f26284e;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 i() {
        return f26283d;
    }

    @qd.l
    public final t.e j() {
        return f26286g;
    }

    @qd.l
    public final t.e k() {
        return f26285f;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getWindowInsets")
    public final androidx.compose.foundation.layout.qa l(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(688896409, i10, -1, "androidx.compose.material3.BottomAppBarDefaults.<get-windowInsets> (AppBar.kt:2147)");
        }
        androidx.compose.foundation.layout.qa qaVarA = androidx.compose.material3.internal.o3.a(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
        cc.a aVar = androidx.compose.foundation.layout.cc.f9823b;
        aVar.getClass();
        int iG = androidx.compose.foundation.layout.cc.g();
        aVar.getClass();
        androidx.compose.foundation.layout.qa qaVarK = androidx.compose.foundation.layout.ya.k(qaVarA, androidx.compose.foundation.layout.cc.e() | iG);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarK;
    }
}