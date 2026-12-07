package androidx.compose.material3;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/dk;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/material3/fk;", "<init>", "()V", "e", "()Landroidx/compose/material3/fk;", "node", "", "f", "(Landroidx/compose/material3/fk;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class dk extends androidx.compose.ui.node.g1<fk> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final dk f21437c = new dk();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f21438d = 0;

    private dk() {
    }

    @Override // androidx.compose.ui.node.g1
    public g0.d a() {
        return new fk();
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("minimumInteractiveComponentSize");
        n2Var.b().c("README", "Reserves at least 48.dp in size to disambiguate touch interactions if the element would measure smaller");
    }

    @Override // androidx.compose.ui.node.g1
    public /* bridge */ /* synthetic */ void d(g0.d dVar) {
    }

    @qd.l
    public fk e() {
        return new fk();
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        return obj == this;
    }

    public void f(@qd.l fk fkVar) {
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return System.identityHashCode(this);
    }
}