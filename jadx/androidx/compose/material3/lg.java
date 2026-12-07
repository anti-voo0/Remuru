package androidx.compose.material3;

import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0087\u0001\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0014\u0010\u0015JK\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ[\u0010*\u001a\u00020)2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\u00072\b\b\u0002\u0010$\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020\u00162\b\b\u0002\u0010(\u001a\u00020\u0016H\u0007¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0004H\u0007¢\u0006\u0004\b,\u0010\u0006J\u0087\u0001\u0010-\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0007¢\u0006\u0004\b-\u0010\u0015JK\u0010.\u001a\u00020\u001d2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u0016H\u0007¢\u0006\u0004\b.\u0010\u001fR\u0017\u00102\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0017\u00104\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b3\u00101R\u0018\u00108\u001a\u00020\u0004*\u0002058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0018\u0010:\u001a\u00020\u0004*\u0002058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u00107R\u0011\u0010>\u001a\u00020;8G¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Landroidx/compose/material3/lg;", "", "<init>", "()V", "Landroidx/compose/material3/vw;", "e", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/vw;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "labelColor", "iconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "f", "(JJJJJJJJJJJJLandroidx/compose/runtime/h0;III)Landroidx/compose/material3/vw;", "Landroidx/compose/ui/unit/i;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/ww;", "g", "(FFFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/ww;", "", "enabled", "selected", "borderColor", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "Landroidx/compose/foundation/l1;", "d", "(ZZJJJJFFLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/l1;", "a", "b", "c", "F", "j", "()F", "Height", "k", "IconSize", "Landroidx/compose/material3/o6;", "i", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/vw;", "defaultFilterChipColors", "h", "defaultElevatedFilterChipColors", "Landroidx/compose/ui/graphics/j5;", "l", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/FilterChipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2969:1\n1#2:2970\n*E\n"})
public final class lg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final lg f24700a = new lg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f24702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24703d = 0;

    static {
        c0.y0 y0Var = c0.y0.f68322a;
        f24701b = y0Var.a();
        f24702c = y0Var.J();
    }

    private lg() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final vw a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1082953289, i10, -1, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1424)");
        }
        vw vwVarH = h(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return vwVarH;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final vw b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long j22;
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
        if ((i12 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j22 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j22 = j10;
        }
        if ((i12 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j11;
        }
        if ((i12 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j12;
        }
        if ((i12 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j13;
        }
        if ((i12 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j26 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j26 = j14;
        }
        if ((i12 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j27 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j27 = j15;
        }
        if ((i12 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j28 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j28 = j16;
        }
        if ((i12 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j29 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j29 = j17;
        }
        long j36 = j22;
        if ((i12 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j30 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j30 = j18;
        }
        long j37 = j30;
        if ((i12 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j31 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j31 = j19;
        }
        long j38 = j31;
        if ((i12 & 1024) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j32 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j32 = j20;
        }
        if ((i12 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j33 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j33 = j21;
        }
        if (androidx.compose.runtime.j0.G()) {
            j34 = j32;
            j35 = j23;
            androidx.compose.runtime.j0.Q(-915841711, i10, i11, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1459)");
        } else {
            j34 = j32;
            j35 = j23;
        }
        long j39 = j35;
        vw vwVarB = h(qj.f26453a.a(h0Var, 6)).b(j36, j39, j24, j24, j25, j26, j27, j28, j29, j37, j38, j34, j33);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return vwVarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final ww c(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.y0.f68322a.j();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.y0.f68322a.p();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.y0.f68322a.n();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.y0.f68322a.o();
        }
        if ((i11 & 16) != 0) {
            f14 = c0.y0.f68322a.i();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = c0.y0.f68322a.l();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(684803697, i10, -1, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipElevation (Chip.kt:1530)");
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

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 d(boolean z10, boolean z11, long j10, long j11, long j12, long j13, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        long jW;
        long j15;
        long jR = (i11 & 4) != 0 ? r6.r(c0.y0.f68322a.F(), h0Var, 6) : j10;
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j14 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j14 = j11;
        }
        if ((i11 & 16) != 0) {
            c0.y0 y0Var = c0.y0.f68322a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(y0Var.v(), h0Var, 6), y0Var.w(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j12;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j15 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j15 = j13;
        }
        float fG = (i11 & 64) != 0 ? c0.y0.f68322a.G() : f10;
        float fA = (i11 & 128) != 0 ? c0.y0.f68322a.A() : f11;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1138342447, i10, -1, "androidx.compose.material3.FilterChipDefaults.filterChipBorder (Chip.kt:1409)");
        }
        if (!z10) {
            jR = z11 ? j15 : jW;
        } else if (z11) {
            jR = j14;
        }
        if (z11) {
            fG = fA;
        }
        androidx.compose.foundation.l1 l1VarA = androidx.compose.foundation.m1.a(fG, jR);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1VarA;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final vw e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1743772077, i10, -1, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1267)");
        }
        vw vwVarI = i(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return vwVarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final vw f(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11, int i12) {
        long j22;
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
        if ((i12 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j22 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j22 = j10;
        }
        if ((i12 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j23 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j23 = j11;
        }
        if ((i12 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j24 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j24 = j12;
        }
        if ((i12 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j25 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j25 = j13;
        }
        if ((i12 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j26 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j26 = j14;
        }
        if ((i12 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j27 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j27 = j15;
        }
        if ((i12 & 64) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j28 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j28 = j16;
        }
        if ((i12 & 128) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j29 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j29 = j17;
        }
        long j36 = j22;
        if ((i12 & 256) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j30 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j30 = j18;
        }
        long j37 = j30;
        if ((i12 & 512) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j31 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j31 = j19;
        }
        long j38 = j31;
        if ((i12 & 1024) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j32 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j32 = j20;
        }
        if ((i12 & 2048) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j33 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j33 = j21;
        }
        if (androidx.compose.runtime.j0.G()) {
            j34 = j32;
            j35 = j23;
            androidx.compose.runtime.j0.Q(-1831479801, i10, i11, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1302)");
        } else {
            j34 = j32;
            j35 = j23;
        }
        long j39 = j35;
        vw vwVarB = i(qj.f26453a.a(h0Var, 6)).b(j36, j39, j24, j24, j25, j26, j27, j28, j29, j37, j38, j34, j33);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return vwVarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final ww g(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.y0.f68322a.s();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.y0.f68322a.B();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.y0.f68322a.y();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.y0.f68322a.z();
        }
        if ((i11 & 16) != 0) {
            f14 = c0.y0.f68322a.i();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = f10;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-757972185, i10, -1, "androidx.compose.material3.FilterChipDefaults.filterChipElevation (Chip.kt:1372)");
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

    @qd.l
    public final vw h(@qd.l o6 o6Var) {
        vw vwVarQ = o6Var.q();
        if (vwVarQ != null) {
            return vwVarQ;
        }
        c0.y0 y0Var = c0.y0.f68322a;
        vw vwVar = new vw(r6.o(o6Var, y0Var.r()), r6.o(o6Var, y0Var.j0()), r6.o(o6Var, y0Var.k0()), r6.o(o6Var, y0Var.o0()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.k()), y0Var.m(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.c()), y0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.e()), y0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.g()), y0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y0Var.q()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.k()), y0Var.m(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y0Var.U()), r6.o(o6Var, y0Var.V()), r6.o(o6Var, y0Var.Z()), null);
        o6Var.i1(vwVar);
        return vwVar;
    }

    @qd.l
    public final vw i(@qd.l o6 o6Var) {
        vw vwVarX = o6Var.x();
        if (vwVarX != null) {
            return vwVarX;
        }
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        c0.y0 y0Var = c0.y0.f68322a;
        long jO = r6.o(o6Var, y0Var.j0());
        long jO2 = r6.o(o6Var, y0Var.k0());
        long jO3 = r6.o(o6Var, y0Var.o0());
        aVar.getClass();
        vw vwVar = new vw(j10, jO, jO2, jO3, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.c()), y0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.e()), y0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.g()), y0Var.h(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y0Var.x()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, y0Var.t()), y0Var.u(), 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, y0Var.U()), r6.o(o6Var, y0Var.V()), r6.o(o6Var, y0Var.Z()), null);
        o6Var.p1(vwVar);
        return vwVar;
    }

    public final float j() {
        return f24701b;
    }

    public final float k() {
        return f24702c;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 l(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1598643637, i10, -1, "androidx.compose.material3.FilterChipDefaults.<get-shape> (Chip.kt:1541)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.y0.f68322a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }
}