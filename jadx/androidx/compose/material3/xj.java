package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u001c\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0011\u0010 \u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010#\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u00020\u0004*\u00020$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/material3/xj;", "", "<init>", "()V", "Landroidx/compose/material3/yj;", "g", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/yj;", "Landroidx/compose/ui/graphics/h2;", "textColor", "leadingIconColor", "trailingIconColor", "disabledTextColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "h", "(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/yj;", "Landroidx/compose/ui/unit/i;", "b", "F", "f", "()F", "TonalElevation", "c", "d", "ShadowElevation", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/foundation/layout/g8;", "()Landroidx/compose/foundation/layout/g8;", "DropdownMenuItemContentPadding", "Landroidx/compose/ui/graphics/j5;", "e", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "a", "(Landroidx/compose/runtime/h0;I)J", "containerColor", "Landroidx/compose/material3/o6;", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/yj;", "defaultMenuItemColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,535:1\n1#2:536\n113#3:537\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuDefaults\n*L\n256#1:537\n*E\n"})
public final class xj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final xj f28912a = new xj();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f28913b = c0.e0.f67017a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f28914c = c0.g1.f67139a.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f28915d = androidx.compose.foundation.layout.d8.g(ck.k(), 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f28916e = 0;

    private xj() {
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1787427929, i10, -1, "androidx.compose.material3.MenuDefaults.<get-containerColor> (Menu.kt:193)");
        }
        long jR = r6.r(c0.g1.f67139a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @qd.l
    public final yj b(@qd.l o6 o6Var) {
        yj yjVarE = o6Var.E();
        if (yjVarE != null) {
            return yjVarE;
        }
        c0.d1 d1Var = c0.d1.f66886a;
        yj yjVar = new yj(r6.o(o6Var, d1Var.w()), r6.o(o6Var, d1Var.E()), r6.o(o6Var, d1Var.X()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d1Var.g()), d1Var.h(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d1Var.i()), d1Var.j(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d1Var.k()), d1Var.l(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.w1(yjVar);
        return yjVar;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 c() {
        return f28915d;
    }

    public final float d() {
        return f28914c;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(218702739, i10, -1, "androidx.compose.material3.MenuDefaults.<get-shape> (Menu.kt:189)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.g1.f67139a.c(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float f() {
        return f28913b;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final yj g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1326531516, i10, -1, "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:199)");
        }
        yj yjVarB = b(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return yjVarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final yj h(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j15;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1278543580, i10, -1, "androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:224)");
        }
        yj yjVarA = b(qj.f26453a.a(h0Var, 6)).a(j16, j17, j18, j19, j20, j21);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return yjVarA;
    }
}