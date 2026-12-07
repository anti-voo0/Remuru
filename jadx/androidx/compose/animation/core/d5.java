package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B!\b\u0017\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J/\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J'\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010)\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/animation/core/d5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/w4;", "Landroidx/compose/animation/core/z4;", "animation", "Landroidx/compose/animation/core/g2;", "repeatMode", "<init>", "(Landroidx/compose/animation/core/z4;Landroidx/compose/animation/core/g2;)V", "Landroidx/compose/animation/core/v2;", "initialStartOffset", "(Landroidx/compose/animation/core/z4;Landroidx/compose/animation/core/g2;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "playTimeNanos", "o", "(J)J", "start", "startVelocity", "end", "p", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "initialValue", "targetValue", "initialVelocity", "i", "g", "c", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "a", "Landroidx/compose/animation/core/z4;", "b", "Landroidx/compose/animation/core/g2;", "J", "n", "()J", "durationNanos", "d", "initialOffsetNanos", "", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class d5<V extends v> implements w4<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6529e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z4<V> f6530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g2 f6531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f6533d;

    public /* synthetic */ d5(z4 z4Var, g2 g2Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z4Var, g2Var, j10);
    }

    private final long o(long j10) {
        long j11 = this.f6533d;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long j13 = this.f6532c;
        long j14 = j12 / j13;
        return (this.f6531b == g2.Restart || j14 % ((long) 2) == 0) ? j12 - (j14 * j13) : ((j14 + 1) * j13) - j12;
    }

    private final V p(long j10, V v10, V v11, V v12) {
        long j11 = this.f6533d;
        long j12 = j10 + j11;
        long j13 = this.f6532c;
        return j12 > j13 ? this.f6530a.g(j13 - j11, v10, v12, v11) : v11;
    }

    @Override // androidx.compose.animation.core.w4
    public boolean b() {
        return true;
    }

    @Override // androidx.compose.animation.core.w4
    public long c(@qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return Long.MAX_VALUE;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return this.f6530a.g(o(j10), v10, v11, p(j10, v10, v12, v11));
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return this.f6530a.i(o(j10), v10, v11, p(j10, v10, v12, v11));
    }

    public final long n() {
        return this.f6532c;
    }

    private d5(z4<V> z4Var, g2 g2Var, long j10) {
        this.f6530a = z4Var;
        this.f6531b = g2Var;
        this.f6532c = ((long) (z4Var.a() + z4Var.k())) * 1000000;
        this.f6533d = j10 * 1000000;
    }

    public /* synthetic */ d5(z4 z4Var, g2 g2Var, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z4Var, (i10 & 2) != 0 ? g2.Restart : g2Var, (i10 & 4) != 0 ? v2.d(0, 0, 2, null) : j10);
    }

    public /* synthetic */ d5(z4 z4Var, g2 g2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z4Var, (i10 & 2) != 0 ? g2.Restart : g2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This method has been deprecated in favor of the constructor that accepts start offset.")
    public /* synthetic */ d5(z4 z4Var, g2 g2Var) {
        this(z4Var, g2Var, v2.d(0, 0, 2, null));
    }
}