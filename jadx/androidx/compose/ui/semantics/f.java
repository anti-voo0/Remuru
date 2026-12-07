package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SemanticsModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B0\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R3\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u0014\u0010!\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0012¨\u0006\""}, d2 = {"Landroidx/compose/ui/semantics/f;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/k2;", "", "mergeDescendants", "isClearingSemantics", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/k0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "<init>", "(ZZLkotlin/jvm/functions/Function1;)V", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "p", "Z", "gc", "()Z", "kc", "(Z)V", "q", "ic", "jc", "r", "Lkotlin/jvm/functions/Function1;", "hc", "()Lkotlin/jvm/functions/Function1;", "lc", "(Lkotlin/jvm/functions/Function1;)V", "n7", "shouldClearDescendantSemantics", "W5", "shouldMergeDescendantSemantics", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class f extends g0.d implements k2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f35907s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f35908p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f35909q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private Function1<? super k0, Unit> f35910r;

    public f(boolean z10, boolean z11, @qd.l Function1<? super k0, Unit> function1) {
        this.f35908p = z10;
        this.f35909q = z11;
        this.f35910r = function1;
    }

    @Override // androidx.compose.ui.node.k2
    public boolean W5() {
        return this.f35908p;
    }

    public final boolean gc() {
        return this.f35908p;
    }

    @qd.l
    public final Function1<k0, Unit> hc() {
        return this.f35910r;
    }

    public final boolean ic() {
        return this.f35909q;
    }

    public final void jc(boolean z10) {
        this.f35909q = z10;
    }

    public final void kc(boolean z10) {
        this.f35908p = z10;
    }

    public final void lc(@qd.l Function1<? super k0, Unit> function1) {
        this.f35910r = function1;
    }

    @Override // androidx.compose.ui.node.k2
    public boolean n7() {
        return this.f35909q;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l k0 k0Var) {
        this.f35910r.invoke(k0Var);
    }
}