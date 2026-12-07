package androidx.compose.material;

import androidx.compose.runtime.h0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Surface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a`\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0084\u0001\u0010\u0016\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u008c\u0001\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0092\u0001\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u001c2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a5\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"\u001a)\u0010&\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010%\u001a\u00020\tH\u0003¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "color", "contentColor", "Landroidx/compose/foundation/l1;", "border", "Landroidx/compose/ui/unit/i;", "elevation", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "onClick", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "k", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "selected", "l", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "checked", "Lkotlin/Function1;", "onCheckedChange", "m", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "backgroundColor", "w", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JLandroidx/compose/foundation/l1;F)Landroidx/compose/ui/g0;", "Landroidx/compose/material/ca;", "elevationOverlay", "absoluteElevation", "x", "(JLandroidx/compose/material/ca;FLandroidx/compose/runtime/h0;I)J", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSurface.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,493:1\n113#2:494\n113#2:497\n113#2:500\n113#2:503\n75#3:495\n75#3:498\n75#3:501\n75#3:504\n75#3:506\n75#3:560\n75#3:602\n75#3:644\n49#4:496\n49#4:499\n49#4:502\n49#4:505\n1047#5,6:507\n1047#5,6:513\n70#6:519\n67#6,9:520\n77#6:559\n70#6:561\n67#6,9:562\n77#6:601\n70#6:603\n67#6,9:604\n77#6:643\n70#6:645\n67#6,9:646\n77#6:685\n79#7,6:529\n86#7,3:544\n89#7,2:553\n93#7:558\n79#7,6:571\n86#7,3:586\n89#7,2:595\n93#7:600\n79#7,6:613\n86#7,3:628\n89#7,2:637\n93#7:642\n79#7,6:655\n86#7,3:670\n89#7,2:679\n93#7:684\n347#8,9:535\n356#8,3:555\n347#8,9:577\n356#8,3:597\n347#8,9:619\n356#8,3:639\n347#8,9:661\n356#8,3:681\n4206#9,6:547\n4206#9,6:589\n4206#9,6:631\n4206#9,6:673\n*S KotlinDebug\n*F\n+ 1 Surface.kt\nandroidx/compose/material/SurfaceKt\n*L\n100#1:494\n207#1:497\n319#1:500\n432#1:503\n103#1:495\n211#1:498\n323#1:501\n436#1:504\n116#1:506\n225#1:560\n337#1:602\n450#1:644\n103#1:496\n211#1:499\n323#1:502\n436#1:505\n122#1:507,6\n126#1:513,6\n108#1:519\n108#1:520,9\n108#1:559\n216#1:561\n216#1:562,9\n216#1:601\n328#1:603\n328#1:604,9\n328#1:643\n441#1:645\n441#1:646,9\n441#1:685\n108#1:529,6\n108#1:544,3\n108#1:553,2\n108#1:558\n216#1:571,6\n216#1:586,3\n216#1:595,2\n216#1:600\n328#1:613,6\n328#1:628,3\n328#1:637,2\n328#1:642\n441#1:655,6\n441#1:670,3\n441#1:679,2\n441#1:684\n108#1:535,9\n108#1:555,3\n216#1:577,9\n216#1:597,3\n328#1:619,9\n328#1:639,3\n441#1:661,9\n441#1:681,3\n108#1:547,6\n216#1:589,6\n328#1:631,6\n441#1:673,6\n*E\n"})
public final class il {

    /* JADX INFO: compiled from: Surface.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f17660a = new a();

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    @androidx.compose.runtime.internal.k0(endOffset = 6301, key = 174096871, startOffset = 4923)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.foundation.l1 l1Var, float f10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.graphics.j5 j5VarA;
        long jN;
        long jD;
        int i13;
        androidx.compose.foundation.l1 l1Var2;
        int i14;
        float f11;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j12;
        final androidx.compose.foundation.l1 l1Var3;
        final float f12;
        androidx.compose.runtime.o7 o7VarC0;
        final float f13;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j13;
        final androidx.compose.foundation.l1 l1Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(174096871);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                j5VarA = j5Var;
                i12 |= h0VarA0.M(j5VarA) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    jN = j10;
                    int i17 = h0VarA0.U(jN) ? 256 : 128;
                    i12 |= i17;
                } else {
                    jN = j10;
                }
                i12 |= i17;
            } else {
                jN = j10;
            }
            if ((i10 & 3072) != 0) {
                jD = j11;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(jD)) ? 2048 : 1024;
            } else {
                jD = j11;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    l1Var2 = l1Var;
                    i12 |= h0VarA0.M(l1Var2) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        i12 |= h0VarA0.R(f11) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        h0VarA0.E();
                        g0Var2 = g0Var;
                        j5Var2 = j5VarA;
                        j12 = jN;
                        l1Var3 = l1Var2;
                        f12 = f11;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var3 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            if (i16 != 0) {
                                j5VarA = androidx.compose.ui.graphics.w4.a();
                            }
                            if ((i11 & 4) != 0) {
                                jN = sc.f19294a.a(h0VarA0, 6).n();
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                jD = c6.d(jN, h0VarA0, (i12 >> 6) & 14);
                                i12 &= -7169;
                            }
                            if (i13 != 0) {
                                l1Var2 = null;
                            }
                            if (i14 != 0) {
                                g0Var2 = g0Var3;
                                f13 = 0;
                                j5Var3 = j5VarA;
                                j13 = jN;
                                l1Var4 = l1Var2;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(174096871, i12, -1, "androidx.compose.material.Surface (Surface.kt:101)");
                                }
                                final float fU = ((androidx.compose.ui.unit.i) h0VarA0.f0(fa.g())).u() + f13;
                                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(jD)), fa.g().e(androidx.compose.ui.unit.i.d(fU))}, androidx.compose.runtime.internal.a0.e(-2004281689, true, new Function2() { // from class: androidx.compose.material.al
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return il.n(g0Var2, j5Var3, j13, fU, l1Var4, f13, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                j5Var2 = j5Var3;
                                j12 = j13;
                                l1Var3 = l1Var4;
                                f12 = f13;
                            } else {
                                g0Var2 = g0Var3;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            g0Var2 = g0Var;
                        }
                        j5Var3 = j5VarA;
                        j13 = jN;
                        l1Var4 = l1Var2;
                        f13 = f11;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        final float fU2 = ((androidx.compose.ui.unit.i) h0VarA0.f0(fa.g())).u() + f13;
                        androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(jD)), fa.g().e(androidx.compose.ui.unit.i.d(fU2))}, androidx.compose.runtime.internal.a0.e(-2004281689, true, new Function2() { // from class: androidx.compose.material.al
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return il.n(g0Var2, j5Var3, j13, fU2, l1Var4, f13, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        j5Var2 = j5Var3;
                        j12 = j13;
                        l1Var3 = l1Var4;
                        f12 = f13;
                    }
                    final long j14 = jD;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        final androidx.compose.ui.g0 g0Var4 = g0Var2;
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.bl
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return il.p(g0Var4, j5Var2, j12, j14, l1Var3, f12, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                f11 = f10;
                if ((i10 & 1572864) == 0) {
                }
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                final long j142 = jD;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            l1Var2 = l1Var;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            f11 = f10;
            if ((i10 & 1572864) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            final long j1422 = jD;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        j5VarA = j5Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        l1Var2 = l1Var;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        f11 = f10;
        if ((i10 & 1572864) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        final long j14222 = jD;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0118  */
    @androidx.compose.runtime.internal.k0(endOffset = 12241, key = 2141308794, startOffset = 10663)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @ga
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.foundation.l1 l1Var, float f10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        androidx.compose.ui.graphics.j5 j5VarA;
        long jN;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j12;
        final long j13;
        final androidx.compose.foundation.l1 l1Var2;
        final float f11;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        long jD;
        final androidx.compose.foundation.interaction.j jVar3;
        final float f12;
        final androidx.compose.foundation.l1 l1Var3;
        final boolean z13;
        final androidx.compose.ui.graphics.j5 j5Var3;
        long j14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2141308794);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 != 0) {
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
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        j5VarA = j5Var;
                        i12 |= h0VarA0.M(j5VarA) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            jN = j10;
                            int i22 = h0VarA0.U(jN) ? 16384 : 8192;
                            i12 |= i22;
                        } else {
                            jN = j10;
                        }
                        i12 |= i22;
                    } else {
                        jN = j10;
                    }
                    if ((196608 & i10) != 0) {
                        i15 = i12 | (((i11 & 32) == 0 && h0VarA0.U(j11)) ? 131072 : 65536);
                    } else {
                        i15 = i12;
                    }
                    i16 = i11 & 64;
                    if (i16 == 0) {
                        i15 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i15 |= h0VarA0.M(l1Var) ? 1048576 : 524288;
                    }
                    i17 = i11 & 128;
                    if (i17 == 0) {
                        i15 |= 12582912;
                    } else {
                        if ((i10 & 12582912) == 0) {
                            i18 = i17;
                            i15 |= h0VarA0.R(f10) ? 8388608 : 4194304;
                        }
                        i19 = i11 & 256;
                        if (i19 == 0) {
                            if ((i10 & 100663296) == 0) {
                                i20 = i19;
                                i15 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if ((i10 & 805306368) == 0) {
                                i15 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i15 & 306783379) == 306783378, i15 & 1)) {
                                h0VarA0.E();
                                g0Var3 = g0Var2;
                                z12 = z11;
                                j5Var2 = j5VarA;
                                j12 = jN;
                                j13 = j11;
                                l1Var2 = l1Var;
                                f11 = f10;
                                jVar2 = jVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i21 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i13 != 0) {
                                        z11 = true;
                                    }
                                    if (i14 != 0) {
                                        j5VarA = androidx.compose.ui.graphics.w4.a();
                                    }
                                    if ((i11 & 16) != 0) {
                                        jN = sc.f19294a.a(h0VarA0, 6).n();
                                        i15 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        jD = c6.d(jN, h0VarA0, (i15 >> 12) & 14);
                                        i15 &= -458753;
                                    } else {
                                        jD = j11;
                                    }
                                    androidx.compose.foundation.l1 l1Var4 = i16 != 0 ? null : l1Var;
                                    float f13 = i18 != 0 ? 0 : f10;
                                    jVar3 = i20 != 0 ? null : jVar;
                                    f12 = f13;
                                    l1Var3 = l1Var4;
                                    z13 = z11;
                                    j5Var3 = j5VarA;
                                    j14 = jD;
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 16) != 0) {
                                        i15 &= -57345;
                                    }
                                    if ((i11 & 32) != 0) {
                                        i15 &= -458753;
                                    }
                                    j14 = j11;
                                    l1Var3 = l1Var;
                                    f12 = f10;
                                    jVar3 = jVar;
                                    z13 = z11;
                                    j5Var3 = j5VarA;
                                }
                                final long j15 = jN;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(2141308794, i15, -1, "androidx.compose.material.Surface (Surface.kt:209)");
                                }
                                final float fU = ((androidx.compose.ui.unit.i) h0VarA0.f0(fa.g())).u() + f12;
                                final androidx.compose.ui.g0 g0Var4 = g0Var2;
                                androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(j14)), fa.g().e(androidx.compose.ui.unit.i.d(fU))}, androidx.compose.runtime.internal.a0.e(-1766606150, true, new Function2() { // from class: androidx.compose.material.gl
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return il.q(g0Var4, j5Var3, j15, fU, l1Var3, f12, jVar3, z13, function0, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                j13 = j14;
                                g0Var3 = g0Var4;
                                j5Var2 = j5Var3;
                                j12 = j15;
                                l1Var2 = l1Var3;
                                f11 = f12;
                                jVar2 = jVar3;
                                z12 = z13;
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.hl
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return il.r(function0, g0Var3, z12, j5Var2, j12, j13, l1Var2, f11, jVar2, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i15 |= 100663296;
                        i20 = i19;
                        if ((i10 & 805306368) == 0) {
                        }
                        if (h0VarA0.r((i15 & 306783379) == 306783378, i15 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i17;
                    i19 = i11 & 256;
                    if (i19 == 0) {
                    }
                    i20 = i19;
                    if ((i10 & 805306368) == 0) {
                    }
                    if (h0VarA0.r((i15 & 306783379) == 306783378, i15 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                j5VarA = j5Var;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i16 = i11 & 64;
                if (i16 == 0) {
                }
                i17 = i11 & 128;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i11 & 256;
                if (i19 == 0) {
                }
                i20 = i19;
                if ((i10 & 805306368) == 0) {
                }
                if (h0VarA0.r((i15 & 306783379) == 306783378, i15 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            j5VarA = j5Var;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i16 = i11 & 64;
            if (i16 == 0) {
            }
            i17 = i11 & 128;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i11 & 256;
            if (i19 == 0) {
            }
            i20 = i19;
            if ((i10 & 805306368) == 0) {
            }
            if (h0VarA0.r((i15 & 306783379) == 306783378, i15 & 1)) {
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
        if (i14 != 0) {
        }
        j5VarA = j5Var;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i16 = i11 & 64;
        if (i16 == 0) {
        }
        i17 = i11 & 128;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i11 & 256;
        if (i19 == 0) {
        }
        i20 = i19;
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i15 & 306783379) == 306783378, i15 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    @androidx.compose.runtime.internal.k0(endOffset = 18315, key = -258978402, startOffset = 16668)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @ga
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.foundation.l1 l1Var, float f10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function0<Unit> function02;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z12;
        int i15;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        final long j12;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j13;
        final float f11;
        androidx.compose.runtime.o7 o7VarC0;
        long jN;
        long jD;
        final androidx.compose.foundation.interaction.j jVar3;
        final androidx.compose.ui.g0 g0Var4;
        final float f12;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.ui.graphics.j5 j5Var4;
        final long j14;
        final boolean z14;
        int i22;
        int i23;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-258978402);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            function02 = function0;
            i13 |= h0VarA0.t0(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        int i24 = i12 & 4;
        if (i24 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i13 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        j5Var2 = j5Var;
                        i13 |= h0VarA0.M(j5Var2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i12 & 32) == 0) {
                            i23 = i13;
                            int i25 = h0VarA0.U(j10) ? 131072 : 65536;
                            i16 = i23 | i25;
                        } else {
                            i23 = i13;
                        }
                        i16 = i23 | i25;
                    } else {
                        i16 = i13;
                    }
                    if ((i10 & 1572864) == 0) {
                        i16 |= ((i12 & 64) == 0 && h0VarA0.U(j11)) ? 1048576 : 524288;
                    }
                    i17 = i12 & 128;
                    if (i17 == 0) {
                        i16 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i16 |= h0VarA0.M(l1Var) ? 8388608 : 4194304;
                    }
                    i18 = i12 & 256;
                    if (i18 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i19 = i18;
                            i16 |= h0VarA0.R(f10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i20 = i12 & 512;
                        if (i20 != 0) {
                            i16 |= 805306368;
                        } else if ((i10 & 805306368) == 0) {
                            i16 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i21 = i11 | (h0VarA0.t0(function2) ? 4 : 2);
                        } else {
                            i21 = i11;
                        }
                        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i24 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i14 != 0) {
                                    z12 = true;
                                }
                                androidx.compose.ui.graphics.j5 j5VarA = i15 != 0 ? androidx.compose.ui.graphics.w4.a() : j5Var2;
                                if ((i12 & 32) != 0) {
                                    jN = sc.f19294a.a(h0VarA0, 6).n();
                                    i16 &= -458753;
                                } else {
                                    jN = j10;
                                }
                                if ((i12 & 64) != 0) {
                                    jD = c6.d(jN, h0VarA0, (i16 >> 15) & 14);
                                    i16 = (-3670017) & i16;
                                } else {
                                    jD = j11;
                                }
                                androidx.compose.foundation.l1 l1Var4 = i17 != 0 ? null : l1Var;
                                float f13 = i19 != 0 ? 0 : f10;
                                if (i20 != 0) {
                                    g0Var4 = g0Var5;
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                    g0Var4 = g0Var5;
                                }
                                f12 = f13;
                                l1Var3 = l1Var4;
                                j5Var4 = j5VarA;
                                j14 = jN;
                                z14 = z12;
                                i22 = -258978402;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 32) != 0) {
                                    i16 &= -458753;
                                }
                                if ((i12 & 64) != 0) {
                                    i16 &= -3670017;
                                }
                                j14 = j10;
                                l1Var3 = l1Var;
                                f12 = f10;
                                jVar3 = jVar;
                                g0Var4 = g0Var2;
                                z14 = z12;
                                j5Var4 = j5Var2;
                                i22 = -258978402;
                                jD = j11;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i22, i16, i21, "androidx.compose.material.Surface (Surface.kt:321)");
                            }
                            final float fU = ((androidx.compose.ui.unit.i) h0VarA0.f0(fa.g())).u() + f12;
                            final Function0<Unit> function03 = function02;
                            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(jD)), fa.g().e(androidx.compose.ui.unit.i.d(fU))}, androidx.compose.runtime.internal.a0.e(1830486238, true, new Function2() { // from class: androidx.compose.material.cl
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return il.s(g0Var4, j5Var4, j14, fU, l1Var3, f12, z10, jVar3, z14, function03, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j13 = jD;
                            g0Var3 = g0Var4;
                            j5Var3 = j5Var4;
                            j12 = j14;
                            l1Var2 = l1Var3;
                            f11 = f12;
                            jVar2 = jVar3;
                            z13 = z14;
                        } else {
                            h0VarA0.E();
                            j12 = j10;
                            l1Var2 = l1Var;
                            jVar2 = jVar;
                            g0Var3 = g0Var2;
                            z13 = z12;
                            j5Var3 = j5Var2;
                            j13 = j11;
                            f11 = f10;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.dl
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return il.t(z10, function0, g0Var3, z13, j5Var3, j12, j13, l1Var2, f11, jVar2, function2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i16 |= 100663296;
                    i19 = i18;
                    i20 = i12 & 512;
                    if (i20 != 0) {
                    }
                    if ((i11 & 6) == 0) {
                    }
                    if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                j5Var2 = j5Var;
                if ((196608 & i10) != 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                i17 = i12 & 128;
                if (i17 == 0) {
                }
                i18 = i12 & 256;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i12 & 512;
                if (i20 != 0) {
                }
                if ((i11 & 6) == 0) {
                }
                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z11;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            j5Var2 = j5Var;
            if ((196608 & i10) != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i17 = i12 & 128;
            if (i17 == 0) {
            }
            i18 = i12 & 256;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12 & 512;
            if (i20 != 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z12 = z11;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        j5Var2 = j5Var;
        if ((196608 & i10) != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i17 = i12 & 128;
        if (i17 == 0) {
        }
        i18 = i12 & 256;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12 & 512;
        if (i20 != 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010d  */
    @androidx.compose.runtime.internal.k0(endOffset = 24473, key = -391302147, startOffset = 22802)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @ga
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final boolean z10, @qd.l final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.foundation.l1 l1Var, float f10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function1<? super Boolean, Unit> function12;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        boolean z12;
        int i15;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        final long j12;
        final androidx.compose.foundation.l1 l1Var2;
        final androidx.compose.foundation.interaction.j jVar2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j13;
        final float f11;
        androidx.compose.runtime.o7 o7VarC0;
        long jN;
        long jD;
        final androidx.compose.foundation.interaction.j jVar3;
        final androidx.compose.ui.g0 g0Var4;
        final float f12;
        final androidx.compose.foundation.l1 l1Var3;
        final androidx.compose.ui.graphics.j5 j5Var4;
        final long j14;
        final boolean z14;
        int i22;
        int i23;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-391302147);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            function12 = function1;
            i13 |= h0VarA0.t0(function12) ? 32 : 16;
        } else {
            function12 = function1;
        }
        int i24 = i12 & 4;
        if (i24 != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i13 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        j5Var2 = j5Var;
                        i13 |= h0VarA0.M(j5Var2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i12 & 32) == 0) {
                            i23 = i13;
                            int i25 = h0VarA0.U(j10) ? 131072 : 65536;
                            i16 = i23 | i25;
                        } else {
                            i23 = i13;
                        }
                        i16 = i23 | i25;
                    } else {
                        i16 = i13;
                    }
                    if ((i10 & 1572864) == 0) {
                        i16 |= ((i12 & 64) == 0 && h0VarA0.U(j11)) ? 1048576 : 524288;
                    }
                    i17 = i12 & 128;
                    if (i17 == 0) {
                        i16 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i16 |= h0VarA0.M(l1Var) ? 8388608 : 4194304;
                    }
                    i18 = i12 & 256;
                    if (i18 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i19 = i18;
                            i16 |= h0VarA0.R(f10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i20 = i12 & 512;
                        if (i20 != 0) {
                            i16 |= 805306368;
                        } else if ((i10 & 805306368) == 0) {
                            i16 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                        }
                        if ((i11 & 6) == 0) {
                            i21 = i11 | (h0VarA0.t0(function2) ? 4 : 2);
                        } else {
                            i21 = i11;
                        }
                        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i24 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i14 != 0) {
                                    z12 = true;
                                }
                                androidx.compose.ui.graphics.j5 j5VarA = i15 != 0 ? androidx.compose.ui.graphics.w4.a() : j5Var2;
                                if ((i12 & 32) != 0) {
                                    jN = sc.f19294a.a(h0VarA0, 6).n();
                                    i16 &= -458753;
                                } else {
                                    jN = j10;
                                }
                                if ((i12 & 64) != 0) {
                                    jD = c6.d(jN, h0VarA0, (i16 >> 15) & 14);
                                    i16 = (-3670017) & i16;
                                } else {
                                    jD = j11;
                                }
                                androidx.compose.foundation.l1 l1Var4 = i17 != 0 ? null : l1Var;
                                float f13 = i19 != 0 ? 0 : f10;
                                if (i20 != 0) {
                                    g0Var4 = g0Var5;
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                    g0Var4 = g0Var5;
                                }
                                f12 = f13;
                                l1Var3 = l1Var4;
                                j5Var4 = j5VarA;
                                j14 = jN;
                                z14 = z12;
                                i22 = -391302147;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 32) != 0) {
                                    i16 &= -458753;
                                }
                                if ((i12 & 64) != 0) {
                                    i16 &= -3670017;
                                }
                                j14 = j10;
                                l1Var3 = l1Var;
                                f12 = f10;
                                jVar3 = jVar;
                                g0Var4 = g0Var2;
                                z14 = z12;
                                j5Var4 = j5Var2;
                                i22 = -391302147;
                                jD = j11;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i22, i16, i21, "androidx.compose.material.Surface (Surface.kt:434)");
                            }
                            final float fU = ((androidx.compose.ui.unit.i) h0VarA0.f0(fa.g())).u() + f12;
                            final Function1<? super Boolean, Unit> function13 = function12;
                            androidx.compose.runtime.y0.g(new androidx.compose.runtime.h6[]{d7.a().e(androidx.compose.ui.graphics.h2.n(jD)), fa.g().e(androidx.compose.ui.unit.i.d(fU))}, androidx.compose.runtime.internal.a0.e(1698162493, true, new Function2() { // from class: androidx.compose.material.el
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return il.u(g0Var4, j5Var4, j14, fU, l1Var3, f12, z10, jVar3, z14, function13, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0VarA0, androidx.compose.runtime.h6.f30453i | 48);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j13 = jD;
                            g0Var3 = g0Var4;
                            j5Var3 = j5Var4;
                            j12 = j14;
                            l1Var2 = l1Var3;
                            f11 = f12;
                            jVar2 = jVar3;
                            z13 = z14;
                        } else {
                            h0VarA0.E();
                            j12 = j10;
                            l1Var2 = l1Var;
                            jVar2 = jVar;
                            g0Var3 = g0Var2;
                            z13 = z12;
                            j5Var3 = j5Var2;
                            j13 = j11;
                            f11 = f10;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.fl
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return il.v(z10, function1, g0Var3, z13, j5Var3, j12, j13, l1Var2, f11, jVar2, function2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i16 |= 100663296;
                    i19 = i18;
                    i20 = i12 & 512;
                    if (i20 != 0) {
                    }
                    if ((i11 & 6) == 0) {
                    }
                    if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                j5Var2 = j5Var;
                if ((196608 & i10) != 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                i17 = i12 & 128;
                if (i17 == 0) {
                }
                i18 = i12 & 256;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i12 & 512;
                if (i20 != 0) {
                }
                if ((i11 & 6) == 0) {
                }
                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            z12 = z11;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            j5Var2 = j5Var;
            if ((196608 & i10) != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i17 = i12 & 128;
            if (i17 == 0) {
            }
            i18 = i12 & 256;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12 & 512;
            if (i20 != 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        z12 = z11;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        j5Var2 = j5Var;
        if ((196608 & i10) != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i17 = i12 & 128;
        if (i17 == 0) {
        }
        i18 = i12 & 256;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12 & 512;
        if (i20 != 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i16 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 6299, key = -2004281689, startOffset = 5421)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit n(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, androidx.compose.foundation.l1 l1Var, float f11, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2004281689, i10, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:107)");
            }
            androidx.compose.ui.g0 g0VarW = w(g0Var, j5Var, x(j10, (ca) h0Var.f0(fa.h()), f10, h0Var, 0), l1Var, f11);
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new zk();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0VarW, false, (Function1) objR0);
            Unit unit = Unit.f107790a;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = a.f17660a;
                h0Var.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarE2 = androidx.compose.ui.input.pointer.a1.e(g0VarE, unit, (PointerInputEventHandler) objR02);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarE2);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
            Function2 function2A = n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, j.a(aVar2, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.B1(k0Var, true);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, androidx.compose.foundation.l1 l1Var, float f10, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        j(g0Var, j5Var, j10, j11, l1Var, f10, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 12239, key = -1766606150, startOffset = 11272)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit q(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, androidx.compose.foundation.l1 l1Var, float f11, androidx.compose.foundation.interaction.j jVar, boolean z10, Function0 function0, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1766606150, i10, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:215)");
            }
            androidx.compose.ui.g0 g0VarO = androidx.compose.foundation.a2.o(w(ec.h(g0Var), j5Var, x(j10, (ca) h0Var.f0(fa.h()), f10, h0Var, 0), l1Var, f11), jVar, jh.h(false, 0.0f, 0L, 7, null), z10, null, null, function0, 24, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarO);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function0 function0, androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, androidx.compose.foundation.l1 l1Var, float f10, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(function0, g0Var, z10, j5Var, j10, j11, l1Var, f10, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 18313, key = 1830486238, startOffset = 17300)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit s(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, androidx.compose.foundation.l1 l1Var, float f11, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, Function0 function0, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1830486238, i10, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:327)");
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.foundation.selection.e.c(w(ec.h(g0Var), j5Var, x(j10, (ca) h0Var.f0(fa.h()), f10, h0Var, 0), l1Var, f11), z10, jVar, jh.h(false, 0.0f, 0L, 7, null), z11, null, function0, 16, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, androidx.compose.foundation.l1 l1Var, float f10, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        l(z10, function0, g0Var, z11, j5Var, j10, j11, l1Var, f10, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 24471, key = 1698162493, startOffset = 23448)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit u(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, androidx.compose.foundation.l1 l1Var, float f11, boolean z10, androidx.compose.foundation.interaction.j jVar, boolean z11, Function1 function1, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1698162493, i10, -1, "androidx.compose.material.Surface.<anonymous> (Surface.kt:440)");
            }
            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.selection.j.d(w(ec.h(g0Var), j5Var, x(j10, (ca) h0Var.f0(fa.h()), f10, h0Var, 0), l1Var, f11), z10, jVar, jh.h(false, 0.0f, 0L, 7, null), z11, null, function1, 16, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarD);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, androidx.compose.foundation.l1 l1Var, float f10, androidx.compose.foundation.interaction.j jVar, Function2 function2, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        m(z10, function1, g0Var, z11, j5Var, j10, j11, l1Var, f10, jVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 w(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, androidx.compose.foundation.l1 l1Var, float f10) {
        androidx.compose.ui.g0 g0VarH = androidx.compose.ui.draw.f0.h(g0Var, f10, j5Var, false, 0L, 0L, 24, null);
        androidx.compose.ui.g0 g0VarK = androidx.compose.ui.g0.O;
        if (l1Var != null) {
            g0VarK = androidx.compose.foundation.c1.k(g0VarK, l1Var.d(), l1Var.c(), j5Var);
        }
        return androidx.compose.ui.draw.l.a(androidx.compose.foundation.y.c(g0VarH.w3(g0VarK), j10, j5Var), j5Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 25132, key = 1561611256, startOffset = 24831)
    @androidx.compose.runtime.q
    private static final long x(long j10, ca caVar, float f10, androidx.compose.runtime.h0 h0Var, int i10) {
        long jA;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1561611256, i10, -1, "androidx.compose.material.surfaceColorAtElevation (Surface.kt:485)");
        }
        if (!ULong.o(j10, sc.f19294a.a(h0Var, 6).n()) || caVar == null) {
            h0Var.N(-1124546347);
            h0Var.J();
            jA = j10;
        } else {
            h0Var.N(-1124614454);
            jA = caVar.a(j10, f10, h0Var, (i10 & 14) | ((i10 >> 3) & org.objectweb.asm.w.Y1) | ((i10 << 3) & 896));
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jA;
    }
}