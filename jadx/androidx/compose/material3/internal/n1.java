package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ChildParentSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a.\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a,\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/k0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "e", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class n1 {
    public static Unit a(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.semantics.k0, Unit> function1) {
        return g0Var.w3(new r1(function1));
    }

    public static /* synthetic */ androidx.compose.ui.g0 c(androidx.compose.ui.g0 g0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = new m1();
        }
        return b(g0Var, function1);
    }

    private static final Unit d(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 e(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.semantics.k0, Unit> function1) {
        return g0Var.w3(new d3(function1));
    }
}