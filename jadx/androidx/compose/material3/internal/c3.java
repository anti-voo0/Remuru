package androidx.compose.material3.internal;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ChildParentSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B \u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u00020\u0006*\u00020\u0005¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fR3\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\nR\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001e\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/material3/internal/c3;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/k2;", "Lkotlin/Function1;", "Landroidx/compose/ui/semantics/k0;", "", "Lkotlin/ExtensionFunctionType;", "properties", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "hc", "ic", "()V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "jc", "", "q", "Z", "semanticsConsumed", "", "r", "Ljava/lang/Object;", "v6", "()Ljava/lang/Object;", "traverseKey", "W5", "()Z", "shouldMergeDescendantSemantics", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c3 extends g0.d implements androidx.compose.ui.node.r2, androidx.compose.ui.node.k2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f23164s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.semantics.k0, Unit> f23165p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f23166q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final Object f23167r = e3.f23210a;

    public c3(@qd.l Function1<? super androidx.compose.ui.semantics.k0, Unit> function1) {
        this.f23165p = function1;
    }

    @Override // androidx.compose.ui.node.k2
    public boolean W5() {
        return true;
    }

    @qd.l
    public final Function1<androidx.compose.ui.semantics.k0, Unit> gc() {
        return this.f23165p;
    }

    public final void hc(@qd.l androidx.compose.ui.semantics.k0 k0Var) throws Throwable {
        this.f23166q = true;
        this.f23165p.invoke(k0Var);
        androidx.compose.ui.node.k.z(this).i1();
    }

    public final void ic() throws Throwable {
        this.f23166q = false;
        androidx.compose.ui.node.k.z(this).i1();
    }

    public final void jc(@qd.l Function1<? super androidx.compose.ui.semantics.k0, Unit> function1) {
        this.f23165p = function1;
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return this.f23167r;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        if (this.f23166q) {
            return;
        }
        this.f23165p.invoke(k0Var);
    }
}