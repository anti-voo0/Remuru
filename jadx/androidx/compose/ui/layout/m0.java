package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LayoutId.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/layout/o0;", "", "layoutId", "<init>", "(Ljava/lang/Object;)V", "e", "()Ljava/lang/Object;", "h", "()Landroidx/compose/ui/layout/o0;", "node", "", "j", "(Landroidx/compose/ui/layout/o0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "f", "(Ljava/lang/Object;)Landroidx/compose/ui/layout/m0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m0 extends androidx.compose.ui.node.g1<o0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f34211c;

    public m0(@qd.l Object obj) {
        this.f34211c = obj;
    }

    private final Object e() {
        return this.f34211c;
    }

    public static m0 g(m0 m0Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = m0Var.f34211c;
        }
        m0Var.getClass();
        return new m0(obj);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("layoutId");
        n2Var.e(this.f34211c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m0) && Intrinsics.g(this.f34211c, ((m0) obj).f34211c);
    }

    @qd.l
    public final m0 f(@qd.l Object obj) {
        return new m0(obj);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public o0 a() {
        return new o0(this.f34211c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f34211c.hashCode();
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l o0 o0Var) {
        o0Var.gc(this.f34211c);
    }

    @qd.l
    public String toString() {
        return androidx.compose.foundation.text.modifiers.g.a(new StringBuilder("LayoutIdElement(layoutId="), this.f34211c, ')');
    }
}