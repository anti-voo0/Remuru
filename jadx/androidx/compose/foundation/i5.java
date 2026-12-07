package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Overscroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\"\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/f5;", "g", "(Landroidx/compose/foundation/f5;)Landroidx/compose/foundation/f5;", "f", "Landroidx/compose/ui/g0;", "overscrollEffect", "d", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/f5;)Landroidx/compose/ui/g0;", "e", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;", "Landroidx/compose/runtime/g6;", "Landroidx/compose/foundation/g5;", "a", "Landroidx/compose/runtime/g6;", "c", "()Landroidx/compose/runtime/g6;", "LocalOverscrollFactory", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverscroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,396:1\n75#2:397\n1047#3,6:398\n*S KotlinDebug\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n*L\n345#1:397\n346#1:398,6\n*E\n"})
public final class i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<g5> f9582a = new androidx.compose.runtime.h1(new h5());

    public static g5 a(androidx.compose.runtime.s0 s0Var) {
        return v.d(s0Var);
    }

    private static final g5 b(androidx.compose.runtime.s0 s0Var) {
        return v.d(s0Var);
    }

    @qd.l
    public static final androidx.compose.runtime.g6<g5> c() {
        return f9582a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.m f5 f5Var) {
        androidx.compose.ui.g0 j5Var;
        if (f5Var == null || (j5Var = f5Var.B()) == null) {
            j5Var = androidx.compose.ui.g0.O;
        }
        if (j5Var == androidx.compose.ui.g0.O) {
            j5Var = new j5(f5Var);
        }
        return g0Var.w3(j5Var);
    }

    @qd.m
    @androidx.compose.runtime.internal.k0(endOffset = 15426, key = 282942128, startOffset = 15213)
    @androidx.compose.runtime.q
    public static final f5 e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(282942128);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(282942128, i10, -1, "androidx.compose.foundation.rememberOverscrollEffect (Overscroll.kt:343)");
        }
        g5 g5Var = (g5) h0Var.f0(f9582a);
        if (g5Var == null) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return null;
        }
        boolean zM = h0Var.M(g5Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = g5Var.a();
            h0Var.h0(objR0);
        }
        f5 f5Var = (f5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return f5Var;
    }

    @a9
    @qd.l
    public static final f5 f(@qd.l f5 f5Var) {
        return new c7(true, false, f5Var);
    }

    @a9
    @qd.l
    public static final f5 g(@qd.l f5 f5Var) {
        return new c7(false, true, f5Var);
    }
}