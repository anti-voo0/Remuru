package androidx.compose.material;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.media3.common.PlaybackException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u001an\u0010\u0010\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0085\u0001\u0010\u0014\u001a\u00020\u00012\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u000e2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\"\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018\"\u0014\u0010\u001f\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018¨\u0006 "}, d2 = {"Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/material/jb;", "elevation", "Landroidx/compose/runtime/q;", "content", "k", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material/jb;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "text", "icon", "h", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material/jb;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "a", "F", "FabSize", "b", "ExtendedFabSize", "c", "ExtendedFabIconPadding", "d", "ExtendedFabTextPadding", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,398:1\n1047#2,6:399\n1047#2,6:405\n70#3:411\n68#3,8:412\n77#3:450\n79#4,6:420\n86#4,3:435\n89#4,2:444\n93#4:449\n79#4,6:461\n86#4,3:476\n89#4,2:485\n93#4:490\n347#5,9:426\n356#5,3:446\n347#5,9:467\n356#5,3:487\n4206#6,6:438\n4206#6,6:479\n99#7:451\n96#7,9:452\n106#7:491\n113#8:492\n113#8:493\n113#8:494\n113#8:495\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonKt\n*L\n93#1:399,6\n96#1:405,6\n105#1:411\n105#1:412,8\n105#1:450\n105#1:420,6\n105#1:435,3\n105#1:444,2\n105#1:449\n171#1:461,6\n171#1:476,3\n171#1:485,2\n171#1:490\n105#1:426,9\n105#1:446,3\n171#1:467,9\n171#1:487,3\n105#1:438,6\n171#1:479,6\n171#1:451\n171#1:452,9\n171#1:491\n394#1:492\n395#1:493\n396#1:494\n397#1:495\n*E\n"})
public final class tb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19391a = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19392b = 48;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19393c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f19394d = 20;

    /* JADX WARN: Removed duplicated region for block: B:147:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0108  */
    @androidx.compose.runtime.internal.k0(endOffset = 8236, key = -1506973027, startOffset = 6938)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m jb jbVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.ui.graphics.j5 j5VarD;
        final jb jbVar2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final androidx.compose.foundation.interaction.j jVar3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j12;
        final long j13;
        androidx.compose.runtime.o7 o7VarC0;
        int i15;
        long jL;
        long jD;
        androidx.compose.runtime.h0 h0Var3;
        androidx.compose.foundation.interaction.j jVar4;
        jb jbVarB;
        long j14;
        long j15;
        int i16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1506973027);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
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
                    function23 = function22;
                    i12 |= h0VarA0.t0(function23) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            j5VarD = j5Var;
                            int i18 = h0VarA0.M(j5VarD) ? 131072 : 65536;
                            i12 |= i18;
                        } else {
                            j5VarD = j5Var;
                        }
                        i12 |= i18;
                    } else {
                        j5VarD = j5Var;
                    }
                    if ((1572864 & i10) == 0) {
                        i12 |= ((i11 & 64) == 0 && h0VarA0.U(j10)) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= ((i11 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304;
                    }
                    if ((100663296 & i10) != 0) {
                        if ((i11 & 256) == 0) {
                            jbVar2 = jbVar;
                            if (h0VarA0.M(jbVar2)) {
                                i16 = 67108864;
                            }
                            i12 |= i16;
                        } else {
                            jbVar2 = jbVar;
                        }
                        i16 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        i12 |= i16;
                    } else {
                        jbVar2 = jbVar;
                    }
                    if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        h0Var2 = h0VarA0;
                        function24 = function23;
                        jVar3 = jVar2;
                        j5Var2 = j5VarD;
                        j12 = j10;
                        j13 = j11;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i17 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                function23 = null;
                            }
                            if (i14 != 0) {
                                jVar2 = null;
                            }
                            if ((i11 & 32) != 0) {
                                androidx.compose.foundation.shape.e eVarE = sc.f19294a.b(h0VarA0, 6).e();
                                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(50);
                                i12 &= -458753;
                                j5VarD = eVarE.d(fVarB, fVarB, fVarB, fVarB);
                            }
                            if ((i11 & 64) != 0) {
                                i15 = i12 & (-3670017);
                                jL = sc.f19294a.a(h0VarA0, 6).l();
                            } else {
                                i15 = i12;
                                jL = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jD = c6.d(jL, h0VarA0, (i15 >> 18) & 14);
                                i15 &= -29360129;
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 256) != 0) {
                                h0Var3 = h0VarA0;
                                i15 &= -234881025;
                                jbVarB = ib.f17590a.b(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                                jVar4 = jVar2;
                            } else {
                                h0Var3 = h0VarA0;
                                jVar4 = jVar2;
                                jbVarB = jbVar2;
                            }
                            j14 = jD;
                            j15 = jL;
                            i12 = i15;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                            }
                            if ((i11 & 128) != 0) {
                                i12 &= -29360129;
                            }
                            if ((i11 & 256) != 0) {
                                i12 &= -234881025;
                            }
                            j15 = j10;
                            j14 = j11;
                            h0Var3 = h0VarA0;
                            jVar4 = jVar2;
                            jbVarB = jbVar2;
                        }
                        androidx.compose.ui.graphics.j5 j5Var3 = j5VarD;
                        h0Var3.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1506973027, i12, -1, "androidx.compose.material.ExtendedFloatingActionButton (FloatingActionButton.kt:159)");
                        }
                        float f10 = f19392b;
                        int i19 = i12 >> 6;
                        k(function0, androidx.compose.foundation.layout.u9.A(g0Var2, f10, f10, 0.0f, 0.0f, 12, null), jVar4, j5Var3, j15, j14, jbVarB, androidx.compose.runtime.internal.a0.e(-555697957, true, new Function2() { // from class: androidx.compose.material.qb
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return tb.i(function23, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0Var3, 54), h0Var3, 12582912 | ((i12 >> 3) & 14) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (i19 & 3670016), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var2;
                        h0Var2 = h0Var3;
                        function24 = function23;
                        jVar3 = jVar4;
                        j5Var2 = j5Var3;
                        j12 = j15;
                        j13 = j14;
                        jbVar2 = jbVarB;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.rb
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return tb.j(function2, function0, g0Var3, function24, jVar3, j5Var2, j12, j13, jbVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((196608 & i10) != 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((100663296 & i10) != 0) {
                }
                if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function23 = function22;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((196608 & i10) != 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((100663296 & i10) != 0) {
            }
            if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        function23 = function22;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((100663296 & i10) != 0) {
        }
        if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8234, key = -555697957, startOffset = 7792)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit i(Function2 function2, Function2 function22, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-555697957, i10, -1, "androidx.compose.material.ExtendedFloatingActionButton.<anonymous> (FloatingActionButton.kt:169)");
            }
            float f10 = function2 == null ? f19394d : f19393c;
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(aVar, f10, 0.0f, f19394d, 0.0f, 10, null);
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), androidx.compose.ui.e.f31990a.q(), h0Var, 48);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = n.a(aVar2, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            if (function2 != null) {
                h0Var.N(185611238);
                function2.invoke(h0Var, 0);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, f19393c), h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(185708299);
                h0Var.J();
            }
            if (sb.a(function22, h0Var, 0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function2 function2, Function0 function0, androidx.compose.ui.g0 g0Var, Function2 function22, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, jb jbVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(function2, function0, g0Var, function22, jVar, j5Var, j10, j11, jbVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ee  */
    @androidx.compose.runtime.internal.k0(endOffset = 5012, key = -482679837, startOffset = 3683)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m jb jbVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j12;
        final long jD;
        jb jbVar2;
        final androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.interaction.j jVar3;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j13;
        final long j14;
        final jb jbVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.ui.graphics.j5 j5VarD;
        long jL;
        androidx.compose.runtime.h0 h0Var3;
        jb jbVarB;
        androidx.compose.ui.graphics.j5 j5Var4;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-482679837);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    jVar2 = jVar;
                    i12 |= h0VarA0.M(jVar2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j5Var2 = j5Var;
                        int i15 = h0VarA0.M(j5Var2) ? 2048 : 1024;
                        i12 |= i15;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i15;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j12 = j10;
                        int i16 = h0VarA0.U(j12) ? 16384 : 8192;
                        i12 |= i16;
                    } else {
                        j12 = j10;
                    }
                    i12 |= i16;
                } else {
                    j12 = j10;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        jD = j11;
                        int i17 = h0VarA0.U(jD) ? 131072 : 65536;
                        i12 |= i17;
                    } else {
                        jD = j11;
                    }
                    i12 |= i17;
                } else {
                    jD = j11;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        jbVar2 = jbVar;
                        int i18 = h0VarA0.M(jbVar2) ? 1048576 : 524288;
                        i12 |= i18;
                    } else {
                        jbVar2 = jbVar;
                    }
                    i12 |= i18;
                } else {
                    jbVar2 = jbVar;
                }
                if ((i10 & 12582912) == 0) {
                    i12 |= h0VarA0.t0(function2) ? 8388608 : 4194304;
                }
                if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var3 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var;
                        if (i13 != 0) {
                            jVar2 = null;
                        }
                        if ((i11 & 8) != 0) {
                            androidx.compose.foundation.shape.e eVarE = sc.f19294a.b(h0VarA0, 6).e();
                            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(50);
                            j5VarD = eVarE.d(fVarB, fVarB, fVarB, fVarB);
                            i12 &= -7169;
                        } else {
                            j5VarD = j5Var2;
                        }
                        if ((i11 & 16) != 0) {
                            jL = sc.f19294a.a(h0VarA0, 6).l();
                            i12 &= -57345;
                        } else {
                            jL = j12;
                        }
                        if ((i11 & 32) != 0) {
                            jD = c6.d(jL, h0VarA0, (i12 >> 12) & 14);
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            jbVarB = ib.f17590a.b(0.0f, 0.0f, 0.0f, 0.0f, h0VarA0, 24576, 15);
                            h0Var3 = h0VarA0;
                            i12 &= -3670017;
                        } else {
                            h0Var3 = h0VarA0;
                            jbVarB = jbVar2;
                        }
                        j5Var4 = j5VarD;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                        }
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                        }
                        g0Var3 = g0Var;
                        h0Var3 = h0VarA0;
                        jbVarB = jbVar2;
                        j5Var4 = j5Var2;
                        jL = j12;
                    }
                    h0Var3.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-482679837, i12, -1, "androidx.compose.material.FloatingActionButton (FloatingActionButton.kt:90)");
                    }
                    if (jVar2 == null) {
                        h0Var3.N(36032728);
                        Object objR0 = h0Var3.r0();
                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = androidx.compose.foundation.interaction.i.a();
                            h0Var3.h0(objR0);
                        }
                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                        h0Var3.J();
                    } else {
                        h0Var3.N(1161695);
                        h0Var3.J();
                        jVar4 = jVar2;
                    }
                    Object objR02 = h0Var3.r0();
                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new mb();
                        h0Var3.h0(objR02);
                    }
                    androidx.compose.foundation.interaction.j jVar5 = jVar2;
                    long j15 = jL;
                    long j16 = jD;
                    il.k(function0, androidx.compose.ui.semantics.y.f(g0Var3, false, (Function1) objR02, 1, null), false, j5Var4, j15, j16, null, ((androidx.compose.ui.unit.i) ((androidx.compose.animation.core.p) jbVarB.a(jVar4, h0Var3, (i12 >> 15) & org.objectweb.asm.w.Y1)).getValue()).u(), jVar4, androidx.compose.runtime.internal.a0.e(-1823447062, true, new Function2() { // from class: androidx.compose.material.nb
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return tb.m(jD, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    }, h0Var3, 54), h0Var3, (i12 & 14) | 805306368 | (i12 & 7168) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 68);
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    g0Var2 = g0Var3;
                    jbVar3 = jbVarB;
                    h0Var2 = h0Var3;
                    j5Var3 = j5Var4;
                    j13 = j15;
                    j14 = j16;
                    jVar3 = jVar5;
                } else {
                    h0VarA0.E();
                    g0Var2 = g0Var;
                    h0Var2 = h0VarA0;
                    jVar3 = jVar2;
                    j5Var3 = j5Var2;
                    j13 = j12;
                    j14 = jD;
                    jbVar3 = jbVar2;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ob
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return tb.p(function0, g0Var2, jVar3, j5Var3, j13, j14, jbVar3, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= androidx.media3.exoplayer.i5.R0;
            jVar2 = jVar;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        jVar2 = jVar;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35989c);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5010, key = -1823447062, startOffset = 4590)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit m(long j10, final Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1823447062, i10, -1, "androidx.compose.material.FloatingActionButton.<anonymous> (FloatingActionButton.kt:102)");
            }
            androidx.compose.runtime.y0.f(c7.c().e(Float.valueOf(androidx.compose.ui.graphics.h2.A(j10))), androidx.compose.runtime.internal.a0.e(-1072292694, true, new Function2() { // from class: androidx.compose.material.lb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return tb.n(function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, androidx.compose.runtime.h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = PlaybackException.f47540p2, key = -1072292694, startOffset = 4672)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit n(final Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1072292694, i10, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous> (FloatingActionButton.kt:103)");
            }
            hq.l(sc.f19294a.c(h0Var, 6).e(), androidx.compose.runtime.internal.a0.e(-1686273317, true, new Function2() { // from class: androidx.compose.material.pb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return tb.o(function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4994, key = -1686273317, startOffset = 4736)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit o(Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1686273317, i10, -1, "androidx.compose.material.FloatingActionButton.<anonymous>.<anonymous>.<anonymous> (FloatingActionButton.kt:104)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            float f10 = f19391a;
            androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.a(aVar, f10, f10);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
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
    public static final Unit p(Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, jb jbVar, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(function0, g0Var, jVar, j5Var, j10, j11, jbVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}