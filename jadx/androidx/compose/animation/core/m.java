package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B[\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000b\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$R+\u0010*\u001a\u00028\u00002\u0006\u0010%\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010&\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010)R*\u00100\u001a\u00028\u00012\u0006\u0010*\u001a\u00028\u00018\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u0010\n\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b \u0010#\"\u0004\b1\u00102R*\u00105\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010!\u001a\u0004\b\u001c\u0010#\"\u0004\b4\u00102R+\u0010\u000e\u001a\u00020\r2\u0006\u0010%\u001a\u00020\r8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0011\u0010:\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b3\u0010\u001f¨\u0006;"}, d2 = {"Landroidx/compose/animation/core/m;", "T", "Landroidx/compose/animation/core/v;", "V", "", "initialValue", "Landroidx/compose/animation/core/b4;", "typeConverter", "initialVelocityVector", "", "lastFrameTimeNanos", "targetValue", "startTimeNanos", "", "isRunning", "Lkotlin/Function0;", "", "onCancel", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/v;JLjava/lang/Object;JZLkotlin/jvm/functions/Function0;)V", "a", "()V", "Landroidx/compose/animation/core/p;", "p", "()Landroidx/compose/animation/core/p;", "Landroidx/compose/animation/core/b4;", "f", "()Landroidx/compose/animation/core/b4;", "b", "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "c", "J", "d", "()J", "Lkotlin/jvm/functions/Function0;", "<set-?>", "Landroidx/compose/runtime/e5;", "g", "n", "(Ljava/lang/Object;)V", "value", "Landroidx/compose/animation/core/v;", "i", "()Landroidx/compose/animation/core/v;", "o", "(Landroidx/compose/animation/core/v;)V", "velocityVector", "l", "(J)V", "h", "k", "finishedTimeNanos", "j", "()Z", "m", "(Z)V", "velocity", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationScope\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,329:1\n85#2:330\n117#2,2:331\n85#2:333\n117#2,2:334\n*S KotlinDebug\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationScope\n*L\n129#1:330\n129#1:331,2\n161#1:333\n161#1:334,2\n*E\n"})
public final class m<T, V extends v> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f6800j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b4<T, V> f6801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f6802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f6803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f6804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private V f6806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f6807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f6808h = Long.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6809i;

    public m(T t10, @qd.l b4<T, V> b4Var, @qd.l V v10, long j10, T t11, long j11, boolean z10, @qd.l Function0<Unit> function0) {
        this.f6801a = b4Var;
        this.f6802b = t11;
        this.f6803c = j11;
        this.f6804d = function0;
        this.f6805e = y8.g(t10, null, 2, null);
        this.f6806f = (V) w.e(v10);
        this.f6807g = j10;
        this.f6809i = y8.g(Boolean.valueOf(z10), null, 2, null);
    }

    public final void a() {
        m(false);
        this.f6804d.invoke();
    }

    public final long b() {
        return this.f6808h;
    }

    public final long c() {
        return this.f6807g;
    }

    public final long d() {
        return this.f6803c;
    }

    public final T e() {
        return this.f6802b;
    }

    @qd.l
    public final b4<T, V> f() {
        return this.f6801a;
    }

    public final T g() {
        return this.f6805e.getValue();
    }

    public final T h() {
        return this.f6801a.b().invoke(this.f6806f);
    }

    @qd.l
    public final V i() {
        return this.f6806f;
    }

    public final boolean j() {
        return ((Boolean) this.f6809i.getValue()).booleanValue();
    }

    public final void k(long j10) {
        this.f6808h = j10;
    }

    public final void l(long j10) {
        this.f6807g = j10;
    }

    public final void m(boolean z10) {
        this.f6809i.setValue(Boolean.valueOf(z10));
    }

    public final void n(T t10) {
        this.f6805e.setValue(t10);
    }

    public final void o(@qd.l V v10) {
        this.f6806f = v10;
    }

    @qd.l
    public final p<T, V> p() {
        return new p<>(this.f6801a, this.f6805e.getValue(), this.f6806f, this.f6807g, this.f6808h, j());
    }
}