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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u0010H\u0007¢\u0006\u0004\b \u0010!J-\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u001c\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\u0010H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010\u0006JK\u0010&\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b&\u0010\u000fJK\u0010'\u001a\u00020\u00172\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u0010H\u0007¢\u0006\u0004\b'\u0010\u0019R\u0017\u0010+\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010-\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b,\u0010*R\u0018\u00101\u001a\u00020\u0004*\u00020.8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00105\u001a\u0002028G¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, d2 = {"Landroidx/compose/material3/q10;", "", "<init>", "()V", "Landroidx/compose/material3/e5;", "j", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/e5;", "Landroidx/compose/ui/graphics/h2;", "containerColor", "labelColor", "iconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledIconContentColor", "k", "(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/e5;", "Landroidx/compose/ui/unit/i;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "Landroidx/compose/material3/f5;", "l", "(FFFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/f5;", "", "enabled", "borderColor", "disabledBorderColor", "borderWidth", "Landroidx/compose/foundation/l1;", "i", "(ZJJFLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/l1;", "Landroidx/compose/material3/d5;", "h", "(JJFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/d5;", "a", "b", "c", "F", "e", "()F", "Height", "f", "IconSize", "Landroidx/compose/material3/o6;", "d", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/e5;", "defaultElevatedSuggestionChipColors", "Landroidx/compose/ui/graphics/j5;", "g", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/SuggestionChipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2969:1\n1#2:2970\n*E\n"})
public final class q10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final q10 f26276a = new q10();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f26277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f26278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f26279d = 0;

    static {
        c0.x2 x2Var = c0.x2.f68280a;
        f26277b = x2Var.a();
        f26278c = x2Var.F();
    }

    private q10() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e5 a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1671233087, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipColors (Chip.kt:1851)");
        }
        e5 e5VarD = d(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5VarD;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e5 b(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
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
            androidx.compose.runtime.j0.Q(1269423125, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipColors (Chip.kt:1873)");
        }
        e5 e5VarB = d(qj.f26453a.a(h0Var, 6)).b(j16, j17, j18, n6.a(androidx.compose.ui.graphics.h2.f32494b), j19, j20, j21, androidx.compose.ui.graphics.h2.f32507o);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5VarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final f5 c(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.x2.f68280a.k();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.x2.f68280a.q();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.x2.f68280a.o();
        }
        if ((i11 & 8) != 0) {
            f13 = c0.x2.f68280a.p();
        }
        if ((i11 & 16) != 0) {
            f14 = c0.x2.f68280a.g();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = c0.x2.f68280a.m();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1118088467, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipElevation (Chip.kt:1926)");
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
    public final e5 d(@qd.l o6 o6Var) {
        e5 e5VarR = o6Var.r();
        if (e5VarR != null) {
            return e5VarR;
        }
        c0.x2 x2Var = c0.x2.f68280a;
        long jO = r6.o(o6Var, x2Var.j());
        long jO2 = r6.o(o6Var, x2Var.C());
        long jO3 = r6.o(o6Var, x2Var.E());
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32507o;
        long jO4 = r6.o(o6Var, x2Var.l());
        c0.g gVar = c0.g.f67105a;
        long jW = androidx.compose.ui.graphics.h2.w(jO4, gVar.n(), 0.0f, 0.0f, 0.0f, 14, null);
        long jW2 = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, x2Var.c()), x2Var.d(), 0.0f, 0.0f, 0.0f, 14, null);
        long jW3 = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, gVar.c()), gVar.d(), 0.0f, 0.0f, 0.0f, 14, null);
        aVar.getClass();
        e5 e5Var = new e5(jO, jO2, jO3, j10, jW, jW2, jW3, androidx.compose.ui.graphics.h2.f32507o, null);
        o6Var.j1(e5Var);
        return e5Var;
    }

    public final float e() {
        return f26277b;
    }

    public final float f() {
        return f26278c;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(641188183, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.<get-shape> (Chip.kt:1937)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.x2.f68280a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the suggestChipBorder functions instead", replaceWith = @ReplaceWith(expression = "suggestionChipBorder(enabled, borderColor, disabledBorderColor, borderWidth)", imports = {}))
    @qd.l
    @androidx.compose.runtime.q
    public final d5 h(long j10, long j11, float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jW;
        long jR = (i11 & 1) != 0 ? r6.r(c0.x2.f68280a.v(), h0Var, 6) : j10;
        if ((i11 & 2) != 0) {
            c0.x2 x2Var = c0.x2.f68280a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(x2Var.s(), h0Var, 6), x2Var.t(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j11;
        }
        float fW = (i11 & 4) != 0 ? c0.x2.f68280a.w() : f10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(439283919, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder (Chip.kt:1839)");
        }
        d5 d5Var = new d5(jR, jW, fW, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d5Var;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 i(boolean z10, long j10, long j11, float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jW;
        long jR = (i11 & 2) != 0 ? r6.r(c0.x2.f68280a.v(), h0Var, 6) : j10;
        if ((i11 & 4) != 0) {
            c0.x2 x2Var = c0.x2.f68280a;
            jW = androidx.compose.ui.graphics.h2.w(r6.r(x2Var.s(), h0Var, 6), x2Var.t(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jW = j11;
        }
        float fW = (i11 & 8) != 0 ? c0.x2.f68280a.w() : f10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-637354809, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder (Chip.kt:1812)");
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
    public final e5 j(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1918570697, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors (Chip.kt:1733)");
        }
        e5 e5VarD0 = x5.d0(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5VarD0;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final e5 k(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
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
            androidx.compose.runtime.j0.Q(1882647883, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors (Chip.kt:1755)");
        }
        e5 e5VarB = x5.d0(qj.f26453a.a(h0Var, 6)).b(j16, j17, j18, n6.a(androidx.compose.ui.graphics.h2.f32494b), j19, j20, j21, androidx.compose.ui.graphics.h2.f32507o);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e5VarB;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final f5 l(float f10, float f11, float f12, float f13, float f14, float f15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.x2.f68280a.r();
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
            f14 = c0.x2.f68280a.g();
        }
        float f16 = f14;
        if ((i11 & 32) != 0) {
            f15 = f10;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1929994057, i10, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipElevation (Chip.kt:1786)");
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
}