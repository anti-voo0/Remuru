package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.h4;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SimpleLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,45:1\n1047#2,6:46\n81#3,6:52\n88#3,6:67\n96#3:76\n402#4,9:58\n411#4,3:73\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n*L\n32#1:46,6\n32#1:52,6\n32#1:67,6\n32#1:76\n32#1:58,9\n32#1:73,3\n*E\n"})
public final class h4 {

    /* JADX INFO: compiled from: SimpleLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt$SimpleLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,45:1\n151#2,2:46\n35#2,5:48\n153#2:53\n35#2,5:54\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt$SimpleLayout$1$1\n*L\n36#1:46,2\n36#1:48,5\n36#1:53\n42#1:54,5\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f15485a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(List list, t2.a aVar) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                t2.a.P(aVar, (androidx.compose.ui.layout.t2) list.get(i10), 0, 0, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iMax = 0;
            int iMax2 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.t2 t2VarZ0 = list.get(i10).Z0(j10);
                iMax = Math.max(iMax, t2VarZ0.w1());
                iMax2 = Math.max(iMax2, t2VarZ0.t1());
                arrayList.add(t2VarZ0);
            }
            return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iMax2, null, new Function1() { // from class: androidx.compose.foundation.text.selection.g4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return h4.a.g(arrayList, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 1637, key = -1854833411, startOffset = 1041)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void b(@qd.m final androidx.compose.ui.g0 g0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1854833411);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1854833411, i12, -1, "androidx.compose.foundation.text.selection.SimpleLayout (SimpleLayout.kt:30)");
            }
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = a.f15485a;
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int i14 = ((i12 >> 3) & 14) | androidx.media3.exoplayer.i5.R0 | ((i12 << 3) & org.objectweb.asm.w.Y1);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            int i15 = ((i14 << 6) & 896) | 6;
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
            androidx.compose.animation.h0.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
            q9.o(h0VarA0, g0VarN, androidx.compose.foundation.q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
            if (androidx.compose.foundation.r0.a((i15 >> 6) & 14, function2, h0VarA0)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.selection.f4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return h4.c(g0Var, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        b(g0Var, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}