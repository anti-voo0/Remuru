package androidx.compose.foundation.layout;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WindowInsetsPadding.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000e\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u000e\u0010\tR'\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/layout/ca;", "Landroidx/compose/foundation/layout/s6;", "Landroidx/compose/ui/node/g0;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/xa;", "Landroidx/compose/foundation/layout/qa;", "Lkotlin/ExtensionFunctionType;", "insetsGetter", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "Pb", "()V", "Qb", "vc", "u", "Lkotlin/jvm/functions/Function1;", "v", "Landroidx/compose/foundation/layout/xa;", "tc", "()Landroidx/compose/foundation/layout/xa;", "uc", "(Landroidx/compose/foundation/layout/xa;)V", "windowInsetsHolder", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ca extends s6 implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private Function1<? super xa, ? extends qa> f9821u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private xa f9822v;

    public ca(@qd.l Function1<? super xa, ? extends qa> function1) {
        super(ya.a());
        this.f9821u = function1;
    }

    @Override // androidx.compose.foundation.layout.n6, androidx.compose.ui.g0.d
    public void Pb() {
        View viewA = androidx.compose.ui.node.l.a(this);
        xa xaVarF = xa.f10671y.f(viewA);
        xaVarF.A(viewA);
        sc(this.f9821u.invoke(xaVarF));
        this.f9822v = xaVarF;
        super.Pb();
    }

    @Override // androidx.compose.foundation.layout.n6, androidx.compose.ui.g0.d
    public void Qb() {
        View viewA = androidx.compose.ui.node.l.a(this);
        xa xaVar = this.f9822v;
        if (xaVar != null) {
            xaVar.c(viewA);
        }
        super.Qb();
    }

    @qd.m
    public final xa tc() {
        return this.f9822v;
    }

    public final void uc(@qd.m xa xaVar) {
        this.f9822v = xaVar;
    }

    public final void vc(@qd.l Function1<? super xa, ? extends qa> function1) {
        if (this.f9821u != function1) {
            this.f9821u = function1;
            xa xaVar = this.f9822v;
            if (xaVar != null) {
                sc(function1.invoke(xaVar));
            }
        }
    }
}