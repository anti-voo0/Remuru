package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Animation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004BG\b\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\rBG\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\t\u001a\u00028\u0000\u0012\u0006\u0010\n\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR*\u0010'\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u00008\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010+\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u00008\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010\"\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u0016\u0010.\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00028\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0014\u0010\u000b\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010-R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010-R\u0014\u00106\u001a\u00028\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0011\u0010\t\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b7\u0010$R\u0014\u0010\n\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010$R\u0014\u0010:\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u00109R\u0014\u0010<\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010;¨\u0006="}, d2 = {"Landroidx/compose/animation/core/i3;", "T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/animation/core/g;", "Landroidx/compose/animation/core/w4;", "animationSpec", "Landroidx/compose/animation/core/b4;", "typeConverter", "initialValue", "targetValue", "initialVelocityVector", "<init>", "(Landroidx/compose/animation/core/w4;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/v;)V", "Landroidx/compose/animation/core/n;", "(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/v;)V", "", "playTimeNanos", "g", "(J)Ljava/lang/Object;", "i", "(J)Landroidx/compose/animation/core/v;", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/animation/core/w4;", "()Landroidx/compose/animation/core/w4;", "b", "Landroidx/compose/animation/core/b4;", "f", "()Landroidx/compose/animation/core/b4;", "value", "c", "Ljava/lang/Object;", "m", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "mutableTargetValue", "d", "l", "n", "mutableInitialValue", "e", "Landroidx/compose/animation/core/v;", "initialValueVector", "targetValueVector", "h", "J", "_durationNanos", "_endVelocity", "j", "()Landroidx/compose/animation/core/v;", "endVelocity", "k", "", "()Z", "isInfinite", "()J", "durationNanos", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Animation.kt\nandroidx/compose/animation/core/TargetBasedAnimation\n+ 2 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,497:1\n53#2,4:498\n1#3:502\n*S KotlinDebug\n*F\n+ 1 Animation.kt\nandroidx/compose/animation/core/TargetBasedAnimation\n*L\n274#1:498,4\n*E\n"})
public final class i3<T, V extends v> implements g<T, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f6651j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w4<V> f6652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b4<T, V> f6653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f6654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private T f6655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private V f6656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private V f6657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final V f6658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f6659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private V f6660i;

    public i3(@qd.l w4<V> w4Var, @qd.l b4<T, V> b4Var, T t10, T t11, @qd.m V v10) {
        this.f6652a = w4Var;
        this.f6653b = b4Var;
        this.f6654c = t11;
        this.f6655d = t10;
        this.f6656e = (V) b4Var.a().invoke(t10);
        this.f6657f = (V) b4Var.a().invoke(t11);
        this.f6658g = v10 != null ? (V) w.e(v10) : (V) ((v) b4Var.a().invoke(t10)).c();
        this.f6659h = -1L;
    }

    private final V j() {
        V v10 = this.f6660i;
        if (v10 != null) {
            return v10;
        }
        V v11 = (V) this.f6652a.e(this.f6656e, this.f6657f, this.f6658g);
        this.f6660i = v11;
        return v11;
    }

    @qd.l
    public final w4<V> a() {
        return this.f6652a;
    }

    @Override // androidx.compose.animation.core.g
    public boolean b() {
        return this.f6652a.b();
    }

    @Override // androidx.compose.animation.core.g
    public T c() {
        return this.f6654c;
    }

    @Override // androidx.compose.animation.core.g
    public long e() {
        if (this.f6659h < 0) {
            this.f6659h = this.f6652a.c(this.f6656e, this.f6657f, this.f6658g);
        }
        return this.f6659h;
    }

    @Override // androidx.compose.animation.core.g
    @qd.l
    public b4<T, V> f() {
        return this.f6653b;
    }

    @Override // androidx.compose.animation.core.g
    public T g(long j10) {
        if (d(j10)) {
            return this.f6654c;
        }
        v vVarI = this.f6652a.i(j10, this.f6656e, this.f6657f, this.f6658g);
        int iB = vVarI.b();
        for (int i10 = 0; i10 < iB; i10++) {
            if (Float.isNaN(vVarI.a(i10))) {
                d2.e("AnimationVector cannot contain a NaN. " + vVarI + ". Animation: " + this + ", playTimeNanos: " + j10);
            }
        }
        return (T) this.f6653b.b().invoke(vVarI);
    }

    @Override // androidx.compose.animation.core.g
    @qd.l
    public V i(long j10) {
        return !d(j10) ? (V) this.f6652a.g(j10, this.f6656e, this.f6657f, this.f6658g) : (V) j();
    }

    public final T k() {
        return this.f6655d;
    }

    public final T l() {
        return this.f6655d;
    }

    public final T m() {
        return this.f6654c;
    }

    public final void n(T t10) {
        if (Intrinsics.g(t10, this.f6655d)) {
            return;
        }
        this.f6655d = t10;
        this.f6656e = (V) this.f6653b.a().invoke(t10);
        this.f6660i = null;
        this.f6659h = -1L;
    }

    public final void o(T t10) {
        if (Intrinsics.g(this.f6654c, t10)) {
            return;
        }
        this.f6654c = t10;
        this.f6657f = (V) this.f6653b.a().invoke(t10);
        this.f6660i = null;
        this.f6659h = -1L;
    }

    @qd.l
    public String toString() {
        return "TargetBasedAnimation: " + this.f6655d + " -> " + this.f6654c + ",initial velocity: " + this.f6658g + ", duration: " + (e() / 1000000) + " ms,animationSpec: " + this.f6652a;
    }

    public /* synthetic */ i3(w4 w4Var, b4 b4Var, Object obj, Object obj2, v vVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((w4<v>) w4Var, (b4<Object, v>) b4Var, obj, obj2, (i10 & 16) != 0 ? null : vVar);
    }

    public /* synthetic */ i3(n nVar, b4 b4Var, Object obj, Object obj2, v vVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((n<Object>) nVar, (b4<Object, v>) b4Var, obj, obj2, (i10 & 16) != 0 ? null : vVar);
    }

    public i3(@qd.l n<T> nVar, @qd.l b4<T, V> b4Var, T t10, T t11, @qd.m V v10) {
        this(nVar.a(b4Var), b4Var, t10, t11, v10);
    }
}