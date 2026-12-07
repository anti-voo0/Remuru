package u9;

import androidx.compose.foundation.a2;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.q0;
import androidx.compose.material3.q50;
import androidx.compose.material3.qj;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.v4;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GradientButton.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aa\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "text", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Landroidx/compose/ui/graphics/h2;", "startColor", "endColor", "textColor", "Landroidx/compose/ui/unit/i;", "cornerRadius", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZJJJFLandroidx/compose/runtime/h0;II)V", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGradientButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GradientButton.kt\ncom/sand/airdroidkid/common/ui/chatui/component/GradientButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,59:1\n118#2:60\n118#2:61\n1047#3,6:62\n70#4:68\n68#4,8:69\n77#4:102\n81#5,6:77\n88#5,6:92\n96#5:101\n402#6,9:83\n411#6,3:98\n*S KotlinDebug\n*F\n+ 1 GradientButton.kt\ncom/sand/airdroidkid/common/ui/chatui/component/GradientButtonKt\n*L\n30#1:60\n36#1:61\n41#1:62,6\n34#1:68\n34#1:69,8\n34#1:102\n34#1:77,6\n34#1:92,6\n34#1:101\n34#1:83,9\n34#1:98,3\n*E\n"})
public final class f {
    public static Unit a(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0106  */
    @k0(endOffset = 1896, key = -857879306, startOffset = 812)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@qd.l final String text, @qd.l final Function0<Unit> onClick, @qd.m g0 g0Var, boolean z10, long j10, long j11, long j12, float f10, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        boolean z11;
        int i14;
        long j13;
        int i15;
        long j14;
        int i16;
        int i17;
        long jN0;
        int i18;
        h0 h0Var2;
        final long j15;
        final long j16;
        final g0 g0Var2;
        final boolean z12;
        final long j17;
        final float f11;
        o7 o7VarC0;
        g0 g0Var3;
        long j18;
        float f12;
        long j19;
        long j20;
        Intrinsics.p(text, "text");
        Intrinsics.p(onClick, "onClick");
        h0 h0VarA0 = h0Var.a0(-857879306);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(text) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(onClick) ? 32 : 16;
        }
        int i19 = i11 & 4;
        if (i19 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        j13 = j10;
                        i12 |= h0VarA0.U(j13) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                        j14 = j11;
                    } else {
                        j14 = j11;
                        if ((i10 & n.c.f61245m) == 0) {
                            i12 |= h0VarA0.U(j14) ? 131072 : 65536;
                        }
                    }
                    if ((i10 & 1572864) != 0) {
                        int i20 = i12;
                        if ((i11 & 64) == 0) {
                            i17 = i19;
                            jN0 = j12;
                            int i21 = h0VarA0.U(jN0) ? 1048576 : 524288;
                            i16 = i20 | i21;
                        } else {
                            i17 = i19;
                            jN0 = j12;
                        }
                        i16 = i20 | i21;
                    } else {
                        i16 = i12;
                        i17 = i19;
                        jN0 = j12;
                    }
                    i18 = i11 & 128;
                    if (i18 == 0) {
                        i16 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i16 |= h0VarA0.R(f10) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i16 & 4793491) == 4793490, i16 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        j15 = jN0;
                        j16 = j14;
                        g0Var2 = g0Var;
                        z12 = z11;
                        j17 = j13;
                        f11 = f10;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var3 = i17 != 0 ? g0.O : g0Var;
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if (i14 != 0) {
                                h2.f32494b.getClass();
                                j18 = h2.f32506n;
                            } else {
                                j18 = j13;
                            }
                            if (i15 != 0) {
                                h2.f32494b.getClass();
                                j14 = h2.f32506n;
                            }
                            if ((i11 & 64) != 0) {
                                jN0 = qj.f26453a.a(h0VarA0, qj.f26454b).n0();
                                i16 &= -3670017;
                            }
                            f12 = i18 != 0 ? 10 : f10;
                            j19 = j14;
                            j20 = j18;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 64) != 0) {
                                i16 &= -3670017;
                            }
                            g0Var3 = g0Var;
                            f12 = f10;
                            j19 = j14;
                            j20 = j13;
                        }
                        int i22 = i16;
                        h0VarA0.i0();
                        if (j0.G()) {
                            j0.Q(-857879306, i22, -1, "com.sand.airdroidkid.common.ui.chatui.component.GradientButton (GradientButton.kt:30)");
                        }
                        g0 g0VarB = androidx.compose.foundation.y.b(androidx.compose.ui.draw.l.a(u9.i(g0Var3, 42), androidx.compose.foundation.shape.o.h(f12)), x1.a.h(x1.f33459c, CollectionsKt.Q(h2.n(j20), h2.n(j19)), 0L, 0L, 0, 14, null), null, 0.0f, 6, null);
                        boolean z13 = (i22 & 112) == 32;
                        Object objR0 = h0VarA0.r0();
                        if (z13 || objR0 == h0.f30440a.a()) {
                            objR0 = new Function0() { // from class: u9.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    onClick.invoke();
                                    return Unit.f107790a;
                                }
                            };
                            h0VarA0.h0(objR0);
                        }
                        boolean z14 = z11;
                        g0 g0VarS = a2.s(g0VarB, z14, null, null, null, (Function0) objR0, 14, null);
                        f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                        z0 z0VarU = h0VarA0.u();
                        g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarS);
                        g.a aVar = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                        if (h0VarA0.b0() == null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B);
                        } else {
                            h0VarA0.v();
                        }
                        androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        q9.o(h0VarA0, g0VarN, q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                        if (z14) {
                            h0VarA0.N(2127067430);
                        } else {
                            h0VarA0.N(2128562808);
                            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.d(u9.f(g0.O, 0.0f, 1, null), h2.w(qj.f26453a.a(h0VarA0, qj.f26454b).V0(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), h0VarA0, 0);
                        }
                        h0VarA0.J();
                        v4 v4VarG = qj.f26453a.e(h0VarA0, qj.f26454b).G();
                        v0.f36556b.getClass();
                        v4 v4VarM = v4.m(v4VarG, 0L, 0L, v0.f36571q, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null);
                        int i23 = (i22 & 14) | ((i22 >> 12) & 896);
                        h0Var2 = h0VarA0;
                        long j21 = jN0;
                        g0 g0Var4 = g0Var3;
                        q50.t(text, null, j21, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, v4VarM, h0Var2, i23, 0, 131066);
                        h0Var2.y();
                        if (j0.G()) {
                            j0.P();
                        }
                        j15 = j21;
                        j17 = j20;
                        j16 = j19;
                        f11 = f12;
                        z12 = z14;
                        g0Var2 = g0Var4;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: u9.e
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return f.e(text, onClick, g0Var2, z12, j17, j16, j15, f11, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                j13 = j10;
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                if ((i10 & 1572864) != 0) {
                }
                i18 = i11 & 128;
                if (i18 == 0) {
                }
                if (h0VarA0.r((i16 & 4793491) == 4793490, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            j13 = j10;
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            if ((i10 & 1572864) != 0) {
            }
            i18 = i11 & 128;
            if (i18 == 0) {
            }
            if (h0VarA0.r((i16 & 4793491) == 4793490, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        j13 = j10;
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        i18 = i11 & 128;
        if (i18 == 0) {
        }
        if (h0VarA0.r((i16 & 4793491) == 4793490, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final Unit d(Function0 function0) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, Function0 function0, g0 g0Var, boolean z10, long j10, long j11, long j12, float f10, int i10, int i11, h0 h0Var, int i12) {
        c(str, function0, g0Var, z10, j10, j11, j12, f10, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}