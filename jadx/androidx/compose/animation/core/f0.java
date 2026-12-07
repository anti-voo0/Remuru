package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Animation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B9\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fB;\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\u000eB;\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\u0010J\u0017\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u0014\u0010\"\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010\n\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u001a\u0010'\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001a\u0010+\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b#\u0010*R\u001a\u0010/\u001a\u00020,8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b\u0019\u0010.¨\u00060"}, d2 = {"Landroidx/compose/animation/core/f0;", "T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/g;", "Landroidx/compose/animation/core/y4;", "animationSpec", "Landroidx/compose/animation/core/b4;", "typeConverter", "initialValue", "initialVelocityVector", "<init>", "(Landroidx/compose/animation/core/y4;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Landroidx/compose/animation/core/v;)V", "Landroidx/compose/animation/core/g0;", "(Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Landroidx/compose/animation/core/v;)V", "initialVelocity", "(Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;)V", "", "playTimeNanos", "g", "(J)Ljava/lang/Object;", "i", "(J)Landroidx/compose/animation/core/v;", "a", "Landroidx/compose/animation/core/y4;", "b", "Landroidx/compose/animation/core/b4;", "f", "()Landroidx/compose/animation/core/b4;", "c", "Ljava/lang/Object;", "()Ljava/lang/Object;", "d", "Landroidx/compose/animation/core/v;", "initialValueVector", "e", "j", "()Landroidx/compose/animation/core/v;", "endVelocity", "targetValue", "h", "J", "()J", "durationNanos", "", "Z", "()Z", "isInfinite", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 3)
public final class f0<T, V extends v> implements g<T, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f6574j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y4<V> f6575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b4<T, V> f6576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final T f6577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final V f6578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final V f6579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final V f6580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final T f6581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f6582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f6583i;

    public f0(@qd.l y4<V> y4Var, @qd.l b4<T, V> b4Var, T t10, @qd.l V v10) {
        this.f6575a = y4Var;
        this.f6576b = b4Var;
        this.f6577c = t10;
        V v11 = (V) b4Var.a().invoke(t10);
        this.f6578d = v11;
        this.f6579e = (V) w.e(v10);
        this.f6581g = (T) b4Var.b().invoke(y4Var.d(v11, v10));
        long jC = y4Var.c(v11, v10);
        this.f6582h = jC;
        V v12 = (V) w.e(y4Var.b(jC, v11, v10));
        this.f6580f = v12;
        int iB = v12.b();
        for (int i10 = 0; i10 < iB; i10++) {
            V v13 = this.f6580f;
            v13.e(i10, RangesKt.H(v13.a(i10), -this.f6575a.a(), this.f6575a.a()));
        }
    }

    public final T a() {
        return this.f6577c;
    }

    @Override // androidx.compose.animation.core.g
    public boolean b() {
        return this.f6583i;
    }

    @Override // androidx.compose.animation.core.g
    public T c() {
        return this.f6581g;
    }

    @Override // androidx.compose.animation.core.g
    public long e() {
        return this.f6582h;
    }

    @Override // androidx.compose.animation.core.g
    @qd.l
    public b4<T, V> f() {
        return this.f6576b;
    }

    @Override // androidx.compose.animation.core.g
    public T g(long j10) {
        return !d(j10) ? (T) this.f6576b.b().invoke(this.f6575a.e(j10, this.f6578d, this.f6579e)) : this.f6581g;
    }

    @Override // androidx.compose.animation.core.g
    @qd.l
    public V i(long j10) {
        return !d(j10) ? (V) this.f6575a.b(j10, this.f6578d, this.f6579e) : this.f6580f;
    }

    @qd.l
    public final V j() {
        return this.f6579e;
    }

    public f0(@qd.l g0<T> g0Var, @qd.l b4<T, V> b4Var, T t10, @qd.l V v10) {
        this(g0Var.a(b4Var), b4Var, t10, v10);
    }

    public f0(@qd.l g0<T> g0Var, @qd.l b4<T, V> b4Var, T t10, T t11) {
        this(g0Var.a(b4Var), b4Var, t10, (v) b4Var.a().invoke(t11));
    }
}