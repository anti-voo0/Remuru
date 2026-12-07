package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJK\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\rJi\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016Ji\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u0014\u0010 \u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\"\u001a\u00020\u001d8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u0017\u0010$\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u0017\u0010&\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010'\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b%\u0010\u001bR\u0011\u0010*\u001a\u00020(8G¢\u0006\u0006\u001a\u0004\b!\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/material/o5;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "leadingIconContentColor", "disabledBackgroundColor", "disabledContentColor", "disabledLeadingIconContentColor", "Landroidx/compose/material/n5;", "a", "(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/n5;", "h", "leadingIconColor", "disabledLeadingIconColor", "selectedBackgroundColor", "selectedContentColor", "selectedLeadingIconColor", "Landroidx/compose/material/ki;", "b", "(JJJJJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/ki;", "i", "Landroidx/compose/ui/unit/i;", "F", "d", "()F", "MinHeight", "", "c", "LeadingIconOpacity", "ContentOpacity", "e", "OutlinedBorderOpacity", "f", "OutlinedBorderSize", "g", "LeadingIconSize", "SelectedIconSize", "Landroidx/compose/foundation/l1;", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;", "outlinedBorder", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@ga
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material/ChipDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,728:1\n113#2:729\n113#2:730\n113#2:731\n113#2:732\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material/ChipDefaults\n*L\n359#1:729\n555#1:730\n558#1:731\n561#1:732\n*E\n"})
public final class o5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f18338c = 0.54f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f18339d = 0.87f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f18340e = 0.12f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f18344i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final o5 f18336a = new o5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18337b = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f18341f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f18342g = 20;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f18343h = 18;

    private o5() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 18185, key = 1838505436, startOffset = 16910)
    @qd.l
    @androidx.compose.runtime.q
    public final n5 a(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long jW;
        if ((i11 & 1) != 0) {
            sc scVar = sc.f19294a;
            j16 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(scVar.a(h0Var, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), scVar.a(h0Var, 6).n());
        } else {
            j16 = j10;
        }
        long jW2 = (i11 & 2) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jW3 = (i11 & 4) != 0 ? androidx.compose.ui.graphics.h2.w(jW2, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if ((i11 & 8) != 0) {
            sc scVar2 = sc.f19294a;
            j17 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(scVar2.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), scVar2.a(h0Var, 6).n());
        } else {
            j17 = j13;
        }
        if ((i11 & 16) != 0) {
            long j19 = jW2;
            jW = androidx.compose.ui.graphics.h2.w(j19, a7.f16251a.b(h0Var, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
            j18 = j19;
        } else {
            j18 = jW2;
            jW = j14;
        }
        long jW4 = (i11 & 32) != 0 ? androidx.compose.ui.graphics.h2.w(jW3, a7.f16251a.b(h0Var, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j15;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1838505436, i10, -1, "androidx.compose.material.ChipDefaults.chipColors (Chip.kt:389)");
        }
        h7 h7Var = new h7(j16, j18, jW3, j17, jW, jW4, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return h7Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 22901, key = 830140629, startOffset = 20916)
    @qd.l
    @androidx.compose.runtime.q
    public final ki b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j19;
        long j20;
        long j21;
        long jW;
        long j22;
        long jW2;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        if ((i11 & 1) != 0) {
            sc scVar = sc.f19294a;
            j19 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(scVar.a(h0Var, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), scVar.a(h0Var, 6).n());
        } else {
            j19 = j10;
        }
        long jW3 = (i11 & 2) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jW4 = (i11 & 4) != 0 ? androidx.compose.ui.graphics.h2.w(jW3, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if ((i11 & 8) != 0) {
            sc scVar2 = sc.f19294a;
            j20 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(scVar2.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6) * 0.12f, 0.0f, 0.0f, 0.0f, 14, null), scVar2.a(h0Var, 6).n());
        } else {
            j20 = j13;
        }
        if ((i11 & 16) != 0) {
            long j28 = jW3;
            jW = androidx.compose.ui.graphics.h2.w(j28, a7.f16251a.b(h0Var, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
            j21 = j28;
        } else {
            j21 = jW3;
            jW = j14;
        }
        if ((i11 & 32) != 0) {
            long j29 = jW4;
            jW2 = androidx.compose.ui.graphics.h2.w(j29, a7.f16251a.b(h0Var, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            j22 = j29;
        } else {
            j22 = jW4;
            jW2 = j15;
        }
        if ((i11 & 64) != 0) {
            j23 = jW2;
            j24 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), j19);
        } else {
            j23 = jW2;
            j24 = j16;
        }
        if ((i11 & 128) != 0) {
            j25 = j19;
            j26 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), j21);
        } else {
            j25 = j19;
            j26 = j17;
        }
        long j30 = (i11 & 256) != 0 ? androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), j22) : j18;
        if (androidx.compose.runtime.j0.G()) {
            j27 = j30;
            androidx.compose.runtime.j0.Q(830140629, i10, -1, "androidx.compose.material.ChipDefaults.filterChipColors (Chip.kt:474)");
        } else {
            j27 = j30;
        }
        long j31 = j20;
        long j32 = j21;
        long j33 = j22;
        long j34 = j25;
        m7 m7Var = new m7(j34, j32, j33, j31, jW, j23, j24, j26, j27, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return m7Var;
    }

    public final float c() {
        return f18342g;
    }

    public final float d() {
        return f18337b;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 25817, key = -1650225597, startOffset = 25630)
    @qd.l
    @JvmName(name = "getOutlinedBorder")
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1650225597, i10, -1, "androidx.compose.material.ChipDefaults.<get-outlinedBorder> (Chip.kt:539)");
        }
        androidx.compose.foundation.l1 l1VarA = androidx.compose.foundation.m1.a(f18341f, androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1VarA;
    }

    public final float f() {
        return f18341f;
    }

    public final float g() {
        return f18343h;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 19988, key = -1763922662, startOffset = 19005)
    @qd.l
    @androidx.compose.runtime.q
    public final n5 h(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jN = (i11 & 1) != 0 ? sc.f19294a.a(h0Var, 6).n() : j10;
        long jW = (i11 & 2) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jW2 = (i11 & 4) != 0 ? androidx.compose.ui.graphics.h2.w(jW, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        long j16 = (i11 & 8) != 0 ? jN : j13;
        long jW3 = (i11 & 16) != 0 ? androidx.compose.ui.graphics.h2.w(jW, a7.f16251a.b(h0Var, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j14;
        long jW4 = (i11 & 32) != 0 ? androidx.compose.ui.graphics.h2.w(jW2, a7.f16251a.b(h0Var, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j15;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1763922662, i10, -1, "androidx.compose.material.ChipDefaults.outlinedChipColors (Chip.kt:422)");
        }
        n5 n5VarA = a(jN, jW, jW2, j16, jW3, jW4, h0Var, i10 & 4194302, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n5VarA;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 25525, key = 346878099, startOffset = 23832)
    @qd.l
    @androidx.compose.runtime.q
    public final ki i(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j19;
        long jW;
        long j20;
        long jW2;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25;
        long jN = (i11 & 1) != 0 ? sc.f19294a.a(h0Var, 6).n() : j10;
        long jW3 = (i11 & 2) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.87f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jW4 = (i11 & 4) != 0 ? androidx.compose.ui.graphics.h2.w(jW3, 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        long j26 = (i11 & 8) != 0 ? jN : j13;
        if ((i11 & 16) != 0) {
            long j27 = jW3;
            jW = androidx.compose.ui.graphics.h2.w(j27, a7.f16251a.b(h0Var, 6) * 0.87f, 0.0f, 0.0f, 0.0f, 14, null);
            j19 = j27;
        } else {
            j19 = jW3;
            jW = j14;
        }
        if ((i11 & 32) != 0) {
            long j28 = jW4;
            jW2 = androidx.compose.ui.graphics.h2.w(j28, a7.f16251a.b(h0Var, 6) * 0.54f, 0.0f, 0.0f, 0.0f, 14, null);
            j20 = j28;
        } else {
            j20 = jW4;
            jW2 = j15;
        }
        if ((i11 & 64) != 0) {
            j21 = jW2;
            j22 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), jN);
        } else {
            j21 = jW2;
            j22 = j16;
        }
        if ((i11 & 128) != 0) {
            j23 = jN;
            j24 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), j19);
        } else {
            j23 = jN;
            j24 = j17;
        }
        long j29 = (i11 & 256) != 0 ? androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null), j20) : j18;
        if (androidx.compose.runtime.j0.G()) {
            j25 = j29;
            androidx.compose.runtime.j0.Q(346878099, i10, -1, "androidx.compose.material.ChipDefaults.outlinedFilterChipColors (Chip.kt:523)");
        } else {
            j25 = j29;
        }
        long j30 = j26;
        long j31 = j19;
        long j32 = j20;
        long j33 = j23;
        m7 m7Var = new m7(j33, j31, j32, j30, jW, j21, j22, j24, j25, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return m7Var;
    }
}