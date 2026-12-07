package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OnPlacedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/layout/f2;", "Landroidx/compose/ui/node/f0;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j0;", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "coordinates", "G", "(Landroidx/compose/ui/layout/j0;)V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class f2 extends g0.d implements androidx.compose.ui.node.f0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f34108q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super j0, Unit> f34109p;

    public f2(@qd.l Function1<? super j0, Unit> function1) {
        this.f34109p = function1;
    }

    @Override // androidx.compose.ui.node.f0
    public void G(@qd.l j0 j0Var) {
        this.f34109p.invoke(j0Var);
    }

    @qd.l
    public final Function1<j0, Unit> gc() {
        return this.f34109p;
    }

    public final void hc(@qd.l Function1<? super j0, Unit> function1) {
        this.f34109p = function1;
    }
}