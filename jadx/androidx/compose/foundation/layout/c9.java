package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Row.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001aL\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0002\b\nH\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\" \u0010 \u001a\u00020\u000e8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/layout/f1;", "e", "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;", "", "isPrioritizing", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "Landroidx/compose/ui/unit/c;", "b", "(ZIIII)J", "Landroidx/compose/ui/layout/f1;", "c", "()Landroidx/compose/ui/layout/f1;", "d", "()V", "DefaultRowMeasurePolicy", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,411:1\n81#2,6:412\n88#2,6:427\n96#2:436\n402#3,9:418\n411#3,3:433\n1047#4,6:437\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n101#1:412,6\n101#1:427,6\n101#1:436\n101#1:418,9\n101#1:433,3\n122#1:437,6\n*E\n"})
public final class c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.f1 f9820a = new e9(t.f10416a.w(), androidx.compose.ui.e.f31990a.w());

    @androidx.compose.runtime.internal.k0(endOffset = 5321, key = 844473419, startOffset = 4877)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void a(@qd.m androidx.compose.ui.g0 g0Var, @qd.m t.e eVar, @qd.m e.c cVar, @qd.l Function3<? super f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        if ((i11 & 2) != 0) {
            eVar = t.f10416a.w();
        }
        if ((i11 & 4) != 0) {
            cVar = androidx.compose.ui.e.f31990a.w();
        }
        androidx.compose.ui.layout.f1 f1VarE = e(eVar, cVar, h0Var, (i10 >> 3) & 126);
        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
        androidx.compose.runtime.z0 z0VarU = h0Var.u();
        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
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
        androidx.compose.runtime.q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
        function3.r(h9.f10034a, h0Var, Integer.valueOf(((i10 >> 6) & org.objectweb.asm.w.Y1) | 6));
        h0Var.y();
    }

    public static final long b(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 ? androidx.compose.ui.unit.d.a(i10, i12, i11, i13) : androidx.compose.ui.unit.c.f37204b.b(i10, i12, i11, i13);
    }

    @qd.l
    public static final androidx.compose.ui.layout.f1 c() {
        return f9820a;
    }

    @PublishedApi
    public static /* synthetic */ void d() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6131, key = -837807694, startOffset = 5621)
    @qd.l
    @androidx.compose.runtime.q
    @PublishedApi
    public static final androidx.compose.ui.layout.f1 e(@qd.l t.e eVar, @qd.l e.c cVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.ui.layout.f1 f1Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-837807694, i10, -1, "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:118)");
        }
        if (Intrinsics.g(eVar, t.f10416a.w()) && Intrinsics.g(cVar, androidx.compose.ui.e.f31990a.w())) {
            h0Var.N(-1073830487);
            h0Var.J();
            f1Var = f9820a;
        } else {
            h0Var.N(-1073779616);
            boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(eVar)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(cVar)) || (i10 & 48) == 32);
            Object objR0 = h0Var.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new e9(eVar, cVar);
                h0Var.h0(objR0);
            }
            f1Var = (e9) objR0;
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f1Var;
    }
}