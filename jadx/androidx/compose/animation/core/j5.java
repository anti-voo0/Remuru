package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B!\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB)\b\u0016\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\fJ0\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u0013J(\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/animation/core/j5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/a5;", "", "dampingRatio", "stiffness", "Landroidx/compose/animation/core/x;", "anims", "<init>", "(FFLandroidx/compose/animation/core/x;)V", "visibilityThreshold", "(FFLandroidx/compose/animation/core/v;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "i", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "g", "c", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "e", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "b", "F", "n", "()F", "o", "", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class j5<V extends v> implements a5<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6699d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ b5<V> f6700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f6701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f6702c;

    private j5(float f10, float f11, x xVar) {
        this.f6700a = new b5<>(xVar);
        this.f6701b = f10;
        this.f6702c = f11;
    }

    @Override // androidx.compose.animation.core.a5, androidx.compose.animation.core.w4
    public boolean b() {
        this.f6700a.getClass();
        return false;
    }

    @Override // androidx.compose.animation.core.w4
    public long c(@qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return this.f6700a.c(v10, v11, v12);
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V e(@qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return (V) this.f6700a.e(v10, v11, v12);
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return (V) this.f6700a.g(j10, v10, v11, v12);
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return (V) this.f6700a.i(j10, v10, v11, v12);
    }

    public final float n() {
        return this.f6701b;
    }

    public final float o() {
        return this.f6702c;
    }

    public /* synthetic */ j5(float f10, float f11, v vVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? null : vVar);
    }

    public j5(float f10, float f11, @qd.m V v10) {
        this(f10, f11, x4.f(v10, f10, f11));
    }
}