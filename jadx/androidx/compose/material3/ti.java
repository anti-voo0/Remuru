package androidx.compose.material3;

import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0091\u0001\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016JK\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\b\b\u0002\u0010\u001b\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001f\u0010 J[\u0010+\u001a\u00020*2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\u00172\b\b\u0002\u0010)\u001a\u00020\u0017H\u0007¢\u0006\u0004\b+\u0010,R\u0017\u00101\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u00103\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b2\u00100R\u0017\u00105\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b2\u0010.\u001a\u0004\b4\u00100R\u0018\u00108\u001a\u00020\u0004*\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u00107R\u0011\u0010<\u001a\u0002098G¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Landroidx/compose/material3/ti;", "", "<init>", "()V", "Landroidx/compose/material3/vw;", "g", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/vw;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "labelColor", "leadingIconColor", "trailingIconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "h", "(JJJJJJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/vw;", "Landroidx/compose/ui/unit/i;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/ww;", "i", "(FFFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/ww;", "", "enabled", "selected", "borderColor", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "Landroidx/compose/foundation/l1;", "f", "(ZZJJJJFFLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/l1;", "b", "F", "c", "()F", "Height", "d", "IconSize", "a", "AvatarSize", "Landroidx/compose/material3/o6;", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/vw;", "defaultInputChipColors", "Landroidx/compose/ui/graphics/j5;", "e", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/InputChipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2969:1\n1#2:2970\n*E\n"})
public final class ti {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final ti f27612a = new ti();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f27613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f27614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f27615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f27616e = 0;

    static {
        c0.a1 a1Var = c0.a1.f66632a;
        f27613b = a1Var.d();
        f27614c = a1Var.t();
        f27615d = a1Var.b();
    }

    private ti() {
    }

    public final float a() {
        return f27615d;
    }

    @qd.l
    public final vw b(@qd.l o6 o6Var) {
        vw vwVarC = o6Var.C();
        if (vwVarC != null) {
            return vwVarC;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.a1 a1Var = c0.a1.f66632a;
        long jO = r6.o(o6Var, a1Var.W());
        long jO2 = r6.o(o6Var, a1Var.X());
        long jO3 = r6.o(o6Var, a1Var.d0());
        aVar.getClass();
        vw vwVar = new vw(j10, jO, jO2, jO3, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, a1Var.g()), a1Var.h(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, a1Var.i()), a1Var.j(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, a1Var.m()), a1Var.n(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, a1Var.u()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, a1Var.k()), a1Var.l(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, a1Var.E()), r6.o(o6Var, a1Var.F()), r6.o(o6Var, a1Var.K()), null);
        o6Var.u1(vwVar);
        return vwVar;
    }

    public final float c() {
        return f27613b;
    }

    public final float d() {
        return f27614c;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1052444143, i10, -1, "androidx.compose.material3.InputChipDefaults.<get-shape> (Chip.kt:1715)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.a1.f66632a.e(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 f(boolean z10, boolean z11, long j10, long j11, long j12, long j13, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        long jW;
        long j15;
        long jR = (i11 & 4) != 0 ? r6.r(c0.a1.f66632a.Y(), h0Var, 6) : j10;
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j14 = j11;
        }
        if ((i11 & 16) != 0) {
            c0.a1 a1Var = c0.a1.f66632a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(a1Var.o(), h0Var, 6), a1Var.p(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j12;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j15 = j13;
        }
        float fZ = (i11 & 64) != 0 ? c0.a1.f66632a.Z() : f10;
        float fG = (i11 & 128) != 0 ? c0.a1.f66632a.G() : f11;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2050575347, i10, -1, "androidx.compose.material3.InputChipDefaults.inputChipBorder (Chip.kt:1703)");
        }
        if (!z10) {
            jR = z11 ? j15 : jW;
        } else if (z11) {
            jR = j14;
        }
        if (z11) {
            fZ = fG;
        }
        androidx.compose.foundation.l1 l1VarA = androidx.compose.foundation.m1.a(fZ, jR);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1VarA;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final vw g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-770375587, i10, -1, "androidx.compose.material3.InputChipDefaults.inputChipColors (Chip.kt:1562)");
        }
        vw vwVarB = b(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return vwVarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final vw h(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        long j31;
        long j32;
        long j33;
        long j34;
        long j35;
        long j36;
        long j37;
        if ((i12 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j10;
        }
        if ((i12 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j11;
        }
        if ((i12 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j12;
        }
        if ((i12 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j26 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j26 = j13;
        }
        if ((i12 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j27 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j27 = j14;
        }
        if ((i12 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j28 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j28 = j15;
        }
        if ((i12 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j29 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j29 = j16;
        }
        if ((i12 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j30 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j30 = j17;
        }
        long j38 = j23;
        if ((i12 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j31 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j31 = j18;
        }
        long j39 = j31;
        if ((i12 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j32 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j32 = j19;
        }
        long j40 = j32;
        if ((i12 & 1024) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j33 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j33 = j20;
        }
        long j41 = j33;
        if ((i12 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j34 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j34 = j21;
        }
        if ((i12 & 4096) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j35 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j35 = j22;
        }
        if (androidx.compose.runtime.j0.G()) {
            j36 = j34;
            j37 = j24;
            androidx.compose.runtime.j0.Q(1312840646, i10, i11, "androidx.compose.material3.InputChipDefaults.inputChipColors (Chip.kt:1599)");
        } else {
            j36 = j34;
            j37 = j24;
        }
        long j42 = j37;
        vw vwVarB = b(qj.f26453a.a(h0Var, 6)).b(j38, j42, j25, j26, j27, j28, j29, j30, j39, j40, j41, j36, j35);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return vwVarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final ww i(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.a1.f66632a.c();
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
            f14 = c0.a1.f66632a.q();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = f10;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1745270109, i10, -1, "androidx.compose.material3.InputChipDefaults.inputChipElevation (Chip.kt:1666)");
        }
        float f17 = f15;
        float f18 = f12;
        float f19 = f10;
        ww wwVar = new ww(f19, f11, f18, f13, f16, f17, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return wwVar;
    }
}