package u9;

import androidx.compose.foundation.a2;
import androidx.compose.foundation.e4;
import androidx.compose.foundation.layout.s0;
import androidx.compose.foundation.q0;
import androidx.compose.material3.bx;
import androidx.compose.material3.ht;
import androidx.compose.material3.ni;
import androidx.compose.material3.od;
import androidx.compose.material3.q50;
import androidx.compose.material3.qj;
import androidx.compose.material3.wj;
import androidx.compose.material3.xi;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.y8;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.v4;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import com.sand.airdroidkid.common.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MainAppDropdownConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a[\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lu9/s;", "config", "Landroidx/compose/ui/g0;", "modifier", "", "isExpanded", "showDirectlyIfOnlyOneItem", "Lkotlin/Function0;", "", "onToggleExpanded", "onDismissRequest", "i", "(Lu9/s;Landroidx/compose/ui/g0;Ljava/lang/Boolean;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "internalExpanded", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainAppDropdownConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainAppDropdownConfig.kt\ncom/sand/airdroidkid/common/ui/chatui/component/MainAppDropdownConfigKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,142:1\n1047#2,6:143\n1047#2,6:149\n1047#2,6:155\n1047#2,6:162\n1047#2,6:168\n1047#2,6:215\n118#3:161\n118#3:209\n70#4:174\n68#4,8:175\n77#4:208\n81#5,6:183\n88#5,6:198\n96#5:207\n402#6,9:189\n411#6,3:204\n85#7:210\n117#7,2:211\n1878#8,2:213\n1880#8:221\n*S KotlinDebug\n*F\n+ 1 MainAppDropdownConfig.kt\ncom/sand/airdroidkid/common/ui/chatui/component/MainAppDropdownConfigKt\n*L\n61#1:143,6\n63#1:149,6\n64#1:155,6\n74#1:162,6\n76#1:168,6\n125#1:215,6\n72#1:161\n101#1:209\n69#1:174\n69#1:175,8\n69#1:208\n69#1:183,6\n69#1:198,6\n69#1:207\n69#1:189,9\n69#1:204,3\n61#1:210\n61#1:211,2\n110#1:213,2\n110#1:221\n*E\n"})
public final class b0 {
    /* JADX WARN: Removed duplicated region for block: B:149:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    @k0(endOffset = 5677, key = -1047053969, startOffset = 2038)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final s config, @qd.m g0 g0Var, @qd.m Boolean bool, boolean z10, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        g0 g0Var2;
        int i13;
        Boolean bool2;
        int i14;
        boolean z11;
        int i15;
        Function0<Unit> function03;
        int i16;
        Function0<Unit> function04;
        final g0 g0Var3;
        final Boolean bool3;
        final Function0<Unit> function05;
        final Function0<Unit> function06;
        final boolean z12;
        o7 o7VarC0;
        final Function0<Unit> function07;
        final Function0<Unit> function08;
        long jM;
        boolean z13;
        final boolean z14;
        boolean z15;
        Intrinsics.p(config, "config");
        h0 h0VarA0 = h0Var.a0(-1047053969);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(config) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    bool2 = bool;
                    i12 |= h0VarA0.M(bool2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            function03 = function0;
                            i12 |= h0VarA0.t0(function03) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                            function04 = function02;
                        } else {
                            function04 = function02;
                            if ((i10 & n.c.f61245m) == 0) {
                                i12 |= h0VarA0.t0(function04) ? 131072 : 65536;
                            }
                        }
                        if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                            g0 g0Var4 = i17 != 0 ? g0.O : g0Var2;
                            Boolean bool4 = i13 != 0 ? null : bool2;
                            boolean z16 = i14 != 0 ? false : z11;
                            Function0<Unit> function09 = i15 != 0 ? null : function03;
                            if (i16 != 0) {
                                function04 = null;
                            }
                            if (j0.G()) {
                                j0.Q(-1047053969, i12, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDropdown (MainAppDropdownConfig.kt:59)");
                            }
                            Object objR0 = h0VarA0.r0();
                            h0.a aVar = h0.f30440a;
                            if (objR0 == aVar.a()) {
                                objR0 = y8.g(Boolean.FALSE, null, 2, null);
                                h0VarA0.h0(objR0);
                            }
                            final e5 e5Var = (e5) objR0;
                            boolean zBooleanValue = bool4 != null ? bool4.booleanValue() : j(e5Var);
                            if (function09 == null) {
                                h0VarA0.N(1563133963);
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == aVar.a()) {
                                    objR02 = new Function0() { // from class: u9.w
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return b0.l(e5Var);
                                        }
                                    };
                                    h0VarA0.h0(objR02);
                                }
                                function07 = (Function0) objR02;
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(-1196502933);
                                h0VarA0.J();
                                function07 = function09;
                            }
                            if (function04 == null) {
                                h0VarA0.N(1563223863);
                                Object objR03 = h0VarA0.r0();
                                if (objR03 == aVar.a()) {
                                    objR03 = new Function0() { // from class: u9.x
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return b0.m(e5Var);
                                        }
                                    };
                                    h0VarA0.h0(objR03);
                                }
                                h0VarA0.J();
                                function08 = (Function0) objR03;
                            } else {
                                h0VarA0.N(-1196500033);
                                h0VarA0.J();
                                function08 = function04;
                            }
                            final boolean z17 = z16 && config.p().size() == 1;
                            final c0 c0Var = z17 ? (c0) CollectionsKt.L2(config.p()) : null;
                            g0 g0VarA = androidx.compose.ui.draw.l.a(xi.j(g0Var4), androidx.compose.foundation.shape.o.h(4));
                            Object objR04 = h0VarA0.r0();
                            if (objR04 == aVar.a()) {
                                objR04 = androidx.compose.foundation.interaction.i.a();
                                h0VarA0.h0(objR04);
                            }
                            androidx.compose.foundation.interaction.j jVar = (androidx.compose.foundation.interaction.j) objR04;
                            e4 e4VarE = ht.e(true, 0.0f, 0L, 6, null);
                            boolean zP = h0VarA0.P(z17) | h0VarA0.M(c0Var) | h0VarA0.M(function07);
                            Object objR05 = h0VarA0.r0();
                            if (zP || objR05 == aVar.a()) {
                                objR05 = new Function0() { // from class: u9.y
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return b0.n(z17, c0Var, function07);
                                    }
                                };
                                h0VarA0.h0(objR05);
                            }
                            g0 g0VarO = a2.o(g0VarA, jVar, e4VarE, false, null, null, (Function0) objR05, 28, null);
                            f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), false);
                            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                            z0 z0VarU = h0VarA0.u();
                            g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarO);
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
                            androidx.compose.animation.h0.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
                            q9.o(h0VarA0, g0VarN, q0.a(aVar2, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                            if (z17 && c0Var != null) {
                                h0VarA0.N(2035639845);
                                Function2<h0, Integer, Unit> function2G = c0Var.g();
                                if (function2G == null) {
                                    h0VarA0.N(2035639844);
                                    h0VarA0.J();
                                } else {
                                    h0VarA0.N(-349976195);
                                    function2G.invoke(h0VarA0, 0);
                                    h0VarA0.J();
                                    Unit unit = Unit.f107790a;
                                }
                                h0VarA0.J();
                            } else if (config.k() != null) {
                                h0VarA0.N(2035691615);
                                config.k().invoke(h0VarA0, 0);
                                h0VarA0.J();
                            } else {
                                h0VarA0.N(2035749709);
                                androidx.compose.ui.graphics.painter.e eVarC = w0.e.c(f.h.q7, h0VarA0, 0);
                                boolean z18 = zBooleanValue;
                                String strM = config.m();
                                h2 h2VarL = config.l();
                                if (h2VarL == null) {
                                    h0VarA0.N(-349965731);
                                    jM = v9.c.f119268a.a(h0VarA0, 6).f();
                                    h0VarA0.J();
                                } else {
                                    h0VarA0.N(-349967095);
                                    h0VarA0.J();
                                    jM = h2VarL.M();
                                }
                                z13 = z17;
                                z14 = z18;
                                z15 = true;
                                ni.o(eVarC, strM, null, jM, h0VarA0, androidx.compose.ui.graphics.painter.e.f32850g, 4);
                                h0VarA0 = h0VarA0;
                                h0VarA0.J();
                                h0VarA0.y();
                                if (z13) {
                                    h0VarA0.N(1564506395);
                                    qj qjVar = qj.f26453a;
                                    int i18 = qj.f26454b;
                                    wj.j(qjVar.a(h0VarA0, i18), bx.b(qjVar.d(h0VarA0, i18), androidx.compose.foundation.shape.o.h(10), null, null, null, null, 30, null), qjVar.e(h0VarA0, i18), androidx.compose.runtime.internal.a0.e(-1693669730, z15, new Function2() { // from class: u9.z
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return b0.o(config, z14, function08, (h0) obj, ((Integer) obj2).intValue());
                                        }
                                    }, h0VarA0, 54), h0VarA0, 3072, 0);
                                } else {
                                    h0VarA0.N(1560657683);
                                }
                                h0VarA0.J();
                                if (j0.G()) {
                                    j0.P();
                                }
                                g0Var3 = g0Var4;
                                bool3 = bool4;
                                function05 = function09;
                                function06 = function04;
                                z12 = z16;
                            }
                            z14 = zBooleanValue;
                            z13 = z17;
                            z15 = true;
                            h0VarA0.y();
                            if (z13) {
                            }
                            h0VarA0.J();
                            if (j0.G()) {
                            }
                            g0Var3 = g0Var4;
                            bool3 = bool4;
                            function05 = function09;
                            function06 = function04;
                            z12 = z16;
                        } else {
                            h0VarA0.E();
                            g0Var3 = g0Var2;
                            bool3 = bool2;
                            function05 = function03;
                            function06 = function04;
                            z12 = z11;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: u9.a0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return b0.s(config, g0Var3, bool3, z12, function05, function06, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    function03 = function0;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z11 = z10;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                function03 = function0;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            bool2 = bool;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            z11 = z10;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            function03 = function0;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        bool2 = bool;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        z11 = z10;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        function03 = function0;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        if (h0VarA0.r((i12 & 74899) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final boolean j(e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    private static final void k(e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(e5 e5Var) {
        e5Var.setValue(Boolean.valueOf(!j(e5Var)));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(e5 e5Var) {
        k(e5Var, false);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z10, c0 c0Var, Function0 function0) {
        if (!z10 || c0Var == null) {
            function0.invoke();
        } else {
            c0Var.i().invoke();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 5669, key = -1693669730, startOffset = 4031)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit o(final s sVar, boolean z10, final Function0 function0, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1693669730, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDropdown.<anonymous> (MainAppDropdownConfig.kt:102)");
            }
            androidx.compose.material3.s.h(z10, function0, androidx.compose.foundation.y.d(sVar.q(), qj.f26453a.a(h0Var, qj.f26454b).P0(), null, 2, null), sVar.r(), null, null, null, 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(-1728795751, true, new Function3() { // from class: u9.v
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return b0.p(sVar, function0, (s0) obj, (h0) obj2, ((Integer) obj3).intValue());
                }
            }, h0Var, 54), h0Var, 0, 48, 2032);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 5659, key = -1728795751, startOffset = 4326)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit p(s sVar, final Function0 function0, s0 DropdownMenu, h0 h0Var, int i10) {
        long jM;
        h0 h0Var2 = h0Var;
        Intrinsics.p(DropdownMenu, "$this$DropdownMenu");
        if (h0Var2.r((i10 & 17) != 16, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1728795751, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDropdown.<anonymous>.<anonymous> (MainAppDropdownConfig.kt:109)");
            }
            int i11 = 0;
            for (Object obj : sVar.p()) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.b0();
                    throw null;
                }
                final c0 c0Var = (c0) obj;
                androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-225035772, true, new Function2() { // from class: u9.t
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return b0.q(c0Var, (h0) obj2, ((Integer) obj3).intValue());
                    }
                }, h0Var2, 54);
                boolean zM = h0Var2.M(function0) | h0Var2.M(c0Var);
                Object objR0 = h0Var2.r0();
                if (zM || objR0 == h0.f30440a.a()) {
                    objR0 = new Function0() { // from class: u9.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return b0.r(function0, c0Var);
                        }
                    };
                    h0Var2.h0(objR0);
                }
                androidx.compose.material3.s.i(gVarE, (Function0) objR0, null, null, null, false, null, null, null, h0Var, 6, v.g.f39486p);
                h0Var2 = h0Var;
                if (!c0Var.h() || i11 >= sVar.p().size() - 1) {
                    h0Var2.N(-1609942450);
                } else {
                    h0Var2.N(-1604654501);
                    h2 h2VarN = sVar.n();
                    if (h2VarN == null) {
                        h0Var2.N(-605949509);
                        jM = qj.f26453a.a(h0Var2, qj.f26454b).B0();
                        h0Var2.J();
                    } else {
                        h0Var2.N(-605951028);
                        h0Var2.J();
                        jM = h2VarN.M();
                    }
                    od.h(sVar.o(), 0.0f, jM, h0Var2, 0, 2);
                }
                h0Var2.J();
                i11 = i12;
            }
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var2.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 5077, key = -225035772, startOffset = 4484)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit q(c0 c0Var, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-225035772, i10, -1, "com.sand.airdroidkid.common.ui.chatui.component.MainAppDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MainAppDropdownConfig.kt:112)");
            }
            if (c0Var.g() != null) {
                h0Var.N(403323593);
                c0Var.g().invoke(h0Var, 0);
                h0Var.J();
            } else {
                h0Var.N(403424250);
                String strJ = c0Var.j();
                if (strJ == null) {
                    strJ = "";
                }
                v4 v4VarG = qj.f26453a.e(h0Var, qj.f26454b).g();
                long jM = androidx.compose.ui.unit.b0.m(14);
                v0.f36556b.getClass();
                q50.t(strJ, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, v4.m(v4VarG, 0L, jM, v0.f36571q, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null), h0Var, 0, 0, 131070);
                h0Var.J();
            }
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function0 function0, c0 c0Var) {
        function0.invoke();
        c0Var.i().invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(s sVar, g0 g0Var, Boolean bool, boolean z10, Function0 function0, Function0 function02, int i10, int i11, h0 h0Var, int i12) {
        i(sVar, g0Var, bool, z10, function0, function02, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}