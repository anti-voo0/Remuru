package androidx.compose.material3;

import androidx.compose.ui.e;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001an\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0015\b\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\b\b2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aT\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\b\b2\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001b\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u001a\u0010\u001e\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a\"\u0014\u0010\u001f\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018\"\u0014\u0010!\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0018\"\u0014\u0010\"\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018\"\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "thumbContent", "enabled", "Landroidx/compose/material3/o20;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "c", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/interaction/h;", "Landroidx/compose/ui/graphics/j5;", "thumbShape", "e", "(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/unit/i;", "a", "F", "k", "()F", "ThumbDiameter", "b", "l", "UncheckedThumbDiameter", "SwitchWidth", "d", "SwitchHeight", "ThumbPadding", "Landroidx/compose/animation/core/m2;", "", "f", "Landroidx/compose/animation/core/m2;", "SnapSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,631:1\n1282#2,6:632\n70#3:638\n67#3,9:639\n70#3:676\n68#3,8:677\n77#3:715\n77#3:719\n79#4,6:648\n86#4,3:663\n89#4,2:672\n79#4,6:685\n86#4,3:700\n89#4,2:709\n93#4:714\n93#4:718\n347#5,9:654\n356#5:674\n347#5,9:691\n356#5,3:711\n357#5,2:716\n4206#6,6:666\n4206#6,6:703\n60#7:675\n52#7,9:720\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchKt\n*L\n101#1:632,6\n149#1:638\n149#1:639,9\n154#1:676\n154#1:677,8\n154#1:715\n149#1:719\n149#1:648,6\n149#1:663,3\n149#1:672,2\n154#1:685,6\n154#1:700,3\n154#1:709,2\n154#1:714\n149#1:718\n149#1:654,9\n149#1:674\n154#1:691,9\n154#1:711,3\n149#1:716,2\n149#1:666,6\n154#1:703,6\n168#1:675\n629#1:720,9\n*E\n"})
public final class s20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f26944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f26945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f26946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f26947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f26948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.m2<Float> f26949f;

    static {
        c0.y2 y2Var = c0.y2.f68405a;
        float fX = y2Var.x();
        f26944a = fX;
        f26945b = y2Var.T();
        f26946c = y2Var.M();
        float fJ = y2Var.J();
        f26947d = fJ;
        f26948e = (fJ - fX) / 2;
        f26949f = new androidx.compose.animation.core.m2<>(0, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e5  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final boolean z10, @qd.m final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z11, @qd.m o20 o20Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z12;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        int i14;
        boolean z13;
        o20 o20VarA;
        int i15;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final boolean z14;
        final o20 o20Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        int i16;
        boolean z15;
        o20 o20Var3;
        androidx.compose.foundation.interaction.j jVar4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.interaction.j jVar5;
        Object obj;
        boolean z16;
        boolean z17;
        androidx.compose.ui.g0 g0VarC;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-263339167);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z12 = z10;
        } else if ((i10 & 6) == 0) {
            z12 = z10;
            i12 = (h0VarA0.P(z12) ? 4 : 2) | i10;
        } else {
            z12 = z10;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    function22 = function2;
                    i12 |= h0VarA0.t0(function22) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        z13 = z11;
                        i12 |= h0VarA0.P(z13) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            o20VarA = o20Var;
                            int i18 = h0VarA0.M(o20VarA) ? 131072 : 65536;
                            i12 |= i18;
                        } else {
                            o20VarA = o20Var;
                        }
                        i12 |= i18;
                    } else {
                        o20VarA = o20Var;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            jVar2 = jVar;
                            i12 |= h0VarA0.M(jVar2) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    function22 = null;
                                }
                                if (i14 != 0) {
                                    z13 = true;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                    o20VarA = p20.f25792a.a(h0VarA0, 6);
                                }
                                if (i15 != 0) {
                                    i16 = i12;
                                    jVar4 = null;
                                    z15 = z13;
                                    o20Var3 = o20VarA;
                                } else {
                                    i16 = i12;
                                    z15 = z13;
                                    o20Var3 = o20VarA;
                                    jVar4 = jVar2;
                                }
                                function24 = function22;
                                g0Var4 = g0Var5;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                i16 = i12;
                                z15 = z13;
                                o20Var3 = o20VarA;
                                jVar4 = jVar2;
                                function24 = function22;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-263339167, i16, -1, "androidx.compose.material3.Switch (Switch.kt:98)");
                            }
                            if (jVar4 == null) {
                                h0VarA0.N(1768604058);
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = androidx.compose.foundation.interaction.i.a();
                                    h0VarA0.h0(objR0);
                                }
                                h0VarA0.J();
                                jVar5 = (androidx.compose.foundation.interaction.j) objR0;
                            } else {
                                h0VarA0.N(334145757);
                                h0VarA0.J();
                                jVar5 = jVar4;
                            }
                            if (function1 != null) {
                                androidx.compose.ui.g0 g0VarJ = xi.j(androidx.compose.ui.g0.O);
                                androidx.compose.ui.semantics.n.f35988b.getClass();
                                obj = null;
                                z16 = z15;
                                z17 = false;
                                g0VarC = androidx.compose.foundation.selection.j.c(g0VarJ, z12, jVar5, null, z16, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35991e), function1);
                            } else {
                                obj = null;
                                z16 = z15;
                                z17 = false;
                                g0VarC = androidx.compose.ui.g0.O;
                            }
                            int i19 = i16 << 3;
                            int i20 = i16 >> 6;
                            h0Var2 = h0VarA0;
                            androidx.compose.ui.g0 g0Var6 = g0Var4;
                            e(androidx.compose.foundation.layout.u9.q(androidx.compose.foundation.layout.u9.H(g0Var4.w3(g0VarC), androidx.compose.ui.e.f31990a.i(), z17, 2, obj), f26946c, f26947d), z10, z16, o20Var3, function24, jVar5, dx.i(c0.y2.f68405a.n(), h0VarA0, 6), h0Var2, (i19 & org.objectweb.asm.w.Y1) | (i20 & 896) | (i20 & 7168) | (i19 & 57344));
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var6;
                            z14 = z16;
                            o20Var2 = o20Var3;
                            function23 = function24;
                            jVar3 = jVar4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            function23 = function22;
                            z14 = z13;
                            o20Var2 = o20VarA;
                            jVar3 = jVar2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.q20
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return s20.d(z10, function1, g0Var3, function23, z14, o20Var2, jVar3, i10, i11, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    jVar2 = jVar;
                    if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z13 = z11;
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                jVar2 = jVar;
                if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function22 = function2;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            z13 = z11;
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            jVar2 = jVar;
            if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        function22 = function2;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        z13 = z11;
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        jVar2 = jVar;
        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, Function2 function2, boolean z11, o20 o20Var, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c(z10, function1, g0Var, function2, z11, o20Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void e(final androidx.compose.ui.g0 g0Var, final boolean z10, final boolean z11, final o20 o20Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.foundation.interaction.h hVar, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.graphics.j5 j5Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-670917213);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(o20Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(hVar) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 1048576 : 524288;
        }
        if (h0VarA0.r((599187 & i11) != 599186, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-670917213, i11, -1, "androidx.compose.material3.SwitchImpl (Switch.kt:143)");
            }
            long jV = o20Var.v(z11, z10);
            long jU = o20Var.u(z11, z10);
            c0.y2 y2Var = c0.y2.f68405a;
            androidx.compose.ui.graphics.j5 j5VarI = dx.i(y2Var.L(), h0VarA0, 6);
            androidx.compose.ui.g0 g0VarC = androidx.compose.foundation.y.c(androidx.compose.foundation.c1.i(g0Var, y2Var.K(), o20Var.a(z11, z10), j5VarI), jV, j5VarI);
            e.a aVar = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            j5Var2 = j5Var;
            androidx.compose.ui.g0 g0VarC2 = androidx.compose.foundation.y.c(androidx.compose.foundation.a4.e(androidx.compose.foundation.layout.i0.f10045a.c(androidx.compose.ui.g0.O, aVar.o()).w3(new r50(hVar, z10, jm.b(c0.h1.FastSpatial, h0VarA0, 6))), hVar, ht.e(false, y2Var.I() / 2, 0L, 4, null)), jU, j5Var2);
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar.i(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarC2);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B2);
            } else {
                h0VarA0.v();
            }
            Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
            if (function2 != null) {
                h0VarA0.N(1235836927);
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(o20Var.t(z11, z10))), function2, h0VarA0, androidx.compose.runtime.h6.f30453i | ((i11 >> 9) & org.objectweb.asm.w.Y1));
                h0VarA0.J();
            } else {
                h0VarA0.N(1236071411);
                h0VarA0.J();
            }
            if (h.a(h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            j5Var2 = j5Var;
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final androidx.compose.ui.graphics.j5 j5Var3 = j5Var2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.r20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return s20.f(g0Var, z10, z11, o20Var, function2, hVar, j5Var3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, o20 o20Var, Function2 function2, androidx.compose.foundation.interaction.h hVar, androidx.compose.ui.graphics.j5 j5Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        e(g0Var, z10, z11, o20Var, function2, hVar, j5Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final float k() {
        return f26944a;
    }

    public static final float l() {
        return f26945b;
    }
}