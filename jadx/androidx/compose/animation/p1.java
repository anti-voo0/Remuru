package androidx.compose.animation;

import androidx.compose.ui.graphics.s5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Landroidx/compose/animation/p1;", "", "", "scale", "Landroidx/compose/ui/graphics/s5;", "transformOrigin", "Landroidx/compose/animation/core/z0;", "animationSpec", "<init>", "(FJLandroidx/compose/animation/core/z0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()F", "b", "()J", "c", "()Landroidx/compose/animation/core/z0;", "d", "(FJLandroidx/compose/animation/core/z0;)Landroidx/compose/animation/p1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "g", "J", "h", "Landroidx/compose/animation/core/z0;", "f", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7558d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f7559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f7560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<Float> f7561c;

    public /* synthetic */ p1(float f10, long j10, androidx.compose.animation.core.z0 z0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, j10, z0Var);
    }

    public static p1 e(p1 p1Var, float f10, long j10, androidx.compose.animation.core.z0 z0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = p1Var.f7559a;
        }
        if ((i10 & 2) != 0) {
            j10 = p1Var.f7560b;
        }
        if ((i10 & 4) != 0) {
            z0Var = p1Var.f7561c;
        }
        p1Var.getClass();
        return new p1(f10, j10, z0Var);
    }

    public final float a() {
        return this.f7559a;
    }

    public final long b() {
        return this.f7560b;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> c() {
        return this.f7561c;
    }

    @qd.l
    public final p1 d(float f10, long j10, @qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        return new p1(f10, j10, z0Var);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        return Float.compare(this.f7559a, p1Var.f7559a) == 0 && s5.i(this.f7560b, p1Var.f7560b) && Intrinsics.g(this.f7561c, p1Var.f7561c);
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> f() {
        return this.f7561c;
    }

    public final float g() {
        return this.f7559a;
    }

    public final long h() {
        return this.f7560b;
    }

    public int hashCode() {
        return this.f7561c.hashCode() + ((s5.m(this.f7560b) + (Float.hashCode(this.f7559a) * 31)) * 31);
    }

    @qd.l
    public String toString() {
        return "Scale(scale=" + this.f7559a + ", transformOrigin=" + ((Object) s5.n(this.f7560b)) + ", animationSpec=" + this.f7561c + ')';
    }

    private p1(float f10, long j10, androidx.compose.animation.core.z0<Float> z0Var) {
        this.f7559a = f10;
        this.f7560b = j10;
        this.f7561c = z0Var;
    }
}