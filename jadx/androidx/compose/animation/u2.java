package androidx.compose.animation;

import kotlin.Metadata;

/* JADX INFO: compiled from: SplineBasedFloatDecayAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/u2;", "Landroidx/compose/animation/core/b1;", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/ui/unit/e;)V", "", "startVelocity", "f", "(F)F", "initialValue", "initialVelocity", "d", "(FF)F", "", "playTimeNanos", "e", "(JFF)F", "c", "(FF)J", "b", "Landroidx/compose/animation/w0;", "a", "Landroidx/compose/animation/w0;", "flingCalculator", "()F", "absVelocityThreshold", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class u2 implements androidx.compose.animation.core.b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7635b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w0 f7636a;

    public u2(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f7636a = new w0(v2.a(), eVar);
    }

    private final float f(float f10) {
        return Math.signum(f10) * this.f7636a.b(f10);
    }

    @Override // androidx.compose.animation.core.b1
    public float a() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.b1
    public float b(long j10, float f10, float f11) {
        return this.f7636a.d(f11).j(j10 / 1000000);
    }

    @Override // androidx.compose.animation.core.b1
    public long c(float f10, float f11) {
        return this.f7636a.c(f11) * 1000000;
    }

    @Override // androidx.compose.animation.core.b1
    public float d(float f10, float f11) {
        return f10 + f(f11);
    }

    @Override // androidx.compose.animation.core.b1
    public float e(long j10, float f10, float f11) {
        return this.f7636a.d(f11).i(j10 / 1000000) + f10;
    }
}