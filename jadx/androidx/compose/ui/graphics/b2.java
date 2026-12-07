package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Canvas.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\"\u0010\b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\b\u0010\t\u001a2\u0010\u000e\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0014\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015\u001a-\u0010\u0017\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0015\u001a3\u0010\u001a\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/graphics/l3;", "image", "Landroidx/compose/ui/graphics/z1;", "a", "(Landroidx/compose/ui/graphics/l3;)Landroidx/compose/ui/graphics/z1;", "Lkotlin/Function0;", "", "block", "g", "(Landroidx/compose/ui/graphics/z1;Lkotlin/jvm/functions/Function0;)V", "Lo0/j;", "bounds", "Landroidx/compose/ui/graphics/a4;", "paint", "h", "(Landroidx/compose/ui/graphics/z1;Lo0/j;Landroidx/compose/ui/graphics/a4;Lkotlin/jvm/functions/Function0;)V", "", "degrees", "pivotX", "pivotY", "b", "(Landroidx/compose/ui/graphics/z1;FFF)V", "radians", "c", "sx", "sy", "e", "(Landroidx/compose/ui/graphics/z1;FFFF)V", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b2 {
    @qd.l
    public static final z1 a(@qd.l l3 l3Var) {
        return h0.a(l3Var);
    }

    public static final void b(@qd.l z1 z1Var, float f10, float f11, float f12) {
        if (f10 == 0.0f) {
            return;
        }
        z1Var.c(f11, f12);
        z1Var.F(f10);
        z1Var.c(-f11, -f12);
    }

    public static final void c(@qd.l z1 z1Var, float f10, float f11, float f12) {
        b(z1Var, f10 * 57.29578f, f11, f12);
    }

    public static /* synthetic */ void d(z1 z1Var, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        c(z1Var, f10, f11, f12);
    }

    public static final void e(@qd.l z1 z1Var, float f10, float f11, float f12, float f13) {
        if (f10 == 1.0f && f11 == 1.0f) {
            return;
        }
        z1Var.c(f12, f13);
        z1Var.s(f10, f11);
        z1Var.c(-f12, -f13);
    }

    public static /* synthetic */ void f(z1 z1Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        e(z1Var, f10, f11, f12, f13);
    }

    public static final void g(@qd.l z1 z1Var, @qd.l Function0<Unit> function0) {
        try {
            z1Var.I();
            function0.invoke();
        } finally {
            z1Var.x();
        }
    }

    public static final void h(@qd.l z1 z1Var, @qd.l o0.j jVar, @qd.l a4 a4Var, @qd.l Function0<Unit> function0) {
        try {
            z1Var.L(jVar, a4Var);
            function0.invoke();
        } finally {
            z1Var.x();
        }
    }
}