package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsModifier.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0005J\u0013\u0010\u000b\u001a\u00020\b*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/semantics/h;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/semantics/i;", "node", "<init>", "(Landroidx/compose/ui/semantics/i;)V", "e", "()Landroidx/compose/ui/semantics/i;", "", "f", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/semantics/i;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class h extends g1<i> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f35961d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final i f35962c;

    public h(@qd.l i iVar) {
        this.f35962c = iVar;
    }

    @Override // androidx.compose.ui.node.g1
    public g0.d a() {
        return this.f35962c;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    public /* bridge */ /* synthetic */ void d(g0.d dVar) {
    }

    @qd.l
    public i e() {
        return this.f35962c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        return obj == this;
    }

    public void f(@qd.l i iVar) {
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return System.identityHashCode(this);
    }
}