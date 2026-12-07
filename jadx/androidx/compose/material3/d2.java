package androidx.compose.material3;

import androidx.compose.ui.graphics.h2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J_\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011JK\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u0012H\u0007¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\u00020$2\b\b\u0002\u0010\u001e\u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u00072\b\b\u0002\u0010 \u001a\u00020\u0012H\u0007¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0007¢\u0006\u0004\b'\u0010\u0006J_\u0010(\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0007¢\u0006\u0004\b(\u0010\u0011JK\u0010)\u001a\u00020\u00192\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0012H\u0007¢\u0006\u0004\b)\u0010\u001bR\u0017\u0010-\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b.\u0010,R\u0018\u00103\u001a\u00020\u0004*\u0002008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0018\u00105\u001a\u00020\u0004*\u0002008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u00102R\u0011\u00109\u001a\u0002068G¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Landroidx/compose/material3/d2;", "", "<init>", "()V", "Landroidx/compose/material3/e5;", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/e5;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "labelColor", "leadingIconContentColor", "trailingIconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconContentColor", "disabledTrailingIconContentColor", "d", "(JJJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/e5;", "Landroidx/compose/ui/unit/i;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/f5;", "e", "(FFFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/f5;", "", "enabled", "borderColor", "disabledBorderColor", "borderWidth", "Landroidx/compose/foundation/l1;", "b", "(ZJJFLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/l1;", "Landroidx/compose/material3/d5;", "a", "(JJFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/d5;", "f", "g", "h", "F", "k", "()F", "Height", "l", "IconSize", "Landroidx/compose/material3/o6;", "i", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/e5;", "defaultAssistChipColors", "j", "defaultElevatedAssistChipColors", "Landroidx/compose/ui/graphics/j5;", "m", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/AssistChipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2969:1\n1#2:2970\n*E\n"})
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d2 f21314a = new d2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f21315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f21316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21317d = 0;

    static {
        c0.g gVar = c0.g.f67105a;
        f21315b = gVar.a();
        f21316c = gVar.D();
    }

    private d2() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the assistChipBorder function that returns BorderStroke instead", replaceWith = @ReplaceWith(expression = "assistChipBorder(enabled, borderColor, disabledBorderColor, borderWidth)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final d5 a(long j10, long j11, float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jW;
        long jR = (i11 & 1) != 0 ? r6.r(c0.g.f67105a.v(), h0Var, 6) : j10;
        if ((i11 & 2) != 0) {
            c0.g gVar = c0.g.f67105a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(gVar.s(), h0Var, 6), gVar.t(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j11;
        }
        float fW = (i11 & 4) != 0 ? c0.g.f67105a.w() : f10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(382372847, i10, -1, "androidx.compose.material3.AssistChipDefaults.assistChipBorder (Chip.kt:1146)");
        }
        d5 d5Var = new d5(jR, jW, fW, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d5Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 b(boolean z10, long j10, long j11, float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jW;
        long jR = (i11 & 2) != 0 ? r6.r(c0.g.f67105a.v(), h0Var, 6) : j10;
        if ((i11 & 4) != 0) {
            c0.g gVar = c0.g.f67105a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(gVar.s(), h0Var, 6), gVar.t(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j11;
        }
        float fW = (i11 & 8) != 0 ? c0.g.f67105a.w() : f10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1458649561, i10, -1, "androidx.compose.material3.AssistChipDefaults.assistChipBorder (Chip.kt:1118)");
        }
        if (!z10) {
            jR = jW;
        }
        androidx.compose.foundation.l1 l1VarA = androidx.compose.foundation.m1.a(fW, jR);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1VarA;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e5 c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1961061417, i10, -1, "androidx.compose.material3.AssistChipDefaults.assistChipColors (Chip.kt:1013)");
        }
        e5 e5VarI = i(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e5 d(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j22 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j22 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j15;
        }
        if ((i11 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j16;
        }
        if ((i11 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j17;
        }
        if (androidx.compose.runtime.j0.G()) {
            j26 = j18;
            j27 = j19;
            androidx.compose.runtime.j0.Q(-391745725, i10, -1, "androidx.compose.material3.AssistChipDefaults.assistChipColors (Chip.kt:1039)");
        } else {
            j26 = j18;
            j27 = j19;
        }
        e5 e5VarB = i(qj.f26453a.a(h0Var, 6)).b(j26, j27, j20, j21, j22, j23, j24, j25);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5VarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final f5 e(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.g.f67105a.r();
        }
        if ((i11 & 2) != 0) {
            f11 = f10;
        }
        if ((i11 & 4) != 0) {
            f12 = f10;
        }
        if ((i11 & 8) != 0) {
            f13 = f10;
        }
        if ((i11 & 16) != 0) {
            f14 = c0.g.f67105a.g();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = f10;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(245366099, i10, -1, "androidx.compose.material3.AssistChipDefaults.assistChipElevation (Chip.kt:1092)");
        }
        float f17 = f15;
        float f18 = f12;
        float f19 = f10;
        f5 f5Var = new f5(f19, f11, f18, f13, f16, f17, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f5Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e5 f(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(655175583, i10, -1, "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipColors (Chip.kt:1157)");
        }
        e5 e5VarJ = j(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5VarJ;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e5 g(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j22 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j22 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j15;
        }
        if ((i11 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j16;
        }
        if ((i11 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j17;
        }
        if (androidx.compose.runtime.j0.G()) {
            j26 = j18;
            j27 = j19;
            androidx.compose.runtime.j0.Q(-535762675, i10, -1, "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipColors (Chip.kt:1183)");
        } else {
            j26 = j18;
            j27 = j19;
        }
        e5 e5VarB = q10.f26276a.d(qj.f26453a.a(h0Var, 6)).b(j26, j27, j20, j21, j22, j23, j24, j25);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5VarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final f5 h(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.g.f67105a.k();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.g.f67105a.q();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.g.f67105a.o();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.g.f67105a.p();
        }
        if ((i11 & 16) != 0) {
            f14 = c0.g.f67105a.g();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = c0.g.f67105a.m();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1457698077, i10, -1, "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipElevation (Chip.kt:1238)");
        }
        float f17 = f15;
        float f18 = f12;
        float f19 = f10;
        f5 f5Var = new f5(f19, f11, f18, f13, f16, f17, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f5Var;
    }

    @qd.l
    public final e5 i(@qd.l o6 o6Var) {
        e5 e5VarH = o6Var.h();
        if (e5VarH != null) {
            return e5VarH;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.g gVar = c0.g.f67105a;
        long jO = r6.o(o6Var, gVar.E());
        long jO2 = r6.o(o6Var, gVar.C());
        long jO3 = r6.o(o6Var, gVar.C());
        aVar.getClass();
        e5 e5Var = new e5(j10, jO, jO2, jO3, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, gVar.e()), gVar.f(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, gVar.c()), gVar.d(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, gVar.c()), gVar.d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.a1(e5Var);
        return e5Var;
    }

    @qd.l
    public final e5 j(@qd.l o6 o6Var) {
        e5 e5VarN = o6Var.n();
        if (e5VarN != null) {
            return e5VarN;
        }
        c0.g gVar = c0.g.f67105a;
        e5 e5Var = new e5(r6.o(o6Var, gVar.j()), r6.o(o6Var, gVar.E()), r6.o(o6Var, gVar.C()), r6.o(o6Var, gVar.C()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, gVar.l()), gVar.n(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, gVar.e()), gVar.f(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, gVar.c()), gVar.d(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, gVar.c()), gVar.d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.f1(e5Var);
        return e5Var;
    }

    public final float k() {
        return f21315b;
    }

    public final float l() {
        return f21316c;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 m(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1988153916, i10, -1, "androidx.compose.material3.AssistChipDefaults.<get-shape> (Chip.kt:1249)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.g.f67105a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }
}