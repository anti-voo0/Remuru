package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VectorizedAnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001c\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B)\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J/\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001c\u0010\u0017J'\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u001a\u0010(\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%¨\u0006+"}, d2 = {"Landroidx/compose/animation/core/h5;", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/a5;", "", "iterations", "Landroidx/compose/animation/core/z4;", "animation", "Landroidx/compose/animation/core/g2;", "repeatMode", "<init>", "(ILandroidx/compose/animation/core/z4;Landroidx/compose/animation/core/g2;)V", "Landroidx/compose/animation/core/v2;", "initialStartOffset", "(ILandroidx/compose/animation/core/z4;Landroidx/compose/animation/core/g2;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "playTimeNanos", "o", "(J)J", "start", "startVelocity", "end", "p", "(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;", "initialValue", "targetValue", "initialVelocity", "i", "g", "c", "(Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J", "a", "I", "b", "Landroidx/compose/animation/core/z4;", "Landroidx/compose/animation/core/g2;", "d", "J", "n", "()J", "durationNanos", "e", "initialOffsetNanos", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h5<V extends v> implements a5<V> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6642f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final z4<V> f6644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g2 f6645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f6646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f6647e;

    public /* synthetic */ h5(int i10, z4 z4Var, g2 g2Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z4Var, g2Var, j10);
    }

    private final long o(long j10) {
        long j11 = this.f6647e;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long jMin = Math.min(j12 / this.f6646d, ((long) this.f6643a) - 1);
        return (this.f6645c == g2.Restart || jMin % ((long) 2) == 0) ? j12 - (jMin * this.f6646d) : ((jMin + 1) * this.f6646d) - j12;
    }

    private final V p(long j10, V v10, V v11, V v12) {
        long j11 = this.f6647e;
        long j12 = j10 + j11;
        long j13 = this.f6646d;
        return j12 > j13 ? (V) g(j13 - j11, v10, v11, v12) : v11;
    }

    @Override // androidx.compose.animation.core.w4
    public long c(@qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return (((long) this.f6643a) * this.f6646d) - this.f6647e;
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V g(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return this.f6644b.g(o(j10), v10, v11, p(j10, v10, v12, v11));
    }

    @Override // androidx.compose.animation.core.w4
    @qd.l
    public V i(long j10, @qd.l V v10, @qd.l V v11, @qd.l V v12) {
        return this.f6644b.i(o(j10), v10, v11, p(j10, v10, v12, v11));
    }

    public final long n() {
        return this.f6646d;
    }

    private h5(int i10, z4<V> z4Var, g2 g2Var, long j10) {
        this.f6643a = i10;
        this.f6644b = z4Var;
        this.f6645c = g2Var;
        if (i10 < 1) {
            throw new IllegalArgumentException("Iterations count can't be less than 1");
        }
        this.f6646d = ((long) (z4Var.a() + z4Var.k())) * 1000000;
        this.f6647e = j10 * 1000000;
    }

    public /* synthetic */ h5(int i10, z4 z4Var, g2 g2Var, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z4Var, (i11 & 4) != 0 ? g2.Restart : g2Var, (i11 & 8) != 0 ? v2.d(0, 0, 2, null) : j10);
    }

    public /* synthetic */ h5(int i10, z4 z4Var, g2 g2Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, z4Var, (i11 & 4) != 0 ? g2.Restart : g2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This method has been deprecated in favor of the constructor that accepts start offset.")
    public /* synthetic */ h5(int i10, z4 z4Var, g2 g2Var) {
        this(i10, z4Var, g2Var, v2.d(0, 0, 2, null));
    }
}