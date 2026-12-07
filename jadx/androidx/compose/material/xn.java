package androidx.compose.material;

import androidx.compose.runtime.h0;
import androidx.compose.ui.layout.t2;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u009c\u0001\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u000423\b\u0002\u0010\u0010\u001a-\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a¦\u0001\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u001623\b\u0002\u0010\u0010\u001a-\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"", "selectedTabIndex", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Lkotlin/Function1;", "", "Landroidx/compose/material/fn;", "Lkotlin/ParameterName;", "name", "tabPositions", "", "Landroidx/compose/runtime/q;", "Landroidx/compose/ui/n0;", "indicator", "Lkotlin/Function0;", "divider", "tabs", "t", "(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "edgePadding", "m", "(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "a", "F", "ScrollableTabRowMinimumTabWidth", "Landroidx/compose/animation/core/n;", "", "b", "Landroidx/compose/animation/core/n;", "ScrollableTabRowScrollSpec", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,491:1\n70#2,6:492\n34#2,6:498\n34#2,6:504\n150#2,3:510\n34#2,6:513\n153#2:519\n168#2,13:520\n34#2,6:541\n34#2,6:547\n34#2,6:553\n150#2,3:559\n34#2,6:562\n153#2:568\n34#2,6:569\n1#3:533\n68#4:534\n1047#5,6:535\n1047#5,3:582\n1050#5,3:586\n1047#5,6:589\n1047#5,6:595\n615#6:575\n612#6,6:576\n613#7:585\n113#8:601\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n*L\n168#1:492,6\n172#1:498,6\n178#1:504,6\n158#1:510,3\n158#1:513,6\n158#1:519\n162#1:520,13\n271#1:541,6\n279#1:547,6\n294#1:553,6\n257#1:559,3\n257#1:562,6\n257#1:568\n261#1:569,6\n165#1:534\n152#1:535,6\n240#1:582,3\n240#1:586,3\n242#1:589,6\n251#1:595,6\n240#1:575\n240#1:576,6\n240#1:585\n486#1:601\n*E\n"})
public final class xn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19878a = 90;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.n<Float> f19879b = androidx.compose.animation.core.o.t(250, 0, androidx.compose.animation.core.v0.d(), 2, null);

    /* JADX WARN: Removed duplicated region for block: B:126:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    @androidx.compose.runtime.internal.k0(endOffset = 14906, key = -1291546575, startOffset = 11238)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(final int i10, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        long jH;
        long jD;
        int i14;
        float f11;
        int i15;
        Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final long j12;
        final long j13;
        final float f12;
        final Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        androidx.compose.runtime.o7 o7VarC0;
        float fK;
        androidx.compose.ui.g0 g0Var3;
        Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2D;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1291546575);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i17 = i12 & 2;
        if (i17 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    jH = j10;
                    int i18 = h0VarA0.U(jH) ? 256 : 128;
                    i13 |= i18;
                } else {
                    jH = j10;
                }
                i13 |= i18;
            } else {
                jH = j10;
            }
            if ((i11 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    jD = j11;
                    int i19 = h0VarA0.U(jD) ? 2048 : 1024;
                    i13 |= i19;
                } else {
                    jD = j11;
                }
                i13 |= i19;
            } else {
                jD = j11;
            }
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i11 & 24576) == 0) {
                    f11 = f10;
                    i13 |= h0VarA0.R(f11) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 == 0) {
                    if ((196608 & i11) == 0) {
                        function32 = function3;
                        i13 |= h0VarA0.t0(function32) ? 131072 : 65536;
                    }
                    i16 = i12 & 64;
                    if (i16 == 0) {
                        i13 |= 1572864;
                    } else if ((i11 & 1572864) == 0) {
                        i13 |= h0VarA0.t0(function2) ? 1048576 : 524288;
                    }
                    if ((i11 & 12582912) == 0) {
                        i13 |= h0VarA0.t0(function22) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i13 & 4793491) == 4793490, i13 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var2 = g0Var;
                        j12 = jH;
                        j13 = jD;
                        f12 = f11;
                        function33 = function32;
                        function23 = function2;
                    } else {
                        h0VarA0.u0();
                        if ((i11 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            if ((i12 & 4) != 0) {
                                jH = c6.h(sc.f19294a.a(h0VarA0, 6));
                                i13 &= -897;
                            }
                            if ((i12 & 8) != 0) {
                                jD = c6.d(jH, h0VarA0, (i13 >> 6) & 14);
                                i13 &= -7169;
                            }
                            fK = i14 != 0 ? kn.f17952a.k() : f11;
                            Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E = i15 != 0 ? androidx.compose.runtime.internal.a0.e(-233732148, true, new Function3() { // from class: androidx.compose.material.ln
                                @Override // kotlin.jvm.functions.Function3
                                public final Object r(Object obj, Object obj2, Object obj3) {
                                    return xn.n(i10, (List) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                }
                            }, h0VarA0, 54) : function32;
                            if (i16 != 0) {
                                function2D = z6.f20073a.d();
                                Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35 = function3E;
                                g0Var3 = g0Var4;
                                function34 = function35;
                            } else {
                                Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36 = function3E;
                                g0Var3 = g0Var4;
                                function34 = function36;
                                function2D = function2;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i12 & 4) != 0) {
                                i13 &= -897;
                            }
                            if ((i12 & 8) != 0) {
                                i13 &= -7169;
                            }
                            function2D = function2;
                            fK = f11;
                            function34 = function32;
                            g0Var3 = g0Var;
                        }
                        long j14 = jH;
                        long j15 = jD;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-1291546575, i13, -1, "androidx.compose.material.ScrollableTabRow (TabRow.kt:236)");
                        }
                        final Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function37 = function34;
                        final float f13 = fK;
                        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24 = function2D;
                        h0Var2 = h0VarA0;
                        il.j(g0Var3, null, j14, j15, null, 0.0f, androidx.compose.runtime.internal.a0.e(-1575164555, true, new Function2() { // from class: androidx.compose.material.on
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xn.o(f13, function22, function24, function37, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0Var2, ((i13 >> 3) & 14) | 1572864 | (i13 & 896) | (i13 & 7168), 50);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        function33 = function34;
                        function23 = function24;
                        f12 = fK;
                        g0Var2 = g0Var3;
                        j12 = j14;
                        j13 = j15;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.pn
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xn.s(i10, g0Var2, j12, j13, f12, function33, function23, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= n.c.f61245m;
                function32 = function3;
                i16 = i12 & 64;
                if (i16 == 0) {
                }
                if ((i11 & 12582912) == 0) {
                }
                if (h0VarA0.r((i13 & 4793491) == 4793490, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            f11 = f10;
            i15 = i12 & 32;
            if (i15 == 0) {
            }
            function32 = function3;
            i16 = i12 & 64;
            if (i16 == 0) {
            }
            if ((i11 & 12582912) == 0) {
            }
            if (h0VarA0.r((i13 & 4793491) == 4793490, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        f11 = f10;
        i15 = i12 & 32;
        if (i15 == 0) {
        }
        function32 = function3;
        i16 = i12 & 64;
        if (i16 == 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        if (h0VarA0.r((i13 & 4793491) == 4793490, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 11740, key = -233732148, startOffset = 11615)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit n(int i10, List list, androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-233732148, i11, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:232)");
        }
        kn knVar = kn.f17952a;
        knVar.g(knVar.l(androidx.compose.ui.g0.O, (fn) list.get(i10)), 0.0f, 0L, h0Var, 3072, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 14904, key = -1575164555, startOffset = 11975)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit o(final float f10, final Function2 function2, final Function2 function22, final Function3 function3, final int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1575164555, i11, -1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:238)");
            }
            androidx.compose.foundation.m6 m6VarF = androidx.compose.foundation.b6.f(0, h0Var, 0, 1);
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            boolean zM = h0Var.M(m6VarF) | h0Var.M(r0Var);
            Object objR02 = h0Var.r0();
            if (zM || objR02 == aVar.a()) {
                objR02 = new ci(m6VarF, r0Var);
                h0Var.h0(objR02);
            }
            final ci ciVar = (ci) objR02;
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.l.b(androidx.compose.foundation.selection.c.b(androidx.compose.foundation.b6.e(androidx.compose.foundation.layout.u9.H(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), androidx.compose.ui.e.f31990a.o(), false, 2, null), m6VarF, false, null, false, 14, null)));
            boolean zR = h0Var.R(f10) | h0Var.M(function2) | h0Var.M(function22) | h0Var.M(function3) | h0Var.t0(ciVar) | h0Var.T(i10);
            Object objR03 = h0Var.r0();
            if (zR || objR03 == aVar.a()) {
                Object obj = new Function2() { // from class: androidx.compose.material.tn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return xn.p(f10, function2, function22, ciVar, i10, function3, (androidx.compose.ui.layout.n3) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                };
                h0Var.h0(obj);
                objR03 = obj;
            }
            androidx.compose.ui.layout.k3.a(g0VarB, (Function2) objR03, h0Var, 0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 p(float f10, Function2 function2, final Function2 function22, final ci ciVar, final int i10, final Function3 function3, final androidx.compose.ui.layout.n3 n3Var, final androidx.compose.ui.unit.c cVar) {
        int iF8 = n3Var.f8(f19878a);
        final int iF82 = n3Var.f8(f10);
        long jD = androidx.compose.ui.unit.c.d(cVar.x(), iF8, 0, 0, 0, 14, null);
        List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(yn.Tabs, function2);
        final ArrayList arrayList = new ArrayList(listW6.size());
        int size = listW6.size();
        for (int iA = 0; iA < size; iA = androidx.compose.foundation.lazy.layout.h1.a(listW6.get(iA), jD, arrayList, iA, 1)) {
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f108334a = iF82 * 2;
        final Ref.IntRef intRef2 = new Ref.IntRef();
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) arrayList.get(i11);
            intRef.f108334a = t2Var.w1() + intRef.f108334a;
            intRef2.f108334a = Math.max(intRef2.f108334a, t2Var.t1());
        }
        return androidx.compose.ui.layout.h1.h8(n3Var, intRef.f108334a, intRef2.f108334a, null, new Function1() { // from class: androidx.compose.material.un
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xn.q(iF82, arrayList, n3Var, function22, ciVar, i10, cVar, intRef, intRef2, function3, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(int i10, List list, androidx.compose.ui.layout.n3 n3Var, Function2 function2, ci ciVar, int i11, androidx.compose.ui.unit.c cVar, Ref.IntRef intRef, Ref.IntRef intRef2, final Function3 function3, t2.a aVar) {
        final ArrayList arrayList = new ArrayList();
        int size = list.size();
        int iW1 = i10;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) list.get(i12);
            t2.a.e0(aVar, t2Var, iW1, 0, 0.0f, 4, null);
            arrayList.add(new fn(n3Var.I4(iW1), n3Var.I4(t2Var.w1()), null));
            iW1 += t2Var.w1();
        }
        List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(yn.Divider, function2);
        int size2 = listW6.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.e1 e1Var = listW6.get(i13);
            long jX = cVar.x();
            int i14 = intRef.f108334a;
            androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(jX, i14, i14, 0, 0, 8, null));
            t2.a.e0(aVar, t2VarZ0, 0, intRef2.f108334a - t2VarZ0.t1(), 0.0f, 4, null);
        }
        List<androidx.compose.ui.layout.e1> listW62 = n3Var.w6(yn.Indicator, new androidx.compose.runtime.internal.z(-43203918, true, new Function2() { // from class: androidx.compose.material.nn
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return xn.r(function3, arrayList, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
            }
        }));
        int size3 = listW62.size();
        for (int i15 = 0; i15 < size3; i15++) {
            t2.a.e0(aVar, listW62.get(i15).Z0(androidx.compose.ui.unit.c.f37204b.c(intRef.f108334a, intRef2.f108334a)), 0, 0, 0.0f, 4, null);
        }
        ciVar.c(n3Var, i10, arrayList, i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 14456, key = -43203918, startOffset = 14429)
    @androidx.compose.runtime.q
    public static final Unit r(Function3 function3, List list, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-43203918, i10, -1, "androidx.compose.material.ScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:292)");
            }
            function3.r(list, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(int i10, androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, Function3 function3, Function2 function2, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        m(i10, g0Var, j10, j11, f10, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    @androidx.compose.runtime.internal.k0(endOffset = 8730, key = 113221600, startOffset = 6622)
    @androidx.compose.runtime.q
    @androidx.compose.ui.n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(final int i10, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        long jH;
        long jD;
        int i14;
        Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final long j12;
        final long j13;
        final Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        final Function3<? super List<fn>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E;
        int i16;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2C;
        long j14;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(113221600);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i19 = i12 & 2;
        if (i19 != 0) {
            i13 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    jH = j10;
                    int i20 = h0VarA0.U(jH) ? 256 : 128;
                    i13 |= i20;
                } else {
                    jH = j10;
                }
                i13 |= i20;
            } else {
                jH = j10;
            }
            if ((i11 & 3072) != 0) {
                jD = j11;
                i13 |= ((i12 & 8) == 0 && h0VarA0.U(jD)) ? 2048 : 1024;
            } else {
                jD = j11;
            }
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else {
                if ((i11 & 24576) == 0) {
                    function32 = function3;
                    i13 |= h0VarA0.t0(function32) ? 16384 : 8192;
                }
                i15 = i12 & 32;
                if (i15 == 0) {
                    if ((196608 & i11) == 0) {
                        function23 = function2;
                        i13 |= h0VarA0.t0(function23) ? 131072 : 65536;
                    }
                    if ((i11 & 1572864) == 0) {
                        i13 |= h0VarA0.t0(function22) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((i13 & 599187) == 599186, i13 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var2 = g0Var;
                        j12 = jH;
                        j13 = jD;
                        function33 = function32;
                        function24 = function23;
                    } else {
                        h0VarA0.u0();
                        if ((i11 & 1) == 0 || h0VarA0.H()) {
                            g0Var3 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            if ((i12 & 4) != 0) {
                                jH = c6.h(sc.f19294a.a(h0VarA0, 6));
                                i13 &= -897;
                            }
                            if ((i12 & 8) != 0) {
                                jD = c6.d(jH, h0VarA0, (i13 >> 6) & 14);
                                i13 &= -7169;
                            }
                            function3E = i14 != 0 ? androidx.compose.runtime.internal.a0.e(1896966245, true, new Function3() { // from class: androidx.compose.material.vn
                                @Override // kotlin.jvm.functions.Function3
                                public final Object r(Object obj, Object obj2, Object obj3) {
                                    return xn.u(i10, (List) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                }
                            }, h0VarA0, 54) : function32;
                            if (i15 != 0) {
                                long j15 = jH;
                                i16 = i13;
                                function2C = z6.f20073a.c();
                                j14 = j15;
                                i17 = 1572864;
                            }
                            long j16 = jD;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                i18 = i17;
                            } else {
                                i18 = i17;
                                androidx.compose.runtime.j0.Q(113221600, i16, -1, "androidx.compose.material.TabRow (TabRow.kt:145)");
                            }
                            h0Var2 = h0VarA0;
                            il.j(androidx.compose.foundation.selection.c.b(g0Var3), null, j14, j16, null, 0.0f, androidx.compose.runtime.internal.a0.e(-638448612, true, new Function2() { // from class: androidx.compose.material.wn
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return xn.v(function22, function2C, function3E, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0Var2, (i16 & 896) | i18 | (i16 & 7168), 50);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var2 = g0Var3;
                            function33 = function3E;
                            j13 = j16;
                            function24 = function2C;
                            j12 = j14;
                        } else {
                            h0VarA0.E();
                            if ((i12 & 4) != 0) {
                                i13 &= -897;
                            }
                            if ((i12 & 8) != 0) {
                                i13 &= -7169;
                            }
                            g0Var3 = g0Var;
                            function3E = function32;
                        }
                        j14 = jH;
                        i17 = 1572864;
                        i16 = i13;
                        function2C = function23;
                        long j162 = jD;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        h0Var2 = h0VarA0;
                        il.j(androidx.compose.foundation.selection.c.b(g0Var3), null, j14, j162, null, 0.0f, androidx.compose.runtime.internal.a0.e(-638448612, true, new Function2() { // from class: androidx.compose.material.wn
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xn.v(function22, function2C, function3E, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0Var2, (i16 & 896) | i18 | (i16 & 7168), 50);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var2 = g0Var3;
                        function33 = function3E;
                        j13 = j162;
                        function24 = function2C;
                        j12 = j14;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.mn
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return xn.z(i10, g0Var2, j12, j13, function33, function24, function22, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i13 |= n.c.f61245m;
                function23 = function2;
                if ((i11 & 1572864) == 0) {
                }
                if (h0VarA0.r((i13 & 599187) == 599186, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function32 = function3;
            i15 = i12 & 32;
            if (i15 == 0) {
            }
            function23 = function2;
            if ((i11 & 1572864) == 0) {
            }
            if (h0VarA0.r((i13 & 599187) == 599186, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i11 & 3072) != 0) {
        }
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        function32 = function3;
        i15 = i12 & 32;
        if (i15 == 0) {
        }
        function23 = function2;
        if ((i11 & 1572864) == 0) {
        }
        if (h0VarA0.r((i13 & 599187) == 599186, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7052, key = 1896966245, startOffset = 6927)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit u(int i10, List list, androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1896966245, i11, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:141)");
        }
        kn knVar = kn.f17952a;
        knVar.g(knVar.l(androidx.compose.ui.g0.O, (fn) list.get(i10)), 0.0f, 0L, h0Var, 3072, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8728, key = -638448612, startOffset = 7336)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit v(final Function2 function2, final Function2 function22, final Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-638448612, i10, -1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:151)");
            }
            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null);
            boolean zM = h0Var.M(function2) | h0Var.M(function22) | h0Var.M(function3);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function2() { // from class: androidx.compose.material.qn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return xn.w(function2, function22, function3, (androidx.compose.ui.layout.n3) obj, (androidx.compose.ui.unit.c) obj2);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.layout.k3.a(g0VarH, (Function2) objR0, h0Var, 6, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 w(Function2 function2, final Function2 function22, final Function3 function3, final androidx.compose.ui.layout.n3 n3Var, final androidx.compose.ui.unit.c cVar) {
        Object obj;
        final int iP = androidx.compose.ui.unit.c.p(cVar.x());
        List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(yn.Tabs, function2);
        int size = listW6.size();
        int i10 = iP / size;
        final ArrayList arrayList = new ArrayList(listW6.size());
        int size2 = listW6.size();
        int iA = 0;
        while (iA < size2) {
            int i11 = i10;
            iA = androidx.compose.foundation.lazy.layout.h1.a(listW6.get(iA), androidx.compose.ui.unit.c.d(cVar.x(), i11, i11, 0, 0, 12, null), arrayList, iA, 1);
            i10 = i11;
        }
        final int i12 = i10;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            int iT1 = ((androidx.compose.ui.layout.t2) obj).t1();
            int iL = CollectionsKt.L(arrayList);
            int i13 = 1;
            if (1 <= iL) {
                while (true) {
                    Object obj2 = arrayList.get(i13);
                    int iT12 = ((androidx.compose.ui.layout.t2) obj2).t1();
                    if (iT1 < iT12) {
                        obj = obj2;
                        iT1 = iT12;
                    }
                    if (i13 == iL) {
                        break;
                    }
                    i13++;
                }
            }
        }
        androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) obj;
        int iT13 = t2Var != null ? t2Var.t1() : 0;
        final ArrayList arrayList2 = new ArrayList(size);
        for (int i14 = 0; i14 < size; i14++) {
            arrayList2.add(new fn(n3Var.I4(i12) * i14, n3Var.I4(i12), defaultConstructorMarker));
        }
        final int i15 = iT13;
        return androidx.compose.ui.layout.h1.h8(n3Var, iP, i15, null, new Function1() { // from class: androidx.compose.material.rn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return xn.x(arrayList, n3Var, function22, i12, cVar, i15, function3, arrayList2, iP, (t2.a) obj3);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(List list, androidx.compose.ui.layout.n3 n3Var, Function2 function2, int i10, androidx.compose.ui.unit.c cVar, int i11, final Function3 function3, final List list2, int i12, t2.a aVar) {
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i13), i13 * i10, 0, 0.0f, 4, null);
        }
        List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(yn.Divider, function2);
        int size2 = listW6.size();
        for (int i14 = 0; i14 < size2; i14++) {
            androidx.compose.ui.layout.t2 t2VarZ0 = listW6.get(i14).Z0(androidx.compose.ui.unit.c.d(cVar.x(), 0, 0, 0, 0, 11, null));
            t2.a.e0(aVar, t2VarZ0, 0, i11 - t2VarZ0.t1(), 0.0f, 4, null);
        }
        List<androidx.compose.ui.layout.e1> listW62 = n3Var.w6(yn.Indicator, new androidx.compose.runtime.internal.z(-220665376, true, new Function2() { // from class: androidx.compose.material.sn
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return xn.y(function3, list2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
            }
        }));
        int size3 = listW62.size();
        for (int i15 = 0; i15 < size3; i15++) {
            t2.a.e0(aVar, listW62.get(i15).Z0(androidx.compose.ui.unit.c.f37204b.c(i12, i11)), 0, 0, 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8540, key = -220665376, startOffset = 8513)
    @androidx.compose.runtime.q
    public static final Unit y(Function3 function3, List list, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-220665376, i10, -1, "androidx.compose.material.TabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:176)");
            }
            function3.r(list, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(int i10, androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, Function2 function2, Function2 function22, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        t(i10, g0Var, j10, j11, function3, function2, function22, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }
}