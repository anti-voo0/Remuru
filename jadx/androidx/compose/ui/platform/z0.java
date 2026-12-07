package androidx.compose.ui.platform;

import android.view.ViewGroup;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AndroidComposeView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/platform/z0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/relocation/a;", "Landroid/view/ViewGroup;", "view", "<init>", "(Landroid/view/ViewGroup;)V", "Landroidx/compose/ui/layout/j0;", "childCoordinates", "Lkotlin/Function0;", "Lo0/j;", "boundsProvider", "", "n8", "(Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "Landroid/view/ViewGroup;", "gc", "()Landroid/view/ViewGroup;", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z0 extends g0.d implements androidx.compose.ui.relocation.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private ViewGroup f35810p;

    public z0(@qd.l ViewGroup viewGroup) {
        this.f35810p = viewGroup;
    }

    @qd.l
    public final ViewGroup gc() {
        return this.f35810p;
    }

    public final void hc(@qd.l ViewGroup viewGroup) {
        this.f35810p = viewGroup;
    }

    @Override // androidx.compose.ui.relocation.a
    @qd.m
    public Object n8(@qd.l androidx.compose.ui.layout.j0 j0Var, @qd.l Function0<o0.j> function0, @qd.l Continuation<? super Unit> continuation) {
        long jH = androidx.compose.ui.layout.k0.h(j0Var);
        o0.j jVarInvoke = function0.invoke();
        o0.j jVarT = jVarInvoke != null ? jVarInvoke.T(jH) : null;
        if (jVarT != null) {
            this.f35810p.requestRectangleOnScreen(androidx.compose.ui.graphics.v4.b(jVarT), false);
        }
        return Unit.f107790a;
    }
}