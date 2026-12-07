package androidx.compose.material;

import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: SwipeToDismiss.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0083\u0001\u0010\u0016\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000e0\u00022\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u00132\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/material/z7;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material/y7;", "o", "(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/y7;", "state", "Landroidx/compose/ui/g0;", "modifier", "", "Landroidx/compose/material/u7;", "directions", "Landroidx/compose/material/lq;", "dismissThresholds", "Landroidx/compose/foundation/layout/f9;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "background", "dismissContent", "h", "(Landroidx/compose/material/y7;Landroidx/compose/ui/g0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "from", "to", "n", "(Landroidx/compose/material/z7;Landroidx/compose/material/z7;)Landroidx/compose/material/u7;", "Landroidx/compose/ui/unit/i;", "a", "F", "DISMISS_THRESHOLD", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwipeToDismiss.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismiss.kt\nandroidx/compose/material/SwipeToDismissKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,227:1\n1047#2,6:228\n1047#2,6:234\n1047#2,6:240\n1047#2,6:249\n1047#2,6:333\n32#3:246\n80#4:247\n75#5:248\n70#6:255\n67#6,9:256\n77#6:383\n79#7,6:265\n86#7,3:280\n89#7,2:289\n79#7,6:302\n86#7,3:317\n89#7,2:326\n93#7:331\n79#7,6:349\n86#7,3:364\n89#7,2:373\n93#7:378\n93#7:382\n347#8,9:271\n356#8:291\n347#8,9:308\n356#8,3:328\n347#8,9:355\n356#8,3:375\n357#8,2:380\n4206#9,6:283\n4206#9,6:320\n4206#9,6:367\n99#10:292\n96#10,9:293\n106#10:332\n99#10:339\n96#10,9:340\n106#10:379\n113#11:384\n*S KotlinDebug\n*F\n+ 1 SwipeToDismiss.kt\nandroidx/compose/material/SwipeToDismissKt\n*L\n135#1:228,6\n137#1:234,6\n161#1:240,6\n175#1:249,6\n201#1:333,6\n201#1:246\n201#1:247\n169#1:248\n182#1:255\n182#1:256,9\n182#1:383\n182#1:265,6\n182#1:280,3\n182#1:289,2\n198#1:302,6\n198#1:317,3\n198#1:326,2\n198#1:331\n199#1:349,6\n199#1:364,3\n199#1:373,2\n199#1:378\n182#1:382\n182#1:271,9\n182#1:291\n198#1:308,9\n198#1:328,3\n199#1:355,9\n199#1:375,3\n182#1:380,2\n182#1:283,6\n198#1:320,6\n199#1:367,6\n198#1:292\n198#1:293,9\n198#1:332\n199#1:339\n199#1:340,9\n199#1:379\n226#1:384\n*E\n"})
public final class rl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19211a = 56;

    public static /* synthetic */ boolean d(z7 z7Var) {
        return true;
    }

    public static y7 e(z7 z7Var, Function1 function1) {
        return new y7(z7Var, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.internal.k0(endOffset = 8132, key = -9746411, startOffset = 6209)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @ga
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(@qd.l final y7 y7Var, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Set<? extends u7> set, @qd.m Function1<? super u7, ? extends lq> function1, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        y7 y7Var2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Set<? extends u7> set2;
        int i14;
        Function1<? super u7, ? extends lq> function12;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        final androidx.compose.ui.g0 g0Var3;
        final Set<? extends u7> set3;
        final Function1<? super u7, ? extends lq> function13;
        androidx.compose.runtime.o7 o7VarC0;
        int i15;
        androidx.compose.ui.g0 g0Var4;
        boolean z10;
        final Function1<? super u7, ? extends lq> function14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-9746411);
        if ((i10 & 6) == 0) {
            y7Var2 = y7Var;
            i12 = (h0VarA0.M(y7Var2) ? 4 : 2) | i10;
        } else {
            y7Var2 = y7Var;
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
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
                    set2 = set;
                    i12 |= h0VarA0.t0(set2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 3072) == 0) {
                        function12 = function1;
                        i12 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        function33 = function3;
                        i12 |= h0VarA0.t0(function33) ? 16384 : 8192;
                    } else {
                        function33 = function3;
                    }
                    if ((196608 & i10) != 0) {
                        function34 = function32;
                        i12 |= h0VarA0.t0(function34) ? 131072 : 65536;
                    } else {
                        function34 = function32;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        set3 = set2;
                        function13 = function12;
                    } else {
                        if (i16 != 0) {
                            g0Var4 = androidx.compose.ui.g0.O;
                            i15 = i14;
                        } else {
                            i15 = i14;
                            g0Var4 = g0Var2;
                        }
                        final Set<? extends u7> setU = i13 != 0 ? SetsKt.u(u7.EndToStart, u7.StartToEnd) : set2;
                        if (i15 != 0) {
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new ml();
                                h0VarA0.h0(objR0);
                            }
                            function14 = (Function1) objR0;
                            z10 = true;
                        } else {
                            z10 = true;
                            function14 = function12;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-9746411, i12, -1, "androidx.compose.material.SwipeToDismiss (SwipeToDismiss.kt:166)");
                        }
                        final y7 y7Var3 = y7Var2;
                        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35 = function33;
                        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36 = function34;
                        Set<? extends u7> set4 = setU;
                        androidx.compose.foundation.layout.m0.d(g0Var4, null, false, androidx.compose.runtime.internal.a0.e(-1281726977, z10, new Function3() { // from class: androidx.compose.material.nl
                            @Override // kotlin.jvm.functions.Function3
                            public final Object r(Object obj, Object obj2, Object obj3) {
                                return rl.j(setU, function14, y7Var3, function35, function36, (androidx.compose.foundation.layout.n0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, ((i12 >> 3) & 14) | 3072, 6);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        set3 = set4;
                        g0Var3 = g0Var4;
                        function13 = function14;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.ol
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return rl.m(y7Var, g0Var3, set3, function13, function3, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 3072;
                function12 = function1;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            set2 = set;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            function12 = function1;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        set2 = set;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        function12 = function1;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hb i(u7 u7Var) {
        return new hb(f19211a, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 8132, key = -1281726977, startOffset = 6613)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit j(Set set, final Function1 function1, final y7 y7Var, Function3 function3, Function3 function32, androidx.compose.foundation.layout.n0 n0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.foundation.layout.n0 n0Var2;
        int i11;
        if ((i10 & 6) == 0) {
            n0Var2 = n0Var;
            i11 = i10 | (h0Var.M(n0Var2) ? 4 : 2);
        } else {
            n0Var2 = n0Var;
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1281726977, i11, -1, "androidx.compose.material.SwipeToDismiss.<anonymous> (SwipeToDismiss.kt:167)");
            }
            float fP = androidx.compose.ui.unit.c.p(n0Var2.j());
            boolean z10 = h0Var.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl;
            Float fValueOf = Float.valueOf(0.0f);
            z7 z7Var = z7.Default;
            Map mapJ0 = MapsKt.j0(new Pair(fValueOf, z7Var));
            u7 u7Var = u7.StartToEnd;
            if (set.contains(u7Var)) {
                Pair pair = new Pair(Float.valueOf(fP), z7.DismissedToEnd);
                mapJ0.put(pair.e(), pair.f());
            }
            u7 u7Var2 = u7.EndToStart;
            if (set.contains(u7Var2)) {
                Pair pair2 = new Pair(Float.valueOf(-fP), z7.DismissedToStart);
                mapJ0.put(pair2.e(), pair2.f());
            }
            boolean zM = h0Var.M(function1);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function2() { // from class: androidx.compose.material.pl
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return rl.k(function1, (z7) obj, (z7) obj2);
                    }
                };
                h0Var.h0(objR0);
            }
            Function2 function2 = (Function2) objR0;
            float f10 = set.contains(u7Var2) ? 10.0f : 20.0f;
            float f11 = set.contains(u7Var) ? 10.0f : 20.0f;
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean z11 = true;
            androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Horizontal;
            if (y7Var.t() != z7Var) {
                z11 = false;
            }
            androidx.compose.ui.g0 g0VarU = xl.u(aVar, y7Var, mapJ0, u3Var, (288 & 8) != 0 ? true : z11, (288 & 16) != 0 ? false : z10, (288 & 32) != 0 ? null : null, (288 & 64) != 0 ? new wl() : function2, (288 & 128) != 0 ? sl.d(sl.f19339a, mapJ0.keySet(), 0.0f, 0.0f, 6, null) : new fh(fP, f10, f11), (288 & 256) != 0 ? sl.f19339a.b() : 0.0f);
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarU);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
            Function2 function2A = n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            androidx.compose.ui.g0 g0VarF = androidx.compose.foundation.layout.i0.f10045a.f(aVar);
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.f10416a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(tVar.w(), aVar2.w(), h0Var, 0);
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarF);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B2);
            } else {
                h0Var.v();
            }
            Function2 function2A2 = n.a(aVar3, h0Var, f1VarE, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                o.a(iJ2, h0Var, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar3.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            function3.r(h9Var, h0Var, 6);
            h0Var.y();
            boolean zM2 = h0Var.M(y7Var);
            Object objR02 = h0Var.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material.ql
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return rl.l(y7Var, (androidx.compose.ui.unit.e) obj);
                    }
                };
                h0Var.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarJ = androidx.compose.foundation.layout.q7.j(aVar, (Function1) objR02);
            androidx.compose.ui.layout.f1 f1VarE2 = androidx.compose.foundation.layout.c9.e(tVar.w(), aVar2.w(), h0Var, 0);
            int iJ3 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0Var.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0Var, g0VarJ);
            Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B3);
            } else {
                h0Var.v();
            }
            Function2 function2A3 = n.a(aVar3, h0Var, f1VarE2, h0Var, z0VarU3);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ3))) {
                o.a(iJ3, h0Var, iJ3, function2A3);
            }
            function32.r(h9Var, h0Var, j.a(aVar3, h0Var, g0VarN3, 6));
            h0Var.y();
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lq k(Function1 function1, z7 z7Var, z7 z7Var2) {
        u7 u7VarN = n(z7Var, z7Var2);
        Intrinsics.m(u7VarN);
        return (lq) function1.invoke(u7VarN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r l(y7 y7Var, androidx.compose.ui.unit.e eVar) {
        return androidx.compose.ui.unit.r.c((((long) MathKt.L0(((Number) y7Var.z().getValue()).floatValue())) << 32) | (((long) 0) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(y7 y7Var, androidx.compose.ui.g0 g0Var, Set set, Function1 function1, Function3 function3, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(y7Var, g0Var, set, function1, function3, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final u7 n(z7 z7Var, z7 z7Var2) {
        if (z7Var == z7Var2 && z7Var == z7.Default) {
            return null;
        }
        if (z7Var == z7Var2 && z7Var == z7.DismissedToEnd) {
            return u7.StartToEnd;
        }
        if (z7Var == z7Var2 && z7Var == z7.DismissedToStart) {
            return u7.EndToStart;
        }
        z7 z7Var3 = z7.Default;
        if (z7Var == z7Var3 && z7Var2 == z7.DismissedToEnd) {
            return u7.StartToEnd;
        }
        if (z7Var == z7Var3 && z7Var2 == z7.DismissedToStart) {
            return u7.EndToStart;
        }
        if (z7Var == z7.DismissedToEnd && z7Var2 == z7Var3) {
            return u7.StartToEnd;
        }
        if (z7Var == z7.DismissedToStart && z7Var2 == z7Var3) {
            return u7.EndToStart;
        }
        return null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5455, key = -1753522702, startOffset = 5167)
    @qd.l
    @ga
    @androidx.compose.runtime.q
    public static final y7 o(@qd.m final z7 z7Var, @qd.m final Function1<? super z7, Boolean> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            z7Var = z7.Default;
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new kl();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1753522702, i10, -1, "androidx.compose.material.rememberDismissState (SwipeToDismiss.kt:135)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<y7, z7> d0VarC = y7.f19910s.c(function1);
        boolean z10 = true;
        boolean z11 = (((i10 & 14) ^ 6) > 4 && h0Var.T(z7Var.ordinal())) || (i10 & 6) == 4;
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.M(function1)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.material.ll
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return rl.e(z7Var, function1);
                }
            };
            h0Var.h0(objR02);
        }
        y7 y7Var = (y7) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return y7Var;
    }

    private static final boolean p(z7 z7Var) {
        return true;
    }

    private static final y7 q(z7 z7Var, Function1 function1) {
        return new y7(z7Var, function1);
    }
}