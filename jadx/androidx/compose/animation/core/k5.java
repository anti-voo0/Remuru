package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/animation/core/k5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/z4;", "", "durationMillis", "delayMillis", "Landroidx/compose/animation/core/l0;", "easing", "<init>", "(IILandroidx/compose/animation/core/l0;)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "i", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "g", "a", "I", "()I", "b", "k", "c", "Landroidx/compose/animation/core/l0;", "n", "()Landroidx/compose/animation/core/l0;", "Landroidx/compose/animation/core/b5;", "d", "Landroidx/compose/animation/core/b5;", "anim", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class k5<V extends v> implements z4<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6712e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final l0 f6715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final b5<V> f6716d;

    public k5() {
        this(0, 0, null, 7, null);
    }

    @Override // androidx.compose.animation.core.z4
    public int a() {
        return this.f6713a;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return (V) this.f6716d.g(j10, v10, v11, v12);
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return (V) this.f6716d.i(j10, v10, v11, v12);
    }

    @Override // androidx.compose.animation.core.z4
    public int k() {
        return this.f6714b;
    }

    @qd.l
    public final l0 n() {
        return this.f6715c;
    }

    public k5(int i10, int i11, @qd.l l0 l0Var) {
        this.f6713a = i10;
        this.f6714b = i11;
        this.f6715c = l0Var;
        this.f6716d = new b5<>(new f1(i10, i11, l0Var));
    }

    public /* synthetic */ k5(int i10, int i11, l0 l0Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 300 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? v0.d() : l0Var);
    }
}