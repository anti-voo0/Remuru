package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DragHandle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0018\u0010$\u001a\u00020\u0004*\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0018\u0010(\u001a\u00020\r*\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/material3/na0;", "", "<init>", "()V", "Landroidx/compose/material3/pd;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/pd;", "Landroidx/compose/ui/graphics/h2;", "color", "pressedColor", "draggedColor", "b", "(JJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/pd;", "Landroidx/compose/material3/yd;", "e", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/yd;", "Landroidx/compose/ui/graphics/j5;", "shape", "pressedShape", "draggedShape", "f", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/yd;", "Landroidx/compose/material3/zd;", "g", "()Landroidx/compose/material3/zd;", "Landroidx/compose/ui/unit/m;", "size", "pressedSize", "draggedSize", "h", "(JJJ)Landroidx/compose/material3/zd;", "Landroidx/compose/material3/zd;", "sizes", "Landroidx/compose/material3/o6;", "c", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/pd;", "colors", "Landroidx/compose/material3/bx;", "d", "(Landroidx/compose/material3/bx;)Landroidx/compose/material3/yd;", "shapes", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nDragHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragHandle.kt\nandroidx/compose/material3/VerticalDragHandleDefaults\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n646#2:348\n635#2:349\n646#2:350\n635#2:351\n646#2:352\n635#2:353\n363#3:354\n363#3:355\n363#3:356\n1#4:357\n*S KotlinDebug\n*F\n+ 1 DragHandle.kt\nandroidx/compose/material3/VerticalDragHandleDefaults\n*L\n237#1:348\n237#1:349\n238#1:350\n238#1:351\n239#1:352\n239#1:353\n298#1:354\n299#1:355\n300#1:356\n*E\n"})
public final class na0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final na0 f25153a = new na0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final zd f25154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f25155c = 0;

    static {
        c0.b0 b0Var = c0.b0.f66700a;
        f25154b = new zd(androidx.compose.ui.unit.j.b(b0Var.p(), b0Var.i()), androidx.compose.ui.unit.j.b(b0Var.n(), b0Var.l()), androidx.compose.ui.unit.j.b(b0Var.g(), b0Var.e()), null);
    }

    private na0() {
    }

    private final pd c(o6 o6Var) {
        pd pdVarC0 = o6Var.c0();
        if (pdVarC0 != null) {
            return pdVarC0;
        }
        c0.b0 b0Var = c0.b0.f66700a;
        pd pdVar = new pd(r6.o(o6Var, b0Var.a()), r6.o(o6Var, b0Var.j()), r6.o(o6Var, b0Var.c()), null);
        o6Var.R1(pdVar);
        return pdVar;
    }

    private final yd d(bx bxVar) {
        yd ydVarE = bxVar.e();
        if (ydVarE != null) {
            return ydVarE;
        }
        c0.b0 b0Var = c0.b0.f66700a;
        yd ydVar = new yd(dx.g(bxVar, b0Var.o()), dx.g(bxVar, b0Var.m()), dx.g(bxVar, b0Var.f()));
        bxVar.n(ydVar);
        return ydVar;
    }

    public static zd i(na0 na0Var, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.m.f37250b.getClass();
            j10 = androidx.compose.ui.unit.m.f37252d;
        }
        long j13 = j10;
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.m.f37250b.getClass();
            j11 = androidx.compose.ui.unit.m.f37252d;
        }
        long j14 = j11;
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.m.f37250b.getClass();
            j12 = androidx.compose.ui.unit.m.f37252d;
        }
        return na0Var.h(j13, j14, j12);
    }

    @qd.l
    @androidx.compose.runtime.q
    public final pd a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1465068453, i10, -1, "androidx.compose.material3.VerticalDragHandleDefaults.colors (DragHandle.kt:215)");
        }
        pd pdVarC = c(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return pdVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final pd b(long j10, long j11, long j12, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jA;
        long jC;
        long jB;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            jA = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            jA = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            jC = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            jC = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            jB = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            jB = j12;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2062501640, i10, -1, "androidx.compose.material3.VerticalDragHandleDefaults.colors (DragHandle.kt:234)");
        }
        pd pdVarC = c(qj.f26453a.a(h0Var, 6));
        if (jA == 16) {
            jA = pdVarC.a();
        }
        if (jC == 16) {
            jC = pdVarC.c();
        }
        if (jB == 16) {
            jB = pdVarC.b();
        }
        pd pdVar = new pd(jA, jC, jB, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return pdVar;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final yd e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1385335639, i10, -1, "androidx.compose.material3.VerticalDragHandleDefaults.shapes (DragHandle.kt:246)");
        }
        yd ydVarD = d(qj.f26453a.d(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ydVarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final yd f(@qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m androidx.compose.ui.graphics.j5 j5Var2, @qd.m androidx.compose.ui.graphics.j5 j5Var3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            j5Var = null;
        }
        if ((i11 & 2) != 0) {
            j5Var2 = null;
        }
        if ((i11 & 4) != 0) {
            j5Var3 = null;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(650848370, i10, -1, "androidx.compose.material3.VerticalDragHandleDefaults.shapes (DragHandle.kt:265)");
        }
        yd ydVarD = d(qj.f26453a.d(h0Var, 6));
        if (j5Var == null) {
            j5Var = ydVarD.c();
        }
        if (j5Var2 == null) {
            j5Var2 = ydVarD.b();
        }
        if (j5Var3 == null) {
            j5Var3 = ydVarD.a();
        }
        yd ydVar = new yd(j5Var, j5Var2, j5Var3);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ydVar;
    }

    @qd.l
    public final zd g() {
        return f25154b;
    }

    @qd.l
    public final zd h(long j10, long j11, long j12) {
        zd zdVar = f25154b;
        if (j10 == o0.d.f114479d) {
            j10 = zdVar.c();
        }
        if (j11 == o0.d.f114479d) {
            j11 = zdVar.b();
        }
        long j13 = j11;
        if (j12 == o0.d.f114479d) {
            j12 = zdVar.a();
        }
        return new zd(j10, j13, j12, null);
    }
}