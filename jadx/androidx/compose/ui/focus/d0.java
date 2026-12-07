package androidx.compose.ui.focus;

import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FocusProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/ui/focus/d0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/focus/i0;", "Landroidx/compose/ui/focus/j0;", "scope", "<init>", "(Landroidx/compose/ui/focus/j0;)V", "h", "()Landroidx/compose/ui/focus/i0;", "node", "", "k", "(Landroidx/compose/ui/focus/i0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/focus/j0;", "f", "(Landroidx/compose/ui/focus/j0;)Landroidx/compose/ui/focus/d0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/focus/j0;", "j", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d0 extends androidx.compose.ui.node.g1<i0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final j0 f32040c;

    public d0(@qd.l j0 j0Var) {
        this.f32040c = j0Var;
    }

    public static d0 g(d0 d0Var, j0 j0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j0Var = d0Var.f32040c;
        }
        d0Var.getClass();
        return new d0(j0Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("focusProperties");
        n2Var.b().c("scope", this.f32040c);
    }

    @qd.l
    public final j0 e() {
        return this.f32040c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && Intrinsics.g(this.f32040c, ((d0) obj).f32040c);
    }

    @qd.l
    public final d0 f(@qd.l j0 j0Var) {
        return new d0(j0Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i0 a() {
        return new i0(this.f32040c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f32040c.hashCode();
    }

    @qd.l
    public final j0 j() {
        return this.f32040c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l i0 i0Var) {
        i0Var.hc(this.f32040c);
    }

    @qd.l
    public String toString() {
        return "FocusPropertiesElement(scope=" + this.f32040c + ')';
    }
}