package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LayoutBoundsHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/ui/layout/f0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/layout/i0;", "Landroidx/compose/ui/layout/g0;", "holder", "<init>", "(Landroidx/compose/ui/layout/g0;)V", "h", "()Landroidx/compose/ui/layout/i0;", "node", "", "k", "(Landroidx/compose/ui/layout/i0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/layout/g0;", "f", "(Landroidx/compose/ui/layout/g0;)Landroidx/compose/ui/layout/f0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/layout/g0;", "j", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class f0 extends androidx.compose.ui.node.g1<i0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34106d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g0 f34107c;

    public f0(@qd.l g0 g0Var) {
        this.f34107c = g0Var;
    }

    public static f0 g(f0 f0Var, g0 g0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            g0Var = f0Var.f34107c;
        }
        f0Var.getClass();
        return new f0(g0Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("layoutBounds");
        n2Var.b().c("holder", this.f34107c);
    }

    @qd.l
    public final g0 e() {
        return this.f34107c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && Intrinsics.g(this.f34107c, ((f0) obj).f34107c);
    }

    @qd.l
    public final f0 f(@qd.l g0 g0Var) {
        return new f0(g0Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i0 a() {
        return new i0(this.f34107c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f34107c.hashCode();
    }

    @qd.l
    public final g0 j() {
        return this.f34107c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l i0 i0Var) {
        i0Var.mc(this.f34107c);
        i0Var.gc();
    }

    @qd.l
    public String toString() {
        return "LayoutBoundsElement(holder=" + this.f34107c + ')';
    }
}