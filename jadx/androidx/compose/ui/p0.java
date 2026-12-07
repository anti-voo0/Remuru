package androidx.compose.ui;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;

/* JADX INFO: compiled from: ZIndexModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/ui/p0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/r0;", "", "zIndex", "<init>", "(F)V", "h", "()Landroidx/compose/ui/r0;", "node", "", "k", "(Landroidx/compose/ui/r0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()F", "f", "(F)Landroidx/compose/ui/p0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "j", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class p0 extends g1<r0> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34942d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f34943c;

    public p0(float f10) {
        this.f34943c = f10;
    }

    public static p0 g(p0 p0Var, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = p0Var.f34943c;
        }
        p0Var.getClass();
        return new p0(f10);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("zIndex");
        n2Var.b().c("zIndex", Float.valueOf(this.f34943c));
    }

    public final float e() {
        return this.f34943c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p0) && Float.compare(this.f34943c, ((p0) obj).f34943c) == 0;
    }

    @qd.l
    public final p0 f(float f10) {
        return new p0(f10);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public r0 a() {
        return new r0(this.f34943c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Float.hashCode(this.f34943c);
    }

    public final float j() {
        return this.f34943c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l r0 r0Var) {
        r0Var.hc(this.f34943c);
    }

    @qd.l
    public String toString() {
        return androidx.compose.animation.e.a(new StringBuilder("ZIndexElement(zIndex="), this.f34943c, ')');
    }
}