package androidx.compose.ui;

import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.z0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\n*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/o;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/p;", "Landroidx/compose/runtime/z0;", "map", "<init>", "(Landroidx/compose/runtime/z0;)V", "e", "()Landroidx/compose/ui/p;", "node", "", "g", "(Landroidx/compose/ui/p;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/runtime/z0;", "f", "()Landroidx/compose/runtime/z0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class o extends g1<p> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34917d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final z0 f34918c;

    public o(@qd.l z0 z0Var) {
        this.f34918c = z0Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("<Injected CompositionLocalMap>");
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p a() {
        return new p(this.f34918c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        return (obj instanceof o) && Intrinsics.g(((o) obj).f34918c, this.f34918c);
    }

    @qd.l
    public final z0 f() {
        return this.f34918c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l p pVar) {
        pVar.hc(this.f34918c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f34918c.hashCode();
    }
}