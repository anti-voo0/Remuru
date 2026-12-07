package androidx.compose.animation.core;

import androidx.compose.animation.core.v;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b%\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004BM\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00028\u0000\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u0001\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010%\u001a\u00028\u00012\u0006\u0010\u001e\u001a\u00028\u00018\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010\n\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\u000b\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b\u001f\u0010)\"\u0004\b-\u0010+R*\u0010\r\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010*\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0011\u00104\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\b3\u0010\u001b¨\u00065"}, d2 = {"Landroidx/compose/animation/core/p;", "T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/core/b4;", "typeConverter", "initialValue", "initialVelocityVector", "", "lastFrameTimeNanos", "finishedTimeNanos", "", "isRunning", "<init>", "(Landroidx/compose/animation/core/b4;Ljava/lang/Object;Landroidx/compose/animation/core/v;JJZ)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/animation/core/b4;", "z", "()Landroidx/compose/animation/core/b4;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "getValue", "()Ljava/lang/Object;", "b0", "(Ljava/lang/Object;)V", "value", "c", "Landroidx/compose/animation/core/v;", "Q", "()Landroidx/compose/animation/core/v;", "c0", "(Landroidx/compose/animation/core/v;)V", "velocityVector", "d", "J", "w", "()J", "Z", "(J)V", "e", "Y", "f", "X", "()Z", "a0", "(Z)V", "M", "velocity", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 4)
@SourceDebugExtension({"SMAP\nAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,329:1\n85#2:330\n117#2,2:331\n*S KotlinDebug\n*F\n+ 1 AnimationState.kt\nandroidx/compose/animation/core/AnimationState\n*L\n49#1:330\n49#1:331,2\n*E\n"})
public final class p<T, V extends v> implements d9<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f6880g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b4<T, V> f6881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private V f6883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f6885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6886f;

    public p(@qd.l b4<T, V> b4Var, T t10, @qd.m V v10, long j10, long j11, boolean z10) {
        this.f6881a = b4Var;
        this.f6882b = y8.g(t10, null, 2, null);
        this.f6883c = v10 != null ? (V) w.e(v10) : (V) q.i(b4Var, t10);
        this.f6884d = j10;
        this.f6885e = j11;
        this.f6886f = z10;
    }

    public final T M() {
        return (T) this.f6881a.b().invoke(this.f6883c);
    }

    @qd.l
    public final V Q() {
        return this.f6883c;
    }

    public final boolean X() {
        return this.f6886f;
    }

    public final void Y(long j10) {
        this.f6885e = j10;
    }

    public final void Z(long j10) {
        this.f6884d = j10;
    }

    public final void a0(boolean z10) {
        this.f6886f = z10;
    }

    public void b0(T t10) {
        this.f6882b.setValue(t10);
    }

    public final long c() {
        return this.f6885e;
    }

    public final void c0(@qd.l V v10) {
        this.f6883c = v10;
    }

    @Override // androidx.compose.runtime.d9
    public T getValue() {
        return this.f6882b.getValue();
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AnimationState(value=");
        sb2.append(this.f6882b.getValue());
        sb2.append(", velocity=");
        sb2.append(M());
        sb2.append(", isRunning=");
        sb2.append(this.f6886f);
        sb2.append(", lastFrameTimeNanos=");
        sb2.append(this.f6884d);
        sb2.append(", finishedTimeNanos=");
        return androidx.activity.l.a(sb2, this.f6885e, ')');
    }

    public final long w() {
        return this.f6884d;
    }

    @qd.l
    public final b4<T, V> z() {
        return this.f6881a;
    }

    public /* synthetic */ p(b4 b4Var, Object obj, v vVar, long j10, long j11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(b4Var, obj, (i10 & 4) != 0 ? null : vVar, (i10 & 8) != 0 ? Long.MIN_VALUE : j10, (i10 & 16) != 0 ? Long.MIN_VALUE : j11, (i10 & 32) != 0 ? false : z10);
    }
}