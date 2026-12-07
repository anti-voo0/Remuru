package androidx.compose.ui;

import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.z0;
import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/p;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/runtime/z0;", "map", "<init>", "(Landroidx/compose/runtime/z0;)V", "", "Pb", "()V", "value", "p", "Landroidx/compose/runtime/z0;", "gc", "()Landroidx/compose/runtime/z0;", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class p extends g0.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f34940q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private z0 f34941p;

    public p(@qd.l z0 z0Var) {
        this.f34941p = z0Var;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        androidx.compose.ui.node.k.z(this).n(this.f34941p);
    }

    @qd.l
    public final z0 gc() {
        return this.f34941p;
    }

    public final void hc(@qd.l z0 z0Var) {
        this.f34941p = z0Var;
        androidx.compose.ui.node.k.z(this).n(z0Var);
    }
}