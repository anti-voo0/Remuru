package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006Ji\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR\u0018\u0010#\u001a\u00020\u0004*\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/material3/gj;", "", "<init>", "()V", "Landroidx/compose/material3/fj;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/fj;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "headlineColor", "leadingIconColor", "overlineColor", "supportingColor", "trailingIconColor", "disabledHeadlineColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "b", "(JJJJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/fj;", "Landroidx/compose/ui/unit/i;", "F", "f", "()F", "Elevation", "Landroidx/compose/ui/graphics/j5;", "g", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "c", "(Landroidx/compose/runtime/h0;I)J", "d", "contentColor", "Landroidx/compose/material3/o6;", "e", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/fj;", "defaultListItemColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,769:1\n1#2:770\n*E\n"})
public final class gj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final gj f22238a = new gj();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f22239b = c0.d1.f66886a.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f22240c = 0;

    private gj() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final fj a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-552214416, i10, -1, "androidx.compose.material3.ListItemDefaults.colors (ListItem.kt:546)");
        }
        fj fjVarE = e(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fjVarE;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final fj b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        long j28;
        long j29;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j22 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j22 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j15;
        }
        if ((i11 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j16;
        }
        if ((i11 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j26 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j26 = j17;
        }
        if ((i11 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j27 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j27 = j18;
        }
        if (androidx.compose.runtime.j0.G()) {
            j28 = j19;
            j29 = j20;
            androidx.compose.runtime.j0.Q(-352515689, i10, -1, "androidx.compose.material3.ListItemDefaults.colors (ListItem.kt:576)");
        } else {
            j28 = j19;
            j29 = j20;
        }
        fj fjVarB = e(qj.f26453a.a(h0Var, 6)).b(j28, j29, j21, j22, j23, j24, j25, j26, j27);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fjVarB;
    }

    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1253579929, i10, -1, "androidx.compose.material3.ListItemDefaults.<get-containerColor> (ListItem.kt:536)");
        }
        long jR = r6.r(c0.d1.f66886a.d(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    @JvmName(name = "getContentColor")
    public final long d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1076068327, i10, -1, "androidx.compose.material3.ListItemDefaults.<get-contentColor> (ListItem.kt:540)");
        }
        long jR = r6.r(c0.d1.f66886a.w(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @qd.l
    public final fj e(@qd.l o6 o6Var) {
        fj fjVarD = o6Var.D();
        if (fjVarD != null) {
            return fjVarD;
        }
        c0.d1 d1Var = c0.d1.f66886a;
        fj fjVar = new fj(r6.o(o6Var, d1Var.d()), r6.o(o6Var, d1Var.w()), r6.o(o6Var, d1Var.E()), r6.o(o6Var, d1Var.N()), r6.o(o6Var, d1Var.U()), r6.o(o6Var, d1Var.X()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d1Var.g()), d1Var.h(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d1Var.i()), d1Var.j(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d1Var.k()), d1Var.l(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.v1(fjVar);
        return fjVar;
    }

    public final float f() {
        return f22239b;
    }

    @qd.l
    @JvmName(name = "getShape")
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public final androidx.compose.ui.graphics.j5 g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-496871597, i10, -1, "androidx.compose.material3.ListItemDefaults.<get-shape> (ListItem.kt:532)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.d1.f66886a.f(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }
}