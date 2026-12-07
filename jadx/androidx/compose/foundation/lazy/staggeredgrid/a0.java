package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.f5;
import androidx.compose.foundation.gestures.q4;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.gestures.y2;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.foundation.lazy.layout.b2;
import androidx.compose.foundation.lazy.layout.c2;
import androidx.compose.foundation.o6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.platform.o1;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGrid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0090\u0001\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/foundation/lazy/staggeredgrid/a;", "slots", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "", "reverseLayout", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "userScrollEnabled", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/ui/unit/i;", "mainAxisSpacing", "crossAxisSpacing", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/staggeredgrid/o0;", "", "Lkotlin/ExtensionFunctionType;", "content", "b", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/lazy/staggeredgrid/a;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/y2;ZLandroidx/compose/foundation/f5;FFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;III)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGrid.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,125:1\n118#2:126\n118#2:127\n118#2:128\n615#3:129\n612#3,6:130\n1047#4,3:136\n1050#4,3:140\n613#5:139\n75#6:143\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGrid.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridKt\n*L\n48#1:126\n58#1:127\n60#1:128\n65#1:129\n65#1:130,6\n65#1:136,3\n65#1:140,3\n65#1:139\n66#1:143\n*E\n"})
public final class a0 {
    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    @androidx.compose.runtime.internal.k0(endOffset = 4993, key = -1904835166, startOffset = 1596)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(@qd.l final a1 a1Var, @qd.l final u3 u3Var, @qd.l final a aVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m g8 g8Var, boolean z10, @qd.m y2 y2Var, boolean z11, @qd.m final f5 f5Var, float f10, float f11, @qd.l final Function1<? super o0, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        g8 g8Var2;
        int i15;
        y2 y2VarA;
        int i16;
        boolean z12;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        final float f12;
        androidx.compose.runtime.h0 h0Var2;
        final y2 y2Var2;
        final androidx.compose.ui.g0 g0Var3;
        final g8 g8Var3;
        final boolean z13;
        final float f13;
        o7 o7VarC0;
        int i24;
        boolean z14;
        float f14;
        androidx.compose.ui.g0 g0Var4;
        int i25;
        y2 y2Var3;
        g8 g8Var4;
        boolean z15;
        float f15;
        u3 u3Var2;
        androidx.compose.ui.g0 g0VarB;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1904835166);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(a1Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= h0VarA0.T(u3Var.ordinal()) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i13 |= (i10 & 512) == 0 ? h0VarA0.M(aVar) : h0VarA0.t0(aVar) ? 256 : 128;
        }
        int i26 = i12 & 8;
        if (i26 != 0) {
            i13 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    g8Var2 = g8Var;
                    i13 |= h0VarA0.M(g8Var2) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.P(z10) ? 131072 : 65536;
                }
                if ((i10 & 1572864) == 0) {
                    y2VarA = y2Var;
                    i13 |= ((i12 & 64) == 0 && h0VarA0.M(y2VarA)) ? 1048576 : 524288;
                } else {
                    y2VarA = y2Var;
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                    i13 |= 12582912;
                    z12 = z11;
                } else {
                    z12 = z11;
                    if ((i10 & 12582912) == 0) {
                        i13 |= h0VarA0.P(z12) ? 8388608 : 4194304;
                    }
                }
                if ((i10 & 100663296) == 0) {
                    i13 |= h0VarA0.M(f5Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                i17 = i12 & 512;
                if (i17 == 0) {
                    if ((i10 & 805306368) == 0) {
                        i18 = i17;
                        i13 |= h0VarA0.R(f10) ? 536870912 : 268435456;
                    }
                    i19 = i12 & 1024;
                    if (i19 == 0) {
                        i21 = i11 | 6;
                        i20 = i19;
                    } else if ((i11 & 6) == 0) {
                        i20 = i19;
                        i21 = i11 | (h0VarA0.R(f11) ? 4 : 2);
                    } else {
                        i20 = i19;
                        i21 = i11;
                    }
                    if ((i11 & 48) == 0) {
                        i21 |= h0VarA0.t0(function1) ? 32 : 16;
                    }
                    i22 = i21;
                    i23 = i13;
                    if (h0VarA0.r((i23 & 306783379) == 306783378 || (i22 & 19) != 18, i23 & 1)) {
                        h0VarA0.E();
                        f12 = f11;
                        h0Var2 = h0VarA0;
                        y2Var2 = y2VarA;
                        g0Var3 = g0Var2;
                        g8Var3 = g8Var2;
                        z13 = z10;
                        f13 = f10;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i26 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            g8 g8VarF = i14 != 0 ? d8.f(0) : g8Var2;
                            boolean z16 = i15 != 0 ? false : z10;
                            if ((i12 & 64) != 0) {
                                y2VarA = q4.f8984a.a(h0VarA0, 6);
                                i24 = i23 & (-3670017);
                            } else {
                                i24 = i23;
                            }
                            z14 = i16 == 0 ? z12 : true;
                            f14 = i18 != 0 ? 0 : f10;
                            if (i20 != 0) {
                                g0Var4 = g0Var5;
                                y2Var3 = y2VarA;
                                g8Var4 = g8VarF;
                                f15 = 0;
                                i25 = i24;
                                z15 = z16;
                            } else {
                                g0Var4 = g0Var5;
                                i25 = i24;
                                y2Var3 = y2VarA;
                                g8Var4 = g8VarF;
                                z15 = z16;
                                f15 = f11;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i12 & 64) != 0) {
                                z15 = z10;
                                f14 = f10;
                                i25 = i23 & (-3670017);
                            } else {
                                z15 = z10;
                                f14 = f10;
                                i25 = i23;
                            }
                            y2Var3 = y2VarA;
                            z14 = z12;
                            g8Var4 = g8Var2;
                            f15 = f11;
                            g0Var4 = g0Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1904835166, i25, i22, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGrid (LazyStaggeredGrid.kt:62)");
                        }
                        int i27 = i25 & 14;
                        Function0<q> function0C = w.c(a1Var, function1, h0VarA0, (i22 & org.objectweb.asm.w.Y1) | i27);
                        Object objR0 = h0VarA0.r0();
                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                            h0VarA0.h0(objR0);
                        }
                        int i28 = i25 >> 6;
                        int i29 = i25 >> 12;
                        int i30 = i25;
                        float f16 = f14;
                        androidx.compose.foundation.lazy.layout.f1 f1VarF = i0.f(a1Var, function0C, g8Var4, z15, u3Var, f16, f15, (kotlinx.coroutines.r0) objR0, aVar, (f3) h0VarA0.f0(o1.r()), h0VarA0, (i28 & 7168) | (i28 & 896) | i27 | ((i25 << 9) & 57344) | (i29 & org.objectweb.asm.w.f117652d) | ((i22 << 18) & 3670016) | ((i25 << 18) & 234881024));
                        g8 g8Var5 = g8Var4;
                        float f17 = f15;
                        b2 b2VarA = t0.a(a1Var, z15, h0VarA0, (i29 & org.objectweb.asm.w.Y1) | i27);
                        if (z14) {
                            h0VarA0.N(-1834596342);
                            u3Var2 = u3Var;
                            g0VarB = androidx.compose.foundation.lazy.layout.w.b(androidx.compose.ui.g0.O, b.a(a1Var, h0VarA0, i27), a1Var.H(), z15, u3Var2);
                            h0VarA0.J();
                        } else {
                            u3Var2 = u3Var;
                            h0VarA0.N(-1834291488);
                            h0VarA0.J();
                            g0VarB = androidx.compose.ui.g0.O;
                        }
                        boolean z17 = z15;
                        boolean z18 = z14;
                        y2 y2Var4 = y2Var3;
                        androidx.compose.ui.g0 g0VarC = o6.c(c2.c(g0Var4.w3(a1Var.a0()).w3(a1Var.G()), function0C, b2VarA, u3Var2, z18, z17, h0VarA0, ((i30 << 6) & 7168) | ((i30 >> 9) & 57344) | (i30 & org.objectweb.asm.w.f117652d)).w3(g0VarB).w3(a1Var.M().j()), a1Var, u3Var, f5Var, z18, z17, y2Var4, a1Var.S(), null, 128, null);
                        z12 = z18;
                        androidx.compose.foundation.lazy.layout.e1.g(function0C, g0VarC, a1Var.X(), f1VarF, h0VarA0, 0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0Var2 = h0VarA0;
                        y2Var2 = y2Var4;
                        z13 = z17;
                        g0Var3 = g0Var4;
                        g8Var3 = g8Var5;
                        f13 = f16;
                        f12 = f17;
                    }
                    final boolean z19 = z12;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.z
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return a0.c(a1Var, u3Var, aVar, g0Var3, g8Var3, z13, y2Var2, z19, f5Var, f13, f12, function1, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= 805306368;
                i18 = i17;
                i19 = i12 & 1024;
                if (i19 == 0) {
                }
                if ((i11 & 48) == 0) {
                }
                i22 = i21;
                i23 = i13;
                if (h0VarA0.r((i23 & 306783379) == 306783378 || (i22 & 19) != 18, i23 & 1)) {
                }
                final boolean z192 = z12;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g8Var2 = g8Var;
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i17 = i12 & 512;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i12 & 1024;
            if (i19 == 0) {
            }
            if ((i11 & 48) == 0) {
            }
            i22 = i21;
            i23 = i13;
            if (h0VarA0.r((i23 & 306783379) == 306783378 || (i22 & 19) != 18, i23 & 1)) {
            }
            final boolean z1922 = z12;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        g8Var2 = g8Var;
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i17 = i12 & 512;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i12 & 1024;
        if (i19 == 0) {
        }
        if ((i11 & 48) == 0) {
        }
        i22 = i21;
        i23 = i13;
        if (h0VarA0.r((i23 & 306783379) == 306783378 || (i22 & 19) != 18, i23 & 1)) {
        }
        final boolean z19222 = z12;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(a1 a1Var, u3 u3Var, a aVar, androidx.compose.ui.g0 g0Var, g8 g8Var, boolean z10, y2 y2Var, boolean z11, f5 f5Var, float f10, float f11, Function1 function1, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        b(a1Var, u3Var, aVar, g0Var, g8Var, z10, y2Var, z11, f5Var, f10, f11, function1, h0Var, n6.a(i10 | 1), n6.a(i11), i12);
        return Unit.f107790a;
    }
}