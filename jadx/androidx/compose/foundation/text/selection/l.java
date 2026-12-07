package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.c9;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.u9;
import androidx.compose.foundation.layout.x9;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.drawscope.a;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidSelectionHandles.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0015\u001a\u00020\u000b*\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u001a\u001a\u00020\u0019*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a2\u0010!\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0002\b\u001fH\u0001¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/foundation/text/selection/a0;", "offsetProvider", "", "isStartHandle", "Landroidx/compose/ui/text/style/k;", "direction", "handlesCrossed", "Landroidx/compose/ui/unit/m;", "minTouchTargetSize", "", "lineHeight", "Landroidx/compose/ui/g0;", "modifier", "", "n", "(Landroidx/compose/foundation/text/selection/a0;ZLandroidx/compose/ui/text/style/k;ZJFLandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function0;", "iconVisible", "isLeft", "o", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V", "x", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Z)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/draw/k;", "radius", "Landroidx/compose/ui/graphics/l3;", "w", "(Landroidx/compose/ui/draw/k;F)Landroidx/compose/ui/graphics/l3;", "positionProvider", "Landroidx/compose/ui/e;", "handleReferencePoint", "Landroidx/compose/runtime/q;", "content", "l", "(Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidSelectionHandles.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 11 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 12 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,231:1\n1047#2,6:232\n1047#2,6:268\n1047#2,6:309\n1047#2,6:319\n1047#2,6:349\n75#3:238\n75#3:348\n33#4:239\n33#4:252\n53#5,3:240\n53#5,3:253\n53#5,3:257\n60#5:346\n536#6,9:243\n545#6,8:260\n30#7:256\n273#7:274\n273#7:275\n273#7:276\n368#8:277\n99#9:278\n97#9,8:279\n106#9:318\n81#10,6:287\n88#10,6:302\n96#10:317\n402#11,9:293\n411#11:308\n412#11,2:315\n167#12,6:325\n249#12,14:331\n57#13:345\n23#14:347\n*S KotlinDebug\n*F\n+ 1 AndroidSelectionHandles.android.kt\nandroidx/compose/foundation/text/selection/AndroidSelectionHandles_androidKt\n*L\n72#1:232,6\n222#1:268,6\n107#1:309,6\n114#1:319,6\n131#1:349,6\n84#1:238\n130#1:348\n201#1:239\n208#1:252\n201#1:240,3\n208#1:253,3\n210#1:257,3\n132#1:346\n197#1:243,9\n197#1:260,8\n210#1:256\n79#1:274\n107#1:275\n114#1:276\n87#1:277\n97#1:278\n97#1:279,8\n97#1:318\n97#1:287,6\n97#1:302,6\n97#1:317\n97#1:293,9\n97#1:308\n97#1:315,2\n140#1:325,6\n140#1:331,14\n132#1:345\n132#1:347\n*E\n"})
public final class l {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Function0 function0, boolean z10, androidx.compose.ui.graphics.l3 l3Var, androidx.compose.ui.graphics.i2 i2Var, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return Unit.f107790a;
        }
        if (z10) {
            long jD0 = cVar.d0();
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().g(-1.0f, 1.0f, jD0);
                androidx.compose.ui.graphics.drawscope.f.B3(cVar, l3Var, 0L, 0.0f, null, i2Var, 0, 46, null);
            } finally {
                androidx.compose.animation.f1.a(dVarJ5, jE);
            }
        } else {
            androidx.compose.ui.graphics.drawscope.f.B3(cVar, l3Var, 0L, 0.0f, null, i2Var, 0, 46, null);
        }
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9196, key = -1090171650, startOffset = 8691)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void l(@qd.l final a0 a0Var, @qd.l final androidx.compose.ui.e eVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1090171650);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? h0VarA0.M(a0Var) : h0VarA0.t0(a0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(eVar) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        boolean z10 = true;
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1090171650, i11, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:219)");
            }
            boolean z11 = (i11 & org.objectweb.asm.w.Y1) == 32;
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !h0VarA0.M(a0Var))) {
                z10 = false;
            }
            boolean z12 = z11 | z10;
            Object objR0 = h0VarA0.r0();
            if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new u(eVar, a0Var);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.window.c.a((u) objR0, null, new androidx.compose.ui.window.w(false, false, false, (androidx.compose.ui.window.x) null, true, false, 15, (DefaultConstructorMarker) null), function2, h0VarA0, ((i11 << 3) & 7168) | androidx.media3.exoplayer.i5.R0, 2);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.selection.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l.m(a0Var, eVar, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(a0 a0Var, androidx.compose.ui.e eVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        l(a0Var, eVar, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0155  */
    @androidx.compose.runtime.internal.k0(endOffset = 5026, key = -466280168, startOffset = 2506)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(@qd.l final a0 a0Var, final boolean z10, @qd.l final androidx.compose.ui.text.style.k kVar, final boolean z11, long j10, final float f10, @qd.l final androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        long j11;
        final boolean zF;
        boolean zP;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-466280168);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(a0Var) : h0VarA0.t0(a0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.T(kVar.ordinal()) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.P(z11) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            j11 = j10;
            i12 |= ((i11 & 16) == 0 && h0VarA0.U(j11)) ? 16384 : 8192;
        } else {
            j11 = j10;
        }
        if ((1572864 & i10) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 1048576 : 524288;
        }
        if (h0VarA0.r((533651 & i12) != 533650, i12 & 1)) {
            h0VarA0.u0();
            if ((i10 & 1) == 0 || h0VarA0.H()) {
                if ((i11 & 16) != 0) {
                    androidx.compose.ui.unit.m.f37250b.getClass();
                    j11 = androidx.compose.ui.unit.m.f37252d;
                    i12 &= -57345;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-466280168, i12, -1, "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:65)");
                }
                zF = d2.f(z10, kVar, z11);
                androidx.compose.ui.a aVar = androidx.compose.ui.a.f31659a;
                androidx.compose.ui.e eVarO = !zF ? aVar.o() : aVar.m();
                int i13 = i12 & 14;
                zP = ((i12 & org.objectweb.asm.w.Y1) != 32) | (i13 != 4 || ((i12 & 8) != 0 && h0VarA0.t0(a0Var))) | h0VarA0.P(zF);
                objR0 = h0VarA0.r0();
                if (!zP || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.foundation.text.selection.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return l.q(a0Var, z10, zF, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                final androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR0, 1, null);
                final androidx.compose.ui.platform.l5 l5Var = (androidx.compose.ui.platform.l5) h0VarA0.f0(androidx.compose.ui.platform.o1.G());
                final long j12 = j11;
                l(a0Var, eVarO, androidx.compose.runtime.internal.a0.e(1365123137, true, new Function2() { // from class: androidx.compose.foundation.text.selection.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return l.r(l5Var, j12, zF, g0VarF, a0Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, i13 | androidx.media3.exoplayer.i5.R0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                j11 = j12;
            } else {
                h0VarA0.E();
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                zF = d2.f(z10, kVar, z11);
                androidx.compose.ui.a aVar2 = androidx.compose.ui.a.f31659a;
                if (!zF) {
                }
                int i132 = i12 & 14;
                if (i132 != 4) {
                    zP = ((i12 & org.objectweb.asm.w.Y1) != 32) | (i132 != 4 || ((i12 & 8) != 0 && h0VarA0.t0(a0Var))) | h0VarA0.P(zF);
                    objR0 = h0VarA0.r0();
                    if (!zP) {
                        objR0 = new Function1() { // from class: androidx.compose.foundation.text.selection.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return l.q(a0Var, z10, zF, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR0);
                        final androidx.compose.ui.g0 g0VarF2 = androidx.compose.ui.semantics.y.f(g0Var, false, (Function1) objR0, 1, null);
                        final androidx.compose.ui.platform.l5 l5Var2 = (androidx.compose.ui.platform.l5) h0VarA0.f0(androidx.compose.ui.platform.o1.G());
                        final long j122 = j11;
                        l(a0Var, eVarO, androidx.compose.runtime.internal.a0.e(1365123137, true, new Function2() { // from class: androidx.compose.foundation.text.selection.d
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return l.r(l5Var2, j122, zF, g0VarF2, a0Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, i132 | androidx.media3.exoplayer.i5.R0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        j11 = j122;
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            final long j13 = j11;
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.selection.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l.v(a0Var, z10, kVar, z11, j13, f10, g0Var, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5258, key = 2111672474, startOffset = 5072)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void o(@qd.l final androidx.compose.ui.g0 g0Var, @qd.l final Function0<Boolean> function0, final boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2111672474);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2111672474, i11, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:123)");
            }
            x9.a(x(u9.y(g0Var, d2.c(), d2.b()), function0, z10), h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.selection.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l.p(g0Var, function0, z10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.g0 g0Var, Function0 function0, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        o(g0Var, function0, z10, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(a0 a0Var, boolean z10, boolean z11, androidx.compose.ui.semantics.k0 k0Var) {
        long jA = a0Var.a();
        k0Var.b(d2.d(), new c2(z10 ? androidx.compose.foundation.text.m4.SelectionStart : androidx.compose.foundation.text.m4.SelectionEnd, jA, z11 ? b2.Left : b2.Right, (9223372034707292159L & jA) != o0.d.f114479d, null));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5024, key = 1365123137, startOffset = 3678)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit r(androidx.compose.ui.platform.l5 l5Var, final long j10, final boolean z10, final androidx.compose.ui.g0 g0Var, final a0 a0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1365123137, i10, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:85)");
            }
            androidx.compose.runtime.y0.f(androidx.compose.ui.platform.o1.G().e(l5Var), androidx.compose.runtime.internal.a0.e(1260045569, true, new Function2() { // from class: androidx.compose.foundation.text.selection.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return l.s(j10, z10, g0Var, a0Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5018, key = 1260045569, startOffset = 3764)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit s(long j10, boolean z10, androidx.compose.ui.g0 g0Var, final a0 a0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1260045569, i10, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:86)");
            }
            if (j10 != o0.d.f114479d) {
                h0Var.N(3458246);
                t.e eVarJ = z10 ? t.a.f10426a.j() : t.a.f10426a.h();
                androidx.compose.ui.g0 g0VarS = u9.s(g0Var, androidx.compose.ui.unit.m.p(j10), androidx.compose.ui.unit.m.m(j10), 0.0f, 0.0f, 12, null);
                androidx.compose.ui.layout.f1 f1VarE = c9.e(eVarJ, androidx.compose.ui.e.f31990a.w(), h0Var, 0);
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarS);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B);
                } else {
                    h0Var.v();
                }
                androidx.compose.animation.h0.a(aVar, h0Var, f1VarE, h0Var, z0VarU);
                q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
                g0.a aVar2 = androidx.compose.ui.g0.O;
                boolean zT0 = h0Var.t0(a0Var);
                Object objR0 = h0Var.r0();
                if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function0() { // from class: androidx.compose.foundation.text.selection.k
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(l.t(a0Var));
                        }
                    };
                    h0Var.h0(objR0);
                }
                o(aVar2, (Function0) objR0, z10, h0Var, 6);
                h0Var.y();
                h0Var.J();
            } else {
                h0Var.N(4389176);
                boolean zT02 = h0Var.t0(a0Var);
                Object objR02 = h0Var.r0();
                if (zT02 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function0() { // from class: androidx.compose.foundation.text.selection.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(l.u(a0Var));
                        }
                    };
                    h0Var.h0(objR02);
                }
                o(g0Var, (Function0) objR02, z10, h0Var, 0);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(a0 a0Var) {
        return (a0Var.a() & 9223372034707292159L) != o0.d.f114479d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(a0 a0Var) {
        return (a0Var.a() & 9223372034707292159L) != o0.d.f114479d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(a0 a0Var, boolean z10, androidx.compose.ui.text.style.k kVar, boolean z11, long j10, float f10, androidx.compose.ui.g0 g0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n(a0Var, z10, kVar, z11, j10, f10, g0Var, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.graphics.l3 w(@qd.l androidx.compose.ui.draw.k kVar, float f10) {
        int iCeil = ((int) Math.ceil(f10)) * 2;
        t tVar = t.f15692a;
        androidx.compose.ui.graphics.l3 l3VarC = tVar.c();
        androidx.compose.ui.graphics.z1 z1VarA = tVar.a();
        androidx.compose.ui.graphics.drawscope.a aVarB = tVar.b();
        if (l3VarC == null || z1VarA == null || iCeil > l3VarC.getWidth() || iCeil > l3VarC.getHeight()) {
            androidx.compose.ui.graphics.m3.f32751b.getClass();
            l3VarC = androidx.compose.ui.graphics.n3.b(iCeil, iCeil, androidx.compose.ui.graphics.m3.f32753d, false, null, 24, null);
            tVar.f(l3VarC);
            z1VarA = androidx.compose.ui.graphics.h0.a(l3VarC);
            tVar.d(z1VarA);
        }
        androidx.compose.ui.graphics.l3 l3Var = l3VarC;
        androidx.compose.ui.graphics.z1 z1Var = z1VarA;
        if (aVarB == null) {
            aVarB = new androidx.compose.ui.graphics.drawscope.a();
            tVar.e(aVarB);
        }
        androidx.compose.ui.graphics.drawscope.a aVar = aVarB;
        androidx.compose.ui.unit.x layoutDirection = kVar.getLayoutDirection();
        float width = l3Var.getWidth();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(l3Var.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        a.C0233a c0233aS = aVar.S();
        androidx.compose.ui.unit.e eVarA = c0233aS.a();
        androidx.compose.ui.unit.x xVarB = c0233aS.b();
        androidx.compose.ui.graphics.z1 z1VarC = c0233aS.c();
        long jD = c0233aS.d();
        a.C0233a c0233aS2 = aVar.S();
        c0233aS2.l(kVar);
        c0233aS2.m(layoutDirection);
        c0233aS2.k(z1Var);
        c0233aS2.n(jFloatToRawIntBits);
        z1Var.I();
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32495c;
        long jE = aVar.e();
        androidx.compose.ui.graphics.n1.f32781b.getClass();
        androidx.compose.ui.graphics.drawscope.f.e5(aVar, j10, 0L, jE, 0.0f, null, null, androidx.compose.ui.graphics.n1.f32782c, 58, null);
        long jD2 = androidx.compose.ui.graphics.j2.d(4278190080L);
        o0.g.f114490b.getClass();
        androidx.compose.ui.graphics.drawscope.f.e5(aVar, jD2, o0.g.f114491c, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), 0.0f, null, null, 0, 120, null);
        androidx.compose.ui.graphics.drawscope.f.X5(aVar, androidx.compose.ui.graphics.j2.d(4278190080L), f10, (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), 0.0f, null, null, 0, 120, null);
        z1Var.x();
        a.C0233a c0233aS3 = aVar.S();
        c0233aS3.l(eVarA);
        c0233aS3.m(xVarB);
        c0233aS3.k(z1VarC);
        c0233aS3.n(jD);
        return l3Var;
    }

    @qd.l
    public static final androidx.compose.ui.g0 x(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final Function0<Boolean> function0, final boolean z10) {
        return androidx.compose.ui.n.k(g0Var, null, new Function3() { // from class: androidx.compose.foundation.text.selection.h
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return l.y(function0, z10, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6156, key = -196777734, startOffset = 5372)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 y(final Function0 function0, final boolean z10, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-196777734);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-196777734, i10, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:129)");
        }
        final long jB = ((v5) h0Var.f0(x5.c())).b();
        boolean zU = h0Var.U(jB) | h0Var.M(function0) | h0Var.P(z10);
        Object objR0 = h0Var.r0();
        if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function1() { // from class: androidx.compose.foundation.text.selection.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return l.z(jB, function0, z10, (androidx.compose.ui.draw.k) obj);
                }
            };
            h0Var.h0(objR0);
        }
        androidx.compose.ui.g0 g0VarC = androidx.compose.ui.draw.q.c(g0Var, (Function1) objR0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r z(long j10, final Function0 function0, final boolean z10, androidx.compose.ui.draw.k kVar) {
        final androidx.compose.ui.graphics.l3 l3VarW = w(kVar, Float.intBitsToFloat((int) (kVar.e() >> 32)) / 2.0f);
        final androidx.compose.ui.graphics.i2 i2VarD = i2.a.d(androidx.compose.ui.graphics.i2.f32542b, j10, 0, 2, null);
        return kVar.O(new Function1() { // from class: androidx.compose.foundation.text.selection.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l.A(function0, z10, l3VarW, i2VarD, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }
}