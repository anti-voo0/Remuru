package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\n*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001b\u001a5\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u001c2\b\b\u0002\u0010\u0017\u001a\u00020\u001c2\b\b\u0002\u0010\u0018\u001a\u00020\u001c2\b\b\u0002\u0010\u0019\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/qa;", "insets", "l", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;", "j", "f", "Landroidx/compose/foundation/layout/cc;", "sides", "k", "(Landroidx/compose/foundation/layout/qa;I)Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/foundation/layout/g8;", "h", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/ui/unit/e;", "density", "i", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/layout/g8;", "g", "(Landroidx/compose/foundation/layout/g8;)Landroidx/compose/foundation/layout/qa;", "a", "()Landroidx/compose/foundation/layout/qa;", "", "left", "top", "right", "bottom", "b", "(IIII)Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/ui/unit/i;", "d", "(FFFF)Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/foundation/layout/v2;", "Landroidx/compose/foundation/layout/v2;", "EmptyWindowInsets", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/WindowInsetsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,720:1\n75#2:721\n118#3:722\n118#3:723\n118#3:724\n118#3:725\n*S KotlinDebug\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/WindowInsetsKt\n*L\n222#1:721\n256#1:722\n257#1:723\n258#1:724\n259#1:725\n*E\n"})
public final class ya {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final v2 f10723a = new v2(0, 0, 0, 0);

    @qd.l
    public static final qa a() {
        return f10723a;
    }

    @qd.l
    public static final qa b(int i10, int i11, int i12, int i13) {
        return new v2(i10, i11, i12, i13);
    }

    public static qa c(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return new v2(i10, i11, i12, i13);
    }

    @qd.l
    public static final qa d(float f10, float f11, float f12, float f13) {
        return new u2(f10, f11, f12, f13, null);
    }

    public static qa e(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return d(f10, f11, f12, f13);
    }

    @qd.l
    public static final qa f(@qd.l qa qaVar, @qd.l qa qaVar2) {
        return new a(qaVar, qaVar2);
    }

    @qd.l
    public static final qa g(@qd.l g8 g8Var) {
        return new l8(g8Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9126, key = -1485016250, startOffset = 9027)
    @qd.l
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public static final g8 h(@qd.l qa qaVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1485016250, i10, -1, "androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:221)");
        }
        t6 t6Var = new t6(qaVar, (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m()));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return t6Var;
    }

    @qd.l
    public static final g8 i(@qd.l qa qaVar, @qd.l androidx.compose.ui.unit.e eVar) {
        return new t6(qaVar, eVar);
    }

    @qd.l
    public static final qa j(@qd.l qa qaVar, @qd.l qa qaVar2) {
        return new l2(qaVar, qaVar2);
    }

    @qd.l
    public static final qa k(@qd.l qa qaVar, int i10) {
        return new j7(qaVar, i10, null);
    }

    @qd.l
    public static final qa l(@qd.l qa qaVar, @qd.l qa qaVar2) {
        return new da(qaVar, qaVar2);
    }
}