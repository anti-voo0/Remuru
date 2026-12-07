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

/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001aL\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0002\b\nH\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\" \u0010 \u001a\u00020\u000e8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/layout/f1;", "b", "(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;", "", "isPrioritizing", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "Landroidx/compose/ui/unit/c;", "c", "(ZIIII)J", "Landroidx/compose/ui/layout/f1;", "d", "()Landroidx/compose/ui/layout/f1;", "e", "()V", "DefaultColumnMeasurePolicy", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,393:1\n81#2,6:394\n88#2,6:409\n96#2:418\n402#3,9:400\n411#3,3:415\n1047#4,6:419\n*S KotlinDebug\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n89#1:394,6\n89#1:409,6\n89#1:418\n89#1:400,9\n89#1:415,3\n112#1:419,6\n*E\n"})
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.f1 f10313a = new r0(t.f10416a.y(), androidx.compose.ui.e.f31990a.u());

    @androidx.compose.runtime.internal.k0(endOffset = 4645, key = 1341605231, startOffset = 4189)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void a(@qd.m androidx.compose.ui.g0 g0Var, @qd.m t.n nVar, @qd.m e.b bVar, @qd.l Function3<? super s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        if ((i11 & 2) != 0) {
            nVar = t.f10416a.y();
        }
        if ((i11 & 4) != 0) {
            bVar = androidx.compose.ui.e.f31990a.u();
        }
        androidx.compose.ui.layout.f1 f1VarB = b(nVar, bVar, h0Var, (i10 >> 3) & 126);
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
        androidx.compose.animation.h0.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
        androidx.compose.runtime.q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
        function3.r(u0.f10483a, h0Var, Integer.valueOf(((i10 >> 6) & org.objectweb.asm.w.Y1) | 6));
        h0Var.y();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5398, key = 1089876336, startOffset = 4879)
    @qd.l
    @androidx.compose.runtime.q
    @PublishedApi
    public static final androidx.compose.ui.layout.f1 b(@qd.l t.n nVar, @qd.l e.b bVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.ui.layout.f1 f1Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1089876336, i10, -1, "androidx.compose.foundation.layout.columnMeasurePolicy (Column.kt:108)");
        }
        if (Intrinsics.g(nVar, t.f10416a.y()) && Intrinsics.g(bVar, androidx.compose.ui.e.f31990a.u())) {
            h0Var.N(-1446604504);
            h0Var.J();
            f1Var = f10313a;
        } else {
            h0Var.N(-1446550657);
            boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(nVar)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(bVar)) || (i10 & 48) == 32);
            Object objR0 = h0Var.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new r0(nVar, bVar);
                h0Var.h0(objR0);
            }
            f1Var = (r0) objR0;
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f1Var;
    }

    public static final long c(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 ? androidx.compose.ui.unit.d.a(i11, i13, i10, i12) : androidx.compose.ui.unit.c.f37204b.a(i11, i13, i10, i12);
    }

    @qd.l
    public static final androidx.compose.ui.layout.f1 d() {
        return f10313a;
    }

    @PublishedApi
    public static /* synthetic */ void e() {
    }
}