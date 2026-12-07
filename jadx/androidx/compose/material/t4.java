package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJA\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0019\u001a\u00020\u00142\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010$R\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b'\u0010$R\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001a\u001a\u0004\b\"\u0010$R\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b&\u0010$R\u0014\u0010-\u001a\u00020+8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u001aR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u001a\u001a\u0004\b.\u0010$R\u0014\u00101\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u001aR\u0017\u00102\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b0\u0010 R\u0011\u00105\u001a\u0002038G¢\u0006\u0006\u001a\u0004\b,\u00104¨\u00066"}, d2 = {"Landroidx/compose/material/t4;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "disabledElevation", "Landroidx/compose/material/u4;", "c", "(FFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/u4;", "hoveredElevation", "focusedElevation", "b", "(FFFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/u4;", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "disabledBackgroundColor", "disabledContentColor", "Landroidx/compose/material/s4;", "a", "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/s4;", "l", "(JJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/s4;", "m", "F", "ButtonHorizontalPadding", "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/g8;", "d", "Landroidx/compose/foundation/layout/g8;", "()Landroidx/compose/foundation/layout/g8;", "ContentPadding", "e", "h", "()F", "MinWidth", "f", "g", "MinHeight", "IconSize", "IconSpacing", "", "i", "OutlinedBorderOpacity", "j", "OutlinedBorderSize", "k", "TextButtonHorizontalPadding", "TextButtonContentPadding", "Landroidx/compose/foundation/l1;", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/l1;", "outlinedBorder", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n113#2:614\n113#2:615\n113#2:616\n113#2:617\n113#2:618\n113#2:619\n113#2:620\n113#2:621\n113#2:622\n113#2:623\n113#2:630\n113#2:631\n113#2:632\n113#2:633\n113#2:634\n113#2:635\n113#2:636\n113#2:637\n1047#3,6:624\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonDefaults\n*L\n344#1:614\n345#1:615\n346#1:616\n352#1:617\n353#1:618\n370#1:619\n371#1:620\n372#1:621\n373#1:622\n374#1:623\n294#1:630\n295#1:631\n310#1:632\n316#1:633\n323#1:634\n330#1:635\n468#1:636\n479#1:637\n376#1:624,6\n*E\n"})
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t4 f19364a = new t4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f19367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f19368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f19369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f19370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f19371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f19372i = 0.12f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f19373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f19374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.foundation.layout.g8 f19375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f19376m = 0;

    static {
        float f10 = 16;
        f19365b = f10;
        float f11 = 8;
        f19366c = f11;
        androidx.compose.foundation.layout.g8 g8VarI = androidx.compose.foundation.layout.d8.i(f10, f11, f10, f11);
        f19367d = g8VarI;
        f19368e = 64;
        f19369f = 36;
        f19370g = 18;
        f19371h = f11;
        f19373j = 1;
        f19374k = f11;
        f19375l = androidx.compose.foundation.layout.d8.i(f11, g8VarI.d(), f11, g8VarI.a());
    }

    private t4() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 17704, key = 1870371134, startOffset = 16990)
    @qd.l
    @androidx.compose.runtime.q
    public final s4 a(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j14;
        long j15 = (i11 & 1) != 0 ? sc.f19294a.a(h0Var, 6).j() : j10;
        long jD = (i11 & 2) != 0 ? c6.d(j15, h0Var, i10 & 14) : j11;
        if ((i11 & 4) != 0) {
            sc scVar = sc.f19294a;
            j14 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(scVar.a(h0Var, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), scVar.a(h0Var, 6).n());
        } else {
            j14 = j12;
        }
        long jW = (i11 & 8) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1870371134, i10, -1, "androidx.compose.material.ButtonDefaults.buttonColors (Button.kt:412)");
        }
        e7 e7Var = new e7(j15, jD, j14, jW, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e7Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 16492, key = -737170518, startOffset = 15746)
    @qd.l
    @androidx.compose.runtime.q
    public final u4 b(float f10, float f11, float f12, float f13, float f14, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = 2;
        }
        float f15 = f10;
        if ((i11 & 2) != 0) {
            f11 = 8;
        }
        float f16 = f11;
        if ((i11 & 4) != 0) {
            f12 = 0;
        }
        float f17 = f12;
        if ((i11 & 8) != 0) {
            f13 = 4;
        }
        float f18 = f13;
        if ((i11 & 16) != 0) {
            f14 = 4;
        }
        float f19 = f14;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-737170518, i10, -1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:374)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.R(f15)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.R(f16)) || (i10 & 48) == 32) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.R(f17)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256) | ((((i10 & 7168) ^ 3072) > 2048 && h0Var.R(f18)) || (i10 & 3072) == 2048) | ((((57344 & i10) ^ 24576) > 16384 && h0Var.R(f19)) || (i10 & 24576) == 16384);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            f7 f7Var = new f7(f15, f16, f17, f18, f19, null);
            h0Var.h0(f7Var);
            objR0 = f7Var;
        }
        f7 f7Var2 = (f7) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f7Var2;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use another overload of elevation")
    @androidx.compose.runtime.internal.k0(endOffset = 15021, key = 1428576874, startOffset = 14676)
    @androidx.compose.runtime.q
    public final u4 c(float f10, float f11, float f12, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = 2;
        }
        float f13 = f10;
        if ((i11 & 2) != 0) {
            f11 = 8;
        }
        float f14 = f11;
        if ((i11 & 4) != 0) {
            f12 = 0;
        }
        float f15 = f12;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1428576874, i10, -1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:347)");
        }
        float f16 = 4;
        u4 u4VarB = b(f13, f14, f15, f16, f16, h0Var, (i10 & 14) | 27648 | (i10 & org.objectweb.asm.w.Y1) | (i10 & 896) | ((i10 << 6) & org.objectweb.asm.w.f117652d), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return u4VarB;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 d() {
        return f19367d;
    }

    public final float e() {
        return f19370g;
    }

    public final float f() {
        return f19371h;
    }

    public final float g() {
        return f19369f;
    }

    public final float h() {
        return f19368e;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 20102, key = -2091313033, startOffset = 19915)
    @qd.l
    @JvmName(name = "getOutlinedBorder")
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.l1 i(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2091313033, i10, -1, "androidx.compose.material.ButtonDefaults.<get-outlinedBorder> (Button.kt:473)");
        }
        androidx.compose.foundation.l1 l1VarA = androidx.compose.foundation.m1.a(f19373j, androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l1VarA;
    }

    public final float j() {
        return f19373j;
    }

    @qd.l
    public final androidx.compose.foundation.layout.g8 k() {
        return f19375l;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 18656, key = -2124406093, startOffset = 18129)
    @qd.l
    @androidx.compose.runtime.q
    public final s4 l(long j10, long j11, long j12, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jN = (i11 & 1) != 0 ? sc.f19294a.a(h0Var, 6).n() : j10;
        long j13 = (i11 & 2) != 0 ? sc.f19294a.a(h0Var, 6).j() : j11;
        long jW = (i11 & 4) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2124406093, i10, -1, "androidx.compose.material.ButtonDefaults.outlinedButtonColors (Button.kt:434)");
        }
        e7 e7Var = new e7(jN, j13, jN, jW, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e7Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 19576, key = 182742216, startOffset = 19064)
    @qd.l
    @androidx.compose.runtime.q
    public final s4 m(long j10, long j11, long j12, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j13;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32506n;
        } else {
            j13 = j10;
        }
        long j14 = (i11 & 2) != 0 ? sc.f19294a.a(h0Var, 6).j() : j11;
        long jW = (i11 & 4) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(182742216, i10, -1, "androidx.compose.material.ButtonDefaults.textButtonColors (Button.kt:456)");
        }
        e7 e7Var = new e7(j13, j14, j13, jW, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e7Var;
    }
}