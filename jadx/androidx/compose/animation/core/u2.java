package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ/\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/animation/core/u2;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/w4;", "vectorizedAnimationSpec", "", "startDelayNanos", "<init>", "(Landroidx/compose/animation/core/w4;J)V", "initialValue", "targetValue", "initialVelocity", "c", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "playTimeNanos", "g", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "i", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/animation/core/w4;", "o", "()Landroidx/compose/animation/core/w4;", "b", "J", "n", "()J", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u2<V extends v> implements w4<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w4<V> f6967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6968b;

    public u2(@qd.l w4<V> w4Var, long j10) {
        this.f6967a = w4Var;
        this.f6968b = j10;
    }

    @Override // androidx.compose.animation.core.w4
    public boolean b() {
        return this.f6967a.b();
    }

    @Override // androidx.compose.animation.core.w4
    public long c(@qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return this.f6967a.c(v10, v11, v12) + this.f6968b;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof u2)) {
            return false;
        }
        u2 u2Var = (u2) obj;
        return u2Var.f6968b == this.f6968b && Intrinsics.g(u2Var.f6967a, this.f6967a);
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        long j11 = this.f6968b;
        return j10 < j11 ? v12 : (V) this.f6967a.g(j10 - j11, v10, v11, v12);
    }

    public int hashCode() {
        return Long.hashCode(this.f6968b) + (this.f6967a.hashCode() * 31);
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        long j11 = this.f6968b;
        return j10 < j11 ? v10 : (V) this.f6967a.i(j10 - j11, v10, v11, v12);
    }

    public final long n() {
        return this.f6968b;
    }

    @qd.l
    public final w4<V> o() {
        return this.f6967a;
    }
}