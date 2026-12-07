package androidx.compose.material3;

import androidx.compose.foundation.layout.cc;
import androidx.compose.material3.qs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\u001c\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\u001f\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\"\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0011\u0010&\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010%R\u0011\u0010(\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0011\u0010,\u001a\u00020)8G¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/material3/y2;", "", "<init>", "()V", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/unit/i;", "width", "height", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "color", "", "c", "(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/graphics/j5;JLandroidx/compose/runtime/h0;II)V", "b", "F", "g", "()F", "Elevation", "m", "SheetPeekHeight", "d", "l", "SheetMaxWidth", "e", "j", "PositionalThreshold", "f", "n", "VelocityThreshold", "i", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "HiddenShape", "h", "ExpandedShape", "(Landroidx/compose/runtime/h0;I)J", "ContainerColor", "k", "ScrimColor", "Landroidx/compose/foundation/layout/qa;", "o", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "windowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/BottomSheetDefaults\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,548:1\n189#2:549\n1282#3,6:550\n113#4:556\n113#4:557\n113#4:558\n113#4:559\n*S KotlinDebug\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/BottomSheetDefaults\n*L\n417#1:549\n420#1:550,6\n394#1:556\n397#1:557\n404#1:558\n406#1:559\n*E\n"})
public final class y2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f29022c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f29024e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f29026g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final y2 f29020a = new y2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f29021b = c0.l2.f67450a.g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f29023d = 640;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f29025f = 125;

    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f29027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f29028b;

        a(float f10, float f11) {
            this.f29027a = f10;
            this.f29028b = f11;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1039573072, i10, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle.<anonymous> (SheetDefaults.kt:425)");
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.layout.u9.y(androidx.compose.ui.g0.O, this.f29027a, this.f29028b), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    static {
        float f10 = 56;
        f29022c = f10;
        f29024e = f10;
    }

    private y2() {
    }

    public static Unit a(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    private static final Unit d(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(y2 y2Var, androidx.compose.ui.g0 g0Var, float f10, float f11, androidx.compose.ui.graphics.j5 j5Var, long j10, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        y2Var.c(g0Var, f10, f11, j5Var, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(@qd.m androidx.compose.ui.g0 g0Var, float f10, float f11, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        float fE;
        int i13;
        float fD;
        androidx.compose.ui.graphics.j5 j5VarG;
        long jR;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final float f12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1364277227);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                fE = f10;
                i12 |= h0VarA0.R(fE) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    fD = f11;
                    i12 |= h0VarA0.R(fD) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j5VarG = j5Var;
                        int i16 = h0VarA0.M(j5VarG) ? 2048 : 1024;
                        i12 |= i16;
                    } else {
                        j5VarG = j5Var;
                    }
                    i12 |= i16;
                } else {
                    j5VarG = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jR = j10;
                        int i17 = h0VarA0.U(jR) ? 16384 : 8192;
                        i12 |= i17;
                    } else {
                        jR = j10;
                    }
                    i12 |= i17;
                } else {
                    jR = j10;
                }
                if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var3 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if (i15 != 0) {
                            fE = c0.l2.f67450a.e();
                        }
                        if (i13 != 0) {
                            fD = c0.l2.f67450a.d();
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                            j5VarG = qj.f26453a.d(h0VarA0, 6).g();
                        }
                        if ((i11 & 16) != 0) {
                            jR = r6.r(c0.l2.f67450a.c(), h0VarA0, 6);
                            i12 &= -57345;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        g0Var3 = g0Var2;
                    }
                    float f13 = fD;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1364277227, i12, -1, "androidx.compose.material3.BottomSheetDefaults.DragHandle (SheetDefaults.kt:415)");
                    }
                    final String strB = androidx.compose.material3.internal.m3.b(qs.b.f26519c, h0VarA0, 0);
                    androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(g0Var3, 0.0f, jx.f23991a, 1, null);
                    boolean zM = h0VarA0.M(strB);
                    Object objR0 = h0VarA0.r0();
                    if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new Function1() { // from class: androidx.compose.material3.w2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return y2.a(strB, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR0);
                    }
                    int i18 = i12 >> 6;
                    h0Var2 = h0VarA0;
                    t10.c(androidx.compose.ui.semantics.y.f(g0VarU, false, (Function1) objR0, 1, null), j5VarG, jR, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(-1039573072, true, new a(fE, f13), h0VarA0, 54), h0Var2, (i18 & org.objectweb.asm.w.Y1) | 12582912 | (i18 & 896), 120);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    f12 = f13;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    f12 = fD;
                }
                final float f14 = fE;
                final androidx.compose.ui.graphics.j5 j5Var2 = j5VarG;
                final long j11 = jR;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.x2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return y2.e(this.f28718a, g0Var3, f14, f12, j5Var2, j11, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            fD = f11;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            }
            final float f142 = fE;
            final androidx.compose.ui.graphics.j5 j5Var22 = j5VarG;
            final long j112 = jR;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        fE = f10;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        fD = f11;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
        }
        final float f1422 = fE;
        final androidx.compose.ui.graphics.j5 j5Var222 = j5VarG;
        final long j1122 = jR;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long f(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(433375448, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ContainerColor> (SheetDefaults.kt:383)");
        }
        long jR = r6.r(c0.l2.f67450a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final float g() {
        return f29021b;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getExpandedShape")
    public final androidx.compose.ui.graphics.j5 h(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1683783414, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ExpandedShape> (SheetDefaults.kt:379)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.l2.f67450a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getHiddenShape")
    public final androidx.compose.ui.graphics.j5 i(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1971658024, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-HiddenShape> (SheetDefaults.kt:375)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.l2.f67450a.f(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float j() {
        return f29024e;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getScrimColor")
    public final long k(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2040719176, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-ScrimColor> (SheetDefaults.kt:390)");
        }
        long jW = androidx.compose.ui.graphics.h2.w(r6.r(c0.f2.f67101a.a(), h0Var, 6), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jW;
    }

    public final float l() {
        return f29023d;
    }

    public final float m() {
        return f29022c;
    }

    public final float n() {
        return f29025f;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getWindowInsets")
    public final androidx.compose.foundation.layout.qa o(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-511309409, i10, -1, "androidx.compose.material3.BottomSheetDefaults.<get-windowInsets> (SheetDefaults.kt:401)");
        }
        androidx.compose.foundation.layout.qa qaVarA = androidx.compose.foundation.layout.jc.A(androidx.compose.foundation.layout.qa.f10358a, h0Var, 6);
        cc.a aVar = androidx.compose.foundation.layout.cc.f9823b;
        aVar.getClass();
        int iE = androidx.compose.foundation.layout.cc.e();
        aVar.getClass();
        androidx.compose.foundation.layout.qa qaVarK = androidx.compose.foundation.layout.ya.k(qaVarA, androidx.compose.foundation.layout.cc.k() | iE);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarK;
    }
}