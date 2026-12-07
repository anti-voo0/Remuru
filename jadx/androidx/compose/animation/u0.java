package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/u0;", "", "", "alpha", "Landroidx/compose/animation/core/z0;", "animationSpec", "<init>", "(FLandroidx/compose/animation/core/z0;)V", "a", "()F", "b", "()Landroidx/compose/animation/core/z0;", "c", "(FLandroidx/compose/animation/core/z0;)Landroidx/compose/animation/u0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "e", "Landroidx/compose/animation/core/z0;", "f", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7630c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f7631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<Float> f7632b;

    public u0(float f10, @qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f7631a = f10;
        this.f7632b = z0Var;
    }

    public static u0 d(u0 u0Var, float f10, androidx.compose.animation.core.z0 z0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = u0Var.f7631a;
        }
        if ((i10 & 2) != 0) {
            z0Var = u0Var.f7632b;
        }
        u0Var.getClass();
        return new u0(f10, z0Var);
    }

    public final float a() {
        return this.f7631a;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> b() {
        return this.f7632b;
    }

    @qd.l
    public final u0 c(float f10, @qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        return new u0(f10, z0Var);
    }

    public final float e() {
        return this.f7631a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return Float.compare(this.f7631a, u0Var.f7631a) == 0 && Intrinsics.g(this.f7632b, u0Var.f7632b);
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> f() {
        return this.f7632b;
    }

    public int hashCode() {
        return this.f7632b.hashCode() + (Float.hashCode(this.f7631a) * 31);
    }

    @qd.l
    public String toString() {
        return "Fade(alpha=" + this.f7631a + ", animationSpec=" + this.f7632b + ')';
    }
}