package androidx.compose.material;

import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IconButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aP\u0010\u000b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a^\u0010\u0010\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/runtime/q;", "content", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "checked", "Lkotlin/Function1;", "onCheckedChange", "e", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "a", "F", "RippleRadius", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIconButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IconButton.kt\nandroidx/compose/material/IconButtonKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,127:1\n70#2:128\n68#2,8:129\n77#2:168\n70#2:169\n68#2,8:170\n77#2:209\n79#3,6:137\n86#3,3:152\n89#3,2:161\n93#3:167\n79#3,6:178\n86#3,3:193\n89#3,2:202\n93#3:208\n347#4,9:143\n356#4:163\n357#4,2:165\n347#4,9:184\n356#4:204\n357#4,2:206\n4206#5,6:155\n4206#5,6:196\n75#6:164\n75#6:205\n113#7:210\n*S KotlinDebug\n*F\n+ 1 IconButton.kt\nandroidx/compose/material/IconButtonKt\n*L\n62#1:128\n62#1:129,8\n62#1:168\n106#1:169\n106#1:170,8\n106#1:209\n62#1:137,6\n62#1:152,3\n62#1:161,2\n62#1:167\n106#1:178,6\n106#1:193,3\n106#1:202,2\n106#1:208\n62#1:143,9\n62#1:163\n62#1:165,2\n106#1:184,9\n106#1:204\n106#1:206,2\n62#1:155,6\n106#1:196,6\n75#1:164\n120#1:205\n126#1:210\n*E\n"})
public final class yb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19918a = 24;

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 3363, key = 1316660641, startOffset = 2509)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        float fB;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1316660641);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 3072) == 0) {
                        i12 |= h0VarA0.M(jVar) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 16384 : 8192;
                    }
                    if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z12 = z11;
                        jVar2 = jVar;
                    } else {
                        androidx.compose.ui.g0 g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        boolean z13 = i13 != 0 ? true : z11;
                        androidx.compose.foundation.interaction.j jVar3 = i14 != 0 ? null : jVar;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1316660641, i12, -1, "androidx.compose.material.IconButton (IconButton.kt:60)");
                        }
                        androidx.compose.ui.g0 g0VarH = ec.h(g0Var4);
                        androidx.compose.ui.semantics.n.f35988b.getClass();
                        androidx.compose.ui.g0 g0VarO = androidx.compose.foundation.a2.o(g0VarH, jVar3, jh.h(false, f19918a, 0L, 4, null), z13, null, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35989c), function0, 8, null);
                        androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarO);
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
                        Function2 function2A = n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                            o.a(iJ, h0VarA0, iJ, function2A);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                        if (z13) {
                            h0VarA0.N(-1874697310);
                            fB = ((Number) h0VarA0.f0(c7.c())).floatValue();
                        } else {
                            h0VarA0.N(-1874696477);
                            fB = a7.f16251a.b(h0VarA0, 6);
                        }
                        h0VarA0.J();
                        androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(fB)), function2, h0VarA0, ((i12 >> 9) & org.objectweb.asm.w.Y1) | androidx.compose.runtime.h6.f30453i);
                        h0VarA0.y();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        jVar2 = jVar3;
                        z12 = z13;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.wb
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return yb.d(function0, g0Var3, z12, jVar2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 3072;
                if ((i10 & 24576) == 0) {
                }
                if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c(function0, g0Var, z10, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0190  */
    @androidx.compose.runtime.internal.k0(endOffset = 5349, key = 1097147314, startOffset = 4398)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.runtime.o7 o7VarC0;
        float fB;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1097147314);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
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
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        z13 = z12;
                        jVar3 = jVar2;
                    } else {
                        g0Var3 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        boolean z14 = i13 != 0 ? true : z12;
                        androidx.compose.foundation.interaction.j jVar4 = i14 != 0 ? null : jVar2;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1097147314, i12, -1, "androidx.compose.material.IconToggleButton (IconButton.kt:104)");
                        }
                        androidx.compose.ui.g0 g0VarH = ec.h(g0Var3);
                        androidx.compose.ui.semantics.n.f35988b.getClass();
                        androidx.compose.ui.g0 g0VarC = androidx.compose.foundation.selection.j.c(g0VarH, z10, jVar4, jh.h(false, f19918a, 0L, 4, null), z14, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35990d), function1);
                        androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarC);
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
                        Function2 function2A = n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                            o.a(iJ, h0VarA0, iJ, function2A);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                        if (z14) {
                            h0VarA0.N(1952142323);
                            fB = ((Number) h0VarA0.f0(c7.c())).floatValue();
                        } else {
                            h0VarA0.N(1952143156);
                            fB = a7.f16251a.b(h0VarA0, 6);
                        }
                        h0VarA0.J();
                        androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(fB)), function2, h0VarA0, ((i12 >> 12) & org.objectweb.asm.w.Y1) | androidx.compose.runtime.h6.f30453i);
                        h0VarA0.y();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        jVar3 = jVar4;
                        z13 = z14;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.xb
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return yb.f(z10, function1, g0Var3, z13, jVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((196608 & i10) == 0) {
                }
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((196608 & i10) == 0) {
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((196608 & i10) == 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        e(z10, function1, g0Var, z11, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}