package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\r\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u00028\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/animation/core/i5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/z4;", "", "delayMillis", "<init>", "(I)V", "", "playTimeNanos", "initialValue", "targetValue", "initialVelocity", "i", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "g", "a", "I", "k", "()I", "durationMillis", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 2)
public final class i5<V extends v> implements z4<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6661b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6662a;

    public i5() {
        this(0, 1, null);
    }

    @Override // androidx.compose.animation.core.z4
    public int a() {
        return 0;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return v12;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return j10 < ((long) this.f6662a) * 1000000 ? v10 : v11;
    }

    @Override // androidx.compose.animation.core.z4
    public int k() {
        return this.f6662a;
    }

    public i5(int i10) {
        this.f6662a = i10;
    }

    public /* synthetic */ i5(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}