package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.q0;
import androidx.compose.foundation.text.contextmenu.provider.j;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.a0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.r;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y;
import androidx.compose.runtime.y0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.x1;
import androidx.compose.ui.node.g;
import androidx.media3.exoplayer.i5;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.SourceDebugExtension;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008a\u0001\u0010\u0011\u001a\u00020\r2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002V\u0010\u000f\u001aR\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\u0002\b\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0092\u0001\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002V\u0010\u000f\u001aR\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\u0002\b\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001ag\u0010\u0018\u001a\u00020\u00172V\u0010\u000f\u001aR\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0003¢\u0006\u0002\b\u000eH\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b²\u0006\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/runtime/g6;", "Landroidx/compose/foundation/text/contextmenu/provider/l;", "providableCompositionLocal", "Lkotlin/Function3;", "La0/h;", "Lkotlin/ParameterName;", "name", "session", "Landroidx/compose/foundation/text/contextmenu/provider/k;", "dataProvider", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/j0;", "anchorLayoutCoordinates", "", "Landroidx/compose/runtime/q;", "contextMenu", "content", "g", "(Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/g0;", "modifier", "h", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/g6;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/foundation/text/contextmenu/provider/c;", "p", "(Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/text/contextmenu/provider/c;", "layoutCoordinates", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,160:1\n1047#2,6:161\n1047#2,6:167\n1047#2,6:173\n1047#2,6:187\n1047#2,6:225\n85#3,5:179\n85#4:184\n117#4,2:185\n70#5:193\n67#5,9:194\n77#5:234\n81#6,6:203\n88#6,6:218\n96#6:233\n402#7,9:209\n411#7:224\n412#7,2:231\n68#8,5:235\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n*L\n82#1:161,6\n108#1:167,6\n109#1:173,6\n90#1:187,6\n93#1:225,6\n93#1:179,5\n82#1:184\n82#1:185,2\n88#1:193\n88#1:194,9\n88#1:234\n88#1:203,6\n88#1:218,6\n88#1:233\n88#1:209,9\n88#1:224\n88#1:231,2\n109#1:235,5\n*E\n"})
public final class j {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProviderKt\n*L\n1#1,629:1\n109#2:630\n*E\n"})
    public static final class a implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f13444a;

        public a(c cVar) {
            this.f13444a = cVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f13444a.h();
        }
    }

    public static Unit b(e5 e5Var, j0 j0Var) {
        e5Var.setValue(j0Var);
        return Unit.f107790a;
    }

    public static r1 c(c cVar, s1 s1Var) {
        return new a(cVar);
    }

    @k0(endOffset = 3064, key = 2072681886, startOffset = 2583)
    @r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable]]")
    @q
    public static final void g(@qd.l g6<l> g6Var, @qd.l Function5<? super a0.h, ? super k, ? super Function0<? extends j0>, ? super h0, ? super Integer, Unit> function5, @qd.l Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, final int i10) {
        int i11;
        final g6<l> g6Var2;
        final Function5<? super a0.h, ? super k, ? super Function0<? extends j0>, ? super h0, ? super Integer, Unit> function52;
        final Function2<? super h0, ? super Integer, Unit> function22;
        h0 h0VarA0 = h0Var.a0(2072681886);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g6Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function5) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2072681886, i11, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:64)");
            }
            int i12 = i11 << 3;
            g6Var2 = g6Var;
            function52 = function5;
            function22 = function2;
            h(g0.O, g6Var2, function52, function22, h0VarA0, (i12 & w.Y1) | 6 | (i12 & 896) | (i12 & 7168));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            g6Var2 = g6Var;
            function52 = function5;
            function22 = function2;
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.provider.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return j.i(g6Var2, function52, function22, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @k0(endOffset = 4023, key = -714464401, startOffset = 3087)
    @r(scheme = "[androidx.compose.ui.UiComposable[_][androidx.compose.ui.UiComposable]]")
    @q
    public static final void h(@qd.l final g0 g0Var, @qd.l final g6<l> g6Var, @qd.l final Function5<? super a0.h, ? super k, ? super Function0<? extends j0>, ? super h0, ? super Integer, Unit> function5, @qd.l final Function2<? super h0, ? super Integer, Unit> function2, @qd.m h0 h0Var, final int i10) {
        int i11;
        h0 h0VarA0 = h0Var.a0(-714464401);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(g6Var) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(function5) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        if (h0VarA0.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-714464401, i11, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == h0.f30440a.a()) {
                objR0 = t8.k(null, t8.o());
                h0VarA0.h0(objR0);
            }
            final e5 e5Var = (e5) objR0;
            final c cVarP = p(function5, h0VarA0, (i11 >> 6) & 14);
            y0.f(g6Var.e(cVarP), a0.e(274270255, true, new Function2() { // from class: androidx.compose.foundation.text.contextmenu.provider.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return j.l(g0Var, e5Var, function2, cVarP, (h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.provider.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return j.o(g0Var, g6Var, function5, function2, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(g6 g6Var, Function5 function5, Function2 function2, int i10, h0 h0Var, int i11) {
        g(g6Var, function5, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final j0 j(e5<j0> e5Var) {
        return e5Var.getValue();
    }

    private static final void k(e5<j0> e5Var, j0 j0Var) {
        e5Var.setValue(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 4021, key = 274270255, startOffset = 3751)
    @q
    @y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit l(g0 g0Var, final e5 e5Var, Function2 function2, c cVar, h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(274270255, i10, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.provider.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        e5Var.setValue((j0) obj);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            g0 g0VarA = x1.a(g0Var, (Function1) objR0);
            f1 f1VarK = c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            z0 z0VarU = h0Var.u();
            g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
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
            androidx.compose.animation.h0.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            q9.o(h0Var, g0VarN, q0.a(aVar2, h0Var, Integer.valueOf(iHashCode), h0Var));
            function2.invoke(h0Var, 0);
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new Function0() { // from class: androidx.compose.foundation.text.contextmenu.provider.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return j.n(e5Var);
                    }
                };
                h0Var.h0(objR02);
            }
            cVar.d((Function0) objR02, h0Var, 6);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final Unit m(e5 e5Var, j0 j0Var) {
        e5Var.setValue(j0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 n(e5 e5Var) {
        j0 j0Var = (j0) e5Var.getValue();
        if (j0Var != null) {
            return j0Var;
        }
        androidx.compose.foundation.internal.g.j("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(g0 g0Var, g6 g6Var, Function5 function5, Function2 function2, int i10, h0 h0Var, int i11) {
        h(g0Var, g6Var, function5, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @k0(endOffset = 4516, key = 100861460, startOffset = 4046)
    @qd.l
    @q
    public static final c p(@qd.l Function5<? super a0.h, ? super k, ? super Function0<? extends j0>, ? super h0, ? super Integer, Unit> function5, @qd.m h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(100861460, i10, -1, "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(function5)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            objR0 = new c(function5);
            h0Var.h0(objR0);
        }
        final c cVar = (c) objR0;
        boolean zM = h0Var.M(cVar);
        Object objR02 = h0Var.r0();
        if (zM || objR02 == h0.f30440a.a()) {
            objR02 = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.provider.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new j.a(cVar);
                }
            };
            h0Var.h0(objR02);
        }
        y1.d(cVar, (Function1) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return cVar;
    }

    private static final r1 q(c cVar, s1 s1Var) {
        return new a(cVar);
    }
}