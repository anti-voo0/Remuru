package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010%R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/foundation/lazy/layout/s;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/lazy/layout/t;", "Landroidx/compose/animation/core/z0;", "", "fadeInSpec", "Landroidx/compose/ui/unit/r;", "placementSpec", "fadeOutSpec", "<init>", "(Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)V", "e", "()Landroidx/compose/animation/core/z0;", "f", "g", "k", "()Landroidx/compose/foundation/lazy/layout/t;", "node", "", "l", "(Landroidx/compose/foundation/lazy/layout/t;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "h", "(Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/foundation/lazy/layout/s;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/animation/core/z0;", "d", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class s extends androidx.compose.ui.node.g1<t> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11635f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.z0<Float> f11636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> f11637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.animation.core.z0<Float> f11638e;

    public s(@qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2, @qd.m androidx.compose.animation.core.z0<Float> z0Var3) {
        this.f11636c = z0Var;
        this.f11637d = z0Var2;
        this.f11638e = z0Var3;
    }

    private final androidx.compose.animation.core.z0<Float> e() {
        return this.f11636c;
    }

    private final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> f() {
        return this.f11637d;
    }

    private final androidx.compose.animation.core.z0<Float> g() {
        return this.f11638e;
    }

    public static s j(s sVar, androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2, androidx.compose.animation.core.z0 z0Var3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = sVar.f11636c;
        }
        if ((i10 & 2) != 0) {
            z0Var2 = sVar.f11637d;
        }
        if ((i10 & 4) != 0) {
            z0Var3 = sVar.f11638e;
        }
        sVar.getClass();
        return new s(z0Var, z0Var2, z0Var3);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("animateItem");
        n2Var.b().c("fadeInSpec", this.f11636c);
        n2Var.b().c("placementSpec", this.f11637d);
        n2Var.b().c("fadeOutSpec", this.f11638e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.g(this.f11636c, sVar.f11636c) && Intrinsics.g(this.f11637d, sVar.f11637d) && Intrinsics.g(this.f11638e, sVar.f11638e);
    }

    @qd.l
    public final s h(@qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2, @qd.m androidx.compose.animation.core.z0<Float> z0Var3) {
        return new s(z0Var, z0Var2, z0Var3);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        androidx.compose.animation.core.z0<Float> z0Var = this.f11636c;
        int iHashCode = (z0Var == null ? 0 : z0Var.hashCode()) * 31;
        androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2 = this.f11637d;
        int iHashCode2 = (iHashCode + (z0Var2 == null ? 0 : z0Var2.hashCode())) * 31;
        androidx.compose.animation.core.z0<Float> z0Var3 = this.f11638e;
        return iHashCode2 + (z0Var3 != null ? z0Var3.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public t a() {
        return new t(this.f11636c, this.f11637d, this.f11638e);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l t tVar) {
        tVar.jc(this.f11636c);
        tVar.lc(this.f11637d);
        tVar.kc(this.f11638e);
    }

    @qd.l
    public String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.f11636c + ", placementSpec=" + this.f11637d + ", fadeOutSpec=" + this.f11638e + ')';
    }
}