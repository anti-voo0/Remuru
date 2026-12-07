package androidx.compose.material3.internal;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChildParentSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/internal/q1;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/k2;", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/k0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Qb", "()V", "p", "Lkotlin/jvm/functions/Function1;", "jc", "()Lkotlin/jvm/functions/Function1;", "lc", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class q1 extends g0.d implements androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f23407q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.semantics.k0, Unit> f23408p;

    public q1(@qd.l Function1<? super androidx.compose.ui.semantics.k0, Unit> function1) {
        this.f23408p = function1;
    }

    public static /* synthetic */ boolean gc(androidx.compose.ui.semantics.k0 k0Var, androidx.compose.ui.node.r2 r2Var) throws Throwable {
        ic(k0Var, r2Var);
        return false;
    }

    public static /* synthetic */ boolean hc(androidx.compose.ui.node.r2 r2Var) throws Throwable {
        kc(r2Var);
        return false;
    }

    private static final boolean ic(androidx.compose.ui.semantics.k0 k0Var, androidx.compose.ui.node.r2 r2Var) throws Throwable {
        Intrinsics.n(r2Var, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
        ((c3) r2Var).hc(k0Var);
        return false;
    }

    private static final boolean kc(androidx.compose.ui.node.r2 r2Var) throws Throwable {
        Intrinsics.n(r2Var, "null cannot be cast to non-null type androidx.compose.material3.internal.ParentSemanticsNode");
        ((c3) r2Var).ic();
        return false;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        androidx.compose.ui.node.s2.c(this, e3.f23210a, new p1());
    }

    @qd.l
    public final Function1<androidx.compose.ui.semantics.k0, Unit> jc() {
        return this.f23408p;
    }

    public final void lc(@qd.l Function1<? super androidx.compose.ui.semantics.k0, Unit> function1) {
        this.f23408p = function1;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l final androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.node.s2.c(this, e3.f23210a, new Function1() { // from class: androidx.compose.material3.internal.o1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                q1.gc(k0Var, (androidx.compose.ui.node.r2) obj);
                return Boolean.FALSE;
            }
        });
        this.f23408p.invoke(k0Var);
    }
}