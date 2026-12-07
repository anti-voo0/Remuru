package androidx.compose.foundation.contextmenu;

import androidx.annotation.m1;
import androidx.compose.foundation.contextmenu.u;
import androidx.compose.foundation.q0;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.z0;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001au\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001aH\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0007H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/contextmenu/u;", "state", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/s;", "Lkotlin/ExtensionFunctionType;", "contextMenuBuilderBlock", "Landroidx/compose/ui/g0;", "modifier", "", "enabled", "onOpenGesture", "Landroidx/compose/runtime/q;", "content", "i", "(Landroidx/compose/foundation/contextmenu/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "f", "(Landroidx/compose/foundation/contextmenu/u;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContextMenuArea.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuArea.kt\nandroidx/compose/foundation/contextmenu/ContextMenuAreaKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,88:1\n1047#2,6:89\n1047#2,6:95\n1047#2,6:137\n70#3:101\n67#3,9:102\n77#3:136\n81#4,6:111\n88#4,6:126\n96#4:135\n402#5,9:117\n411#5,3:132\n*S KotlinDebug\n*F\n+ 1 ContextMenuArea.kt\nandroidx/compose/foundation/contextmenu/ContextMenuAreaKt\n*L\n45#1:89,6\n50#1:95,6\n79#1:137,6\n57#1:101\n57#1:102,9\n57#1:136\n57#1:111,6\n57#1:126,6\n57#1:135\n57#1:117,9\n57#1:132,3\n*E\n"})
public final class i {
    public static Unit a() {
        return Unit.f107790a;
    }

    @k0(endOffset = 2987, key = -195055274, startOffset = 2426)
    @m1
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void f(@qd.l final u uVar, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final Function1<? super s, Unit> function1, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        o7 o7VarC0;
        Function2<? super h0, ? super Integer, Unit> function2;
        h0 h0VarA0 = h0Var.a0(-195055274);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(uVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function1) ? 2048 : 1024;
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            g0Var2 = g0Var;
            if (j0.G()) {
                j0.Q(-195055274, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenu (ContextMenuArea.kt:73)");
            }
            u.a aVarA = uVar.a();
            if (!(aVarA instanceof u.a.b)) {
                if (j0.G()) {
                    j0.P();
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    function2 = new Function2() { // from class: androidx.compose.foundation.contextmenu.g
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return i.g(uVar, function0, g0Var2, function1, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                        }
                    };
                    ((m6) o7VarC0).a(function2);
                }
                return;
            }
            u.a.b bVar = (u.a.b) aVarA;
            boolean zM = h0VarA0.M(bVar);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == h0.f30440a.a()) {
                o oVar = new o(androidx.compose.ui.unit.s.g(bVar.a()), (Function2) null, 2, (DefaultConstructorMarker) null);
                h0VarA0.h0(oVar);
                objR0 = oVar;
            }
            h0Var2 = h0VarA0;
            f0.r((o) objR0, function0, g0Var2, function1, h0Var2, i12 & 8176, 0);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
            g0Var2 = g0Var;
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            function2 = new Function2() { // from class: androidx.compose.foundation.contextmenu.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i.h(uVar, function0, g0Var2, function1, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                }
            };
            ((m6) o7VarC0).a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(u uVar, Function0 function0, androidx.compose.ui.g0 g0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        f(uVar, function0, g0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(u uVar, Function0 function0, androidx.compose.ui.g0 g0Var, Function1 function1, int i10, int i11, h0 h0Var, int i12) {
        f(uVar, function0, g0Var, function1, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    @k0(endOffset = 2384, key = 1195420540, startOffset = 1630)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(@qd.l final u uVar, @qd.l final Function0<Unit> function0, @qd.l final Function1<? super s, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m Function0<Unit> function02, @qd.l final Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, final int i10, final int i11) {
        int i12;
        Function0<Unit> function03;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        int i14;
        final Function0<Unit> function04;
        o7 o7VarC0;
        androidx.compose.ui.g0 g0VarC;
        h0 h0VarA0 = h0Var.a0(1195420540);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(uVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            function03 = function0;
            i12 |= h0VarA0.t0(function03) ? 32 : 16;
        } else {
            function03 = function0;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        function04 = function02;
                        i12 |= h0VarA0.t0(function04) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        h0VarA0.E();
                    } else {
                        if (i15 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if (i14 != 0) {
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == h0.f30440a.a()) {
                                objR0 = new d();
                                h0VarA0.h0(objR0);
                            }
                            function04 = (Function0) objR0;
                        }
                        if (j0.G()) {
                            j0.Q(1195420540, i12, -1, "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.kt:46)");
                        }
                        if (z11) {
                            h0VarA0.N(-1095188022);
                            boolean z12 = ((458752 & i12) == 131072) | ((i12 & 14) == 4);
                            Object objR02 = h0VarA0.r0();
                            if (z12 || objR02 == h0.f30440a.a()) {
                                objR02 = new Function1() { // from class: androidx.compose.foundation.contextmenu.e
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return i.k(function04, uVar, (o0.g) obj);
                                    }
                                };
                                h0VarA0.h0(objR02);
                            }
                            g0VarC = l.c(g0Var2, (Function1) objR02);
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(-1095031162);
                            h0VarA0.J();
                            g0VarC = g0Var2;
                        }
                        f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
                        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                        z0 z0VarU = h0VarA0.u();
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
                        androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        q9.o(h0VarA0, g0VarN, q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                        function2.invoke(h0VarA0, Integer.valueOf((i12 >> 18) & 14));
                        f(uVar, function03, null, function1, h0VarA0, (i12 & 126) | ((i12 << 3) & 7168), 4);
                        h0VarA0.y();
                        if (j0.G()) {
                            j0.P();
                        }
                    }
                    final boolean z13 = z11;
                    final Function0<Unit> function05 = function04;
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        final androidx.compose.ui.g0 g0Var3 = g0Var2;
                        ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.contextmenu.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return i.l(uVar, function0, function1, g0Var3, z13, function05, function2, i10, i11, (h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                function04 = function02;
                if ((i10 & 1572864) == 0) {
                }
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                final boolean z132 = z11;
                final Function0 function052 = function04;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            function04 = function02;
            if ((i10 & 1572864) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            final boolean z1322 = z11;
            final Function0 function0522 = function04;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        z11 = z10;
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        function04 = function02;
        if ((i10 & 1572864) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        final boolean z13222 = z11;
        final Function0 function05222 = function04;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final Unit j() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Function0 function0, u uVar, o0.g gVar) {
        function0.invoke();
        uVar.b(new u.a.b(gVar.B(), null));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(u uVar, Function0 function0, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z10, Function0 function02, Function2 function2, int i10, int i11, h0 h0Var, int i12) {
        i(uVar, function0, function1, g0Var, z10, function02, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}