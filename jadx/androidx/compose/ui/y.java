package androidx.compose.ui;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeepScreenOn.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÂ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/y;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/a0;", "<init>", "()V", "e", "()Landroidx/compose/ui/a0;", "node", "", "f", "(Landroidx/compose/ui/a0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y extends g1<a0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final y f37565c = new y();

    private y() {
    }

    @Override // androidx.compose.ui.node.g1
    public g0.d a() {
        return new a0();
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("keepScreenOn");
    }

    @Override // androidx.compose.ui.node.g1
    public /* bridge */ /* synthetic */ void d(g0.d dVar) {
    }

    @qd.l
    public a0 e() {
        return new a0();
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        return this == obj || (obj instanceof y);
    }

    public void f(@qd.l a0 a0Var) {
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return -84078893;
    }

    @qd.l
    public String toString() {
        return "KeepScreenOnElement";
    }
}