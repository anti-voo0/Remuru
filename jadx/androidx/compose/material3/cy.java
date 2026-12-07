package androidx.compose.material3;

import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: ShortNavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\u001aT\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0081\u0001\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b2\u0013\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!\" \u0010(\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u001a\u0010.\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u001a\u00101\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-\"\u001a\u00104\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b3\u0010-\"\u001a\u00106\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b5\u0010-\"\u001a\u00108\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\b7\u0010-\"\u001a\u0010;\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010+\u001a\u0004\b:\u0010-\"\u001a\u0010>\u001a\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010+\u001a\u0004\b=\u0010-¨\u0006?"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/material3/vx;", "arrangement", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "e", "(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "", "selected", "onClick", "icon", "label", "enabled", "Landroidx/compose/material3/yo;", "iconPosition", "Landroidx/compose/material3/xo;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "f", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "", "itemsCount", "barWidth", "j", "(II)I", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material3/dy;", "a", "Landroidx/compose/runtime/g6;", "k", "()Landroidx/compose/runtime/g6;", "LocalShortNavigationBarOverride", "Landroidx/compose/ui/unit/i;", "b", "F", "r", "()F", "TopIconItemVerticalPadding", "c", "q", "TopIconIndicatorVerticalPadding", "d", "o", "TopIconIndicatorHorizontalPadding", "m", "StartIconIndicatorVerticalPadding", "p", "TopIconIndicatorToLabelPadding", "g", "l", "StartIconIndicatorHorizontalPadding", "h", "n", "StartIconToLabelPadding", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/ShortNavigationBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,541:1\n75#2:542\n1282#3,6:543\n52#4,9:549\n52#4,9:558\n52#4,9:567\n113#5:576\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/ShortNavigationBarKt\n*L\n103#1:542\n222#1:543,6\n524#1:549,9\n528#1:558,9\n532#1:567,9\n535#1:576\n*E\n"})
public final class cy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<dy> f21257a = androidx.compose.runtime.y0.l(null, new ay(), 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f21258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f21259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f21260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f21261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f21262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f21263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f21264h;

    static {
        c0.l1 l1Var = c0.l1.f67444a;
        f21258b = l1Var.c();
        float f10 = 2;
        f21259c = (l1Var.a() - l1Var.d()) / f10;
        f21260d = (l1Var.b() - l1Var.d()) / f10;
        c0.j1 j1Var = c0.j1.f67351a;
        f21261e = (j1Var.a() - j1Var.d()) / f10;
        f21262f = 4;
        f21263g = j1Var.b();
        f21264h = c0.k1.f67383a.f();
    }

    public static dy a() {
        return ic.f22919a;
    }

    private static final dy d() {
        return ic.f22919a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m androidx.compose.foundation.layout.qa qaVar, int i10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        long jB;
        long jC;
        androidx.compose.foundation.layout.qa qaVarD;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final androidx.compose.foundation.layout.qa qaVar2;
        final int i15;
        androidx.compose.runtime.o7 o7VarC0;
        int iA;
        long j14;
        androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(552087412);
        int i16 = i12 & 1;
        if (i16 != 0) {
            i13 = i11 | 6;
            g0Var2 = g0Var;
        } else if ((i11 & 6) == 0) {
            g0Var2 = g0Var;
            i13 = (h0VarA0.M(g0Var2) ? 4 : 2) | i11;
        } else {
            g0Var2 = g0Var;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            if ((i12 & 2) == 0) {
                jB = j10;
                int i17 = h0VarA0.U(jB) ? 32 : 16;
                i13 |= i17;
            } else {
                jB = j10;
            }
            i13 |= i17;
        } else {
            jB = j10;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i12 & 4) == 0) {
                jC = j11;
                int i18 = h0VarA0.U(jC) ? 256 : 128;
                i13 |= i18;
            } else {
                jC = j11;
            }
            i13 |= i18;
        } else {
            jC = j11;
        }
        if ((i11 & 3072) == 0) {
            if ((i12 & 8) == 0) {
                qaVarD = qaVar;
                int i19 = h0VarA0.M(qaVarD) ? 2048 : 1024;
                i13 |= i19;
            } else {
                qaVarD = qaVar;
            }
            i13 |= i19;
        } else {
            qaVarD = qaVar;
        }
        if ((i11 & 24576) == 0) {
            if ((i12 & 16) == 0) {
                i14 = i10;
                int i20 = h0VarA0.T(i14) ? 16384 : 8192;
                i13 |= i20;
            } else {
                i14 = i10;
            }
            i13 |= i20;
        } else {
            i14 = i10;
        }
        if ((i12 & 32) == 0) {
            if ((i11 & n.c.f61245m) == 0) {
                function22 = function2;
                i13 |= h0VarA0.t0(function22) ? 131072 : 65536;
            }
            if (h0VarA0.r((74899 & i13) == 74898, i13 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
                j12 = jB;
                j13 = jC;
                qaVar2 = qaVarD;
                i15 = i14;
            } else {
                h0VarA0.u0();
                if ((i11 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var4 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i12 & 2) != 0) {
                        jB = wx.f28685a.b(h0VarA0, 6);
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        jC = wx.f28685a.c(h0VarA0, 6);
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                        qaVarD = wx.f28685a.d(h0VarA0, 6);
                    }
                    if ((i12 & 16) != 0) {
                        i13 &= -57345;
                        g0Var3 = g0Var4;
                        iA = wx.f28685a.a();
                        j14 = jC;
                        qaVar3 = qaVarD;
                        long j15 = jB;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(552087412, i13, -1, "androidx.compose.material3.ShortNavigationBar (ShortNavigationBar.kt:101)");
                        }
                        ((dy) h0VarA0.f0(f21257a)).a(new ey(g0Var3, j15, j14, qaVar3, iA, function22, null), h0VarA0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        j12 = j15;
                        j13 = j14;
                        qaVar2 = qaVar3;
                        i15 = iA;
                    } else {
                        g0Var3 = g0Var4;
                    }
                } else {
                    h0VarA0.E();
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                    }
                    if ((i12 & 16) != 0) {
                        i13 &= -57345;
                    }
                    g0Var3 = g0Var2;
                }
                j14 = jC;
                qaVar3 = qaVarD;
                iA = i14;
                long j152 = jB;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                ((dy) h0VarA0.f0(f21257a)).a(new ey(g0Var3, j152, j14, qaVar3, iA, function22, null), h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                }
                j12 = j152;
                j13 = j14;
                qaVar2 = qaVar3;
                i15 = iA;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var5 = g0Var3;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.yx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return cy.h(g0Var5, j12, j13, qaVar2, i15, function2, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= n.c.f61245m;
        function22 = function2;
        if (h0VarA0.r((74899 & i13) == 74898, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f4  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, int i10, @qd.m xo xoVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        boolean z12;
        int i13;
        Function0<Unit> function02;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z13;
        int i15;
        int i16;
        xo xoVarA;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z14;
        final int i20;
        final xo xoVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i21;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.ui.g0 g0Var3;
        boolean z15;
        xo xoVar3;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1164996656);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i11 & 6) == 0) {
                i13 = (h0VarA0.P(z12) ? 4 : 2) | i11;
            } else {
                i13 = i11;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                i13 |= h0VarA0.t0(function23) ? 256 : 128;
            }
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
            function24 = function22;
        } else {
            function24 = function22;
            if ((i11 & 3072) == 0) {
                i13 |= h0VarA0.t0(function24) ? 2048 : 1024;
            }
        }
        int i22 = i12 & 16;
        if (i22 != 0) {
            i13 |= 24576;
        } else {
            if ((i11 & 24576) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
            }
            i14 = i12 & 32;
            if (i14 == 0) {
                i13 |= n.c.f61245m;
            } else {
                if ((196608 & i11) == 0) {
                    z13 = z11;
                    i13 |= h0VarA0.P(z13) ? 131072 : 65536;
                }
                i15 = i12 & 64;
                if (i15 != 0) {
                    i13 |= 1572864;
                } else {
                    if ((1572864 & i11) == 0) {
                        i16 = i10;
                        i13 |= h0VarA0.T(i16) ? 1048576 : 524288;
                    }
                    if ((12582912 & i11) != 0) {
                        if ((i12 & 128) == 0) {
                            xoVarA = xoVar;
                            int i23 = h0VarA0.M(xoVarA) ? 8388608 : 4194304;
                            i13 |= i23;
                        } else {
                            xoVarA = xoVar;
                        }
                        i13 |= i23;
                    } else {
                        xoVarA = xoVar;
                    }
                    i17 = i12 & 256;
                    if (i17 != 0) {
                        if ((i11 & 100663296) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i19 = i13;
                        if (h0VarA0.r((i13 & 38347923) != 38347922, i19 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                if (i22 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i14 != 0) {
                                    z13 = true;
                                }
                                if (i15 != 0) {
                                    yo.f29214b.getClass();
                                    i16 = yo.f29215c;
                                }
                                if ((i12 & 128) != 0) {
                                    i21 = i19 & (-29360129);
                                    xoVarA = xx.f28988a.a(h0VarA0, 6);
                                } else {
                                    i21 = i19;
                                }
                                jVar3 = i18 != 0 ? null : jVar;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 128) != 0) {
                                    i21 = i19 & (-29360129);
                                    g0Var3 = g0Var2;
                                    z15 = z13;
                                    xoVar3 = xoVarA;
                                    jVar3 = jVar;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1164996656, i21, -1, "androidx.compose.material3.ShortNavigationBarItem (ShortNavigationBar.kt:219)");
                                    }
                                    if (jVar3 != null) {
                                        h0VarA0.N(1215858123);
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        h0VarA0.J();
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    } else {
                                        h0VarA0.N(1424693900);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    yo.f29214b.getClass();
                                    boolean z16 = i16 == yo.f29215c;
                                    float f10 = !z16 ? f21260d : f21263g;
                                    float f11 = !z16 ? f21259c : f21261e;
                                    c0.k1 k1Var = c0.k1.f67383a;
                                    int i24 = i21 >> 6;
                                    h0Var2 = h0VarA0;
                                    int i25 = i16;
                                    sp.K(z12, function02, function23, ma0.e(k1Var.l(), h0VarA0, 6), dx.i(k1Var.g(), h0VarA0, 6), c0.l1.f67444a.b(), f10, f11, f21262f, f21264h, f21258b, xoVar3, g0Var3, z15, function24, i25, jVar4, h0Var2, (i21 & 14) | 906166272 | (i21 & org.objectweb.asm.w.Y1) | (i21 & 896), 6 | ((i21 >> 18) & org.objectweb.asm.w.Y1) | (i24 & 896) | (i24 & 7168) | ((i21 << 3) & 57344) | ((i21 >> 3) & org.objectweb.asm.w.f117652d));
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    jVar2 = jVar3;
                                    xoVar2 = xoVar3;
                                    g0Var2 = g0Var3;
                                    z14 = z15;
                                    i20 = i25;
                                } else {
                                    jVar3 = jVar;
                                    i21 = i19;
                                }
                            }
                            g0Var3 = g0Var2;
                            z15 = z13;
                            xoVar3 = xoVarA;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            if (jVar3 != null) {
                            }
                            yo.f29214b.getClass();
                            if (i16 == yo.f29215c) {
                            }
                            if (!z16) {
                            }
                            float f112 = !z16 ? f21259c : f21261e;
                            c0.k1 k1Var2 = c0.k1.f67383a;
                            int i242 = i21 >> 6;
                            h0Var2 = h0VarA0;
                            int i252 = i16;
                            sp.K(z12, function02, function23, ma0.e(k1Var2.l(), h0VarA0, 6), dx.i(k1Var2.g(), h0VarA0, 6), c0.l1.f67444a.b(), f10, f112, f21262f, f21264h, f21258b, xoVar3, g0Var3, z15, function24, i252, jVar4, h0Var2, (i21 & 14) | 906166272 | (i21 & org.objectweb.asm.w.Y1) | (i21 & 896), 6 | ((i21 >> 18) & org.objectweb.asm.w.Y1) | (i242 & 896) | (i242 & 7168) | ((i21 << 3) & 57344) | ((i21 >> 3) & org.objectweb.asm.w.f117652d));
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            jVar2 = jVar3;
                            xoVar2 = xoVar3;
                            g0Var2 = g0Var3;
                            z14 = z15;
                            i20 = i252;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            z14 = z13;
                            i20 = i16;
                            xoVar2 = xoVarA;
                            jVar2 = jVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.zx
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return cy.g(z10, function0, function2, function22, g0Var2, z14, i20, xoVar2, jVar2, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 100663296;
                    i18 = i17;
                    i19 = i13;
                    if (h0VarA0.r((i13 & 38347923) != 38347922, i19 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i16 = i10;
                if ((12582912 & i11) != 0) {
                }
                i17 = i12 & 256;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i13;
                if (h0VarA0.r((i13 & 38347923) != 38347922, i19 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z11;
            i15 = i12 & 64;
            if (i15 != 0) {
            }
            i16 = i10;
            if ((12582912 & i11) != 0) {
            }
            i17 = i12 & 256;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i13;
            if (h0VarA0.r((i13 & 38347923) != 38347922, i19 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        z13 = z11;
        i15 = i12 & 64;
        if (i15 != 0) {
        }
        i16 = i10;
        if ((12582912 & i11) != 0) {
        }
        i17 = i12 & 256;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i13;
        if (h0VarA0.r((i13 & 38347923) != 38347922, i19 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(boolean z10, Function0 function0, Function2 function2, Function2 function22, androidx.compose.ui.g0 g0Var, boolean z11, int i10, xo xoVar, androidx.compose.foundation.interaction.j jVar, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        f(z10, function0, function2, function22, g0Var, z11, i10, xoVar, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.foundation.layout.qa qaVar, int i10, Function2 function2, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        e(g0Var, j10, j11, qaVar, i10, function2, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(int i10, int i11) {
        if (i10 > 6) {
            return 0;
        }
        return MathKt.L0((((100 - ((i10 + 3) * 10)) / 2.0f) / 100) * i11);
    }

    @qd.l
    public static final androidx.compose.runtime.g6<dy> k() {
        return f21257a;
    }

    public static final float l() {
        return f21263g;
    }

    public static final float m() {
        return f21261e;
    }

    public static final float n() {
        return f21264h;
    }

    public static final float o() {
        return f21260d;
    }

    public static final float p() {
        return f21262f;
    }

    public static final float q() {
        return f21259c;
    }

    public static final float r() {
        return f21258b;
    }
}