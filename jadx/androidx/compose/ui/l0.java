package androidx.compose.ui;

import androidx.camera.core.impl.r3;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensitiveContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011¨\u0006 "}, d2 = {"Landroidx/compose/ui/l0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/k0;", "", "isContentSensitive", "<init>", "(Z)V", "h", "()Landroidx/compose/ui/k0;", "node", "", "k", "(Landroidx/compose/ui/k0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Z", "f", "(Z)Landroidx/compose/ui/l0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "j", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l0 extends g1<k0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f34038c;

    public l0(boolean z10) {
        this.f34038c = z10;
    }

    public static l0 g(l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = l0Var.f34038c;
        }
        l0Var.getClass();
        return new l0(z10);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("sensitiveContent");
        n2Var.b().c("isContentSensitive", Boolean.valueOf(this.f34038c));
    }

    public final boolean e() {
        return this.f34038c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && this.f34038c == ((l0) obj).f34038c;
    }

    @qd.l
    public final l0 f(boolean z10) {
        return new l0(z10);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public k0 a() {
        return new k0(this.f34038c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f34038c);
    }

    public final boolean j() {
        return this.f34038c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l k0 k0Var) {
        k0Var.kc(this.f34038c);
    }

    @qd.l
    public String toString() {
        return r3.a(new StringBuilder("SensitiveNodeElement(isContentSensitive="), this.f34038c, ')');
    }
}